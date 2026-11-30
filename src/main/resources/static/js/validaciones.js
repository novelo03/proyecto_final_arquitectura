document.addEventListener('DOMContentLoaded', function () {

    // --- Seleccionar / deseleccionar todos ---
    var chkTodos = document.getElementById('seleccionar-todos');
    var chkFilas = document.querySelectorAll('.chk-fila');

    if (chkTodos) {
        chkTodos.addEventListener('change', function () {
            chkFilas.forEach(function (c) { c.checked = chkTodos.checked; });
        });
        chkFilas.forEach(function (c) {
            c.addEventListener('change', function () {
                var todos = Array.prototype.every.call(chkFilas, function (x) { return x.checked; });
                chkTodos.checked = chkFilas.length > 0 && todos;
            });
        });
    }

    // --- Confirmación al borrar un registro ---
    document.querySelectorAll('.form-eliminar').forEach(function (f) {
        f.addEventListener('submit', function (e) {
            if (!confirm('¿Seguro que deseas eliminar este registro?')) {
                e.preventDefault();
            }
        });
    });

    // --- Confirmación al borrar varios ---
    // Si no hay nada marcado se deja pasar: el servidor devuelve el mensaje de error.
    var formMasivo = document.getElementById('form-masivo');
    if (formMasivo) {
        formMasivo.addEventListener('submit', function (e) {
            var marcados = document.querySelectorAll('.chk-fila:checked').length;
            if (marcados > 0 &&
                !confirm('¿Seguro que deseas eliminar los ' + marcados + ' registros seleccionados?')) {
                e.preventDefault();
            }
        });
    }

    // --- Validación del formulario de crear/editar ---
    var formRegistro = document.getElementById('form-registro');
    if (formRegistro) {
        formRegistro.addEventListener('submit', function (e) {
            var nombre = document.getElementById('nombre');
            var cantidad = document.getElementById('cantidad');
            var errores = [];

            limpiarErrores(formRegistro);

            if (nombre.value.trim() === '') {
                errores.push([nombre, 'El nombre no puede estar vacío.']);
            }
            if (cantidad.value === '' || isNaN(Number(cantidad.value))) {
                errores.push([cantidad, 'La cantidad es obligatoria y debe ser un número.']);
            } else if (Number(cantidad.value) < 0) {
                errores.push([cantidad, 'La cantidad no puede ser negativa.']);
            }

            if (errores.length > 0) {
                e.preventDefault();
                errores.forEach(function (par) { mostrarError(par[0], par[1]); });
                errores[0][0].focus();
            }
        });
    }

    function mostrarError(input, texto) {
        var span = document.createElement('span');
        span.className = 'error-campo error-js';
        span.textContent = texto;
        input.parentNode.appendChild(span);
    }

    function limpiarErrores(form) {
        form.querySelectorAll('.error-js').forEach(function (s) { s.remove(); });
    }
});
