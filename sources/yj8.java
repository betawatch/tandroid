// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yj8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public yj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        ab7 ab7Var = photoViewer.S4;
        if (ab7Var == null) {
            return;
        }
        wf4.H(ab7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
