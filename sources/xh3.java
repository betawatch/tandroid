// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji3 b;

    public /* synthetic */ xh3(ji3 ji3Var, byte b) {
        this.a = b;
        this.b = ji3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ji3 ji3Var = this.b;
        switch (b) {
            case 0:
                ji3Var.p(true, false);
                break;
            case 1:
                wj5 wj5Var = ji3Var.N;
                if (wj5Var != null) {
                    wj5Var.f(true);
                }
                ji3Var.i0.presentFragment(new PremiumPreviewFragment(0, "stories"));
                break;
            default:
                ji3Var.c();
                break;
        }
    }
}
