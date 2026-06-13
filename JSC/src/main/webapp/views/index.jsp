<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>JSC - Scientific Calculator</title>
    <link rel="stylesheet" href="/css/style.css">
</head>

<body>

<div class="card">

    <h1>🧮 JSC</h1>
    <h3>Java Scientific Calculator</h3>

    <form action="calculate">

        <input type="number" step="any" name="num1"
               placeholder="First Number" required>

        <input type="number" step="any" name="num2"
               placeholder="Second Number">

        <select name="operation">

            <option value="add">Addition (+)</option>
            <option value="sub">Subtraction (-)</option>
            <option value="mul">Multiplication (×)</option>
            <option value="div">Division (÷)</option>
            <option value="mod">Modulus (%)</option>

            <option value="pow">Power (xʸ)</option>

            <option value="square">Square (x²)</option>
            <option value="cube">Cube (x³)</option>

            <option value="sqrt">Square Root √</option>
            <option value="cbrt">Cube Root ∛</option>

            <option value="sin">sin</option>
            <option value="cos">cos</option>
            <option value="tan">tan</option>

            <option value="log">log₁₀</option>
            <option value="ln">ln</option>

            <option value="exp">eˣ</option>

            <option value="abs">Absolute</option>

            <option value="ceil">Ceil</option>
            <option value="floor">Floor</option>
            <option value="round">Round</option>

            <option value="max">Maximum</option>
            <option value="min">Minimum</option>

            <option value="inverse">1/x</option>

            <option value="factorial">Factorial</option>

            <option value="pi">π</option>

            <option value="e">Euler Number (e)</option>

            <option value="random">Random</option>

        </select>

        <button type="submit">
            Calculate
        </button>

    </form>

</div>

</body>
</html>