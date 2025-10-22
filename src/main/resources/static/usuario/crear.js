document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("form-crear-usuario");

    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        const nuevoUsuario = {
            nombreUsuario: document.getElementById("nombre").value,
            password: document.getElementById("password").value,
            rol: document.getElementById("rol").value
        };

        const response = await fetch("/usuarios", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(nuevoUsuario)
        });

        if (response.ok) {
            alert("Usuario creado con éxito");
            window.location.href = "/usuarios";
        } else {
            alert("Error al crear usuario");
        }
    });
});