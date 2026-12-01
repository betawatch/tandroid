// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi8 b;

    public /* synthetic */ zh8(bi8 bi8Var, byte b) {
        this.a = b;
        this.b = bi8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bi8 bi8Var = this.b;
        switch (b) {
            case 0:
                zg8 zg8Var = bi8Var.a;
                RadialProgressView radialProgressView = zg8Var.n;
                a8 a8Var = zg8Var.r;
                radialProgressView.setVisibility(4);
                if (zg8Var.G) {
                    zg8Var.G = false;
                    zg8Var.setPlaybackSpeed(zg8Var.F);
                }
                a8Var.setEnabled(true);
                a8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = zg8Var.b;
                if (photoViewer != null) {
                    photoViewer.s();
                    break;
                }
                break;
            default:
                bi8Var.a.h.setVisibility(4);
                break;
        }
    }
}
