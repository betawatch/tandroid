// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wp6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public wp6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        s67 s67Var = mediaController.v0;
        if (s67Var == null) {
            return;
        }
        ad4.G(s67Var.K1).b0(mediaController.v0.F0(), true, false);
    }
}
