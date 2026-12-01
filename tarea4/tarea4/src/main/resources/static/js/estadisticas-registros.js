const resumen = document.getElementById("resumen");

fetch("/api/registros/estadisticas")
    .then((respuesta) => {
        if (!respuesta.ok) {
            throw new Error("Error al obtener las estadísticas");
        }
        return respuesta.json();
    })
    .then((datos) => {
        resumen.textContent =
            "Registros vigentes: " + datos.vigentes +
            " — Registros eliminados: " + datos.eliminados;

        new Chart(document.getElementById("grafico-registros"), {
            type: "bar",
            data: {
                labels: ["Vigentes", "Eliminados"],
                datasets: [{
                    label: "Total de registros",
                    data: [datos.vigentes, datos.eliminados],
                    borderWidth: 1
                }]
            },
            options: {
                plugins: { legend: { display: false } },
                scales: { y: { beginAtZero: true, ticks: { precision: 0 } } }
            }
        });
    })
    .catch((error) => {
        resumen.textContent = "No se pudieron cargar las estadísticas.";
        console.error(error);
    });