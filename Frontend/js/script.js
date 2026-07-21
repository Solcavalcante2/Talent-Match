function abrirCandidatos(){

    window.location.href = "candidato.html";

}


function abrirVagas(){

    window.location.href = "vaga.html";

}

function sair(){

    window.history.back();

}



function salvarCandidato(){

    let candidato = {

        nome: document.getElementById("nome").value,
        cpf: document.getElementById("email").value,
        telefone: document.getElementById("email").value,
        email: document.getElementById("email").value,
        cargoDesejado: document.getElementById("cargodesejado").value

    };


    console.log("Dados enviados:", candidato);


    fetch("http://localhost:8080/api/candidatos", {

        method: "POST",

        headers: {

            "Content-Type": "application/json"

        },

        body: JSON.stringify(candidato)

    })

    .then(response => {

        if (!response.ok) {

            throw new Error("Erro ao cadastrar candidato");

        }

        return response.json();

    })


    .then(data => {

        alert("Candidato cadastrado com sucesso!");

        console.log("Resposta da API:", data);


        // limpa os campos depois do cadastro

        document.getElementById("nome").value = "";
        document.getElementById("cpf").value = "";
        document.getElementById("telefone").value = "";
        document.getElementById("email").value = "";
        document.getElementById("cargodesejado").value = "";

    })


    .catch(error => {

        console.error("Erro:", error);

        alert("Falha ao cadastrar candidato: " + error.message);

    });

}
function salvarVaga(){


    let vaga = {

        titulo: document.getElementById("titulo").value,

        descricao: document.getElementById("descricao").value,

        requisitos: document.getElementById("requisitos").value

    };


    console.log("Dados da vaga:", vaga);



    fetch("http://localhost:8080/api/vagas", {


        method: "POST",


        headers: {

            "Content-Type": "application/json"

        },


        body: JSON.stringify(vaga)


    })


    .then(response => {


        if(!response.ok){

            throw new Error("Erro ao cadastrar vaga");

        }


        return response.json();


    })


    .then(data => {


        alert("Vaga cadastrada com sucesso!");

        console.log(data);


    })


    .catch(error => {


        alert("Falha ao cadastrar vaga: " + error.message);

        console.error(error);


    });


}