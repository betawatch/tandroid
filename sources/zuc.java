// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dvc b;

    public /* synthetic */ zuc(dvc dvcVar, byte b) {
        this.a = b;
        this.b = dvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dvc dvcVar = this.b;
        switch (b) {
            case 0:
                fm1 fm1Var = dvcVar.a;
                if (fm1Var.getParent() instanceof View) {
                    ((View) fm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dvcVar.p();
                break;
        }
    }
}
