// default package

import android.content.DialogInterface;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vs0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ws0) obj).a();
                break;
            case 1:
                zt0 zt0Var = (zt0) obj;
                if (zt0Var.isAttachedToWindow() && !zt0Var.c.canScrollVertically(1)) {
                    zt0Var.a();
                    break;
                }
                break;
            case 2:
                ((gv3) obj).requestFocus();
                break;
            case 3:
                m11.u(((iw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                ((vx0) obj).invalidate();
                break;
            case 5:
                ((qo) obj).e();
                break;
            case 6:
                my0 my0Var = (my0) ((eo) obj).c;
                DialogInterface.OnDismissListener onDismissListener = my0Var.I0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(my0Var);
                }
                try {
                    my0Var.H();
                    break;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((fy0) obj).b.H();
                    break;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            case 8:
                dz0 dz0Var = (dz0) obj;
                if (dz0Var.d() != null) {
                    dz0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 9:
                ((gz0) obj).f();
                break;
            case 10:
                g11 g11Var = (g11) obj;
                g11Var.d.C();
                g11Var.a.quitSafely();
                break;
            case 11:
                v31 v31Var = ((m21) obj).b;
                z21 z21Var = v31Var.e;
                z21Var.transitionRunningEnter = false;
                z21Var.onEnterTransitionEnd();
                if (v31Var.v) {
                    v31Var.i(true);
                    break;
                }
                break;
            case 12:
                hm.g(((TL_account.TL_businessChatLink) obj).link);
                d41.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 13:
                d71 d71Var = (d71) obj;
                d71Var.d.clear();
                d71Var.getMessagesController().i4.h(d71Var.e, d71Var.d);
                d71Var.Z();
                d71Var.finishFragment();
                break;
            case 14:
                q92 q92Var = (q92) obj;
                ArrayList c1 = hm.c1();
                File file = (File) c1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(rha.e0)) {
                    int size = c1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) c1.get(i);
                        if (file2.getAbsolutePath().startsWith(rha.e0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    hm.c3(new zq0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), q92Var));
                    break;
                } catch (Exception e3) {
                    fd4.g(e3, true);
                    return;
                }
            case 15:
                ((q71) obj).dismiss();
                break;
            case 16:
                ((ka1) ((r8) obj).b).l0(true);
                break;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 18:
                nb1 nb1Var = (nb1) ((p1) obj).b;
                try {
                    CameraView cameraView = nb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, nb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = nb1Var.d;
                if (cameraView2 != null) {
                    nb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 19:
                ec1 ec1Var = (ec1) obj;
                if (ga6.e(512)) {
                    ec1Var.invalidateSelf();
                    break;
                }
                break;
            case 20:
                ((mc1) obj).c.a0 = false;
                break;
            case 21:
                ((qc1) obj).invalidateSelf();
                break;
            case 22:
                Runnable runnable = ((id1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                je4 je4Var = (je4) obj;
                je4Var.g = null;
                je4Var.f = null;
                ((Runnable) je4Var.e).run();
                break;
            case 24:
                if1 if1Var = (if1) obj;
                hf1 hf1Var = if1Var.a;
                if (hf1Var != null) {
                    hf1Var.requestFocus();
                    hm.E3(if1Var.a);
                    break;
                }
                break;
            case 25:
                vf1 vf1Var = (vf1) obj;
                String str = vf1Var.r;
                if (str == null || str.length() > 0) {
                    vf1Var.n = true;
                    vf1Var.d0(vf1Var.w.size() <= 0);
                    vf1Var.n = false;
                    break;
                }
                break;
            case 26:
                ng1 ng1Var = (ng1) obj;
                if (ng1Var.W != -1) {
                    ng1Var.Y.getNotificationCenter().j(ng1Var.W);
                    ng1Var.W = -1;
                }
                if (f21.a) {
                    fd4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 27:
                wg1 wg1Var = ((vg1) obj).f;
                wg1Var.getNotificationCenter().j(wg1Var.L0);
                break;
            case 28:
                u00 u00Var = (u00) obj;
                Runnable runnable2 = (Runnable) u00Var.w;
                u00Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            default:
                ((gu) obj).a(Boolean.FALSE);
                break;
        }
    }
}
