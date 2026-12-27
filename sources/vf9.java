// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yf9 b;

    public /* synthetic */ vf9(yf9 yf9Var, byte b) {
        this.a = b;
        this.b = yf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf9 yf9Var = this.b;
        switch (b) {
            case 0:
                yf9Var.g();
                yf9Var.a.E0(yf9Var);
                break;
            case 1:
                sh0 sh0Var = yf9Var.m0;
                if (sh0Var != null) {
                    sh0Var.d();
                    yf9Var.m0 = null;
                }
                Bitmap bitmap = yf9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    yf9Var.o0 = null;
                }
                yf9Var.j0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    e2h e2hVar = new e2h();
                    e2hVar.a = 256;
                    yf9Var.m0 = new sh0(new vlf(context, e2hVar));
                } catch (Throwable th) {
                    lk4.g(th, true);
                }
                yf9Var.n0 = new jc5();
                break;
            default:
                if (!yf9Var.c0 && !yf9Var.b0 && yf9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(yf9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new hk8((Object) yf9Var, (Object) cameraView, (byte) 21));
                    yf9Var.b = cameraView;
                    yf9Var.addView(cameraView, 0, hyg.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
