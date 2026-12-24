// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class web implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfb b;

    public /* synthetic */ web(gfb gfbVar, byte b) {
        this.a = b;
        this.b = gfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfb gfbVar = this.b;
        switch (b) {
            case 0:
                wzb wzbVar = gfbVar.T;
                if (wzbVar != null) {
                    gfbVar.T = null;
                    gfbVar.removeView(wzbVar);
                    break;
                }
                break;
            default:
                efb efbVar = gfbVar.a0;
                if (efbVar != null) {
                    if (efbVar.r != null) {
                        MediaController.y().c(gfbVar.a0.r);
                        uf4.I(gfbVar.a).b(gfbVar.a0.b, false);
                        gfbVar.a0.getClass();
                    }
                    gfbVar.a0.a();
                    gfbVar.a0 = null;
                }
                gfbVar.e0.a();
                gfbVar.e0 = null;
                break;
        }
    }
}
