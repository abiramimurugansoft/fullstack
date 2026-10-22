import { useState } from 'react'
import heroImg from './assets/hero.png'
import reactLogo from './assets/react.svg'
import viteLogo from './assets/vite.svg'
import './App.css'
import  Home  from './components/Home.jsx';
import  Dashboard  from './components/Dashboard.jsx';

import {BrowserRouter as Router,Routes,Route} from 'react-router-dom';

function App() {
  return (
    // <div className="App">
    // <Home/>
    // </div>

    <Router>
      <Routes>
        <Route path='/' element={<Home/>}/>
        <Route path='/dashboard' element={<Dashboard/>}/>
      </Routes>
    </Router>

       )
}

export default App
