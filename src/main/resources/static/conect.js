const formulario = document.querySelector("#contatoForm");


formulario.addEventListener("submit", async (event)=> {
    event.preventDefault();


    const nome = document.querySelector("#nome").value;
    const telefone = document.querySelector("#telefone").value;


    const resposta = await fetch("/contatos", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            nome: nome,
            telefone: telefone
        })
    });
    console.log(await resposta.json());
});