// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
