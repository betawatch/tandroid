// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class xr6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public xr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        u87 u87Var = mediaController.v0;
        if (u87Var == null) {
            return;
        }
        qe4.H(u87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
