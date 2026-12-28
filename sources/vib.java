// default package

import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xib b;

    public /* synthetic */ vib(xib xibVar, byte b) {
        this.a = b;
        this.b = xibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xib xibVar = this.b;
        switch (b) {
            case 0:
                xjb xjbVar = xibVar.a;
                wd1 wd1Var = xjbVar.G0;
                if (wd1Var != null) {
                    wd1Var.g(false);
                }
                if (xjbVar.U1 && xjbVar.V1 && xjbVar.F0 != null) {
                    xjbVar.j0(false);
                    CameraController.getInstance().stopVideoRecording(xjbVar.F0.getCameraSessionRecording(), false, false);
                    break;
                }
                break;
            case 1:
                xibVar.a.J(1, true);
                break;
            case 2:
                xibVar.a.J(1, true);
                break;
            default:
                xibVar.a.J(1, true);
                break;
        }
    }
}
