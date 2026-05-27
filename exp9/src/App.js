import React, { useState } from "react";
import "./App.css";

function App(){

    const [student, setStudent] = useState({
        name:"",
        course:"",
        email:""
    });

    const [submitted, setSubmitted] = useState(false);

    // Handle Input Change

    const handleChange = (event) => {

        const { name, value } = event.target;

        setStudent({
            ...student,
            [name]: value
        });

    };

    // Handle Form Submit

    const handleSubmit = (event) => {

        event.preventDefault();

        setSubmitted(true);

    };

    return(

        <div className="container">

            <h1>Student Registration Form</h1>

            <form onSubmit={handleSubmit}>

                <input
                    type="text"
                    name="name"
                    placeholder="Enter Name"
                    value={student.name}
                    onChange={handleChange}
                    required
                />

                <input
                    type="text"
                    name="course"
                    placeholder="Enter Course"
                    value={student.course}
                    onChange={handleChange}
                    required
                />

                <input
                    type="email"
                    name="email"
                    placeholder="Enter Email"
                    value={student.email}
                    onChange={handleChange}
                    required
                />

                <button type="submit">
                    Submit
                </button>

            </form>

            {submitted && (

                <div className="output">

                    <h2>Submitted Details</h2>

                    <p>
                        <strong>Name:</strong> {student.name}
                    </p>

                    <p>
                        <strong>Course:</strong> {student.course}
                    </p>

                    <p>
                        <strong>Email:</strong> {student.email}
                    </p>

                </div>

            )}

        </div>

    );

}

export default App;