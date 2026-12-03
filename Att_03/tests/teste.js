
function pesquisar(termo) {
  busca.value = termo;
  busca.dispatchEvent(new Event("input"));
}

function verificar(condicao, descricao) {
  if (!condicao) throw new Error(descricao);
  console.log("OK — " + descricao);
}

verificar(lista.children.length === 3, "A tela abre com três serviços");

pesquisar("BETA");
const item = lista.firstElementChild;
verificar(
  lista.children.length === 1 && item?.tagName === "LI",
  "A busca por BETA retorna um único item de lista"
);
verificar(
  item.textContent === "Portal <b>beta</b>" && item.childElementCount === 0,
  "O nome completo permanece como texto, sem criar um elemento b"
);

pesquisar("&");
verificar(
  lista.children.length === 1 &&
    lista.firstElementChild.textContent === "Pesquisa & Desenvolvimento",
  "O caractere & continua pesquisável e legível"
);

pesquisar("inexistente");
verificar(lista.children.length === 0, "Uma busca vazia de resultados limpa a lista");

pesquisar("");
verificar(
  JSON.stringify(Array.from(lista.children, elemento => elemento.textContent)) ===
    JSON.stringify(servicos),
  "Limpar o campo restaura os nomes na ordem original, sem duplicatas"
);