// default package

import android.animation.ValueAnimator;
import android.content.Context;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class za1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb1 b;

    public /* synthetic */ za1(hb1 hb1Var, byte b) {
        this.a = b;
        this.b = hb1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        byte b3 = 0;
        hb1 hb1Var = this.b;
        switch (b) {
            case 0:
                CameraView cameraView = hb1Var.d;
                if (cameraView != null && cameraView.getCameraSession() != null) {
                    CameraController.getInstance().stopPreview(hb1Var.d.getCameraSession());
                }
                pm.h3(new za1(hb1Var, (byte) 5));
                break;
            case 1:
                float f = hb1Var.d0;
                float f2 = hb1Var.S ? 1.0f : 0.0f;
                hb1Var.e0 = f2;
                if (f != f2) {
                    ValueAnimator valueAnimator = hb1Var.c0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hb1Var.d0, hb1Var.e0);
                    hb1Var.c0 = ofFloat;
                    ofFloat.addUpdateListener(new ab1(hb1Var, b3));
                    hb1Var.c0.setDuration((long) (Math.abs(hb1Var.d0 - hb1Var.e0) * 300.0f));
                    hb1Var.c0.setInterpolator(q33.f);
                    hb1Var.c0.start();
                    eoa eoaVar = hb1Var.f0;
                    if (eoaVar != null) {
                        eoaVar.d();
                    }
                    boolean z = hb1Var.S;
                    float f3 = hb1Var.g0;
                    if (!z) {
                        f3 = 1.0f - f3;
                    }
                    eoa eoaVar2 = new eoa(new jl4(f3 * 500.0f));
                    hb1Var.f0 = eoaVar2;
                    eoaVar2.b(new bb1(hb1Var, b3));
                    hb1Var.f0.m = new foa(500.0f);
                    hb1Var.f0.m.a(1.0f);
                    hb1Var.f0.m.b(500.0f);
                    hb1Var.f0.h();
                    break;
                }
                break;
            case 2:
                if (!hb1Var.isFinishing()) {
                    hb1Var.W = null;
                    hb1Var.S = false;
                    hb1Var.i0.run();
                    if (!hb1Var.S) {
                        pm.i3(new za1(hb1Var, b2), 500L);
                        break;
                    }
                }
                break;
            case 3:
                CameraView cameraView2 = hb1Var.d;
                if (cameraView2 != null) {
                    hb1Var.n0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 4:
                hb1Var.finishFragment();
                break;
            case 5:
                gb1 gb1Var = hb1Var.R;
                if (gb1Var != null) {
                    gb1Var.J(hb1Var.W);
                }
                hb1Var.finishFragment();
                break;
            case 6:
                hb1Var.j0();
                break;
            case 7:
                hb1Var.Z = new i88((byte) 10);
                Context context = a.b;
                b5i b5iVar = new b5i();
                b5iVar.a = 256;
                hb1Var.a0 = new sg0(new wog(context, b5iVar));
                break;
            default:
                if (hb1Var.h.getTag() != null) {
                    hb1Var.h.setTag(null);
                    hb1Var.h.animate().setDuration(200L).alpha(0.0f).setInterpolator(q33.f).start();
                    break;
                }
                break;
        }
    }
}
