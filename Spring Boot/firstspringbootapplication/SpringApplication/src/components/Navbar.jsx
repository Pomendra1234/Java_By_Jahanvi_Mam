import React, { useContext, useState } from 'react'
import {data} from '../Data/Datas'

const Navbar = () => {
    const value=useContext(data);
    // console.log(value);
    const read=(value)=>{
      return value.map((elem,idx)=>{
                return <tr key={idx} className='text-[#000000] text-2xl h-10 text-center'>
                    <td>{elem.id}</td>
                    <td>{elem.author}</td>
                    <td>{elem.width}</td>
                    <td>{elem.height}</td>
                    <td>{elem.url}</td>
                </tr>;
            })
    };
    

    let [datas,setDatas]=useState(undefined);
    

  return <>
    <div className='flex justify-center items-center  bg-[#283618] h-25 relative'>
      <h1 className='font-[700] text-4xl text-[#dda15e]'>Student Details</h1>
      <button onClick={()=>{
        setDatas(read(value));
      }} className='rounded-xl pt-5 pb-5 pl-10 pr-10 bg-[#606c38] font-[700] absolute top-5 left-290 active:scale-85 text-2xl'>Create Data</button>
    </div>
    <div className='rounded-2xl w-[80%] border-2 ml-auto mr-auto flex justify-center items-center'>
      <table className='w-[80%]'>
        <thead>
            <tr className='text-[#000000] text-2xl w-full'>
                <th>ID</th>
                <th>NAME</th>
                <th>EMAIL</th>
                <th>COURSE</th>
                <th>AGE</th>
            </tr>
        </thead>
        <tbody>
        {
        datas??<tr>
            <td>"No Data Found"</td>
        </tr>
        }
       
        </tbody>
      </table>
    </div>
  </>;
}

export default Navbar
