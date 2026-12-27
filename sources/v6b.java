// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class v6b extends yh6 {
    public final d93 r;
    public int s;
    public float t;

    public v6b(Context context) {
        super(context);
        this.r = d93.f;
        this.t = 1.0f;
    }

    @Override // yh6, lp9
    public final void g(View view, kp9 kp9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            kp9Var.b(-j, -k, m, this.r);
        }
        an.i3(new w07((Object) this, (byte) 28), Math.max(0, m));
    }

    @Override // yh6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // yh6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // yh6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), e38.f2) * this.t);
    }

    @Override // yh6
    public final void q(kp9 kp9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            kp9Var.d = this.a;
            h();
            return;
        }
        lp9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        kp9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}
