# Laboratório — Broken Access Control

## 1. Visão geral

Este laboratório foi desenvolvido para estudar controle de acesso em aplicações Java, simulando um ambiente no qual usuários possuem diferentes níveis de permissão dentro de equipes.

O objetivo é compreender como falhas de autorização podem permitir que usuários realizem operações indevidas e como implementar mecanismos para prevenir essas vulnerabilidades.

## 2. Tecnologias utilizadas

- Java 17 ou superior
- Java Records
- Enum
- HashMap
- Git e GitHub
- OWASP Top 10

## 3. Conceitos estudados

- RBAC — Role-Based Access Control
- Broken Access Control
- BOLA — Broken Object Level Authorization
- Escalada horizontal de privilégios
- Escalada vertical de privilégios
- Deny by Default
- Revogação de permissões
- Secure Coding
- Testes de autorização

## 4. Cenário do laboratório

O sistema possui duas equipes, Azul e Verde, responsáveis por diferentes serviços.

| ID | Serviço | Equipe |
|---|---|---|
| 1 | git-lab | Azul |
| 2 | email-lab | Verde |

A usuária Ana possui inicialmente a função EDITORA na equipe Azul.

O sistema possui dois níveis de permissão:

| Função | Permissão de renomear |
|---|---|
| LEITORA | Negada |
| EDITORA | Permitida na própria equipe |

## 5. Estrutura da aplicação

A aplicação utiliza records para representar os dados do sistema.

```java
enum Funcao { LEITORA, EDITORA }

record Sessao(String usuario) {}
record Vinculo(String usuario, String equipe) {}
record Servico(String equipe, String nome) {}
```

As permissões e os serviços são armazenados em mapas:

```java
final Map<Vinculo, Funcao> funcoes = new HashMap<>();
final Map<Integer, Servico> servicos = new HashMap<>();
```

Essa estrutura permite consultar a função atual de um usuário dentro de uma equipe específica.

## 6. Implementação segura

O método `renomear()` deve verificar a existência do serviço e a autorização do usuário antes de realizar qualquer alteração.

```java
boolean renomear(Sessao sessao, int id, String novoNome) {
    Servico servico = servicos.get(id);

    if (servico == null) return false;

    Vinculo vinculo = new Vinculo(
        sessao.usuario(),
        servico.equipe()
    );

    Funcao funcao = funcoes.get(vinculo);

    if (funcao != Funcao.EDITORA) {
        return false;
    }

    servicos.put(
        id,
        new Servico(servico.equipe(), novoNome)
    );

    return true;
}
```

A autorização é consultada a cada operação, garantindo que alterações nas permissões tenham efeito mesmo quando o usuário continua utilizando a mesma sessão.

## 7. Análise da vulnerabilidade

### Broken Access Control

- Classificação: OWASP Top 10 2021 — A01
- CWE: CWE-862 — Missing Authorization
- Impacto: alteração não autorizada de dados
- Ambiente: laboratório Java local

Para reproduzir a vulnerabilidade, removi temporariamente a condição responsável por validar a permissão do usuário.

```java
if (funcao != Funcao.EDITORA) {
    return false;
}
```

Sem essa condição, o sistema consulta a função do usuário, mas não utiliza essa informação para impedir operações indevidas.

Consequentemente, qualquer usuário representado por uma sessão pode renomear um serviço existente, independentemente de sua equipe ou função.

### Escalada horizontal

Uma usuária da equipe Azul consegue modificar um serviço pertencente à equipe Verde.

### Escalada vertical

Uma usuária com função LEITORA pode executar uma operação reservada à função EDITORA.

A escalada horizontal foi reproduzida durante a execução dos testes. A escalada vertical é uma consequência prevista da mesma falha, mas não foi executada nessa rodada devido à interrupção do programa.

## 8. Reprodução da vulnerabilidade

Após remover a validação de autorização, compilei e executei novamente a aplicação.

```bash
javac LabAcesso.java
java LabAcesso
```

Resultado observado:

```text
OK — Editora da equipe consegue renomear

Exception in thread "main" java.lang.AssertionError:
Permissão da equipe Azul não concede edição na Verde
```

O resultado demonstra que a aplicação deixou de respeitar a separação de permissões entre equipes.

## 9. Remediação

A correção consiste em garantir que a autorização seja validada antes da alteração do serviço.

```java
if (funcao != Funcao.EDITORA) {
    return false;
}
```

A implementação também deve:

- Negar operações quando o serviço não existir.
- Negar acesso quando o usuário não possuir uma função cadastrada na equipe.
- Consultar a permissão atual a cada operação.
- Preservar os dados quando uma operação for negada.
- Utilizar o princípio Deny by Default.
### Validação após a remediação

Após restaurar a condição de autorização no método `renomear()`, a aplicação foi recompilada e submetida novamente aos quatro testes de segurança.

Todos os testes foram aprovados, confirmando a eficácia da correção nos cenários avaliados.

**Data da validação:** 02/12/2026.

**Resultado:** 4/4 testes aprovados.

**Status da vulnerabilidade:** remediada no ambiente de laboratório.

## 10. Resultados dos testes

| Caso de teste | Versão segura | Versão vulnerável |
|---|---|---|
| Editora consegue renomear | PASS | PASS |
| Isolamento entre equipes | PASS | FAIL |
| Revogação de permissão | PASS | Não executado |
| Serviço inexistente | PASS | Não executado |

A implementação segura passou nos quatro testes antes da simulação da vulnerabilidade.

A revalidação após restaurar a implementação segura permanece pendente de confirmação.

## 11. Evidências

As capturas de tela dos testes poderão ser adicionadas ao diretório `evidencias/`.

- Execução dos testes da versão segura.
- Reprodução da falha de autorização.
- Validação após a remediação.

## 12. Aprendizados

Durante este laboratório, aprendi que verificar a existência de um recurso não é suficiente para garantir a segurança de uma aplicação.

É necessário verificar quem está realizando a operação, a qual equipe o recurso pertence e quais permissões o usuário possui.

Também aprendi que consultar uma permissão sem utilizá-la na tomada de decisão não impede acessos indevidos.

Os testes automatizados ajudam a identificar falhas de autorização e verificar se as correções realmente funcionam.

## 13. Próximas melhorias

- Implementar testes utilizando JUnit.
- Adicionar logs de auditoria sem informações sensíveis.
- Implementar uma API REST com Spring Boot.
- Aplicar autenticação e autorização com Spring Security.
- Testar controle de acesso em endpoints HTTP.

## 14. Referências

- [OWASP — Broken Access Control](https://owasp.org/Top10/2021/A01_2021-Broken_Access_Control/)
- [OWASP API Security — BOLA](https://owasp.org/API-Security/editions/2023/en/0xa1-broken-object-level-authorization/)
- [CWE-862 — Missing Authorization](https://cwe.mitre.org/data/definitions/862.html)

---

Laboratório desenvolvido exclusivamente para fins educacionais em ambiente local e autorizado. A sessão utilizada é uma representação simplificada da identidade do usuário, não um mecanismo real de autenticação.