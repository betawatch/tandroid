// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xpa {
    public final Paint[] a = new Paint[wz8.G(3).length];
    public f6c b;
    public float c;
    public float d;
    public float e;
    public float f;

    public xpa(f6c f6cVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i >= paintArr.length) {
                this.b = f6cVar;
                return;
            } else {
                paintArr[i] = new Paint(5);
                i++;
            }
        }
    }

    public final void a(Paint paint, float f) {
        vpa L0 = j6c.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = cm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = cm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        x95 x95Var = L0.e;
        upa i = L0.i(1);
        if (!vpa.d(i)) {
            i.c.s(paint, f3, f5, f6, f7, f);
            return;
        }
        x95Var.c(i.i);
        w95 w95Var = i.h;
        if (w95Var == null) {
            w95Var = x95.x;
        }
        x95Var.d = w95Var;
        L0.e.s(paint, f3, f5, f6, f7, f * i.k);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[wz8.F(i)];
        vpa L0 = j6c.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = cm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = cm.q.y;
        }
        L0.a(i, paint, f3, f4, this.e, this.f, f);
        return paint;
    }

    public final void c(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }
}
