// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fdb b;

    public /* synthetic */ vcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                hle hleVar = fdbVar.W;
                if (hleVar != null) {
                    fdbVar.W = null;
                    fdbVar.removeView(hleVar);
                    break;
                }
                break;
            default:
                ddb ddbVar = fdbVar.d0;
                if (ddbVar != null) {
                    if (ddbVar.r != null) {
                        MediaController.x().c(fdbVar.d0.r);
                        pg4.I(fdbVar.a).b(fdbVar.d0.b, false);
                        fdbVar.d0.getClass();
                    }
                    fdbVar.d0.a();
                    fdbVar.d0 = null;
                }
                fdbVar.h0.a();
                fdbVar.h0 = null;
                break;
        }
    }
}
