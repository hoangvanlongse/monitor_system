### run nginx
```sh
docker run -d -p 80:80 -v D:/SYSTEM_DESIGN/api-gateway/nginx.conf:/etc/nginx/nginx.conf:ro nginx
```