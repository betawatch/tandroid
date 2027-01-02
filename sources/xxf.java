// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class xxf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byf b;

    public /* synthetic */ xxf(byf byfVar, byte b) {
        this.a = b;
        this.b = byfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byf byfVar = this.b;
        switch (b) {
            case 0:
                pf2 pf2Var = byfVar.a;
                if (pf2Var.getParent() instanceof View) {
                    ((View) pf2Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                byfVar.v();
                break;
        }
    }
}
