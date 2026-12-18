// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aad b;

    public /* synthetic */ w9d(aad aadVar, byte b) {
        this.a = b;
        this.b = aadVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        aad aadVar = this.b;
        switch (b) {
            case 0:
                oj2 oj2Var = aadVar.a;
                if (oj2Var.getParent() instanceof View) {
                    ((View) oj2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                aadVar.v();
                break;
        }
    }
}
