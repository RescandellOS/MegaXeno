@echo off
set "program_path= "
set "reg_name= "
reg add "HKCU\Software\Microsoft\Windows\CurrentVersion\Run" /v "%reg_name%" /t REG_SZ /d "%program_path%" /f