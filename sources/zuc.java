// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                em1 em1Var = dvcVar.a;
                if (em1Var.getParent() instanceof View) {
                    ((View) em1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dvcVar.p();
                break;
        }
    }
}
