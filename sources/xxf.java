// default package

import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class xxf implements qu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dyf b;

    public /* synthetic */ xxf(dyf dyfVar, byte b) {
        this.a = b;
        this.b = dyfVar;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        dyf dyfVar = this.b;
        switch (b) {
            case 0:
                dyfVar.C = f;
                dyfVar.a.invalidate();
                break;
            case 1:
                dyfVar.c0 = f;
                kg2 kg2Var = dyfVar.a;
                kg2Var.invalidate();
                if (kg2Var.getParent() instanceof View) {
                    ((View) kg2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dyfVar.a0 = f;
                kg2 kg2Var2 = dyfVar.a;
                kg2Var2.invalidate();
                if (kg2Var2.getParent() instanceof View) {
                    ((View) kg2Var2.getParent()).invalidate();
                    break;
                }
                break;
        }
    }
}
