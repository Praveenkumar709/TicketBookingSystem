<form action="BookingServlet" method="post">
    <label>Transport Type:</label>
    <select name="transportType">
        <option value="bus">Bus</option>
        <option value="train">Train</option>
        <option value="flight">Flight</option>
    </select><br/>

    <label>Departure:</label>
    <input type="text" name="departure"><br/>

    <label>Destination:</label>
    <input type="text" name="destination"><br/>

    <label>Travel Date:</label>
    <input type="date" name="travelDate"><br/>

    <input type="submit" value="Book Ticket">
</form>


