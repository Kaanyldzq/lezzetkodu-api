package com.lezzetkodu.api.security;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class JwtServiceTest {

    @Test
    void base64AnahtarKabulEdilir() {
        // openssl rand -base64 32 ciktisi gibi: 32 bayta cozulur
        assertThat(JwtService.toKeyBytes("ffzAh31ZUYARiapEgiFvWXME+KMTKfqN6un86vuN1wP4")).hasSizeGreaterThanOrEqualTo(32);
    }

    @Test
    void duzMetinAnahtarKabulEdilir() {
        // Tire gibi base64 disi karakter iceren, elle yazilmis anahtar
        assertThat(JwtService.toKeyBytes("benim-cok-guvenli-ve-uzun-jwt-anahtarim-2026")).hasSizeGreaterThanOrEqualTo(32);
    }

    @Test
    void kisaAnahtarReddedilir() {
        assertThatThrownBy(() -> JwtService.toKeyBytes("kisa-anahtar"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("en az 32 karakter");
    }
}
