// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fdb b;

    public /* synthetic */ wcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                exb exbVar = fdbVar.T;
                if (exbVar != null) {
                    fdbVar.T = null;
                    fdbVar.removeView(exbVar);
                    break;
                }
                break;
            default:
                ddb ddbVar = fdbVar.a0;
                if (ddbVar != null) {
                    if (ddbVar.r != null) {
                        MediaController.y().c(fdbVar.a0.r);
                        uf4.H(fdbVar.a).b(fdbVar.a0.b, false);
                        fdbVar.a0.getClass();
                    }
                    fdbVar.a0.a();
                    fdbVar.a0 = null;
                }
                fdbVar.e0.a();
                fdbVar.e0 = null;
                break;
        }
    }
}
