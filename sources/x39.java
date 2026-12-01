// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a49 b;

    public /* synthetic */ x39(a49 a49Var, byte b) {
        this.a = b;
        this.b = a49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a49 a49Var = this.b;
        switch (b) {
            case 0:
                a49Var.g();
                a49Var.a.j(a49Var);
                break;
            case 1:
                kf0 kf0Var = a49Var.j0;
                if (kf0Var != null) {
                    kf0Var.d();
                    a49Var.j0 = null;
                }
                Bitmap bitmap = a49Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    a49Var.l0 = null;
                }
                a49Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    i2f i2fVar = new i2f();
                    i2fVar.a = 256;
                    a49Var.j0 = new kf0(new uld(context, i2fVar));
                } catch (Throwable th) {
                    ae4.g(th, true);
                }
                a49Var.k0 = new fo3((byte) 28);
                break;
            default:
                if (!a49Var.W && !a49Var.V && a49Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(a49Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new vc8((Object) a49Var, (Object) cameraView, (byte) 17));
                    a49Var.b = cameraView;
                    a49Var.addView(cameraView, 0, uxe.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
