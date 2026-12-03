// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class wr6 implements Runnable {
    public final /* synthetic */ MediaController a;

    public wr6(MediaController mediaController) {
        this.a = mediaController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController mediaController = this.a;
        t87 t87Var = mediaController.v0;
        if (t87Var == null) {
            return;
        }
        qe4.H(t87Var.K1).d0(mediaController.v0.F0(), true, false);
    }
}
