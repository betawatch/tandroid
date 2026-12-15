// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vj8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public vj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        xa7 xa7Var = photoViewer.S4;
        if (xa7Var == null) {
            return;
        }
        uf4.H(xa7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
