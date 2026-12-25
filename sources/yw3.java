// default package

import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw3 b;

    public /* synthetic */ yw3(zw3 zw3Var, byte b) {
        this.a = b;
        this.b = zw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zw3 zw3Var = this.b;
        switch (b) {
            case 0:
                if (zw3Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zw3Var.getParent()).removeView(zw3Var);
                    break;
                }
                break;
            default:
                zw3Var.a();
                break;
        }
    }
}
