// default package

import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo4 b;

    public /* synthetic */ v6a(oo4 oo4Var, byte b) {
        this.a = b;
        this.b = oo4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long cameraFlipElapsedMs;
        byte b = this.a;
        oo4 oo4Var = this.b;
        switch (b) {
            case 0:
                s sVar = (s) oo4Var.b;
                sVar.u0 = true;
                StringBuilder sb = new StringBuilder("RoundVideo camera flip first frame: elapsedMs=");
                cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
                sb.append(cameraFlipElapsedMs);
                tk4.b(sb.toString());
                sVar.A();
                break;
            default:
                s sVar2 = (s) oo4Var.b;
                sVar2.w();
                sVar2.x(true);
                break;
        }
    }
}
