import React, { useState } from "react";
import "./App.css";

function App(){

    const [count, setCount] = useState(0);

    // Increment Function
    const increase = () => {
        setCount(count + 1);
    };

    // Decrement Function
    const decrease = () => {
        setCount(count - 1);
    };

    // Reset Function
    const reset = () => {
        setCount(0);
    };

    return(

        <div className="container">

            <h1>React Counter App</h1>

            <h2>{count}</h2>

            <div className="buttons">

                <button onClick={increase}>
                    Increment
                </button>

                <button onClick={decrease}>
                    Decrement
                </button>

                <button onClick={reset}>
                    Reset
                </button>

            </div>

        </div>

    );

}

export default App;