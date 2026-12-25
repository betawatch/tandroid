// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class x07 implements Runnable {
    public final /* synthetic */ MediaController a;

    public x07(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        qh7 qh7Var = mediaController.y0;
        if (qh7Var == null) {
            return;
        }
        mk4.I(qh7Var.K1).e0(mediaController.y0.I0(), true, false);
    }
}
