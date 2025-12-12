document.getElementById('reportForm').addEventListener('submit', function(event) {
    event.preventDefault(); 

   
    clearErrorMessages();

 //obtiene los valores waos
    const productName = document.getElementById('productName').value.trim();
    const problemDescription = document.getElementById('problemDescription').value.trim();
    const reportDate = document.getElementById('reportDate').value.trim();

    let isValid = true;

    //validaciones de los campos
    if (!productName) {
        showError('productNameError', 'nombre del producto es requerido');
        isValid = false;
    }

    if (!problemDescription) {
        showError('problemDescriptionError', 'descripcion del problema es requerida');
        isValid = false;
    }

  
    if (!reportDate) {
        showError('reportDateError', 'Fecha requerida tonto');
        isValid = false;
    } else if (!isValidDateFormat(reportDate)) {
        showError('reportDateError', 'sigue el formato YYYY-MM-DD');
        isValid = false;
    }

   // si todo paso la validacion se manda
    if (isValid) {
        sendReportData({
            productName: productName,
            problemDescription: problemDescription,
            reportDate: reportDate
        });
    }
});

function clearErrorMessages() {
    document.getElementById('productNameError').textContent = '';
    document.getElementById('problemDescriptionError').textContent = '';
    document.getElementById('reportDateError').textContent = '';
    document.getElementById('successMessage').textContent = '';
}

function showError(elementId, message) {
    document.getElementById(elementId).textContent = message;
}

function showSuccess(message) {
    const successElement = document.getElementById('successMessage');
    successElement.textContent = message;


    setTimeout(() => {
        successElement.textContent = '';
    }, 5000);
}

function isValidDateFormat(dateString) {
    // para el formato de la fecha
    const regex = /^\d{4}-\d{2}-\d{2}$/;
    if (!regex.test(dateString)) return false;
// verifica si es una fecha valida
    const date = new Date(dateString);
    return date instanceof Date && !isNaN(date);
}

function sendReportData(data) {
    fetch('/reports', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(data)
    })
        .then(response => {
            if (response.status === 201) {
               // si se creo exitosamente
                document.getElementById('reportForm').reset();
                showSuccess('Report Creado correctamente yei!');
                return response.json();
            } else {
                return response.text().then(text => {
                    throw new Error(text);
                });
            }
        })
        .then(data => {
            console.log('Success:', data);
        })
        .catch((error) => {
            console.error('Error:', error);
            showError('reportDateError', error.message || 'Error creando el reporte');
        });
}