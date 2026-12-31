// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class wqa extends m86 {
    public final t43 r;
    public int s;
    public float t;

    public wqa(Context context) {
        super(context);
        this.r = t43.f;
        this.t = 1.0f;
    }

    @Override // m86, nc9
    public final void g(View view, mc9 mc9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            mc9Var.b(-j, -k, m, this.r);
        }
        pm.i3(new doa(this, (byte) 2), Math.max(0, m));
    }

    @Override // m86
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // m86
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // m86
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), ws7.f2) * this.t);
    }

    @Override // m86
    public final void q(mc9 mc9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            mc9Var.d = this.a;
            h();
            return;
        }
        nc9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        mc9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}
