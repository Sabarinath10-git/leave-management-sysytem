import React from 'react';
import { AlertCircle, CheckCircle2, Clock3, XCircle, Search, RefreshCw } from 'lucide-react';
export function PageHeading({eyebrow,title,description,action}){return <div className="page-heading"><div><div className="eyebrow">{eyebrow}</div><h1>{title}</h1><p>{description}</p></div>{action}</div>}
export function Notice({message,type='error'}){if(!message)return null;return <div className={`notice ${type}`}><AlertCircle size={17}/>{message}</div>}
export function Status({value}){const s=String(value||'PENDING').toUpperCase();const Icon=s==='APPROVED'?CheckCircle2:s==='REJECTED'?XCircle:Clock3;return <span className={`status status-${s.toLowerCase()}`}><Icon size={13}/>{s}</span>}
export function Empty({title='Nothing to show yet',text='When records are available, they will appear here.'}){return <div className="empty-state"><div className="empty-icon"><Search size={22}/></div><strong>{title}</strong><p>{text}</p></div>}
export function Loading(){return <div className="loading"><RefreshCw size={17} className="spin"/> Loading data…</div>}
export function dateText(v){if(!v)return '—';const d=new Date(v);return Number.isNaN(d.getTime())?v:d.toLocaleDateString(undefined,{day:'2-digit',month:'short',year:'numeric'});}
