// default package

import android.os.Looper;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wb5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hy5 hy5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                xb5 xb5Var = (xb5) obj;
                xb5Var.b.h3.O(true);
                xb5Var.a0(true);
                break;
            case 1:
                fc5 fc5Var = (fc5) obj;
                fc5Var.p = false;
                if (fc5Var.e != 0) {
                    fc5Var.j();
                    if (!fc5Var.q) {
                        if (fc5Var.e == 3) {
                            fc5Var.d();
                        } else {
                            fc5Var.c();
                        }
                        fc5Var.a.invalidate();
                        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) fc5Var.b.a;
                        boolean z = ChatAttachAlertPhotoLayout.W1;
                        chatAttachAlertPhotoLayout.X0();
                        chatAttachAlertPhotoLayout.o();
                        break;
                    } else {
                        fc5Var.q = false;
                        fc5Var.b();
                        break;
                    }
                }
                break;
            case 2:
                ff5 ff5Var = (ff5) obj;
                uf5 uf5Var = ff5Var.f;
                sd5 sd5Var = uf5Var.h1;
                st5 st5Var = ff5Var.d;
                if (st5Var != null) {
                    sd5Var.L0 = st5Var;
                    sd5Var.r1 = null;
                    sd5Var.s1 = null;
                    ff5Var.d = null;
                }
                TLRPC.Chat M0 = lj7.s1(uf5Var.j1.a).M0(Long.valueOf(-ff5Var.e));
                st5 a = st5.a(0, M0);
                st5 a2 = st5.a(1, M0);
                if (st5.e(ff5Var.b) == null) {
                    a2 = st5.e(ff5Var.c);
                }
                sd5Var.setCreateThumbFromParent(false);
                sd5Var.H(null, a, a2, true);
                ff5Var.c = null;
                ff5Var.b = null;
                bm.Y3(uf5Var.F1);
                ff5Var.a(1.0f);
                break;
            case 3:
                wb wbVar = ((if5) obj).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    break;
                }
                break;
            case 4:
                ((wf5) obj).invalidate();
                break;
            case 5:
                gg5 gg5Var = (gg5) obj;
                GroupCallMessage groupCallMessage = gg5Var.I;
                if (groupCallMessage != null) {
                    gg5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    gg5Var.b.a(gg5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 6:
                ((vg5) obj).requestLayout();
                break;
            case 7:
                ((ch5) obj).h(true);
                break;
            case 8:
                lh5 lh5Var = (lh5) obj;
                int i = lh5.W;
                mh5 mh5Var = lh5Var.V;
                jh5 jh5Var = mh5Var.b;
                if (jh5Var != null) {
                    if (jh5Var.a.contains(lh5Var) || mh5Var.b.c.contains(lh5Var)) {
                        mh5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 9:
                wh5 wh5Var = (wh5) obj;
                wh5Var.Q0 = null;
                wh5Var.setVisibleParticipant(true);
                break;
            case 10:
                gj5 gj5Var = (gj5) obj;
                gj5Var.x = null;
                gj5Var.y = null;
                gj5Var.E = null;
                gj5Var.F = null;
                gj5Var.H = null;
                gj5Var.G = null;
                gj5Var.I = 0.0d;
                gj5Var.f0(false, true);
                gj5Var.d.n(null, null, gj5Var.r, null);
                gj5Var.f.setAnimation(gj5Var.Q);
                gj5Var.Q.I(0);
                break;
            case 11:
                zu2.u(null, 2131749099, m41.b0(((qj5) obj).c), R.raw.done, 36);
                break;
            case 12:
                vl3 vl3Var = ((a6a) ((nl5) obj)).f0;
                if (!vl3Var.x0.canScrollVertically(-1)) {
                    vl3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 13:
                ((rm5) obj).b.a();
                break;
            case 14:
                ln0 ln0Var = (ln0) obj;
                Utilities.g.b(new oj4((Object) ln0Var, (Object) new ArrayList(((xm5) ln0Var.c).f), (Object) ((xm5) ln0Var.c).r, (byte) 22));
                break;
            case 15:
                ((wl4) obj).w();
                break;
            case 16:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 17:
                ((d83) obj).requestLayout();
                break;
            case 18:
                ((rt5) ((uk) obj).b).e(null);
                break;
            case 19:
                ((ImageReceiver) obj).invalidate();
                break;
            case 20:
                nv5 nv5Var = (nv5) obj;
                gb9 gb9Var = nv5Var.l1;
                if (nv5Var.n1) {
                    gb9Var.getAnimatedDrawable().G(0);
                    gb9Var.setAnimation(nv5Var.o1);
                    gb9Var.d();
                    break;
                }
                break;
            case 21:
                iy5 iy5Var = (iy5) obj;
                hy5 hy5Var2 = iy5Var.J;
                int i2 = cyb.X5;
                int v0 = cyb.v0(null, i2, false);
                int i3 = hy5.E;
                hy5Var2.a(R.drawable.intro_powerful_mask, 17, v0, true);
                iy5Var.J.c();
                hy5 hy5Var3 = iy5Var.J;
                hy5Var3.b(hy5Var3.w, 23, true);
                iy5Var.J.d();
                Intro.a(cyb.v0(null, i2, false));
                break;
            case 22:
                long currentTimeMillis = System.currentTimeMillis();
                iy5 iy5Var2 = (iy5) ((gy5) obj).b;
                Intro.setPage(iy5Var2.I);
                Intro.setDate((currentTimeMillis - iy5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                hy5 hy5Var4 = iy5Var2.J;
                if (hy5Var4 != null && hy5Var4.isAlive() && (eGLDisplay = (hy5Var = iy5Var2.J).c) != null && (eGLSurface = hy5Var.f) != null) {
                    try {
                        hy5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 23:
                iy5 iy5Var3 = (iy5) ((xv0) obj).c;
                iy5Var3.presentFragment(new ko6(), true);
                iy5Var3.N = true;
                break;
            case 24:
                ((hy5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 25:
                ry5 ry5Var = (ry5) obj;
                ry5Var.f.e.smoothScrollTo(0, ry5Var.getHeight());
                break;
            case 26:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 27:
                on4 on4Var = (on4) obj;
                e46 e46Var = (e46) on4Var.c;
                if (e46Var != e46.b) {
                    if (e46Var == e46.c) {
                        on4Var.a(e46.d, true);
                        break;
                    }
                } else {
                    on4Var.a(e46.a, true);
                    break;
                }
                break;
            case 28:
                x46 x46Var = ((yk8) obj).B1;
                if (x46Var != null) {
                    x46Var.D0();
                    break;
                }
                break;
            default:
                ((u11) obj).b();
                break;
        }
    }
}
