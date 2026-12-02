// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
