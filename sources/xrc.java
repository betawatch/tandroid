// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xrc implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dsc b;

    public /* synthetic */ xrc(dsc dscVar, byte b) {
        this.a = b;
        this.b = dscVar;
    }

    @Override // zt3
    public final void a(qsa qsaVar, float f, float f2) {
        byte b = this.a;
        dsc dscVar = this.b;
        switch (b) {
            case 0:
                dscVar.C = f;
                dscVar.a.invalidate();
                break;
            case 1:
                dscVar.c0 = f;
                dm1 dm1Var = dscVar.a;
                dm1Var.invalidate();
                if (dm1Var.getParent() instanceof View) {
                    ((View) dm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dscVar.a0 = f;
                dm1 dm1Var2 = dscVar.a;
                dm1Var2.invalidate();
                if (dm1Var2.getParent() instanceof View) {
                    ((View) dm1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
