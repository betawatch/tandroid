// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class wad implements kz3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cbd b;

    public /* synthetic */ wad(cbd cbdVar, byte b) {
        this.a = b;
        this.b = cbdVar;
    }

    @Override // kz3
    public final void a(h8b h8bVar, float f, float f2) {
        byte b = this.a;
        cbd cbdVar = this.b;
        switch (b) {
            case 0:
                cbdVar.C = f;
                cbdVar.a.invalidate();
                break;
            case 1:
                cbdVar.c0 = f;
                qk2 qk2Var = cbdVar.a;
                qk2Var.invalidate();
                if (qk2Var.getParent() instanceof View) {
                    ((View) qk2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                cbdVar.a0 = f;
                qk2 qk2Var2 = cbdVar.a;
                qk2Var2.invalidate();
                if (qk2Var2.getParent() instanceof View) {
                    ((View) qk2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
