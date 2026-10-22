import React from "react";
import axios from "axios";
import { useEffect,useState } from "react";
const Dashboard=()=>{
        const[user,setUser]=useState(null);

        
         useEffect(()=>{
            axios.get("http://localhost:8080/user-info",{withCredentials:true})
            .then(response=>{
                setUser(response.data);
            })
            .catch(error=>{console.error("Error occured:",error)})

         },[]);
         return(
            <div>
                <h2>Dashboard</h2>
                {
                    user ?(
                        <div>
                            <p><strong>Name:</strong>{user.name}</p>
                            <p><strong>Email:</strong>{user.email}</p>
                        </div>
                    ):(
                        <p> Loading User data...</p>
                    )
                }
            </div>

         )

            {/* <h2>Dashboard</h2>
          <div>
            <p><strong>Name:</strong></p>
            <p><strong>Email:</strong></p>
          </div> */}
}
export default Dashboard