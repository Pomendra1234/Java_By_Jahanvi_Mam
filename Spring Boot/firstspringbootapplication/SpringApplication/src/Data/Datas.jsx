import React, { createContext, useEffect, useState } from 'react'
import axios from 'axios';
// import {num} from "../components/Navbar"
export const data=createContext();
const Datas = (props) => {
//   console.log(props.children);
   let [tabledata,settabledata]=useState(undefined);

   useEffect(()=>{
    let load=async ()=>{
        let {data}=await axios.get("https://picsum.photos/v2/list?page=30&limit=10");
        settabledata(data);
        // console.log(tabledata);
        // return tabledata;
    };
    load();
   },[]);

//    console.log(tabledata);

    return (
    <div>
        <data.Provider value={tabledata}>
            {props.children}
        </data.Provider>
    
    </div>
  )
}

export default Datas
