# AppSec Lab 09 — DOM-based Cross-Site Scripting (XSS)

## 1. Visão geral

Este laboratório tem como objetivo demonstrar, analisar e mitigar uma vulnerabilidade de Cross-Site Scripting (XSS) baseada no DOM, causada pela manipulação insegura de dados no JavaScript.

O ambiente consiste em uma aplicação web de busca de serviços, desenvolvida utilizando HTML e JavaScript, com duas implementações: uma vulnerável e outra segura.

Todos os testes foram realizados em ambiente local, controlado e autorizado, exclusivamente para fins educacionais.

## 2. Objetivos

- Compreender o funcionamento do DOM.
- Identificar pontos inseguros de manipulação de dados.
- Analisar as diferenças entre `innerHTML` e `textContent`.
- Demonstrar a execução de JavaScript por meio de XSS.
- Implementar técnicas de desenvolvimento seguro.
- Realizar testes de regressão.
- Documentar evidências e resultados.

## 3. Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| HTML5 | Estrutura da aplicação |
| JavaScript | Manipulação do DOM |
| Python | Servidor HTTP local |
| Firefox | Execução e análise da aplicação |
| Developer Tools | Inspeção do DOM e console |
| Git e GitHub | Versionamento e documentação |

## 4. Estrutura do laboratório

```text
Att_03/
├── vulnerable/
│   └── index.html
├── secure/
│   └── index.html
├── tests/
│   └── teste.js
├── evidencias/
│   └── image.png
└── README.md
```

## 5. Classificação da vulnerabilidade

| Propriedade | Descrição |
|---|---|
| Vulnerabilidade | Cross-Site Scripting |
| Categoria | DOM-based XSS |
| CWE | CWE-79 |
| Componente afetado | Front-end |
| Sink vulnerável | innerHTML |
| Remediação | textContent |
| Impacto potencial | Execução indevida de JavaScript |

O DOM-based XSS ocorre quando dados não confiáveis são processados pelo JavaScript da aplicação e encaminhados para um ponto de manipulação insegura do DOM.

Neste laboratório, a vulnerabilidade está associada à renderização dos serviços no navegador.

## 6. Configuração do ambiente

Pré-requisitos:

- Python 3.
- Navegador com ferramentas de desenvolvimento.
- Git.

A partir do diretório do laboratório, iniciar o servidor HTTP:

```bash
python -m http.server 8000 --bind 127.0.0.1
```

Aplicação vulnerável:

```text
http://127.0.0.1:8000/vulnerable/
```

Aplicação segura:

```text
http://127.0.0.1:8000/secure/
```

## 7. Análise do código vulnerável

A vulnerabilidade ocorre devido à utilização da propriedade `innerHTML` para inserir dados na interface.

```javascript
const li = document.createElement("li");

li.innerHTML = servico;
```

A propriedade `innerHTML` permite que o navegador interprete uma string como marcação HTML.

Quando os dados inseridos não são confiáveis, esse comportamento pode permitir a criação de elementos HTML não autorizados e a execução de JavaScript.

### Fluxo da vulnerabilidade

```text
Dados não confiáveis
        |
        v
Processamento JavaScript
        |
        v
     innerHTML
        |
        v
Interpretação de HTML
        |
        v
Possível execução de JavaScript
```

## 8. Prova de conceito (PoC)

Inicialmente, foi analisado o comportamento da aplicação ao processar conteúdo contendo marcação HTML.

Entrada de teste:

```html
Portal <b>beta</b>
```

Na versão vulnerável, o navegador interpretou a tag HTML, renderizando a palavra beta em negrito.

A inspeção do DOM apresentou:

```text
textContent: Portal beta
innerHTML: Portal <b>beta</b>
childElementCount: 1
```

Posteriormente, foi confirmada a execução de JavaScript através da exibição de uma caixa de alerta contendo:

```text
XSS - AppSec Lab
```

O resultado demonstrou que o conteúdo inserido na aplicação foi interpretado pelo navegador, permitindo a execução de código no contexto da página.

### Evidência

![Execução de XSS no ambiente local](evidencias/image.png)

## 9. Impactos de segurança

Em uma aplicação real, dependendo das permissões do usuário, das proteções existentes e da origem dos dados, uma vulnerabilidade XSS pode resultar em:

- Manipulação do conteúdo da aplicação.
- Comprometimento da integridade da interface.
- Ações indevidas no contexto da sessão do usuário.
- Exposição de informações acessíveis ao JavaScript.
- Redirecionamentos não autorizados.
- Inserção de conteúdo malicioso.

A prova de conceito deste laboratório limitou-se à execução de um alerta inofensivo.

## 10. Remediação

A correção consiste em substituir a manipulação insegura por uma operação apropriada para conteúdo exclusivamente textual.

### Antes

```javascript
li.innerHTML = servico;
```

### Depois

```javascript
li.textContent = servico;
```

A propriedade `textContent` trata o conteúdo como texto, impedindo sua interpretação como marcação HTML nesse ponto de inserção.

### Implementação segura de referência

```javascript
function atualizarLista(servicos) {
    lista.replaceChildren();

    servicos.forEach(servico => {
        const li = document.createElement("li");

        li.textContent = servico;

        lista.appendChild(li);
    });
}
```

Essa abordagem reduz a superfície de ataque ao evitar a interpretação desnecessária de HTML.

## 11. Comparação dos resultados

| Verificação | Vulnerável | Segura |
|---|---|---|
| Propriedade utilizada | innerHTML | textContent |
| Interpretação de HTML | Sim | Não |
| Criação de elementos HTML pela entrada | Sim | Não |
| childElementCount no teste | 1 | 0 |
| Execução do alerta de teste | Confirmada | Reteste pendente |
| Tratamento textual dos dados | Inseguro | Seguro no sink analisado |

## 12. Testes de regressão

Os testes de regressão têm como objetivo garantir que a correção de segurança não comprometa as funcionalidades legítimas da aplicação.

| Entrada | Resultado esperado |
|---|---|
| BETA | Localizar o serviço correspondente |
| & | Localizar Pesquisa & Desenvolvimento |
| inexistente | Não retornar resultados |
| Campo vazio | Exibir todos os serviços |
| Portal com marcação HTML | Renderizar como texto |
| Conteúdo do teste XSS | Não executar JavaScript |

### Checklist de validação

- [x] Identificação do sink vulnerável.
- [x] Confirmação da interpretação de HTML.
- [x] Inspeção dos elementos do DOM.
- [x] Demonstração da execução de JavaScript.
- [x] Registro da evidência da vulnerabilidade.
- [x] Comparação entre innerHTML e textContent.
- [ ] Reteste final da prova de conceito na versão segura.
- [ ] Registro das evidências finais da remediação.

## 13. Recomendações de segurança

- Evitar `innerHTML` para conteúdo não confiável.
- Utilizar `textContent` quando a aplicação necessitar apenas de texto.
- Criar elementos utilizando `document.createElement()`.
- Aplicar sanitização apropriada quando a renderização de HTML for indispensável.
- Implementar Content Security Policy (CSP) como defesa adicional.
- Realizar revisões de código e testes automatizados de segurança.

## 14. Conhecimentos adquiridos

Durante o desenvolvimento deste laboratório, foram trabalhados os seguintes conceitos:

- Document Object Model (DOM).
- Cross-Site Scripting.
- Source e Sink.
- Manipulação segura do DOM.
- Análise de vulnerabilidades.
- Proof of Concept (PoC).
- Secure Coding.
- Remediação de vulnerabilidades.
- Testes de regressão.
- Documentação técnica de segurança.

## 15. Referências

- [OWASP — Cross Site Scripting](https://owasp.org/www-community/attacks/xss/)
- [OWASP — DOM Based XSS Prevention Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/DOM_based_XSS_Prevention_Cheat_Sheet.html)
- [PortSwigger — DOM-based XSS](https://portswigger.net/web-security/cross-site-scripting/dom-based)
- [MITRE — CWE-79](https://cwe.mitre.org/data/definitions/79.html)

## 16. Conclusão

O laboratório demonstrou como a manipulação inadequada do DOM pode introduzir vulnerabilidades de segurança em aplicações web.

A execução controlada de JavaScript confirmou a existência da vulnerabilidade. A substituição de `innerHTML` por `textContent` demonstrou uma abordagem segura para a renderização de conteúdo textual.

O exercício reforça a importância de incorporar práticas de Secure Coding durante o desenvolvimento de aplicações, reduzindo riscos antes que o software seja disponibilizado em produção.

---

**Projeto:** Application Security Labs

**Área:** Application Security / Secure Software Development

**Laboratório:** 09 — DOM-based XSS

**Finalidade:** Educação e portfólio profissional

**Data:** 03/12/2026
