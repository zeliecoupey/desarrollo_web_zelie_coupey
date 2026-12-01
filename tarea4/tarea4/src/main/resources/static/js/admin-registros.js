const main = document.querySelector("main");
const galeria = document.getElementById("galeria");
const mensaje = document.getElementById("mensaje");
const dialogo = document.getElementById("dialogo-eliminar");
const formulario = document.getElementById("form-eliminar");
const campoMotivo = document.getElementById("motivo");
const errorMotivo = document.getElementById("error-motivo");
const MIN = 5;
const MAX = 200;

let registroActual = null;

galeria.addEventListener("click", (evento) => {
    const boton = evento.target.closest(".btn-eliminar");
    if (!boton) return;

    registroActual = boton.dataset.id;
    campoMotivo.value = "";
    errorMotivo.textContent = "";
    dialogo.showModal();
    campoMotivo.focus();
});

document.getElementById("cancelar").addEventListener("click", () => {
    dialogo.close();
});

formulario.addEventListener("submit", async (evento) => {
    evento.preventDefault();

    const motivo = campoMotivo.value.trim();

    if (motivo.length < MIN || motivo.length > MAX) {
        errorMotivo.textContent =
            "El motivo es obligatorio y debe tener entre " + MIN +
            " y " + MAX + " caracteres.";
        return;
    }

    try {
        const respuesta = await fetch(
            "/admin-registros/" + registroActual + "/eliminar",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    [main.dataset.csrfHeader]: main.dataset.csrfToken
                },
                body: JSON.stringify({ motivo })
            }
        );

        if (!respuesta.ok) {
            throw new Error("No se pudo eliminar el registro");
        }

        document.getElementById("registro-" + registroActual).remove();
        dialogo.close();

        mensaje.textContent = galeria.children.length === 0
            ? "No hay registros vigentes."
            : "Registro eliminado correctamente.";
    } catch (error) {
        errorMotivo.textContent = error.message;
    }
});