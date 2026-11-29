// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zrc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dsc b;

    public /* synthetic */ zrc(dsc dscVar, byte b) {
        this.a = b;
        this.b = dscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dsc dscVar = this.b;
        switch (b) {
            case 0:
                dm1 dm1Var = dscVar.a;
                if (dm1Var.getParent() instanceof View) {
                    ((View) dm1Var.getParent()).invalidate();
                    break;
                }
                break;
            default:
                dscVar.p();
                break;
        }
    }
}
