// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nk4 b;

    public /* synthetic */ zy9(nk4 nk4Var, byte b) {
        this.a = b;
        this.b = nk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        nk4 nk4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) nk4Var.a;
                sVar.v0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                ug4.b(sb.toString());
                sVar.B();
                break;
            default:
                s sVar2 = (s) nk4Var.a;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
