import React from 'react';
import { useState } from 'react';
import { NavLink, Navigate, Route, Routes, useNavigate } from 'react-router-dom';
import { LayoutDashboard, Users, CalendarDays, ClipboardList, Tags, LogOut, Menu, X, ChevronDown } from 'lucide-react';
import Login from './pages/Login';
import Dashboard from './pages/Dashboard';
import Employees from './pages/Employees';
import LeaveTypes from './pages/LeaveTypes';
import ApplyLeave from './pages/ApplyLeave';
import MyLeaves from './pages/MyLeaves';
import Requests from './pages/Requests';
import Register from './pages/Register';

function readToken(token) {
  try { return JSON.parse(atob(token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/'))); } catch { return {}; }
}
function Shell({ user, onLogout, children }) {
  const [open, setOpen] = useState(false);
  const admin = user.role === 'ADMIN';
  const links = admin
    ? [{to:'/',label:'Dashboard',icon:LayoutDashboard},{to:'/employees',label:'Employees',icon:Users},{to:'/leave-types',label:'Leave types',icon:Tags},{to:'/requests',label:'Leave requests',icon:ClipboardList}]
    : [{to:'/',label:'Dashboard',icon:LayoutDashboard},{to:'/apply',label:'Apply for leave',icon:CalendarDays},{to:'/my-leaves',label:'My leave history',icon:ClipboardList}];
  const current = links.find(l=>l.to===window.location.pathname)?.label || 'Dashboard';
  return <div className="app-shell">
    {open && <button className="scrim" aria-label="Close menu" onClick={()=>setOpen(false)} />}
    <aside className={`sidebar ${open?'sidebar-open':''}`}>
      <div className="brand"><div className="brand-mark">L</div><div><strong>LeaveFlow</strong><span>LEAVE MANAGEMENT</span></div><button className="icon-btn mobile-close" onClick={()=>setOpen(false)}><X size={19}/></button></div>
      <div className="workspace-label">WORKSPACE</div>
      <nav>{links.map(({to,label,icon:Icon})=><NavLink key={to} to={to} end={to==='/'} onClick={()=>setOpen(false)} className={({isActive})=>`nav-link ${isActive?'active':''}`}><Icon size={18}/><span>{label}</span></NavLink>)}</nav>
      <div className="sidebar-bottom"><div className="help-card"><div className="help-dot"/><strong>Stay organized</strong><p>Keep every leave request clear and up to date.</p></div><button className="nav-link logout" onClick={onLogout}><LogOut size={18}/><span>Sign out</span></button></div>
    </aside>
    <main className="main-area"><header className="topbar"><button className="icon-btn menu-toggle" onClick={()=>setOpen(true)}><Menu size={21}/></button><div className="breadcrumb">Workspace <span>/</span> <b>{current}</b></div><div className="top-user"><div className="avatar">{(user.username||'U').slice(0,1).toUpperCase()}</div><div className="top-user-copy"><strong>{user.username}</strong><span>{user.role}</span></div><ChevronDown size={15}/></div></header><div className="page-wrap">{children}</div></main>
  </div>;
}
export default function App(){
  const [token,setToken]=useState(()=>localStorage.getItem('lms_token'));
  const [user,setUser]=useState(()=>{const t=localStorage.getItem('lms_token');if(!t)return null;const p=readToken(t);return {username:p.sub||'User',role:String(p.role||'EMPLOYEE').toUpperCase()};});
  const navigate=useNavigate();
  const logout=()=>{localStorage.removeItem('lms_token');localStorage.removeItem('lms_employee_id');setToken(null);setUser(null);navigate('/login');};
  const login=t=>{const p=readToken(t);const u={username:p.sub||'User',role:String(p.role||'EMPLOYEE').toUpperCase()};localStorage.setItem('lms_token',t);setToken(t);setUser(u);navigate('/');};
  const page=(element,allowed=true)=>!token?<Navigate to="/login" replace/>:!allowed?<Navigate to="/" replace/>:<Shell user={user} onLogout={logout}>{element}</Shell>;
  return <Routes>
    <Route path="/login" element={token?<Navigate to="/" replace/>:<Login onLogin={login}/>}/>
    <Route path="/" element={page(<Dashboard user={user}/>)}/>
    <Route path="/employees" element={page(<Employees/>,user?.role==='ADMIN')}/>
    <Route path="/leave-types" element={page(<LeaveTypes/>,user?.role==='ADMIN')}/>
    <Route path="/requests" element={page(<Requests/>,user?.role==='ADMIN')}/>
    <Route path="/apply" element={page(<ApplyLeave/>,user?.role!=='ADMIN')}/>
    <Route path="/my-leaves" element={page(<MyLeaves/>,user?.role!=='ADMIN')}/>
    <Route path="*" element={<Navigate to={token?'/':'/login'} replace/>}/>
    <Route
    path="/register"
    element={token ? <Navigate to="/" replace /> : <Register />}
/>
  </Routes>;
}
