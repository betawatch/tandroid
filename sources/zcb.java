// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ idb b;

    public /* synthetic */ zcb(idb idbVar, byte b) {
        this.a = b;
        this.b = idbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        idb idbVar = this.b;
        switch (b) {
            case 0:
                lxb lxbVar = idbVar.T;
                if (lxbVar != null) {
                    idbVar.T = null;
                    idbVar.removeView(lxbVar);
                    break;
                }
                break;
            default:
                gdb gdbVar = idbVar.a0;
                if (gdbVar != null) {
                    if (gdbVar.r != null) {
                        MediaController.y().c(idbVar.a0.r);
                        wf4.H(idbVar.a).b(idbVar.a0.b, false);
                        idbVar.a0.getClass();
                    }
                    idbVar.a0.a();
                    idbVar.a0 = null;
                }
                idbVar.e0.a();
                idbVar.e0 = null;
                break;
        }
    }
}
