// default package

import android.graphics.Paint;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class xha {
    public final Paint[] a = new Paint[ct8.G(3).length];
    public yxb b;
    public float c;
    public float d;
    public float e;
    public float f;

    public xha(yxb yxbVar) {
        int i = 0;
        while (true) {
            Paint[] paintArr = this.a;
            if (i >= paintArr.length) {
                this.b = yxbVar;
                return;
            } else {
                paintArr[i] = new Paint(5);
                i++;
            }
        }
    }

    public final void a(Paint paint, float f) {
        vha L0 = cyb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
        }
        float f5 = f4;
        float f6 = this.e;
        float f7 = this.f;
        h55 h55Var = L0.e;
        uha i = L0.i(1);
        if (!vha.d(i)) {
            i.c.t(paint, f3, f5, f6, f7, f);
            return;
        }
        h55Var.c(i.i);
        g55 g55Var = i.h;
        if (g55Var == null) {
            g55Var = h55.x;
        }
        h55Var.d = g55Var;
        L0.e.t(paint, f3, f5, f6, f7, f * i.k);
    }

    public final Paint b(float f, int i) {
        Paint paint = this.a[ct8.F(i)];
        vha L0 = cyb.L0(this.b);
        float f2 = this.c;
        if (f2 <= 0.0f) {
            f2 = bm.q.x;
        }
        float f3 = f2;
        float f4 = this.d;
        if (f4 <= 0.0f) {
            f4 = bm.q.y;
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
