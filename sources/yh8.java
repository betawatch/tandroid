// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yh8 implements Runnable {
    public final /* synthetic */ PhotoViewer a;

    public yh8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PhotoViewer photoViewer = this.a;
        k97 k97Var = photoViewer.S4;
        if (k97Var == null) {
            return;
        }
        df4.H(k97Var.K1).d0(photoViewer.S4.F0(), true, false);
    }
}
