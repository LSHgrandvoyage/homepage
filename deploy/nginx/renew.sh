#!/bin/bash
set -e
docker run --rm \
  -v /home/opc/nginx/certbot/conf:/etc/letsencrypt \
  -v /home/opc/nginx/certbot/www:/var/www/certbot \
  certbot/certbot:v5.12.1 renew
docker exec nginx nginx -s reload