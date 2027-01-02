// default package

import android.content.Context;
import android.graphics.Bitmap;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class x09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a19 b;

    public /* synthetic */ x09(a19 a19Var, byte b) {
        this.a = b;
        this.b = a19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a19 a19Var = this.b;
        switch (b) {
            case 0:
                a19Var.g();
                a19Var.a.c0(a19Var);
                break;
            case 1:
                sg0 sg0Var = a19Var.m0;
                if (sg0Var != null) {
                    sg0Var.l();
                    a19Var.m0 = null;
                }
                Bitmap bitmap = a19Var.o0;
                if (bitmap != null) {
                    bitmap.recycle();
                    a19Var.o0 = null;
                }
                a19Var.j0.quitSafely();
                break;
            case 2:
                try {
                    Context context = a.b;
                    b5i b5iVar = new b5i();
                    b5iVar.a = 256;
                    a19Var.m0 = new sg0(new wog(context, b5iVar));
                } catch (Throwable th) {
                    xc4.g(th, true);
                }
                a19Var.n0 = new i88((byte) 10);
                break;
            default:
                if (!a19Var.c0 && !a19Var.b0 && a19Var.b == null && CameraView.isCameraAllowed()) {
                    CameraController.getInstance().initCamera(null);
                    CameraView cameraView = new CameraView(a19Var.getContext(), false);
                    cameraView.setUseMaxPreview(true);
                    cameraView.setOptimizeForBarcode(true);
                    cameraView.setAlpha(0.0f);
                    cameraView.setDelegate(new n78((Object) a19Var, (Object) cameraView, (byte) 21));
                    a19Var.b = cameraView;
                    a19Var.addView(cameraView, 0, f2i.c(-1.0f, -1));
                    break;
                }
                break;
        }
    }
}
