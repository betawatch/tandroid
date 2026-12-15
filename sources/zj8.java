// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zj8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public zj8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        bb7 bb7Var = photoViewer.S4;
        if (bb7Var == null) {
            return;
        }
        xf4.H(bb7Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
