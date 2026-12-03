// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9b b;

    public /* synthetic */ w8b(f9b f9bVar, byte b) {
        this.a = b;
        this.b = f9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f9b f9bVar = this.b;
        switch (b) {
            case 0:
                ftb ftbVar = f9bVar.T;
                if (ftbVar != null) {
                    f9bVar.T = null;
                    f9bVar.removeView(ftbVar);
                    break;
                }
                break;
            default:
                d9b d9bVar = f9bVar.a0;
                if (d9bVar != null) {
                    if (d9bVar.r != null) {
                        MediaController.z().d(f9bVar.a0.r);
                        qe4.H(f9bVar.a).b(f9bVar.a0.b, false);
                        f9bVar.a0.getClass();
                    }
                    f9bVar.a0.a();
                    f9bVar.a0 = null;
                }
                f9bVar.e0.a();
                f9bVar.e0 = null;
                break;
        }
    }
}
