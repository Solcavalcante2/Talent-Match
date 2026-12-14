const API_BASE_URL = "http://localhost:8080/api";
const WHATSAPP_ADMIN = "5511999999999"; // Substitua por 55 + DDD + número

// --- FUNÇÃO AUXILIAR SEGURA ---
function valorCampo(ids) {
    const lista = Array.isArray(ids) ? ids : [ids];
    for (let i = 0; i < lista.length; i++) {
        const elemento = document.getElementById(lista[i]);
        if (elemento && typeof elemento.value === "string") {
            return elemento.value.trim();
        }
    }
    return "";
}

// --- NAVEGAÇÃO UNIFICADA (TODAS AS TELAS EM Frontend/pages/) ---
function abrirPainel() {
    window.location.href = "index.html";
}

function abrirAdmin() {
    window.location.href = "admin.html";
}

function abrirLogin() {
    window.location.href = "login.html";
}

function abrirCandidatos() {
    window.location.href = "candidato.html";
}

function abrirPortalCandidato() {
    window.location.href = "portal-candidato.html";
}

function abrirVagas(cargo = "") {
    if (cargo && String(cargo).trim() !== "") {
        window.location.href = `vaga.html?cargo=${encodeURIComponent(String(cargo).trim())}`;
    } else {
        window.location.href = "vaga.html";
    }
}

function abrirQuestionario() {
    window.location.href = "questionario.html";
}

function abrirRanking() {
    window.location.href = "ranking.html";
}

// Voltar / Sair em qualquer tela leva direto ao início
function sair() {
    abrirPainel();
}

// --- ATALHOS DE TECLADO (ALT + LETRA E ESC) ---
document.addEventListener("keydown", function (event) {
    const ativo = document.activeElement;
    const tag = ativo && ativo.tagName ? ativo.tagName.toLowerCase() : "";
    const digitando = tag === "input" || tag === "textarea" || tag === "select";

    if (event.altKey && !event.ctrlKey && !event.metaKey) {
        const tecla = event.key.toLowerCase();
        if (tecla === "h") { event.preventDefault(); abrirPainel(); }
        if (tecla === "a") { event.preventDefault(); abrirAdmin(); }
        if (tecla === "c") { event.preventDefault(); abrirCandidatos(); }
        if (tecla === "v") { event.preventDefault(); abrirVagas(""); }
        if (tecla === "q") { event.preventDefault(); abrirQuestionario(); }
        if (tecla === "r") { event.preventDefault(); abrirRanking(); }
        return;
    }

    if (event.key === "Escape" && !digitando) {
        sair();
    }
});

// --- CADASTRO DE CANDIDATO -> VAI PARA VAGA COM O CARGO DESEJADO ---
async function salvarCandidato() {
    const cargoDesejado = valorCampo(["cargodesejado", "cargoDesejado", "cargo"]);

    const candidato = {
        nome: valorCampo(["nome"]),
        cpf: valorCampo(["cpf"]),
        telefone: valorCampo(["telefone"]),
        email: valorCampo(["email"]),
        cargoDesejado: cargoDesejado
    };

    if (!candidato.nome || !candidato.email) {
        alert("Preencha pelo menos Nome e E-mail.");
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/candidatos`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(candidato)
        });

        if (!response.ok) {
            throw new Error(`Servidor respondeu com status ${response.status}`);
        }

        alert("Candidato cadastrado com sucesso!");
        abrirVagas(cargoDesejado);
    } catch (erro) {
        console.error("Erro ao cadastrar candidato:", erro);
        alert("Não foi possível salvar no servidor Java (verifique se o backend está rodando na porta 8080).");
    }
}

// --- PORTAL DO CANDIDATO (LINK + WHATSAPP) ---
function montarLinkWhatsapp(candidato) {
    const mensagem =
        `Olá! Fiz meu cadastro no Talent Match.\n` +
        `Nome: ${candidato.nome}\n` +
        `Cargo desejado: ${candidato.cargoDesejado || "Não informado"}\n` +
        `Telefone: ${candidato.telefone || "Não informado"}`;
    return `https://wa.me/${WHATSAPP_ADMIN}?text=${encodeURIComponent(mensagem)}`;
}

async function enviarCadastroLink() {
    const candidato = {
        nome: valorCampo(["nome"]),
        cpf: valorCampo(["cpf"]),
        telefone: valorCampo(["telefone"]),
        email: valorCampo(["email"]),
        cargoDesejado: valorCampo(["cargodesejado", "cargoDesejado", "cargo"])
    };

    if (!candidato.nome || !candidato.telefone) {
        alert("Preencha Nome e Telefone / WhatsApp.");
        return;
    }

    const btnWhatsapp = document.getElementById("btn-whatsapp");
    if (btnWhatsapp) {
        btnWhatsapp.href = montarLinkWhatsapp(candidato);
        btnWhatsapp.style.display = "inline-flex";
    }

    try {
        const response = await fetch(`${API_BASE_URL}/candidatos`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(candidato)
        });

        if (!response.ok) {
            throw new Error(`Servidor respondeu com status ${response.status}`);
        }

        alert("Cadastro enviado! Agora você pode clicar em Falar no WhatsApp.");
    } catch (erro) {
        console.error("Erro ao enviar cadastro:", erro);
        alert("Link do WhatsApp gerado, mas o servidor não respondeu.");
    }
}

// --- VAGAS (CADASTRO E LISTAGEM COM FILTRO) ---
async function salvarVaga() {
    const vaga = {
        titulo: valorCampo(["titulo", "cargo", "nomeVaga"]),
        descricao: valorCampo(["descricao"]),
        requisitos: valorCampo(["requisitos"])
    };

    if (!vaga.titulo) {
        alert("Informe o título da vaga.");
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/vagas`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(vaga)
        });

        if (!response.ok) {
            throw new Error(`Servidor respondeu com status ${response.status}`);
        }

        alert("Vaga cadastrada com sucesso!");
        const form = document.getElementById("form-vaga");
        if (form) form.reset();
        carregarVagas(valorCampo(["filtro-cargo"]));
    } catch (erro) {
        console.error("Erro ao salvar vaga:", erro);
        alert("Não foi possível salvar a vaga no servidor Java.");
    }
}

async function carregarVagas(filtroCargo = "") {
    const container = document.getElementById("lista-vagas");
    if (!container) return;

    const termo = String(filtroCargo || "").trim().toLowerCase();

    try {
        const response = await fetch(`${API_BASE_URL}/vagas`);
        if (!response.ok) throw new Error(`Status ${response.status}`);

        const vagas = await response.json();
        const lista = Array.isArray(vagas) ? vagas : [];
        const filtradas = termo
            ? lista.filter(v => (v.titulo || "").toLowerCase().includes(termo))
            : lista;

        if (filtradas.length === 0) {
            container.innerHTML = termo
                ? `<p>Nenhuma vaga encontrada para "${filtroCargo}".</p>`
                : "<p>Nenhuma vaga cadastrada até o momento.</p>";
            return;
        }

        container.innerHTML = filtradas
            .map(v => `
                <div style="padding: 12px; border: 1px solid #dbe3ef; border-radius: 10px; margin-bottom: 10px;">
                    <strong>${v.titulo || "Vaga"}</strong>
                    <p style="margin: 6px 0;">${v.descricao || ""}</p>
                    <small><strong>Requisitos:</strong> ${v.requisitos || "Não informados"}</small>
                </div>
            `)
            .join("");
    } catch (erro) {
        console.error("Erro ao carregar vagas:", erro);
        container.innerHTML = "<p>Servidor offline ou nenhuma vaga carregada.</p>";
    }
}

// --- PAINEL ADMINISTRATIVO (CONTADORES) ---
async function carregarTotaisAdmin() {
    const elCandidatos = document.getElementById("total-candidatos");
    const elVagas = document.getElementById("total-vagas");
    if (!elCandidatos && !elVagas) return;

    try {
        if (elCandidatos) {
            const res = await fetch(`${API_BASE_URL}/candidatos`);
            if (res.ok) {
                const lista = await res.json();
                elCandidatos.textContent = Array.isArray(lista) ? lista.length : 0;
            }
        }
        if (elVagas) {
            const res = await fetch(`${API_BASE_URL}/vagas`);
            if (res.ok) {
                const lista = await res.json();
                elVagas.textContent = Array.isArray(lista) ? lista.length : 0;
            }
        }
    } catch (erro) {
        console.error("Erro ao carregar totais do admin:", erro);
    }
}

// --- RANKING ---
async function carregarRanking(filtro = "") {
    const container = document.getElementById("lista-ranking");
    if (!container) return;

    const termo = String(filtro || "").trim().toLowerCase();

    try {
        const response = await fetch(`${API_BASE_URL}/candidatos`);
        if (!response.ok) throw new Error(`Status ${response.status}`);

        const candidatos = await response.json();
        const lista = Array.isArray(candidatos) ? candidatos : [];
        const filtrados = termo
            ? lista.filter(c => (c.cargoDesejado || "").toLowerCase().includes(termo))
            : lista;

        if (filtrados.length === 0) {
            container.innerHTML = "<p>Nenhum candidato encontrado.</p>";
            return;
        }

        container.innerHTML = filtrados
            .map((c, idx) => {
                const pontos = typeof c.pontuacao === "number" ? c.pontuacao : 0;
                return `
                    <div style="padding: 12px; border: 1px solid #dbe3ef; border-radius: 10px; margin-bottom: 10px;">
                        <strong>#${idx + 1} - ${c.nome || "Sem nome"}</strong><br>
                        <span>Cargo desejado: ${c.cargoDesejado || "Não informado"}</span> •
                        <span>Pontuação: ${pontos} pts</span>
                    </div>
                `;
            })
            .join("");
    } catch (erro) {
        console.error("Erro ao carregar ranking:", erro);
        container.innerHTML = "<p>Servidor offline ou ranking indisponível no momento.</p>";
    }
}

// --- INICIALIZAÇÃO AUTOMÁTICA DA PÁGINA ---
document.addEventListener("DOMContentLoaded", function () {
    if (document.getElementById("lista-vagas")) {
        const params = new URLSearchParams(window.location.search);
        const cargoUrl = params.get("cargo") || "";
        const campoFiltro = document.getElementById("filtro-cargo");
        if (campoFiltro && cargoUrl) {
            campoFiltro.value = cargoUrl;
        }
        carregarVagas(cargoUrl);
    }

    carregarTotaisAdmin();

    if (document.getElementById("lista-ranking")) {
        carregarRanking("");
    }
});