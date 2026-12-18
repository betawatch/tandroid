// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class v5a {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public final float[] h = new float[4];
    public float i;

    public final void a(float f, float f2, float[] fArr) {
        float f3 = this.a;
        float f4 = f3 * f;
        float f5 = this.b;
        float f6 = f5 * f2;
        float f7 = this.c;
        float f8 = f * f7;
        float f9 = this.d;
        float f10 = f2 * f9;
        if (f3 > 0.0f) {
            f4 += 2.0f;
        }
        if (f5 > 0.0f) {
            f6 += 2.0f;
        }
        if (f7 < 1.0f) {
            f8 -= 2.0f;
        }
        if (f9 < 1.0f) {
            f10 -= 2.0f;
        }
        float z = cyb.z(f10, f6, f8 - f4, 0.001f);
        fArr[0] = ((f4 + f8) - z) / 2.0f;
        fArr[1] = ((f6 + f10) - z) / 2.0f;
        fArr[2] = z;
    }

    public final boolean b(v5a v5aVar) {
        if (this.a == v5aVar.a && this.b == v5aVar.b && this.c == v5aVar.c && this.d == v5aVar.d && this.e == v5aVar.e && this.f == v5aVar.f && this.g == v5aVar.g && this.i == v5aVar.i) {
            int i = 0;
            while (true) {
                float[] fArr = this.h;
                if (i >= fArr.length) {
                    return true;
                }
                if (fArr[i] != v5aVar.h[i]) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    public final void c(v5a v5aVar) {
        this.a = v5aVar.a;
        this.b = v5aVar.b;
        this.c = v5aVar.c;
        this.d = v5aVar.d;
        this.e = v5aVar.e;
        this.f = v5aVar.f;
        this.g = v5aVar.g;
        float[] fArr = v5aVar.h;
        float[] fArr2 = this.h;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        this.i = v5aVar.i;
    }

    public final void d(float f, float[] fArr) {
        int i = 0;
        while (i < 4) {
            this.h[i] = (fArr[i] * f) + (i == 0 ? 1.0f - f : 0.0f);
            i++;
        }
    }
}
