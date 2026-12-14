const API_BASE_URL = "http://localhost:8080/api";

function abrirCandidatos() {
    window.location.href = "candidato.html";
}

function abrirVagas() {
    window.location.href = "vaga.html";
}

function abrirQuestionario() {
    // Ajuste o nome do arquivo quando criar a tela de questionário
    window.location.href = "questionario.html";
}

function abrirRanking() {
    // Ajuste o nome do arquivo quando criar a tela de ranking
    window.location.href = "ranking.html";
}

function sair() {
    window.location.href = "index.html";
}

async function lerRespostaApi(response) {
    const texto = await response.text();
    if (!texto) return null;

    try {
        return JSON.parse(texto);
    } catch {
        return texto;
    }
}

async function salvarCandidato() {
    const candidato = {
        nome: document.getElementById("nome").value.trim(),
        cpf: document.getElementById("cpf").value.trim(),
        telefone: document.getElementById("telefone").value.trim(),
        email: document.getElementById("email").value.trim(),
        cargoDesejado: document.getElementById("cargodesejado").value.trim()
    };

    if (!candidato.nome || !candidato.cpf || !candidato.email) {
        alert("Preencha pelo menos Nome, CPF e E-mail.");
        return;
    }

    console.log("Dados enviados:", candidato);

    try {
        const response = await fetch(`${API_BASE_URL}/candidatos`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(candidato)
        });

        const data = await lerRespostaApi(response);

        if (!response.ok) {
            const detalhe = typeof data === "string" && data ? ` - ${data}` : "";
            throw new Error(`Erro ao cadastrar candidato (${response.status})${detalhe}`);
        }

        alert("Candidato cadastrado com sucesso!");
        console.log("Resposta da API:", data);

        document.getElementById("nome").value = "";
        document.getElementById("cpf").value = "";
        document.getElementById("telefone").value = "";
        document.getElementById("email").value = "";
        document.getElementById("cargodesejado").value = "";
    } catch (error) {
        console.error("Erro:", error);
        alert("Falha ao cadastrar candidato: " + error.message);
    }
}

async function salvarVaga() {
    const vaga = {
        titulo: document.getElementById("titulo").value.trim(),
        descricao: document.getElementById("descricao").value.trim(),
        requisitos: document.getElementById("requisitos").value.trim()
    };

    if (!vaga.titulo || !vaga.descricao) {
        alert("Preencha pelo menos o Título e a Descrição da vaga.");
        return;
    }

    console.log("Dados da vaga:", vaga);

    try {
        const response = await fetch(`${API_BASE_URL}/vagas`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(vaga)
        });

        const data = await lerRespostaApi(response);

        if (!response.ok) {
            const detalhe = typeof data === "string" && data ? ` - ${data}` : "";
            throw new Error(`Erro ao cadastrar vaga (${response.status})${detalhe}`);
        }

        alert("Vaga cadastrada com sucesso!");
        console.log("Resposta da API:", data);

        document.getElementById("titulo").value = "";
        document.getElementById("descricao").value = "";
        document.getElementById("requisitos").value = "";
    } catch (error) {
        console.error("Erro:", error);
        alert("Falha ao cadastrar vaga: " + error.message);
    }
}