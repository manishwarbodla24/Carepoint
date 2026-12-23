function toggleTheme(){const dark=document.documentElement.dataset.theme!=='dark';document.documentElement.dataset.theme=dark?'dark':'light';localStorage.setItem('carepoint-theme',dark?'dark':'light');}
(function(){const saved=localStorage.getItem('carepoint-theme');if(saved)document.documentElement.dataset.theme=saved;})();
function filterRows(inputId,tableId){const q=(document.getElementById(inputId)?.value||'').toLowerCase();document.querySelectorAll('#'+tableId+' tbody tr').forEach(row=>row.hidden=!row.innerText.toLowerCase().includes(q));}
