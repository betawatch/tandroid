// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y5b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h6b b;

    public /* synthetic */ y5b(h6b h6bVar, byte b) {
        this.a = b;
        this.b = h6bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h6b h6bVar = this.b;
        switch (b) {
            case 0:
                iqb iqbVar = h6bVar.T;
                if (iqbVar != null) {
                    h6bVar.T = null;
                    h6bVar.removeView(iqbVar);
                    break;
                }
                break;
            default:
                f6b f6bVar = h6bVar.a0;
                if (f6bVar != null) {
                    if (f6bVar.r != null) {
                        MediaController.z().d(h6bVar.a0.r);
                        ad4.G(h6bVar.a).b(h6bVar.a0.b, false);
                        h6bVar.a0.getClass();
                    }
                    h6bVar.a0.a();
                    h6bVar.a0 = null;
                }
                h6bVar.e0.a();
                h6bVar.e0 = null;
                break;
        }
    }
}
