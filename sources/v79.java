// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y79 b;

    public /* synthetic */ v79(y79 y79Var, byte b) {
        this.a = b;
        this.b = y79Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y79 y79Var = this.b;
        switch (b) {
            case 0:
                y79Var.g();
                y79Var.a.r0(y79Var);
                break;
            case 1:
                zg0 zg0Var = y79Var.m0;
                if (zg0Var != null) {
                    zg0Var.d();
                    y79Var.m0 = null;
                }
                Bitmap bitmap = y79Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    y79Var.o0 = null;
                }
                y79Var.j0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    auh auhVar = new auh();
                    auhVar.a = 256;
                    y79Var.m0 = new zg0(new sdg(context, auhVar));
                } catch (Throwable th) {
                    tg4.g(th, true);
                }
                y79Var.n0 = new f98((byte) 9);
                break;
            default:
                if (!y79Var.c0 && !y79Var.b0 && y79Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(y79Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ed8((Object) y79Var, (Object) cameraView, (byte) 21));
                    y79Var.b = cameraView;
                    y79Var.addView(cameraView, 0, nqh.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
