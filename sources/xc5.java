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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.HttpGetFileTask;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        bw5 bw5Var;
        EGLDisplay eGLDisplay;
        EGLSurface eGLSurface;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                yc5 yc5Var = (yc5) obj;
                nd5 nd5Var = yc5Var.f;
                kb5 kb5Var = nd5Var.h1;
                lr5 lr5Var = yc5Var.d;
                if (lr5Var != null) {
                    kb5Var.L0 = lr5Var;
                    kb5Var.r1 = null;
                    kb5Var.s1 = null;
                    yc5Var.d = null;
                }
                TLRPC.Chat M0 = kh7.s1(nd5Var.j1.a).M0(Long.valueOf(-yc5Var.e));
                lr5 a = lr5.a(0, M0);
                lr5 a2 = lr5.a(1, M0);
                if (lr5.e(yc5Var.b) == null) {
                    a2 = lr5.e(yc5Var.c);
                }
                kb5Var.setCreateThumbFromParent(false);
                kb5Var.H(null, a, a2, true);
                yc5Var.c = null;
                yc5Var.b = null;
                pl.X3(nd5Var.F1);
                yc5Var.a(1.0f);
                break;
            case 1:
                tb tbVar = ((bd5) obj).g;
                if (tbVar != null) {
                    tbVar.invalidate();
                    break;
                }
                break;
            case 2:
                ((pd5) obj).invalidate();
                break;
            case 3:
                zd5 zd5Var = (zd5) obj;
                GroupCallMessage groupCallMessage = zd5Var.I;
                if (groupCallMessage != null) {
                    zd5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    zd5Var.b.a(zd5Var.I.isSendError(), true);
                    break;
                }
                break;
            case 4:
                ((ne5) obj).requestLayout();
                break;
            case 5:
                ((ue5) obj).h(true);
                break;
            case 6:
                ef5 ef5Var = (ef5) obj;
                int i = ef5.W;
                ff5 ff5Var = ef5Var.V;
                cf5 cf5Var = ff5Var.b;
                if (cf5Var != null) {
                    if (cf5Var.a.contains(ef5Var) || ff5Var.b.c.contains(ef5Var)) {
                        ff5Var.b.i(false);
                        break;
                    }
                }
                break;
            case 7:
                pf5 pf5Var = (pf5) obj;
                pf5Var.Q0 = null;
                pf5Var.setVisibleParticipant(true);
                break;
            case 8:
                ah5 ah5Var = (ah5) obj;
                ah5Var.E = null;
                ah5Var.F = null;
                ah5Var.G = null;
                ah5Var.H = null;
                ah5Var.J = null;
                ah5Var.I = null;
                ah5Var.K = 0.0d;
                ah5Var.e0(false, true);
                ah5Var.d.n(null, null, ah5Var.r, null);
                ah5Var.f.setAnimation(ah5Var.S);
                ah5Var.S.I(0);
                break;
            case 9:
                zt2.u(null, 2131749124, c41.b0(((kh5) obj).c), R.raw.done, 36);
                break;
            case 10:
                yk3 yk3Var = ((x3a) ((hj5) obj)).f0;
                if (!yk3Var.x0.canScrollVertically(-1)) {
                    yk3Var.w0.g1(0, 0);
                    break;
                }
                break;
            case 11:
                ((lk5) obj).b.a();
                break;
            case 12:
                an0 an0Var = (an0) obj;
                Utilities.g.b(new ai4((Object) an0Var, (Object) new ArrayList(((rk5) an0Var.c).f), (Object) ((rk5) an0Var.c).r, (byte) 24));
                break;
            case 13:
                ((yi4) obj).z();
                break;
            case 14:
                ((HttpGetFileTask) obj).lambda$doInBackground$1();
                break;
            case 15:
                ((kr5) ((ik) obj).b).e(null);
                break;
            case 16:
                ((ImageReceiver) obj).invalidate();
                break;
            case 17:
                gt5 gt5Var = (gt5) obj;
                x89 x89Var = gt5Var.l1;
                if (gt5Var.n1) {
                    x89Var.getAnimatedDrawable().G(0);
                    x89Var.setAnimation(gt5Var.o1);
                    x89Var.d();
                    break;
                }
                break;
            case 18:
                cw5 cw5Var = (cw5) obj;
                bw5 bw5Var2 = cw5Var.J;
                int i2 = lvb.d6;
                int w0 = lvb.w0(null, i2, false);
                int i3 = bw5.E;
                bw5Var2.a(R.drawable.intro_powerful_mask, 17, w0, true);
                cw5Var.J.c();
                bw5 bw5Var3 = cw5Var.J;
                bw5Var3.b(bw5Var3.w, 23, true);
                cw5Var.J.d();
                Intro.a(lvb.w0(null, i2, false));
                break;
            case 19:
                long currentTimeMillis = System.currentTimeMillis();
                cw5 cw5Var2 = (cw5) ((aw5) obj).b;
                Intro.setPage(cw5Var2.I);
                Intro.setDate((currentTimeMillis - cw5Var2.K) / 1000.0f);
                Intro.onDrawFrame(0);
                bw5 bw5Var4 = cw5Var2.J;
                if (bw5Var4 != null && bw5Var4.isAlive() && (eGLDisplay = (bw5Var = cw5Var2.J).c) != null && (eGLSurface = bw5Var.f) != null) {
                    try {
                        bw5Var.b.eglSwapBuffers(eGLDisplay, eGLSurface);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            case 20:
                cw5 cw5Var3 = (cw5) ((nv0) obj).c;
                cw5Var3.presentFragment(new dm6(), true);
                cw5Var3.N = true;
                break;
            case 21:
                ((bw5) obj).finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            case 22:
                lw5 lw5Var = (lw5) obj;
                lw5Var.f.e.smoothScrollTo(0, lw5Var.getHeight());
                break;
            case 23:
                ((VideoFrame.I420Buffer) obj).release();
                break;
            case 24:
                tm4 tm4Var = (tm4) obj;
                y16 y16Var = (y16) tm4Var.c;
                if (y16Var != y16.b) {
                    if (y16Var == y16.c) {
                        tm4Var.a(y16.d, true);
                        break;
                    }
                } else {
                    tm4Var.a(y16.a, true);
                    break;
                }
                break;
            case 25:
                r26 r26Var = ((ri8) obj).U1;
                if (r26Var != null) {
                    r26Var.D0();
                    break;
                }
                break;
            case 26:
                ((k11) obj).b();
                break;
            case 27:
                ((y56) obj).a.B0.setVisibility(8);
                break;
            case 28:
                j66 j66Var = (j66) obj;
                LaunchActivity launchActivity = j66Var.c;
                launchActivity.O0 = false;
                boolean z = launchActivity.N0;
                launchActivity.G();
                if (z != launchActivity.N0) {
                    j66Var.requestLayout();
                    break;
                }
                break;
            default:
                u86 u86Var = ((m86) obj).c;
                u86Var.n1.presentFragment(c9b.e0(u86Var.Z0(), true));
                break;
        }
    }
}
