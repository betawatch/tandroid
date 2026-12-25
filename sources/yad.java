// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yad implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cbd b;

    public /* synthetic */ yad(cbd cbdVar, byte b) {
        this.a = b;
        this.b = cbdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cbd cbdVar = this.b;
        switch (b) {
            case 0:
                qk2 qk2Var = cbdVar.a;
                if (qk2Var.getParent() instanceof View) {
                    ((View) qk2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                cbdVar.v();
                break;
        }
    }
}
