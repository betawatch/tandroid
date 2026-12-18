// default package

import android.graphics.Path;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class z4a {
    final Path a = new Path();
    public final float[] b = new float[1024];
    public final float[] c = new float[1024];
    public final float[] d = new float[1024];
    public final float[] e = new float[4];
    public float f;
    public float g;
    public float h;
    public float i;
    public boolean j;

    public final void a(float[] fArr, float f, float f2, float f3, float f4) {
        boolean z;
        float[] fArr2;
        float f5;
        float f6;
        float[] fArr3;
        int i;
        float f7;
        float f8;
        float f9;
        boolean z2 = this.j;
        float[] fArr4 = this.e;
        if (z2 && this.f == f && this.g == f2 && this.h == f3 && this.i == f4 && Arrays.equals(fArr4, fArr)) {
            return;
        }
        float f10 = f3 / 2.0f;
        float f11 = f + f10;
        float f12 = f10 + f2;
        float f13 = 0.0f;
        float[] fArr5 = this.b;
        if (f4 <= 0.0f || f3 <= f4 * 2.0f) {
            z = true;
            u5a.a(f11, f12, Math.max(0.0f, f3 - (f4 * 2.0f)), fArr, fArr5);
        } else {
            float[] fArr6 = this.c;
            u5a.a(f11, f12, f3, fArr, fArr6);
            int length = fArr6.length / 2;
            int i2 = 0;
            z = true;
            while (true) {
                fArr2 = this.d;
                if (i2 >= length) {
                    break;
                }
                int i3 = i2 + 1;
                int i4 = (i3 % length) << 1;
                int i5 = (((i2 + length) - 1) % length) << 1;
                float f14 = -(fArr6[i4 + 1] - fArr6[i5 + 1]);
                float f15 = f13;
                float f16 = fArr6[i4] - fArr6[i5];
                float hypot = (float) Math.hypot(f14, f16);
                if (hypot > f15) {
                    f9 = f14 / hypot;
                    f16 /= hypot;
                } else {
                    f9 = f14;
                }
                int i6 = i2 << 1;
                float f17 = fArr6[i6];
                int i7 = i6 + 1;
                if (nk4.z(f12, fArr6[i7], f16, (f11 - f17) * f9) < f15) {
                    f9 = -f9;
                    f16 = -f16;
                }
                fArr2[i6] = (f9 * f4) + f17;
                fArr2[i7] = (f16 * f4) + fArr6[i7];
                i2 = i3;
                f13 = f15;
            }
            float f18 = f13;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8 << 1;
                float f19 = fArr6[i9] - f11;
                int i10 = i9 + 1;
                float f20 = fArr6[i10] - f12;
                int i11 = i8;
                int i12 = length;
                float hypot2 = (float) Math.hypot(f19, f20);
                if (hypot2 <= f4) {
                    fArr5[i9] = f11;
                    fArr5[i10] = f12;
                    fArr3 = fArr6;
                } else {
                    float f21 = f19 / hypot2;
                    float f22 = f20 / hypot2;
                    int i13 = -64;
                    float f23 = Float.MAX_VALUE;
                    while (true) {
                        f5 = 1.0f;
                        if (i13 >= 64) {
                            break;
                        }
                        int i14 = (((i11 + i13) % i12) + i12) % i12;
                        int i15 = (i14 + 1) % i12;
                        int i16 = i14 << 1;
                        float f24 = fArr2[i16];
                        float f25 = f24 - f11;
                        float f26 = fArr2[i16 + 1];
                        float f27 = f26 - f12;
                        int i17 = i15 << 1;
                        int i18 = i13;
                        float f28 = fArr2[i17] - f24;
                        float f29 = fArr2[i17 + 1] - f26;
                        int i19 = i10;
                        float f30 = (f21 * f29) - (f22 * f28);
                        if (Math.abs(f30) < 1.0E-9f) {
                            f8 = f22;
                        } else {
                            f8 = f22;
                            float c = y40.c(f27, f28, f25 * f29, f30);
                            float c2 = y40.c(f27, f21, f25 * f8, f30);
                            if (c > f18 && c2 >= f18 && c2 <= 1.0f && c < f23) {
                                f23 = c;
                            }
                        }
                        i13 = i18 + 1;
                        f22 = f8;
                        i10 = i19;
                    }
                    int i20 = i10;
                    float f31 = f22;
                    float min = f23 == Float.MAX_VALUE ? hypot2 - f4 : Math.min(f23, hypot2 - (0.5f * f4));
                    int i21 = 0;
                    while (i21 < 4 && min > f18) {
                        float f32 = (f21 * min) + f11;
                        float f33 = (f31 * min) + f12;
                        int length2 = fArr6.length / 2;
                        f6 = min;
                        fArr3 = fArr6;
                        float f34 = Float.MAX_VALUE;
                        int i22 = -64;
                        while (i22 < 64) {
                            int i23 = (((i11 + i22) % length2) + length2) % length2;
                            int i24 = (i23 + 1) % length2;
                            int i25 = i23 << 1;
                            float f35 = fArr3[i25];
                            float f36 = fArr3[i25 + 1];
                            int i26 = i24 << 1;
                            float f37 = fArr3[i26] - f35;
                            float f38 = fArr3[i26 + 1] - f36;
                            float f39 = (f38 * f38) + (f37 * f37);
                            if (f39 > f18) {
                                float f40 = (((f33 - f36) * f38) + ((f32 - f35) * f37)) / f39;
                                i = i22;
                                f7 = Math.max(f18, Math.min(f5, f40));
                            } else {
                                i = i22;
                                f7 = 0.0f;
                            }
                            float f41 = f32 - ((f37 * f7) + f35);
                            float f42 = f33 - ((f38 * f7) + f36);
                            f34 = Math.min(f34, (f42 * f42) + (f41 * f41));
                            i22 = i + 1;
                            f18 = 0.0f;
                            f5 = 1.0f;
                        }
                        float sqrt = (float) Math.sqrt(f34);
                        if (sqrt >= 0.99f * f4) {
                            break;
                        }
                        min = Math.max(0.0f, f6 - (f4 - sqrt));
                        i21++;
                        fArr6 = fArr3;
                        f18 = 0.0f;
                        f5 = 1.0f;
                    }
                    f6 = min;
                    fArr3 = fArr6;
                    fArr5[i9] = (f21 * f6) + f11;
                    fArr5[i20] = (f31 * f6) + f12;
                }
                i8 = i11 + 1;
                length = i12;
                fArr6 = fArr3;
                f18 = 0.0f;
            }
        }
        a5a.g(fArr5, this.a);
        System.arraycopy(fArr, 0, fArr4, 0, fArr4.length);
        this.f = f;
        this.g = f2;
        this.h = f3;
        this.i = f4;
        this.j = z;
    }
}
