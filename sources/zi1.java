// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zi1 extends bmf {
    public fi7 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public final /* synthetic */ aj1 f;

    public zi1(aj1 aj1Var) {
        this.f = aj1Var;
    }

    @Override // bmf
    public final void a() {
        fi7 fi7Var = this.a;
        aj1 aj1Var = this.f;
        if (fi7Var != null) {
            int indexOf = aj1Var.t0.indexOf(fi7Var) + aj1Var.I.f;
            if (indexOf >= 0) {
                aj1Var.y.h1(indexOf, this.e, false);
            }
        } else {
            aj1Var.y.h1(this.b, this.d, this.c);
        }
        this.a = null;
        aj1Var.Z = true;
        aj1Var.q1();
        cn.g3(new qu0(this, (byte) 28));
    }

    @Override // bmf
    public final void c() {
        aj1 aj1Var = this.f;
        aj1Var.O0 = aj1Var.getNotificationCenter().p(aj1.V0, aj1Var.O0, true);
    }

    @Override // bmf
    public final void d(View view) {
        if (view instanceof eg2) {
            this.f.h.add((eg2) view);
        }
    }
}
