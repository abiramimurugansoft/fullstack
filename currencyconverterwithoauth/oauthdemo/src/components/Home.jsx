import React from "react";
const Home=()=>{

    const googleLogin =()=>{
        window.location.href='http://localhost:8080/oauth2/authorization/google'
    
    }

    const githubLogin =()=>{
        window.location.href='http://localhost:8080/oauth2/authorization/github'
        // http://localhost:8080/login/oauth2/code/github
    }

    return (
        <div>
            <h2>Welcome to the oauth demo</h2>
            <button onClick={googleLogin}>Login with google</button>
            <button onClick={githubLogin}>Login with github</button>
        </div>
    )
}
export default Home;