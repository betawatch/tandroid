// default package

import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj5 b;

    public /* synthetic */ zi5(jj5 jj5Var, byte b) {
        this.a = b;
        this.b = jj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj5 jj5Var = this.b;
        switch (b) {
            case 0:
                jj5Var.finishFragment();
                break;
            case 1:
                jj5Var.s0();
                jj5Var.o0();
                break;
            case 2:
                jj5Var.getClass();
                jj5Var.presentFragment(new PremiumPreviewFragment(0, "noncontacts"));
                break;
            default:
                jj5Var.n.postOnAnimation(new zi5(jj5Var, (byte) 1));
                break;
        }
    }
}
