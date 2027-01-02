// default package

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zs0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ys0) obj).c();
                break;
            case 1:
                ((at0) obj).a();
                break;
            case 2:
                ((bt0) obj).a();
                break;
            case 3:
                cu0 cu0Var = (cu0) obj;
                if (cu0Var.isAttachedToWindow() && !cu0Var.c.canScrollVertically(1)) {
                    cu0Var.a();
                    break;
                }
                break;
            case 4:
                ((ou3) obj).requestFocus();
                break;
            case 5:
                i4h.u(((kw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 6:
                ((wx0) obj).invalidate();
                break;
            case 7:
                ((ep) obj).e();
                break;
            case 8:
                ny0 ny0Var = (ny0) ((so) obj).c;
                DialogInterface.OnDismissListener onDismissListener = ny0Var.J0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(ny0Var);
                }
                try {
                    ny0Var.C();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 9:
                try {
                    ((gy0) obj).b.C();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 10:
                ez0 ez0Var = (ez0) obj;
                if (ez0Var.d() != null) {
                    ez0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 11:
                ((hz0) obj).f();
                break;
            case 12:
                i11 i11Var = (i11) obj;
                i11Var.d.C();
                i11Var.a.quitSafely();
                break;
            case 13:
                w31 w31Var = ((p21) obj).b;
                c31 c31Var = w31Var.e;
                c31Var.transitionRunningEnter = false;
                c31Var.onEnterTransitionEnd();
                if (w31Var.v) {
                    w31Var.i(true);
                    break;
                }
                break;
            case 14:
                pm.g(((cib) obj).link);
                d41.b0(LaunchActivity.R()).k(false).j();
                break;
            case 15:
                e71 e71Var = (e71) obj;
                e71Var.d.clear();
                e71Var.getMessagesController().n4.h(e71Var.e, e71Var.d);
                e71Var.e0();
                e71Var.finishFragment();
                break;
            case 16:
                i82 i82Var = (i82) obj;
                ArrayList g1 = pm.g1();
                File file = (File) g1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(yda.c0)) {
                    int size = g1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) g1.get(i);
                        if (file2.getAbsolutePath().startsWith(yda.c0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    pm.h3(new kr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), i82Var));
                    break;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
                break;
            case 17:
                ((r71) obj).dismiss();
                break;
            case 18:
                ((fa1) ((u8) obj).b).t0(true);
                break;
            case 19:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 20:
                hb1 hb1Var = (hb1) ((o1) obj).b;
                try {
                    CameraView cameraView = hb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, hb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = hb1Var.d;
                if (cameraView2 != null) {
                    hb1Var.n0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 21:
                yb1 yb1Var = (yb1) obj;
                if (a3i.e(512)) {
                    yb1Var.invalidateSelf();
                    break;
                }
                break;
            case 22:
                ((kc1) ((tj) obj).d).d0 = false;
                break;
            case 23:
                ((jc1) obj).invalidateSelf();
                break;
            case 24:
                Runnable runnable = ((bd1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 25:
                cd1 cd1Var = (cd1) obj;
                cd1Var.j = null;
                cd1Var.i = null;
                ((Runnable) cd1Var.h).run();
                break;
            case 26:
                sf1 sf1Var = (sf1) obj;
                String str = sf1Var.r;
                if (str == null || str.length() > 0) {
                    sf1Var.n = true;
                    sf1Var.j0(sf1Var.w.size() <= 0);
                    sf1Var.n = false;
                    break;
                }
                break;
            case 27:
                ig1 ig1Var = (ig1) obj;
                if (ig1Var.W != -1) {
                    ig1Var.Y.getNotificationCenter().j(ig1Var.W);
                    ig1Var.W = -1;
                }
                if (i21.a) {
                    xc4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 28:
                pg1 pg1Var = ((og1) obj).f;
                pg1Var.getNotificationCenter().j(pg1Var.O0);
                break;
            default:
                n10 n10Var = (n10) obj;
                Runnable runnable2 = (Runnable) n10Var.w;
                n10Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
        }
    }
}
