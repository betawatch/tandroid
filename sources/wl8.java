// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl8 b;

    public /* synthetic */ wl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                xk8 xk8Var = yl8Var.a;
                RadialProgressView radialProgressView = xk8Var.n;
                a8 a8Var = xk8Var.r;
                radialProgressView.setVisibility(4);
                if (xk8Var.J) {
                    xk8Var.J = false;
                    xk8Var.setPlaybackSpeed(xk8Var.I);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = xk8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                yl8Var.a.h.setVisibility(4);
                break;
        }
    }
}
