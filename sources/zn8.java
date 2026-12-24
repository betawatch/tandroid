// default package

import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo8 b;

    public /* synthetic */ zn8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                ym8 ym8Var = bo8Var.a;
                RadialProgressView radialProgressView = ym8Var.n;
                c8 c8Var = ym8Var.r;
                radialProgressView.setVisibility(4);
                if (ym8Var.G) {
                    ym8Var.G = false;
                    ym8Var.setPlaybackSpeed(ym8Var.F);
                }
                c8Var.setEnabled(true);
                c8Var.setAlpha(1.0f);
                PhotoViewer photoViewer = ym8Var.b;
                if (photoViewer != null) {
                    photoViewer.t();
                    break;
                }
                break;
            default:
                bo8Var.a.h.setVisibility(4);
                break;
        }
    }
}
