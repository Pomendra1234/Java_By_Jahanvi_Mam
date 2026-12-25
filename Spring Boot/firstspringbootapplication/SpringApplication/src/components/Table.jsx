import React, { useContext } from 'react'
import {data} from '../Data/Datas'
const Table = () => {

    let datas=useContext(data);
    console.log(datas);
  return (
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
            datas.map((elem,idx)=>{
                return <tr key={idx} className='text-[#000000] text-2xl h-10 text-center'>
                    <td>{elem.id}</td>
                    <td>{elem.name}</td>
                    <td>{elem.email}</td>
                    <td>{elem.course}</td>
                    <td>{elem.age}</td>
                </tr>;
            })
        }
       
        </tbody>
      </table>
    </div>
  )
}

export default Table
