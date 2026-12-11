// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class vva extends qa6 {
    public final r63 r;
    public int s;
    public float t;

    public vva(Context context) {
        super(context);
        this.r = r63.f;
        this.t = 1.0f;
    }

    @Override // qa6, vf9
    public final void g(View view, uf9 uf9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            uf9Var.b(-j, -k, m, this.r);
        }
        am.g3(new fta(this, (byte) 1), Math.max(0, m));
    }

    @Override // qa6
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // qa6
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // qa6
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), ru7.f2) * this.t);
    }

    @Override // qa6
    public final void q(uf9 uf9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            uf9Var.d = this.a;
            h();
            return;
        }
        vf9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        uf9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}
