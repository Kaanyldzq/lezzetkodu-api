#!/usr/bin/env bash
# LezzetKodu API - tek komutluk kurulum.  Calistir:  ./scripts/setup.sh
set -euo pipefail
cd "$(dirname "$0")/.."

if [ ! -f .env ]; then
  cp .env.example .env
  echo "[ok] .env olusturuldu (.env.example'dan)"
else
  echo "[--] .env zaten var, korunuyor"
fi

if grep -qE '^JWT_SECRET=.+' .env; then
  echo "[--] JWT_SECRET zaten var, korunuyor"
else
  printf 'JWT_SECRET=%s\n' "$(openssl rand -base64 32)" >> .env
  echo "[ok] JWT_SECRET uretildi ve .env'e eklendi"
fi

if grep -qE 'buraya-.*-yaz' .env; then
  echo "[!!] .env'de hala ornek sifre var (POSTGRES_PASSWORD / ADMIN_PASSWORD) - calisir ama gercek kurulumda degistir."
fi

echo "[->] docker compose up -d --build (ilk seferde 3-5 dk)"
docker compose up -d --build
echo "[ok] Hazir.  API: http://localhost:8080   |   Loglar: docker compose logs api -f"
