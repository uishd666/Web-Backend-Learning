package user

import (
	"context"
	"errors"
	"time"

	"demo-app/internal/svc"
	"demo-app/internal/types"

	"github.com/golang-jwt/jwt/v4" // 确保引入 jwt 包
	"github.com/zeromicro/go-zero/core/logx"
)

type LoginLogic struct {
	logx.Logger
	ctx    context.Context
	svcCtx *svc.ServiceContext
}

func NewLoginLogic(ctx context.Context, svcCtx *svc.ServiceContext) *LoginLogic {
	return &LoginLogic{
		Logger: logx.WithContext(ctx),
		ctx:    ctx,
		svcCtx: svcCtx,
	}
}

func (l *LoginLogic) Login(req *types.LoginReq) (resp *types.LoginResp, err error) {
	// 1. 模拟验证账号密码（实际应查数据库）
	if req.Username != "admin" || req.Password != "123456" {
		// 这里使用了 errors 包，所以上面必须 import "errors"
		return nil, errors.New("账号或密码错误")
	}

	// 2. 生成 JWT Token
	now := time.Now().Unix()
	accessExpire := l.svcCtx.Config.Auth.AccessExpire
	secret := l.svcCtx.Config.Auth.AccessSecret

	claims := make(jwt.MapClaims)
	claims["exp"] = now + accessExpire
	claims["iat"] = now
	claims["userId"] = 1001 // 将用户ID写入 token

	token := jwt.New(jwt.SigningMethodHS256)
	token.Claims = claims
	accessToken, err := token.SignedString([]byte(secret))
	if err != nil {
		return nil, err
	}

	return &types.LoginResp{
		AccessToken:  accessToken,
		AccessExpire: accessExpire,
	}, nil
}