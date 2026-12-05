// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class xua extends h96 {
    public final j63 r;
    public int s;
    public float t;

    public xua(Context context) {
        super(context);
        this.r = j63.f;
        this.t = 1.0f;
    }

    @Override // h96, qe9
    public final void g(View view, pe9 pe9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            pe9Var.b(-j, -k, m, this.r);
        }
        pl.f3(new wua(this, (byte) 0), Math.max(0, m));
    }

    @Override // h96
    public final int k(int i, View view) {
        return super.k(i, view) - this.s;
    }

    @Override // h96
    public final int m(int i) {
        return Math.round(Math.min(super.m(i), 500) * this.t);
    }

    @Override // h96
    public final int n(int i) {
        return Math.round(Math.min(super.n(i), rt7.f2) * this.t);
    }

    @Override // h96
    public final void q(pe9 pe9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            pe9Var.d = this.a;
            h();
            return;
        }
        qe9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        pe9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.r);
    }
}
