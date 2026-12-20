import './App.css'
import { useState, useEffect } from 'react'

function App() {

    const [customerName, setCustomerName] = useState('')
    const [roomNumber, setRoomNumber] = useState('')
    const [checkInDate, setCheckInDate] = useState('')
    const [checkOutDate, setCheckOutDate] = useState('')

    const [bookings, setBookings] = useState([])
    const [editId, setEditId] = useState(null)

    // Get All Bookings
    function loadBookings() {
        fetch("http://localhost:9999/booking")
            .then(response => response.json())
            .then(data => setBookings(data))
    }

    useEffect(() => {
        loadBookings()
    }, [])

    // Add and Update Booking
    async function handleSubmit(e) {

        e.preventDefault()

        const booking = {
            customerName,
            roomNumber,
            checkInDate,
            checkOutDate
        }

        const url = editId
            ? `http://localhost:9999/booking/${editId}`
            : "http://localhost:9999/booking"

        const method = editId ? "PUT" : "POST"

        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(booking)
        })

        if (response.ok) {
            loadBookings()

            setCustomerName('')
            setRoomNumber('')
            setCheckInDate('')
            setCheckOutDate('')
            setEditId(null)
        }
    }

    // Edit Booking
    function handleEdit(booking) {

        setCustomerName(booking.customerName)
        setRoomNumber(booking.roomNumber)
        setCheckInDate(booking.checkInDate)
        setCheckOutDate(booking.checkOutDate)

        setEditId(booking.bookingId)
    }

    // Delete Booking
    async function handleDelete(id) {

        const response = await fetch(
            `http://localhost:9999/booking/${id}`,
            {
                method: "DELETE"
            }
        )

        if (response.ok) {
            loadBookings()
        }
    }

    return (

        <div className="container">

            <h1>Hotel Booking System</h1>

            <div className="booking-form">

                <h2>{editId ? 'Update Booking' : 'Book Your Room'}</h2>

                <form onSubmit={handleSubmit}>

                    <label>Customer Name:</label>
                    <input
                        type="text"
                        placeholder="Enter your name"
                        value={customerName}
                        onChange={(e) => setCustomerName(e.target.value)}
                        required
                    />

                    <label>Room Number:</label>
                    <select
                        value={roomNumber}
                        onChange={(e) => setRoomNumber(e.target.value)}
                        required
                    >
                        <option value="">Select Room</option>
                        <option value="101">101</option>
                        <option value="102">102</option>
                        <option value="103">103</option>
                    </select>

                    <label>Check In Date:</label>
                    <input
                        type="date"
                        value={checkInDate}
                        onChange={(e) => setCheckInDate(e.target.value)}
                        required
                    />

                    <label>Check Out Date:</label>
                    <input
                        type="date"
                        value={checkOutDate}
                        onChange={(e) => setCheckOutDate(e.target.value)}
                        min={checkInDate || undefined}
                        required
                    />

                    <button type="submit">
                        {editId ? 'Update Booking' : 'Add Booking'}
                    </button>

                </form>

            </div>

            <div className="booking-list">

                <h2>All Bookings</h2>

                {bookings.length === 0 ? (

                    <p>No bookings available.</p>

                ) : (

                    <table>

                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Room</th>
                                <th>Check In</th>
                                <th>Check Out</th>
                                <th>Actions</th>
                            </tr>
                        </thead>

                        <tbody>

                            {bookings.map((booking) => (

                                <tr key={booking.bookingId}>

                                    <td>{booking.customerName}</td>
                                    <td>{booking.roomNumber}</td>
                                    <td>{booking.checkInDate}</td>
                                    <td>{booking.checkOutDate}</td>

                                    <td>

                                        <button
                                            className="edit-btn"
                                            onClick={() => handleEdit(booking)}
                                        >
                                            Edit
                                        </button>

                                        <button
                                            className="delete-btn"
                                            onClick={() => handleDelete(booking.bookingId)}
                                        >
                                            Delete
                                        </button>

                                    </td>

                                </tr>

                            ))}

                        </tbody>

                    </table>

                )}

            </div>

        </div>

    )
}

export default App