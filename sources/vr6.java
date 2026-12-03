// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class vr6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public vr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        s87 s87Var = mediaController.v0;
        if (s87Var == null) {
            return;
        }
        pe4.H(s87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
