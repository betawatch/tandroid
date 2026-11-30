// default package

import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh4 b;
    public final /* synthetic */ oj6 c;

    public /* synthetic */ yj6(byte b, zh4 zh4Var, oj6 oj6Var) {
        this.a = b;
        this.b = zh4Var;
        this.c = oj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oj6 oj6Var = this.c;
        zh4 zh4Var = this.b;
        switch (b) {
            case 0:
                int i = oj6.G;
                oj6Var.a();
                hl.e3(new yj6((byte) 1, zh4Var, oj6Var), 150L);
                break;
            default:
                zj6 zj6Var = (zj6) zh4Var.b;
                zj6Var.h(null);
                RadialProgressView radialProgressView = zj6Var.h0.O.d;
                RadialProgressView radialProgressView2 = oj6Var.h.d;
                radialProgressView.getClass();
                radialProgressView.a = radialProgressView2.a;
                radialProgressView.b = radialProgressView2.b;
                radialProgressView.I = radialProgressView2.I;
                radialProgressView.J = radialProgressView2.J;
                radialProgressView.K = radialProgressView2.K;
                radialProgressView.c = radialProgressView2.c;
                radialProgressView.n = radialProgressView2.n;
                radialProgressView.e = radialProgressView2.e;
                radialProgressView.E = radialProgressView2.E;
                radialProgressView.G = radialProgressView2.G;
                radialProgressView.H = radialProgressView2.H;
                radialProgressView.d = radialProgressView2.d;
                radialProgressView.F = radialProgressView2.F;
                radialProgressView.b(85L);
                break;
        }
    }
}
