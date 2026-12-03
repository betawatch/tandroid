// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xuc implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dvc b;

    public /* synthetic */ xuc(dvc dvcVar, byte b) {
        this.a = b;
        this.b = dvcVar;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        dvc dvcVar = this.b;
        switch (b) {
            case 0:
                dvcVar.C = f;
                dvcVar.a.invalidate();
                break;
            case 1:
                dvcVar.c0 = f;
                fm1 fm1Var = dvcVar.a;
                fm1Var.invalidate();
                if (fm1Var.getParent() instanceof View) {
                    ((View) fm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dvcVar.a0 = f;
                fm1 fm1Var2 = dvcVar.a;
                fm1Var2.invalidate();
                if (fm1Var2.getParent() instanceof View) {
                    ((View) fm1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
