<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulario Alumno</title>
    <link href="assets/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-8 col-lg-6">
            <div class="card shadow">
                <div class="card-header bg-primary text-white">
                    <h3 class="card-title mb-0 text-center">Registro de Alumno</h3>
                </div>
                <div class="card-body p-4">
                    <form action="persona" method="POST">

                        <div class="mb-3">
                            <label for="nombre" class="form-label">Nombre o nombres</label>
                            <input type="text" class="form-control" id="nombre" name="nombre" placeholder="Ej. Juan" required>
                        </div>

                        <div class="mb-3">
                            <label for="apellidos" class="form-label">Apellidos</label>
                            <input type="text" class="form-control" id="apellidos" name="apellidos" placeholder="Ej. Pérez Gómez" required>
                        </div>

                        <div class="row">
                            <div class="col-md-6 mb-3">
                                <label for="edad" class="form-label">Edad</label>
                                <input type="number" class="form-control" id="edad" name="edad" min="1" max="120" placeholder="Ej. 20" required>
                            </div>

                            <div class="col-md-6 mb-3">
                                <label for="matricula" class="form-label">Matrícula</label>
                                <input type="text" class="form-control" id="matricula" name="matricula" placeholder="Ej. AL202610" required>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label for="correoElectronico" class="form-label">Correo electrónico</label>
                            <input type="email" class="form-control" id="correoElectronico" name="correoElectronico" placeholder="nombre@correo.com" required>
                        </div>

                        <div class="mb-4">
                            <label class="form-label d-block">Genero</label>
                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio" name="sexo" id="sexoM" value="M" required>
                                <label class="form-check-label" for="sexoM">Masculino</label>
                            </div>
                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio" name="sexo" id="sexoF" value="F">
                                <label class="form-check-label" for="sexoF">Femenino</label>
                            </div>
                        </div>

                        <div class="d-grid gap-2">
                            <button type="submit" class="btn btn-primary">Registrar Alumno</button>
                            <button type="reset" class="btn btn-outline-secondary">Limpiar Campos</button>
                        </div>

                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="assets/js/bootstrap.js"></script>
</body>
</html>