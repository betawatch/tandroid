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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z04 implements Runnable {
    public final /* synthetic */ byte a;
    public Object b;

    public /* synthetic */ z04() {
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
        f27 f27Var = (f27) this.b;
        fi7 fi7Var = f27Var.a;
        n0d n0dVar = f27Var.b;
        if (fi7Var == null || n0dVar == null) {
            return;
        }
        String str2 = n0dVar.o;
        long j2 = n0dVar.p;
        long j3 = n0dVar.a;
        long j4 = n0dVar.c;
        long j5 = n0dVar.b;
        int i5 = n0dVar.k;
        int i6 = n0dVar.l;
        int i7 = n0dVar.g;
        int i8 = n0dVar.h;
        int i9 = n0dVar.i;
        int i10 = n0dVar.n;
        int i11 = n0dVar.m;
        int i12 = n0dVar.j;
        boolean z = km3.B(fi7.E0(fi7Var.k)) || n0dVar.V;
        File file2 = new File(fi7Var.k.attachPath);
        if (file2.exists()) {
            file2.delete();
        }
        if (g41.a) {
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
            tk4.b(sb.toString());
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
                long j6 = n0dVar.w;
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
        if (!n0dVar.Z && i10 > 40 && Math.min(i6, i5) <= 480) {
            i10 = 30;
        }
        boolean z2 = (j4 == -1 && n0dVar.I == null && n0dVar.H == null && n0dVar.C == null && n0dVar.B == null && i5 == i8 && i6 == i9 && i7 == 0 && !n0dVar.s && j3 == -1 && n0dVar.b0.isEmpty()) ? false : true;
        SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
        long currentTimeMillis = System.currentTimeMillis();
        File file3 = file;
        u90 u90Var = new u90(x, n0dVar, file3, f27Var);
        n0dVar.X = true;
        MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
        MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str3, file3, j2, i7, z, i8, i9, i5, i6, i10, i4, i3, j3, j5, j4, z2, j, u90Var, n0dVar);
        of.soundInfos.addAll(n0dVar.b0);
        boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
        boolean z3 = n0dVar.W;
        if (!z3) {
            synchronized (x.b) {
                z3 = n0dVar.W;
            }
        }
        if (g41.a) {
            tk4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z3);
        }
        sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
        long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
        boolean z4 = z3;
        long length = file3.length();
        boolean z5 = convertVideo || z4;
        n0d n0dVar2 = f27Var.b;
        boolean z6 = n0dVar2.X;
        if (z6) {
            n0dVar2.X = false;
        }
        cn.g3(new j17(x, z5, true, f27Var, file3, 1.0f, lastFrameTimestamp, z6, length));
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
                g14 g14Var = (g14) this.b;
                z04 z04Var = g14Var.S;
                a14 a14Var = g14Var.a;
                if (g14Var.H || a14Var == null || !g14Var.Q || g14Var.w || cn.D || cn.E || !cn.S1()) {
                    return;
                }
                a14Var.requestFocus();
                f14 f14Var = g14Var.T;
                if (f14Var != null) {
                    ((a52) ((fxd) f14Var).b).v(a14Var);
                } else {
                    cn.I3(a14Var);
                }
                cn.r(z04Var);
                cn.h3(z04Var, 100L);
                return;
            case 1:
                vq4 vq4Var = (vq4) ((k8) this.b).d;
                if (!vq4Var.a || ((ArrayList) vq4Var.c).isEmpty() || ((AnimatorSet) vq4Var.d).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) vq4Var.d).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 2:
                p94 p94Var = (p94) this.b;
                if (p94Var.F0.s == null) {
                    p94Var.b2 = false;
                    p94Var.Y();
                    return;
                }
                return;
            case 3:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (cn.r2(true)) {
                        if (g41.a) {
                            tk4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (g41.a) {
                        tk4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 4:
                bp4 bp4Var = (bp4) this.b;
                if (bp4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + bp4Var.u0;
                    bp4Var.u0 = f2;
                    bp4Var.setAnimationIdicatorProgress(bp4Var.n0.getInterpolation(f2));
                    float f3 = bp4Var.u0;
                    if (f3 > 1.0f) {
                        bp4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        cn.g3(bp4Var.A0);
                        return;
                    }
                    bp4Var.T = false;
                    bp4Var.setEnabled(true);
                    wo4 wo4Var = bp4Var.N;
                    if (wo4Var != null) {
                        wo4Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                xp4 xp4Var = (xp4) this.b;
                if (xp4Var.Q) {
                    xp4Var.f.clear();
                    xp4Var.n.clear();
                    xp4Var.r.clear();
                    to9 to9Var = xp4Var.d;
                    if (to9Var != null) {
                        to9Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 6:
                yq4 yq4Var = (yq4) this.b;
                Context n = yq4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                yq4Var.G0.d(1);
                hm0 hm0Var = yq4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                px7 px7Var = hm0Var.y;
                if (px7Var == null) {
                    px7Var = new px7();
                    hm0Var.y = px7Var;
                }
                hm0.f(px7Var, string);
                return;
            case 7:
                fv4 fv4Var = (fv4) this.b;
                fv4Var.k();
                fv4Var.j();
                fv4Var.f.setAlpha(1.0f);
                return;
            case 8:
                ey4 ey4Var = (ey4) this.b;
                if (ey4Var.c0 != null) {
                    ey4Var.j();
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
                ((hz4) this.b).A(true);
                return;
            case 11:
                t05 t05Var = (t05) this.b;
                if (t05Var.J.get()) {
                    t05Var.invalidate();
                    t05Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 12:
                zf5 zf5Var = (zf5) this.b;
                if (zf5Var.d && zf5Var.e && zf5Var.k != null) {
                    if (SystemClock.elapsedRealtime() - zf5Var.l >= 30000) {
                        zf5Var.f("heartbeat timed out");
                        return;
                    }
                    zf5Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - zf5Var.l) + " ms ago");
                    zf5Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    cn.h3(this, 15000L);
                    return;
                }
                return;
            case 13:
                yl5 yl5Var = ((jj5) this.b).b;
                yl5Var.v1.setAnimation(yl5Var.C2);
                yl5Var.E2 = false;
                return;
            case 14:
                mn5 mn5Var = (mn5) this.b;
                if (mn5Var.w) {
                    mn5Var.i(false);
                    cn.h3(this, 250L);
                    return;
                }
                return;
            case 15:
                tj5 tj5Var = (tj5) this.b;
                if (!tj5Var.b || tj5Var.U0.s2 != null) {
                    cn.h3(tj5Var.l0, 3000L);
                    return;
                } else {
                    tj5Var.k0 = false;
                    tj5Var.setUiVisible(false);
                    return;
                }
            case 16:
                w46 w46Var = (w46) this.b;
                try {
                    int v0 = l8c.v0(null, l8c.X5, false);
                    v46 v46Var = w46Var.M;
                    if (v46Var == null || w46Var.fragmentView == null || w46Var.S == v0) {
                        return;
                    }
                    w46Var.S = v0;
                    v46Var.postRunnable(new n53((Object) v46Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 17:
                if (((v46) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    v46 v46Var2 = (v46) this.b;
                    if (v46Var2.e.equals(v46Var2.b.eglGetCurrentContext())) {
                        v46 v46Var3 = (v46) this.b;
                        break;
                    }
                    v46 v46Var4 = (v46) this.b;
                    EGL10 egl10 = v46Var4.b;
                    EGLDisplay eGLDisplay = v46Var4.c;
                    EGLSurface eGLSurface = v46Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, v46Var4.e)) {
                        if (g41.a) {
                            y50.x(((v46) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((v46) this.b).s, 16L);
                    Intro.setPage(((v46) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r5.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    v46 v46Var5 = (v46) this.b;
                    v46Var5.b.eglSwapBuffers(v46Var5.c, v46Var5.f);
                    v46 v46Var6 = (v46) this.b;
                    v46Var6.s = currentTimeMillis;
                    if (v46Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((v46) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    v46 v46Var7 = (v46) this.b;
                    v46Var7.postRunnable(v46Var7.x, Math.max(((long) (1000.0f / v46Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 18:
                z56 z56Var = (z56) this.b;
                a66 a66Var = z56Var.H;
                n56 n56Var = a66Var.O1;
                if (n56Var != null && n56Var.getAdapter() != null) {
                    a66Var.O1.getClass();
                    int U = RecyclerView.U(z56Var);
                    if (U >= 0) {
                        a66Var.M1.t(a66Var.O1.W(z56Var), U);
                    }
                }
                cn.g3(this);
                return;
            case 19:
                m76 m76Var = (m76) this.b;
                j76 j76Var = m76Var.y;
                if (m76Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = m76Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    gp9 layoutManager = m76Var.L.getLayoutManager();
                    Rect rect = m76Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        m76Var.U = rect;
                    }
                    layoutManager.c(m76Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i3 = (int) (m76Var.s + m76Var.n);
                        i = (i3 - m76Var.U.left) - m76Var.L.getPaddingLeft();
                        float f5 = m76Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((m76Var.c.a.getWidth() + i3) + m76Var.U.right) - (m76Var.L.getWidth() - m76Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i4 = (int) (m76Var.w + m76Var.r);
                        int paddingTop = (i4 - m76Var.U.top) - m76Var.L.getPaddingTop();
                        float f6 = m76Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((m76Var.c.a.getHeight() + i4) + m76Var.U.bottom) - (m76Var.L.getHeight() - m76Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = m76Var.c.a.getWidth();
                        m76Var.L.getWidth();
                        i = j76Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = m76Var.c.a.getHeight();
                        m76Var.L.getHeight();
                        i2 = j76Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        m76Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (m76Var.V == Long.MIN_VALUE) {
                        m76Var.V = currentTimeMillis3;
                    }
                    m76Var.L.scrollBy(i, i2);
                    vp9 vp9Var = m76Var.c;
                    if (vp9Var != null) {
                        m76Var.p(vp9Var);
                    }
                    m76Var.L.removeCallbacks(m76Var.M);
                    RecyclerView recyclerView = m76Var.L;
                    WeakHashMap weakHashMap = m4d.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 20:
                jb4 jb4Var = ((ft8) this.b).w0;
                if (jb4Var instanceof d6c) {
                    ((d6c) jb4Var).getEditText();
                    return;
                }
                return;
            case 21:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (cn.r2(true)) {
                        if (g41.a) {
                            tk4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            h58.n(hwc.w0).Y();
                        } catch (Exception e2) {
                            tk4.g(e2, true);
                        }
                    } else if (g41.a) {
                        tk4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 22:
                vf6 vf6Var = (vf6) this.b;
                vf6Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = vf6Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 23:
                synchronized (((px7) this.b).a) {
                    obj = ((px7) this.b).f;
                    ((px7) this.b).f = px7.k;
                }
                ((px7) this.b).i(obj);
                return;
            case 24:
                ((xn6) this.b).c();
                return;
            case 25:
                rt6 rt6Var = (rt6) this.b;
                if (rt6Var.h == this) {
                    rt6Var.n();
                    cn.h3(rt6Var.h, 1000L);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                l87 l87Var = (l87) this.b;
                l87Var.i(true);
                l87Var.Y.requestLayout();
                l87Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new vr(l87Var, (byte) 4));
                return;
            case 28:
                l87 l87Var2 = ((j87) this.b).b;
                if (l87Var2.g0 != null) {
                    l87Var2.g0 = null;
                    if (l87Var2.w0) {
                        l87Var2.q(l87Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            default:
                gj7 gj7Var = (gj7) this.b;
                ValueAnimator valueAnimator = gj7Var.h;
                if (valueAnimator == null || valueAnimator.isRunning()) {
                    return;
                }
                gj7Var.h.start();
                return;
        }
    }

    public /* synthetic */ z04(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
