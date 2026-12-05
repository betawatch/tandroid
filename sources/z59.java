// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d69 b;

    public /* synthetic */ z59(d69 d69Var, byte b) {
        this.a = b;
        this.b = d69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d69 d69Var = this.b;
        switch (b) {
            case 0:
                d69Var.g();
                d69Var.a.H(d69Var);
                break;
            case 1:
                yf0 yf0Var = d69Var.j0;
                if (yf0Var != null) {
                    yf0Var.d();
                    d69Var.j0 = null;
                }
                Bitmap bitmap = d69Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    d69Var.l0 = null;
                }
                d69Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    x4f x4fVar = new x4f();
                    x4fVar.a = 256;
                    d69Var.j0 = new yf0(new kod(context, x4fVar));
                } catch (Throwable th) {
                    ef4.g(th, true);
                }
                d69Var.k0 = new e59((byte) 0);
                break;
            default:
                if (!d69Var.W && !d69Var.V && d69Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(d69Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new ue8((Object) d69Var, (Object) cameraView, (byte) 17));
                    d69Var.b = cameraView;
                    d69Var.addView(cameraView, 0, j0f.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
