// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d49 b;

    public /* synthetic */ y39(d49 d49Var, byte b) {
        this.a = b;
        this.b = d49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d49 d49Var = this.b;
        switch (b) {
            case 0:
                d49Var.g();
                d49Var.a.j(d49Var);
                break;
            case 1:
                kf0 kf0Var = d49Var.j0;
                if (kf0Var != null) {
                    kf0Var.d();
                    d49Var.j0 = null;
                }
                Bitmap bitmap = d49Var.l0;
                if (bitmap != null) {
                    bitmap.recycle();
                    d49Var.l0 = null;
                }
                d49Var.g0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    j2f j2fVar = new j2f();
                    j2fVar.a = 256;
                    d49Var.j0 = new kf0(new vld(context, j2fVar));
                } catch (Throwable th) {
                    zd4.g(th, true);
                }
                d49Var.k0 = new eo3((byte) 28);
                break;
            default:
                if (!d49Var.W && !d49Var.V && d49Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(d49Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new wc8((Object) d49Var, (Object) cameraView, (byte) 17));
                    d49Var.b = cameraView;
                    d49Var.addView(cameraView, 0, vxe.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
