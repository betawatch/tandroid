// default package

import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zu1 extends z2f {
    public a87 a;
    public int b = 0;
    public boolean c = true;
    public int d = 0;
    public int e;
    public boolean f;
    public int g;
    public final /* synthetic */ ov1 h;

    public zu1(ov1 ov1Var) {
        this.h = ov1Var;
    }

    @Override // z2f
    public final void a() {
        a87 a87Var = this.a;
        ov1 ov1Var = this.h;
        xt1 xt1Var = ov1Var.D0;
        if (a87Var != null) {
            xt1Var.O();
            int indexOf = ov1Var.M6.indexOf(this.a) + ov1Var.D0.K;
            if (indexOf >= 0) {
                ov1Var.C0.h1(indexOf, (int) ((this.e + this.g) - ov1Var.R9), this.f);
            }
        } else {
            xt1Var.O();
            ov1Var.C0.h1(this.b, this.d, this.c);
        }
        this.a = null;
        ov1Var.B3 = true;
        ov1Var.Ed(false);
        gl.d3(new no1(this, (byte) 11));
    }

    @Override // z2f
    public final void c() {
        ov1 ov1Var = this.h;
        ov1Var.ha = ov1Var.getNotificationCenter().p(ov1.Kd, ov1Var.ha, true);
        js1 js1Var = ov1Var.Va;
        if (js1Var.n) {
            js1Var.e();
        }
    }

    @Override // z2f
    public final void d(View view) {
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            yc2Var.setDelegate(null);
            yc2Var.setResourcesProvider(null);
        }
    }
}
