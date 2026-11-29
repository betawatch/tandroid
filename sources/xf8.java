// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf8 b;

    public /* synthetic */ xf8(zf8 zf8Var, byte b) {
        this.a = b;
        this.b = zf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf8 zf8Var = this.b;
        switch (b) {
            case 0:
                xe8 xe8Var = zf8Var.a;
                RadialProgressView radialProgressView = xe8Var.n;
                a8 a8Var = xe8Var.r;
                radialProgressView.setVisibility(4);
                if (xe8Var.G) {
                    xe8Var.G = false;
                    xe8Var.setPlaybackSpeed(xe8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = xe8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                zf8Var.a.h.setVisibility(4);
                break;
        }
    }
}
