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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ys0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((zs0) obj).a();
                break;
            case 1:
                du0 du0Var = (du0) obj;
                if (du0Var.isAttachedToWindow() && !du0Var.c.canScrollVertically(1)) {
                    du0Var.a();
                    break;
                }
                break;
            case 2:
                ((fw3) obj).requestFocus();
                break;
            case 3:
                q11.u(((mw0) obj).b.e.getContext(), "https://play.google.com/store/apps/details?id=com.google.android.webview");
                break;
            case 4:
                ((zx0) obj).invalidate();
                break;
            case 5:
                ((io) obj).e();
                break;
            case 6:
                qy0 qy0Var = (qy0) ((vn) obj).c;
                DialogInterface.OnDismissListener onDismissListener = qy0Var.G0;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(qy0Var);
                }
                try {
                    qy0Var.E();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 7:
                try {
                    ((jy0) obj).b.E();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 8:
                hz0 hz0Var = (hz0) obj;
                if (hz0Var.d() != null) {
                    hz0Var.d().setDrawingFromOverlay(true);
                    break;
                }
                break;
            case 9:
                ((kz0) obj).f();
                break;
            case 10:
                k11 k11Var = (k11) obj;
                k11Var.d.C();
                k11Var.a.quitSafely();
                break;
            case 11:
                z31 z31Var = ((q21) obj).b;
                d31 d31Var = z31Var.e;
                d31Var.transitionRunningEnter = false;
                d31Var.onEnterTransitionEnd();
                if (z31Var.v) {
                    z31Var.i(true);
                    break;
                }
                break;
            case 12:
                ul.g(((TL_account.TL_businessChatLink) obj).link);
                h41.b0(LaunchActivity.Q()).k(false).j();
                break;
            case 13:
                h71 h71Var = (h71) obj;
                h71Var.d.clear();
                h71Var.getMessagesController().k4.h(h71Var.e, h71Var.d);
                h71Var.Z();
                h71Var.finishFragment();
                break;
            case 14:
                ga2 ga2Var = (ga2) obj;
                ArrayList e1 = ul.e1();
                File file = (File) e1.get(0);
                file.getAbsolutePath();
                if (!TextUtils.isEmpty(fma.d0)) {
                    int size = e1.size();
                    for (int i = 0; i < size; i++) {
                        File file2 = (File) e1.get(i);
                        if (file2.getAbsolutePath().startsWith(fma.d0) && file2.canWrite()) {
                            file = file2;
                        }
                    }
                }
                try {
                    StatFs statFs = new StatFs(file.getPath());
                    ul.e3(new cr0(statFs.getBlockCountLong(), statFs.getBlockSizeLong(), statFs.getAvailableBlocksLong(), ga2Var));
                    break;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
            case 15:
                ((u71) obj).dismiss();
                break;
            case 16:
                ((oa1) ((t8) obj).b).l0(true);
                break;
            case 17:
                ((CameraController) obj).lambda$initCamera$1();
                break;
            case 18:
                rb1 rb1Var = (rb1) ((p1) obj).b;
                try {
                    CameraView cameraView = rb1Var.d;
                    cameraView.focusToPoint(cameraView.getWidth() / 2, rb1Var.d.getHeight() / 2, false);
                } catch (Exception unused) {
                }
                CameraView cameraView2 = rb1Var.d;
                if (cameraView2 != null) {
                    rb1Var.h0(cameraView2.getTextureView().getBitmap());
                    break;
                }
                break;
            case 19:
                ic1 ic1Var = (ic1) obj;
                if (wc6.e(512)) {
                    ic1Var.invalidateSelf();
                    break;
                }
                break;
            case 20:
                ((qc1) obj).c.a0 = false;
                break;
            case 21:
                ((uc1) obj).invalidateSelf();
                break;
            case 22:
                Runnable runnable = ((ld1) obj).d;
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 23:
                md1 md1Var = (md1) obj;
                md1Var.h = null;
                md1Var.g = null;
                ((Runnable) md1Var.f).run();
                break;
            case 24:
                pf1 pf1Var = (pf1) obj;
                of1 of1Var = pf1Var.a;
                if (of1Var != null) {
                    of1Var.requestFocus();
                    ul.G3(pf1Var.a);
                    break;
                }
                break;
            case 25:
                cg1 cg1Var = (cg1) obj;
                String str = cg1Var.r;
                if (str == null || str.length() > 0) {
                    cg1Var.n = true;
                    cg1Var.d0(cg1Var.w.size() <= 0);
                    cg1Var.n = false;
                    break;
                }
                break;
            case 26:
                ug1 ug1Var = (ug1) obj;
                if (ug1Var.W != -1) {
                    ug1Var.Y.getNotificationCenter().j(ug1Var.W);
                    ug1Var.W = -1;
                }
                if (j21.a) {
                    if4.b("admin logs chatItemAnimator enable notifications");
                    break;
                }
                break;
            case 27:
                dh1 dh1Var = ((ch1) obj).f;
                dh1Var.getNotificationCenter().j(dh1Var.L0);
                break;
            case 28:
                z00 z00Var = (z00) obj;
                Runnable runnable2 = (Runnable) z00Var.w;
                z00Var.w = null;
                if (runnable2 != null) {
                    runnable2.run();
                    break;
                }
                break;
            default:
                ((yt) obj).a(Boolean.FALSE);
                break;
        }
    }
}
