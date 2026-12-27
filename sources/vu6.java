// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vu6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl3 b;
    public final /* synthetic */ mu6 c;

    public /* synthetic */ vu6(byte b, bl3 bl3Var, mu6 mu6Var) {
        this.a = b;
        this.b = bl3Var;
        this.c = mu6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu6 mu6Var = this.c;
        bl3 bl3Var = this.b;
        switch (b) {
            case 0:
                int i = mu6.J;
                mu6Var.a();
                an.i3(new vu6((byte) 1, bl3Var, mu6Var), 150L);
                break;
            default:
                wu6 wu6Var = (wu6) bl3Var.b;
                wu6Var.h(null);
                RadialProgressView radialProgressView = wu6Var.m0.R.d;
                RadialProgressView radialProgressView2 = mu6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.L = radialProgressView2.L;
                radialProgressView.M = radialProgressView2.M;
                radialProgressView.N = radialProgressView2.N;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.b(85L);
                break;
        }
    }
}
