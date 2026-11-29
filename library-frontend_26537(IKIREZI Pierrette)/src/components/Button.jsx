import React, { useState } from 'react'

export default function Button() {
    const [count, setCount] = useState(0);

    function increment(){
         setCount(count+1);
    }
  return (
    <div style={{ textAlign: "center", marginTop: "20px" }}>
         <button onClick={increment}>Click Me {count}</button>
    </div>
  )
}