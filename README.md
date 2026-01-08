```bash

gvm install go1.25.1

gvm use go1.25.1

go mod init demo-app

# 安装 goctl
go install github.com/zeromicro/go-zero/tools/goctl@latest

goctl --version

# 检查环境
goctl env check --install --verbose --force
```

```bash
goctl api go -api greet.api -dir .

go mod tidy
```