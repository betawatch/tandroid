// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vxf implements gt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byf b;

    public /* synthetic */ vxf(byf byfVar, byte b) {
        this.a = b;
        this.b = byfVar;
    }

    @Override // gt3
    public final void a(eoa eoaVar, float f, float f2) {
        byte b = this.a;
        byf byfVar = this.b;
        switch (b) {
            case 0:
                byfVar.C = f;
                byfVar.a.invalidate();
                break;
            case 1:
                byfVar.c0 = f;
                pf2 pf2Var = byfVar.a;
                pf2Var.invalidate();
                if (pf2Var.getParent() instanceof View) {
                    ((View) pf2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                byfVar.a0 = f;
                pf2 pf2Var2 = byfVar.a;
                pf2Var2.invalidate();
                if (pf2Var2.getParent() instanceof View) {
                    ((View) pf2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
