// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xuc implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dvc b;

    public /* synthetic */ xuc(dvc dvcVar, byte b) {
        this.a = b;
        this.b = dvcVar;
    }

    @Override // su3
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
                em1 em1Var = dvcVar.a;
                em1Var.invalidate();
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dvcVar.a0 = f;
                em1 em1Var2 = dvcVar.a;
                em1Var2.invalidate();
                if (em1Var2.getParent() instanceof View) {
                    ((View) em1Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
