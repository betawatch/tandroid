// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zyc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzc b;

    public /* synthetic */ zyc(dzc dzcVar, byte b) {
        this.a = b;
        this.b = dzcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dzc dzcVar = this.b;
        switch (b) {
            case 0:
                li2 li2Var = dzcVar.a;
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dzcVar.v();
                break;
        }
    }
}
