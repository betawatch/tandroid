// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ dz1 c;

    public /* synthetic */ xy1(l lVar, dz1 dz1Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = dz1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dz1 dz1Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(dz1Var);
                if (lVar.a == dz1Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(dz1Var);
                break;
        }
    }
}
