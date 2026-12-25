// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mo4 b;

    public /* synthetic */ v5a(mo4 mo4Var, byte b) {
        this.a = b;
        this.b = mo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        mo4 mo4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) mo4Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                rk4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) mo4Var.b;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
