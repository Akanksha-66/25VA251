import React from "react";
import Student from "./Student";
import "./App.css";

function App(){

    return(

        <div className="container">

            <h1>Student Details</h1>

            <Student
                name="Akanksha"
                course="BCA"
                marks="92"
            />

            <Student
                name="Rahul"
                course="B.Tech"
                marks="88"
            />

            <Student
                name="Priya"
                course="B.Sc"
                marks="95"
            />

        </div>

    );

}

export default App;