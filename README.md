# Task 13

编译：

```powershell
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse .\src\*.java | ForEach-Object FullName)
```

运行：

```powershell
java -cp out com.itheima.rest.app.MainApp
```

演示账号：

- 商家：`lisi / 123456`
- 顾客：`zhangsan / 123456`
