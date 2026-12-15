// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xyc implements ov3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzc b;

    public /* synthetic */ xyc(dzc dzcVar, byte b) {
        this.a = b;
        this.b = dzcVar;
    }

    @Override // ov3
    public final void a(jza jzaVar, float f, float f2) {
        byte b = this.a;
        dzc dzcVar = this.b;
        switch (b) {
            case 0:
                dzcVar.C = f;
                dzcVar.a.invalidate();
                break;
            case 1:
                dzcVar.c0 = f;
                li2 li2Var = dzcVar.a;
                li2Var.invalidate();
                if (li2Var.getParent() instanceof View) {
                    ((View) li2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dzcVar.a0 = f;
                li2 li2Var2 = dzcVar.a;
                li2Var2.invalidate();
                if (li2Var2.getParent() instanceof View) {
                    ((View) li2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
