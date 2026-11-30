// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg8 b;

    public /* synthetic */ vg8(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                vf8 vf8Var = xg8Var.a;
                RadialProgressView radialProgressView = vf8Var.n;
                a8 a8Var = vf8Var.r;
                radialProgressView.setVisibility(4);
                if (vf8Var.G) {
                    vf8Var.G = false;
                    vf8Var.setPlaybackSpeed(vf8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = vf8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                xg8Var.a.h.setVisibility(4);
                break;
        }
    }
}
