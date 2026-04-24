const API_URL = "http://localhost:8080/api/bikes";

const bikeGrid = document.getElementById("bikeGrid");
const statusMessage = document.getElementById("statusMessage");
const reloadButton = document.getElementById("reloadButton");

reloadButton.addEventListener("click", loadBikes);

async function loadBikes() {
    setStatus("Cargando bicicletas...");
    try {
        const response = await fetch(API_URL);
        const bikes = await response.json();
        renderBikes(bikes);
        setStatus(`Se cargaron ${bikes.length} bicicletas.`);
    } catch (error) {
        setStatus("No fue posible conectar con el backend. Inicia primero Spring Boot.");
        bikeGrid.innerHTML = "";
    }
}

function renderBikes(bikes) {
    bikeGrid.innerHTML = bikes.map((bike) => `
        <article class="bike-card">
            <div class="state-badge">${bike.state}</div>
            <h3>${bike.code}</h3>
            <p>${bike.model}</p>
            <div class="bike-meta">
                <span><strong>Estacion:</strong> ${bike.station}</span>
                <span><strong>Bateria:</strong> ${bike.batteryLevel}%</span>
                <span><strong>ID:</strong> ${bike.id}</span>
            </div>
            <div class="actions">
                ${buildButtons(bike)}
            </div>
        </article>
    `).join("");

    document.querySelectorAll("[data-action]").forEach((button) => {
        button.addEventListener("click", async () => {
            const id = button.dataset.id;
            const action = button.dataset.action;
            await executeAction(id, action);
        });
    });
}

function buildButtons(bike) {
    switch (bike.state) {
        case "DISPONIBLE":
            return actionButton(bike.id, "reserve", "Reservar", "primary-button")
                + actionButton(bike.id, "maintenance", "Mantenimiento", "warning-button");
        case "RESERVADA":
            return actionButton(bike.id, "start", "Iniciar viaje", "primary-button")
                + actionButton(bike.id, "maintenance", "Mantenimiento", "warning-button");
        case "EN_USO":
            return actionButton(bike.id, "finish", "Finalizar viaje", "secondary-button")
                + actionButton(bike.id, "maintenance", "Enviar al taller", "warning-button");
        case "MANTENIMIENTO":
            return actionButton(bike.id, "available", "Marcar disponible", "primary-button");
        default:
            return "";
    }
}

function actionButton(id, action, label, className) {
    return `<button type="button" class="${className}" data-id="${id}" data-action="${action}">${label}</button>`;
}

async function executeAction(id, action) {
    let url = `${API_URL}/${id}/${action}`;
    let options = { method: "POST", headers: { "Content-Type": "application/json" } };

    if (action === "finish") {
        const station = window.prompt("Ingresa la estacion de llegada:", "Centro");
        options.body = JSON.stringify({ station: station || "Centro" });
    }

    if (action === "available") {
        const station = window.prompt("Ingresa la estacion donde vuelve a quedar disponible:", "Centro");
        options.body = JSON.stringify({ station: station || "Centro" });
    }

    try {
        const response = await fetch(url, options);
        const data = await response.json();

        if (!response.ok) {
            setStatus(data.error || "Ocurrio un error en la operacion.");
            return;
        }

        setStatus(`Bicicleta ${data.code} actualizada a estado ${data.state}.`);
        await loadBikes();
    } catch (error) {
        setStatus("No se pudo ejecutar la accion.");
    }
}

function setStatus(message) {
    statusMessage.textContent = message;
}

loadBikes();
