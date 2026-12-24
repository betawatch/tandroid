// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xmb b;

    public /* synthetic */ vmb(xmb xmbVar, byte b) {
        this.a = b;
        this.b = xmbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xmb xmbVar = this.b;
        switch (b) {
            case 0:
                xnb xnbVar = xmbVar.a;
                rd1 rd1Var = xnbVar.D0;
                if (rd1Var != null) {
                    rd1Var.g(false);
                }
                if (xnbVar.R1 && xnbVar.S1 && xnbVar.C0 != null) {
                    xnbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(xnbVar.C0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                xmbVar.a.J(1, true);
                break;
            case 2:
                xmbVar.a.J(1, true);
                break;
            default:
                xmbVar.a.J(1, true);
                break;
        }
    }
}
