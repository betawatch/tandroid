// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zg9 b;

    public /* synthetic */ vg9(zg9 zg9Var, byte b) {
        this.a = b;
        this.b = zg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zg9 zg9Var = this.b;
        switch (b) {
            case 0:
                zg9Var.g();
                zg9Var.a.F0(zg9Var);
                break;
            case 1:
                sh0 sh0Var = zg9Var.m0;
                if (sh0Var != null) {
                    sh0Var.d();
                    zg9Var.m0 = null;
                }
                Bitmap bitmap = zg9Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    zg9Var.o0 = null;
                }
                zg9Var.j0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    t3h t3hVar = new t3h();
                    t3hVar.a = 256;
                    zg9Var.m0 = new sh0(new knf(context, t3hVar));
                } catch (Throwable th) {
                    mk4.g(th, true);
                }
                zg9Var.n0 = new kc5();
                break;
            default:
                if (!zg9Var.c0 && !zg9Var.b0 && zg9Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(zg9Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new il8((Object) zg9Var, (Object) cameraView, (byte) 21));
                    zg9Var.b = cameraView;
                    zg9Var.addView(cameraView, 0, tzg.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
