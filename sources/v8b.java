// default package

import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e9b b;

    public /* synthetic */ v8b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                etb etbVar = e9bVar.T;
                if (etbVar != null) {
                    e9bVar.T = null;
                    e9bVar.removeView(etbVar);
                    break;
                }
                break;
            default:
                c9b c9bVar = e9bVar.a0;
                if (c9bVar != null) {
                    if (c9bVar.r != null) {
                        MediaController.y().d(e9bVar.a0.r);
                        pe4.H(e9bVar.a).b(e9bVar.a0.b, false);
                        e9bVar.a0.getClass();
                    }
                    e9bVar.a0.a();
                    e9bVar.a0 = null;
                }
                e9bVar.e0.a();
                e9bVar.e0 = null;
                break;
        }
    }
}
