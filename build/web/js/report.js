/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/javascript.js to edit this template
 */

$(document).ready(function () {
    $('#exit').click(function () {
        if (confirm("Are you sure to exit the report page?")) {
            $.ajax({
                type: 'GET',
                url: 'GenerateReport',
                success: function (response) {
                    window.location.href = 'staff_report.jsp';
                },
                error: function (xhr, status, error) {
                    console.error(xhr.responseText);
                }
            });
        }
    });
});

function displayCtgChart(ctg, sales) {
    var chartData = [];
    for (var i = 0; i < ctg.length; i++) {
        chartData.push({
            "category": ctg[i],
            "sales": parseInt(sales[i])
        });
    }

    am4core.useTheme(am4themes_animated);

    var graph1 = am4core.create("ctgSalesChart", am4charts.PieChart);
    graph1.data = chartData;
    console.log(chartData);

    var pieSeries = graph1.series.push(new am4charts.PieSeries());
    pieSeries.dataFields.value = "sales";
    pieSeries.dataFields.category = "category";
    pieSeries.labels.template.text = "{category}: {value.value}";
    pieSeries.slices.template.stroke = am4core.color("#fff");
    pieSeries.slices.template.strokeWidth = 0.2;
    pieSeries.slices.template.strokeOpacity = 1;
    pieSeries.ticks.template.disabled = false;
    pieSeries.labels.template.padding(10, 10, 10, 10);
    pieSeries.labels.template.radius = am4core.percent(80);
//    pieSeries.labels.template.labelLine.disabled = true;
    pieSeries.labels.template.draggable = true;
    pieSeries.labels.template.fontSize = 24;
    pieSeries.labels.template.maxWidth = 450;
    pieSeries.labels.template.wrap = true;
}

function displayCtgProd(prod, sales) {
    var chartData = [];
    for (var i = 0; i < prod.length; i++) {
        chartData.push({
            "product": prod[i],
            "sales": parseInt(sales[i])
        });
    }

    am4core.useTheme(am4themes_animated);

    var graph1 = am4core.create("ctgProdSalesChart", am4charts.PieChart);
    graph1.data = chartData;
    console.log(chartData);

    var pieSeries = graph1.series.push(new am4charts.PieSeries());
    pieSeries.dataFields.value = "sales";
    pieSeries.dataFields.category = "product";
    pieSeries.labels.template.text = "{product}: {value.value}";
    pieSeries.slices.template.stroke = am4core.color("#fff");
    pieSeries.slices.template.strokeWidth = 0.2;
    pieSeries.slices.template.strokeOpacity = 1;
    pieSeries.ticks.template.disabled = false;
    pieSeries.labels.template.padding(10, 10, 10, 10);
    pieSeries.labels.template.radius = am4core.percent(80);
    // pieSeries.labels.template.labelLine.disabled = true;
    pieSeries.labels.template.draggable = true;
    pieSeries.labels.template.fontSize = 24;
    pieSeries.labels.template.maxWidth = 400;
    // pieSeries.labels.template.wrap = true;
    pieSeries.labels.template.truncate = true;
}

function displayTopCustPurDaily(userID, totalPurchase, quantity) {
    var chartData = [];
    for (var i = 0; i < userID.length; i++) {
        chartData.push({
            "userID": userID[i],
            "totalPurchase": totalPurchase[i],
            "quantity": quantity[i]
        });
    }

    am4core.useTheme(am4themes_animated);

    var chart = am4core.create("custPurLine", am4charts.XYChart);
    chart.data = chartData;
    console.log(chartData);

    var categoryAxis = chart.xAxes.push(new am4charts.CategoryAxis());
    categoryAxis.dataFields.category = "userID";
    categoryAxis.renderer.minGridDistance = 40;
    categoryAxis.title.text = "Customer ID";

    var valueAxis = chart.yAxes.push(new am4charts.ValueAxis());
    valueAxis.title.text = "Total Purchase Amount (RM)";

    var series = chart.series.push(new am4charts.ColumnSeries());
    series.dataFields.valueY = "totalPurchase";
    series.dataFields.categoryX = "userID";
    series.name = "Customer ID";
    series.tooltipText = "{name}: [bold]{valueY}[/]";

    var series2 = chart.series.push(new am4charts.LineSeries());
    series2.dataFields.valueY = "quantity";
    series2.dataFields.categoryX = "userID";
    series2.name = "Total Purchase Quantity";
    series2.tooltipText = "{name}: [bold]{valueY}[/]";
    series2.strokeWidth = 3;

    chart.legend = new am4charts.Legend();

    chart.cursor = new am4charts.XYCursor();

    chart.scrollbarY = new am4core.Scrollbar();

    var scrollbarX = new am4charts.XYChartScrollbar();
    scrollbarX.series.push(series);
}

function displayTopProduct(productID, quantity, revenue) {
    try {
        var chartData = [];
        for (var i = 0; i < productID.length; i++) {
            chartData.push({
                "productID": productID[i],
                "quantity": quantity[i],
                "revenue": revenue[i]
            });
        }

        am4core.useTheme(am4themes_animated);

        var chart = am4core.create("topProdLine", am4charts.XYChart);
        chart.data = chartData;
        console.log(chartData);

        //title of x-axis of the chart
        var categoryAxis = chart.xAxes.push(new am4charts.CategoryAxis());
        categoryAxis.dataFields.category = "productID";
        categoryAxis.renderer.minGridDistance = 40;
        categoryAxis.title.text = "Product ID";

        //title of y-axis of the chart
        var valueAxis = chart.yAxes.push(new am4charts.ValueAxis());
        valueAxis.title.text = "Total Revenue (RM)";

        var series = chart.series.push(new am4charts.ColumnSeries());
        series.dataFields.valueY = "revenue";
        series.dataFields.categoryX = "productID";
        series.name = "Total Revenue";
        series.tooltipText = "{name}: [bold]{valueY}[/]"; //y-axis label when hover to the bar chart

        var series2 = chart.series.push(new am4charts.LineSeries());
        series2.dataFields.valueY = "quantity";
        series2.dataFields.categoryX = "productID";
        series2.name = "Total Quantity Sold";
        series2.tooltipText = "{name}: [bold]{valueY}[/]"; //x-axis label when hover to the bar chart
        series2.strokeWidth = 3;

        chart.legend = new am4charts.Legend();

        chart.cursor = new am4charts.XYCursor();

        chart.scrollbarY = new am4core.Scrollbar();

        var scrollbarX = new am4charts.XYChartScrollbar();
        scrollbarX.series.push(series);
    } catch (error) {
        console.error("Error creating top customer purchase daily chart:", error);
    }
}

function displayStateChart(state, qty) {
    var chartData = [];
    for (var i = 0; i < state.length; i++) {
        chartData.push({
            "state": state[i],
            "qty": parseInt(qty[i])
        });
    }

    am4core.useTheme(am4themes_animated);

    var graph1 = am4core.create("statePieChart", am4charts.PieChart);
    graph1.data = chartData;
    console.log(chartData);


    var pieSeries = graph1.series.push(new am4charts.PieSeries());
    pieSeries.dataFields.value = "qty";
    pieSeries.dataFields.category = "state";
    pieSeries.labels.template.text = "{state}: {value.value}";
    pieSeries.slices.template.stroke = am4core.color("#fff");
    pieSeries.slices.template.strokeWidth = 0.2;
    pieSeries.slices.template.strokeOpacity = 1;
    pieSeries.ticks.template.disabled = false;
    pieSeries.labels.template.padding(10, 10, 10, 10);
    pieSeries.labels.template.radius = am4core.percent(80);
    pieSeries.labels.template.labelLine.disabled = true;
    pieSeries.labels.template.draggable = true;
    pieSeries.labels.template.fontSize = 24;
    pieSeries.labels.template.maxWidth = 400;
    pieSeries.labels.template.wrap = true;
}

function displayStateSalesChart(state, sales) {
    var chartData = [];
    for (var i = 0; i < state.length; i++) {
        chartData.push({
            "state": state[i],
            "sales": parseInt(sales[i])
        });
    }

    am4core.useTheme(am4themes_animated);

    var graph1 = am4core.create("StateSalesPieChart", am4charts.PieChart);
    graph1.data = chartData;
    console.log(chartData);

    var pieSeries = graph1.series.push(new am4charts.PieSeries());
    pieSeries.dataFields.value = "sales";
    pieSeries.dataFields.category = "state";
    pieSeries.labels.template.text = "{state}: {value.value}";
    pieSeries.slices.template.stroke = am4core.color("#fff");
    pieSeries.slices.template.strokeWidth = 0.2;
    pieSeries.slices.template.strokeOpacity = 1;
    pieSeries.ticks.template.disabled = false;
    pieSeries.labels.template.padding(10, 10, 10, 10);
    pieSeries.labels.template.radius = am4core.percent(80);
    pieSeries.labels.template.labelLine.disabled = true;
    pieSeries.labels.template.draggable = true;
    pieSeries.labels.template.fontSize = 24;
    pieSeries.labels.template.maxWidth = 400;
    pieSeries.labels.template.wrap = true;
    pieSeries.labels.template.truncate = true;
}

function displayTopCustPurWithoutScroll(userID, totalPurchase, quantity) {
    var chartData = [];
    for (var i = 0; i < userID.length; i++) {
        chartData.push({
            "userID": userID[i],
            "totalPurchase": totalPurchase[i],
            "quantity": quantity[i]
        });
    }

    am4core.useTheme(am4themes_animated);

    var chart = am4core.create("custPurLine", am4charts.XYChart);
    chart.data = chartData;
    console.log(chartData);

    var categoryAxis = chart.xAxes.push(new am4charts.CategoryAxis());
    categoryAxis.dataFields.category = "userID";
    categoryAxis.renderer.minGridDistance = 40;
    categoryAxis.title.text = "Customer ID";

    var valueAxis = chart.yAxes.push(new am4charts.ValueAxis());
    valueAxis.title.text = "Total Purchase Amount (RM)";

    var series = chart.series.push(new am4charts.ColumnSeries());
    series.dataFields.valueY = "totalPurchase";
    series.dataFields.categoryX = "userID";
    series.name = "Customer ID";
    series.tooltipText = "{name}: [bold]{valueY}[/]";
    series.strokeWidth = 1.1;
    series.columns.template.fill = am4core.color("#62ccff78");
    series.columns.template.stroke = am4core.color("#1cb5ff");

    var series2 = chart.series.push(new am4charts.LineSeries());
    series2.dataFields.valueY = "quantity";
    series2.dataFields.categoryX = "userID";
    series2.name = "Total Purchase Quantity";
    series2.tooltipText = "{name}: [bold]{valueY}[/]";
    series2.strokeWidth = 3;
    series2.stroke = am4core.color("#0062ff");
    series2.tooltip.getFillFromObject = false;
    series2.tooltip.background.fill = am4core.color("#0062ff");

    chart.legend = new am4charts.Legend();

    chart.cursor = new am4charts.XYCursor();
}

function displayTop5Product(productID, prodQty, revenue) {
    var chartData = [];
    for (var i = 0; i < productID.length; i++) {
        chartData.push({
            "productID": productID[i],
            "prodQty": prodQty[i],
            "revenue": revenue[i]
        });
    }

    am4core.useTheme(am4themes_animated);

    var chart = am4core.create("topProdLine", am4charts.XYChart);
    chart.data = chartData;
    console.log(chartData);

    //title of x-axis of the chart
    var categoryAxis = chart.xAxes.push(new am4charts.CategoryAxis());
    categoryAxis.dataFields.category = "productID";
    categoryAxis.renderer.minGridDistance = 40;
    categoryAxis.title.text = "Product ID";

    //title of y-axis of the chart
    var valueAxis = chart.yAxes.push(new am4charts.ValueAxis());
    valueAxis.title.text = "Total Revenue (RM)";

    var series = chart.series.push(new am4charts.ColumnSeries());
    series.dataFields.valueY = "revenue";
    series.dataFields.categoryX = "productID";
    series.name = "Total Revenue";
    series.tooltipText = "{name}: [bold]{valueY}[/]"; //y-axis label when hover to the bar chart
    series.strokeWidth = 1.5;
    series.columns.template.fill = am4core.color("rgba(211, 187, 251, 0.5)");
    series.columns.template.stroke = am4core.color("rgb(180, 153, 237)");

    var series2 = chart.series.push(new am4charts.LineSeries());
    series2.dataFields.valueY = "prodQty";
    series2.dataFields.categoryX = "productID";
    series2.name = "Total Quantity Sold";
    series2.tooltipText = "{name}: [bold]{valueY}[/]"; //x-axis label when hover to the bar chart
    series2.strokeWidth = 3;
    series2.stroke = am4core.color("#8B008B");
    series2.tooltip.getFillFromObject = false;
    series2.tooltip.background.fill = am4core.color("#9400D3");

    chart.legend = new am4charts.Legend();

    chart.cursor = new am4charts.XYCursor();
}

function display5CtgChart(ctg, sales) {
    var chartData = [];
    for (var i = 0; i < ctg.length; i++) {
        chartData.push({
            "category": ctg[i],
            "sales": parseInt(sales[i])
        });
    }

    am4core.useTheme(am4themes_animated);

    var graph1 = am4core.create("ctgSalesChart", am4charts.PieChart);
    graph1.data = chartData;
    console.log(chartData);

    var pieSeries = graph1.series.push(new am4charts.PieSeries());
    pieSeries.dataFields.value = "sales";
    pieSeries.dataFields.category = "category";
    pieSeries.labels.template.text = "{category}: {value.value}";
    pieSeries.slices.template.stroke = am4core.color("#fff");
    pieSeries.slices.template.strokeWidth = 0.2;
    pieSeries.slices.template.strokeOpacity = 1;
    pieSeries.labels.template.disabled = true;
    pieSeries.ticks.template.disabled = true;
//    pieSeries.labels.template.padding(10, 10, 10, 10);
//    pieSeries.labels.template.radius = am4core.percent(20);
//    pieSeries.labels.template.labelLine.disabled = true;
//    pieSeries.labels.template.draggable = true;
//    pieSeries.labels.template.fontSize = 14;
//    pieSeries.labels.template.maxWidth = 200;
//    pieSeries.labels.template.wrap = true;

    graph1.legend = new am4charts.Legend();
    graph1.legend.position = "bottom";
}