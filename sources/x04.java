// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.WeakHashMap;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x04 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ x04() {
        this.a = (byte) 26;
    }

    private final void a() {
        File file;
        int i;
        String str;
        int i2;
        int i3;
        int i4;
        long j;
        MediaController x = MediaController.x();
        q17 q17Var = (q17) this.b;
        qh7 qh7Var = q17Var.a;
        bzc bzcVar = q17Var.b;
        if (qh7Var == null || bzcVar == null) {
            return;
        }
        String str2 = bzcVar.o;
        long j2 = bzcVar.p;
        long j3 = bzcVar.a;
        long j4 = bzcVar.c;
        long j5 = bzcVar.b;
        int i5 = bzcVar.k;
        int i6 = bzcVar.l;
        int i7 = bzcVar.g;
        int i8 = bzcVar.h;
        int i9 = bzcVar.i;
        int i10 = bzcVar.n;
        int i11 = bzcVar.m;
        int i12 = bzcVar.j;
        boolean z = im3.B(qh7.E0(qh7Var.k)) || bzcVar.V;
        File file2 = new File(qh7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (e41.a) {
            file = file2;
            StringBuilder sb = new StringBuilder("begin convert ");
            sb.append(str2);
            sb.append(" startTime = ");
            sb.append(j3);
            sb.append(" avatarStartTime = ");
            sb.append(j4);
            sb.append(" endTime ");
            sb.append(j5);
            sb.append(" rWidth = ");
            sb.append(i5);
            sb.append(" rHeight = ");
            sb.append(i6);
            sb.append(" rotation = ");
            sb.append(i7);
            sb.append(" oWidth = ");
            sb.append(i8);
            sb.append(" oHeight = ");
            sb.append(i9);
            sb.append(" framerate = ");
            sb.append(i10);
            sb.append(" bitrate = ");
            i = i11;
            sb.append(i);
            str = str2;
            sb.append(" originalBitrate = ");
            i2 = i12;
            sb.append(i2);
            rk4.b(sb.toString());
        } else {
            file = file2;
            i = i11;
            str = str2;
            i2 = i12;
        }
        String str3 = str == null ? "" : str;
        if (j3 <= 0 || j5 <= 0) {
            i3 = i2;
            if (j5 > 0) {
                i4 = i;
                j = j5;
            } else {
                i4 = i;
                long j6 = bzcVar.w;
                if (j3 > 0) {
                    j6 -= j3;
                }
                j = j6;
            }
        } else {
            j = j5 - j3;
            i3 = i2;
            i4 = i;
        }
        if (i10 == 0) {
            i10 = 25;
        } else if (i10 > 59) {
            i10 = 59;
        }
        if (i7 == 90 || i7 == 270) {
            i6 = i5;
            i5 = i6;
        }
        if (!bzcVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && bzcVar.I == null && bzcVar.H == null && bzcVar.C == null && bzcVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !bzcVar.s && j3 == -1 && bzcVar.b0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        u90 u90Var = new u90(x, bzcVar, file3, q17Var);
        bzcVar.X = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, u90Var, bzcVar);
        of.soundInfos.addAll(bzcVar.b0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = bzcVar.W;
        if (!z3) {
            synchronized (x.b) {
                z3 = bzcVar.W;
            }
        }
        if (e41.a) {
            rk4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        bzc bzcVar2 = q17Var.b;
        boolean z6 = bzcVar2.X;
        if (z6) {
            bzcVar2.X = false;
        }
        cn.g3(new u07(x, z5, true, q17Var, file3, 1.0f, lastFrameTimestamp, z6, length));
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x018e, code lost:
    
        if (r12 > 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0281, code lost:
    
        if (r0.f.equals(r0.b.eglGetCurrentSurface(12377)) == false) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016c, code lost:
    
        if (r12 < 0) goto L80;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int height;
        Object obj;
        float f = 0.0f;
        int i2 = 0;
        switch (this.a) {
            case 0:
                e14 e14Var = (e14) this.b;
                x04 x04Var = e14Var.S;
                y04 y04Var = e14Var.a;
                if (e14Var.H || y04Var == null || !e14Var.Q || e14Var.w || cn.D || cn.E || !cn.S1()) {
                    return;
                }
                y04Var.requestFocus();
                d14 d14Var = e14Var.T;
                if (d14Var != null) {
                    ((y42) ((wvd) d14Var).b).v(y04Var);
                } else {
                    cn.I3(y04Var);
                }
                cn.r(x04Var);
                cn.h3(x04Var, 100L);
                return;
            case 1:
                tq4 tq4Var = (tq4) ((k8) this.b).d;
                if (!tq4Var.a || ((ArrayList) tq4Var.c).isEmpty() || ((AnimatorSet) tq4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) tq4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                n94 n94Var = (n94) this.b;
                if (n94Var.F0.s == null) {
                    n94Var.b2 = false;
                    n94Var.Y();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (cn.r2(true)) {
                        if (e41.a) {
                            rk4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (e41.a) {
                        rk4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                ap4 ap4Var = (ap4) this.b;
                if (ap4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + ap4Var.u0;
                    ap4Var.u0 = f2;
                    ap4Var.setAnimationIdicatorProgress(ap4Var.n0.getInterpolation(f2));
                    float f3 = ap4Var.u0;
                    if (f3 > 1.0f) {
                        ap4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        cn.g3(ap4Var.A0);
                        return;
                    }
                    ap4Var.T = false;
                    ap4Var.setEnabled(true);
                    uo4 uo4Var = ap4Var.N;
                    if (uo4Var != null) {
                        uo4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                vp4 vp4Var = (vp4) this.b;
                if (vp4Var.Q) {
                    vp4Var.f.clear();
                    vp4Var.n.clear();
                    vp4Var.r.clear();
                    tn9 tn9Var = vp4Var.d;
                    if (tn9Var != null) {
                        tn9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                wq4 wq4Var = (wq4) this.b;
                Context n = wq4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                wq4Var.G0.d(1);
                hm0 hm0Var = wq4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                bx7 bx7Var = hm0Var.y;
                if (bx7Var == null) {
                    bx7Var = new bx7();
                    hm0Var.y = bx7Var;
                }
                hm0.f(bx7Var, string);
                return;
            case 7:
                dv4 dv4Var = (dv4) this.b;
                dv4Var.k();
                dv4Var.j();
                dv4Var.f.setAlpha(1.0f);
                return;
            case 8:
                cy4 cy4Var = (cy4) this.b;
                if (cy4Var.c0 != null) {
                    cy4Var.j();
                    return;
                }
                return;
            case 9:
                FragmentContextView fragmentContextView = (FragmentContextView) this.b;
                float[] fArr = FragmentContextView.Z0;
                fragmentContextView.f();
                cn.h3(fragmentContextView.w0, 1000L);
                return;
            case 10:
                ((fz4) this.b).A(true);
                return;
            case 11:
                r05 r05Var = (r05) this.b;
                if (r05Var.J.get()) {
                    r05Var.invalidate();
                    r05Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                vf5 vf5Var = (vf5) this.b;
                if (vf5Var.d && vf5Var.e && vf5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - vf5Var.l >= 30000) {
                        vf5Var.f("heartbeat timed out");
                        return;
                    }
                    vf5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - vf5Var.l) + " ms ago");
                    vf5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    cn.h3(this, 15000L);
                    return;
                }
                return;
            case 13:
                ul5 ul5Var = ((fj5) this.b).b;
                ul5Var.v1.setAnimation(ul5Var.C2);
                ul5Var.E2 = false;
                return;
            case 14:
                in5 in5Var = (in5) this.b;
                if (in5Var.w) {
                    in5Var.i(false);
                    cn.h3(this, 250L);
                    return;
                }
                return;
            case 15:
                pj5 pj5Var = (pj5) this.b;
                if (!pj5Var.b || pj5Var.U0.s2 != null) {
                    cn.h3(pj5Var.l0, 3000L);
                    return;
                } else {
                    pj5Var.k0 = false;
                    pj5Var.setUiVisible(false);
                    return;
                }
            case 16:
                t46 t46Var = (t46) this.b;
                try {
                    int v0 = d7c.v0(null, d7c.X5, false);
                    s46 s46Var = t46Var.M;
                    if (s46Var == null || t46Var.fragmentView == null || t46Var.S == v0) {
                        return;
                    }
                    t46Var.S = v0;
                    s46Var.postRunnable(new l53((Object) s46Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 17:
                if (((s46) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    s46 s46Var2 = (s46) this.b;
                    if (s46Var2.e.equals(s46Var2.b.eglGetCurrentContext())) {
                        s46 s46Var3 = (s46) this.b;
                        break;
                    }
                    s46 s46Var4 = (s46) this.b;
                    EGL10 egl10 = s46Var4.b;
                    EGLDisplay eGLDisplay = s46Var4.c;
                    EGLSurface eGLSurface = s46Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, s46Var4.e)) {
                        if (e41.a) {
                            y50.x(((s46) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((s46) this.b).s, 16L);
                    Intro.setPage(((s46) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    s46 s46Var5 = (s46) this.b;
                    s46Var5.b.eglSwapBuffers(s46Var5.c, s46Var5.f);
                    s46 s46Var6 = (s46) this.b;
                    s46Var6.s = currentTimeMillis;
                    if (s46Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((s46) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    s46 s46Var7 = (s46) this.b;
                    s46Var7.postRunnable(s46Var7.x, Math.max(((long) (1000.0f / s46Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                w56 w56Var = (w56) this.b;
                x56 x56Var = w56Var.H;
                k56 k56Var = x56Var.O1;
                if (k56Var != null && k56Var.getAdapter() != null) {
                    x56Var.O1.getClass();
                    int U = RecyclerView.U(w56Var);
                    if (U >= 0) {
                        x56Var.M1.t(x56Var.O1.W(w56Var), U);
                    }
                }
                cn.g3(this);
                return;
            case 19:
                j76 j76Var = (j76) this.b;
                g76 g76Var = j76Var.y;
                if (j76Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = j76Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    go9 layoutManager = j76Var.L.getLayoutManager();
                    Rect rect = j76Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        j76Var.U = rect;
                    }
                    layoutManager.c(j76Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (j76Var.s + j76Var.n);
                        i = (i3 - j76Var.U.left) - j76Var.L.getPaddingLeft();
                        float f5 = j76Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((j76Var.c.a.getWidth() + i3) + j76Var.U.right) - (j76Var.L.getWidth() - j76Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (j76Var.w + j76Var.r);
                        int paddingTop = (i4 - j76Var.U.top) - j76Var.L.getPaddingTop();
                        float f6 = j76Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((j76Var.c.a.getHeight() + i4) + j76Var.U.bottom) - (j76Var.L.getHeight() - j76Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = j76Var.c.a.getWidth();
                        j76Var.L.getWidth();
                        i = g76Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = j76Var.c.a.getHeight();
                        j76Var.L.getHeight();
                        i2 = g76Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        j76Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (j76Var.V == Long.MIN_VALUE) {
                        j76Var.V = currentTimeMillis3;
                    }
                    j76Var.L.scrollBy(i, i2);
                    vo9 vo9Var = j76Var.c;
                    if (vo9Var != null) {
                        j76Var.p(vo9Var);
                    }
                    j76Var.L.removeCallbacks(j76Var.M);
                    RecyclerView recyclerView = j76Var.L;
                    WeakHashMap weakHashMap = b3d.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                hb4 hb4Var = ((fs8) this.b).w0;
                if (hb4Var instanceof w4c) {
                    ((w4c) hb4Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (cn.r2(true)) {
                        if (e41.a) {
                            rk4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            t48.n(yuc.w0).Y();
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                        }
                    } else if (e41.a) {
                        rk4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 22:
                sf6 sf6Var = (sf6) this.b;
                sf6Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = sf6Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((bx7) this.b).a) {
                    obj = ((bx7) this.b).f;
                    ((bx7) this.b).f = bx7.k;
                }
                ((bx7) this.b).i(obj);
                return;
            case 24:
                ((un6) this.b).c();
                return;
            case 25:
                ot6 ot6Var = (ot6) this.b;
                if (ot6Var.h == this) {
                    ot6Var.n();
                    cn.h3(ot6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                w77 w77Var = (w77) this.b;
                w77Var.i(true);
                w77Var.Y.requestLayout();
                w77Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new vr(w77Var, (byte) 4));
                return;
            case 28:
                w77 w77Var2 = ((u77) this.b).b;
                if (w77Var2.g0 != null) {
                    w77Var2.g0 = null;
                    if (w77Var2.w0) {
                        w77Var2.q(w77Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            default:
                si7 si7Var = (si7) this.b;
                ValueAnimator valueAnimator = si7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                si7Var.h.start();
                return;
        }
    }

    public /* synthetic */ x04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
