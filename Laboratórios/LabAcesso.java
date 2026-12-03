import java.util.HashMap;
import java.util.Map;

public class LabAcesso {
    enum Funcao { LEITORA, EDITORA }

    record Sessao(String usuario) {}
    record Vinculo(String usuario, String equipe) {}
    record Servico(String equipe, String nome) {}

    final Map<Vinculo, Funcao> funcoes = new HashMap<>();
    final Map<Integer, Servico> servicos = new HashMap<>();

    boolean renomear(Sessao sessao, int id, String novoNome) {
        Servico servico = servicos.get(id);
        if (servico == null) return false;
        Vinculo vinculo = new Vinculo(
            sessao.usuario(),
            servico.equipe()
        );
        Funcao funcao = funcoes.get(vinculo);
        if (funcao != Funcao.EDITORA) return false;
        servicos.put(id, new Servico (servico.equipe(),
        novoNome));

            return true;
        
    }

    static void verificar(boolean passou, String caso) {
        if (!passou) throw new AssertionError(caso);
        System.out.println("PASS — " + caso);
    }

    public static void main(String[] args) {
        var lab = new LabAcesso();
        var ana = new Sessao("ana");
        var vinculoAzul = new Vinculo("ana", "Azul");

        lab.servicos.put(1, new Servico("Azul", "git-lab"));
        lab.servicos.put(2, new Servico("Verde", "email-lab"));
        lab.funcoes.put(vinculoAzul, Funcao.EDITORA);

        verificar(lab.renomear(ana, 1, "git-interno")
                && lab.servicos.get(1).nome().equals("git-interno"),
                "Editora da equipe consegue renomear");

        verificar(!lab.renomear(ana, 2, "outro-nome")
                && lab.servicos.get(2).nome().equals("email-lab"),
                "Permissão da equipe Azul não concede edição na Verde");

        lab.funcoes.put(vinculoAzul, Funcao.LEITORA);
        verificar(!lab.renomear(ana, 1, "nome-recusado")
                && lab.servicos.get(1).nome().equals("git-interno"),
                "Mesma sessão perde a edição após mudança para leitora");

        verificar(!lab.renomear(ana, 99, "inexistente")
                && !lab.servicos.containsKey(99),
                "Renomear um ID ausente não cria serviço");
    }
}