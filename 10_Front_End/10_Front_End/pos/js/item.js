$(document).ready(function () {
    loadItemTable();
});

function saveItem() {
    let item = {
        // itemId: $('#itemId').val().trim(),
        itemName: $('#itemName').val().trim(),
        itemQty: parseInt($('#itemQty').val().trim()),
        unitPrice: parseFloat($('#unitPrice').val().trim())
    };

    if (!item.itemName || isNaN(item.itemQty) || isNaN(item.unitPrice)) {
        alert("Fill all fields correctly");
        return;
    }

    $.ajax({
        url: "http://localhost:8080/api/v1/item",
        method: "POST",
        contentType: "application/json",
        data: JSON.stringify(item),
        success: function () {
            alert("Item saved");
            loadItemTable();
            clearItemFields();
        }
    });
}

function updateItem() {
    let item = {
        itemId: $('#itemId').val().trim(),
        itemName: $('#itemName').val().trim(),
        itemQty: parseInt($('#itemQty').val().trim()),
        unitPrice: parseFloat($('#unitPrice').val().trim())
    };

    $.ajax({
        url: `http://localhost:8080/api/v1/item/${item.itemId}`,
        method: "PUT",
        contentType: "application/json",
        data: JSON.stringify(item),
        success: function () {
            alert("Item updated");
            loadItemTable();
            clearItemFields();
        }
    });
}

function deleteItem() {
    let itemId = $('#itemId').val().trim();

    $.ajax({
        url: `http://localhost:8080/api/v1/item/${itemId}`,
        method: "DELETE",
        success: function () {
            alert("Item deleted");
            loadItemTable();
            clearItemFields();
        }
    });
}

function loadItemTable() {
    $.ajax({
        url: "http://localhost:8080/api/v1/item",
        method: "GET",
        success: function (res) {
            $('#itemTable tbody').empty();

            res.data.forEach(i => {
                $('#itemTable tbody').append(`
                    <tr>
                        <td>${formatId("I", i.itemId)}</td>
                        <td>${i.itemName}</td>
                        <td>${i.itemQty}</td>
                        <td>${i.unitPrice.toFixed(2)}</td>
                    </tr>
                `);
            });
        }
    });
}

function clearItemFields() {
    $('#itemId,#itemName,#itemQty,#unitPrice').val("");
}

$('#itemTable').on('click', 'tr', function () {
    let td = $(this).children();
    $('#itemId').val(td.eq(0).text().replace("I", ""));
    $('#itemName').val(td.eq(1).text());
    $('#itemQty').val(td.eq(2).text());
    $('#unitPrice').val(td.eq(3).text());
});

function formatId(prefix, id) {
    if (id == null) return "";
    return prefix + String(id).padStart(3, '0');
}
