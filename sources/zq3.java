// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Log;
import android.view.WindowManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.telegram.messenger.Intro;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ExternalActionActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ zq3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0225, code lost:
    
        if (r4.f.equals(r4.b.eglGetCurrentSurface(12377)) == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0110, code lost:
    
        if (r10 < 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0132, code lost:
    
        if (r10 > 0) goto L60;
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
                cr3 cr3Var = (cr3) this.b;
                cr3Var.M.clear();
                cr3Var.getNotificationCenter().k(jq7.k5, new Object[0]);
                return;
            case 1:
                mo moVar = (mo) this.b;
                moVar.a(true);
                moVar.invalidateSelf();
                return;
            case 2:
                ls3 ls3Var = (ls3) this.b;
                ls3Var.x = null;
                ls3Var.drawableStateChanged();
                return;
            case 3:
                zu3 zu3Var = (zu3) this.b;
                zq3 zq3Var = zu3Var.S;
                uu3 uu3Var = zu3Var.a;
                if (zu3Var.H || uu3Var == null || !zu3Var.Q || zu3Var.w || pm.D || pm.E || !pm.S1()) {
                    return;
                }
                uu3Var.requestFocus();
                yu3 yu3Var = zu3Var.T;
                if (yu3Var != null) {
                    ((f12) ((mm9) yu3Var).b).v(uu3Var);
                } else {
                    pm.J3(uu3Var);
                }
                pm.r(zq3Var);
                pm.i3(zq3Var, 100L);
                return;
            case 4:
                mi4 mi4Var = (mi4) ((k8) this.b).d;
                if (!mi4Var.b || ((ArrayList) mi4Var.d).isEmpty() || ((AnimatorSet) mi4Var.e).isRunning()) {
                    return;
                }
                try {
                    ((AnimatorSet) mi4Var.e).start();
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 5:
                d24 d24Var = (d24) this.b;
                if (d24Var.F0.s == null) {
                    d24Var.b2 = false;
                    d24Var.Y();
                    return;
                }
                return;
            case 6:
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                String str = ((h14) this.b).w;
                yw3 yw3Var = new yw3(this, str, (byte) 6);
                if (lw3.d(str)) {
                    l0b.J3.c(yhf.w0, str, new aw1(linkedHashSet, yw3Var, (byte) 19));
                    return;
                } else {
                    yw3Var.run();
                    return;
                }
            case 7:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                if (externalActionActivity.x == this) {
                    if (pm.r2(true)) {
                        if (i21.a) {
                            xc4.b("lock app");
                        }
                        externalActionActivity.i();
                    } else if (i21.a) {
                        xc4.b("didn't pass lock check");
                    }
                    externalActionActivity.x = null;
                    return;
                }
                return;
            case 8:
                yg4 yg4Var = (yg4) this.b;
                if (yg4Var.T) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f2 = (elapsedRealtime / 320.0f) + yg4Var.u0;
                    yg4Var.u0 = f2;
                    yg4Var.setAnimationIdicatorProgress(yg4Var.n0.getInterpolation(f2));
                    float f3 = yg4Var.u0;
                    if (f3 > 1.0f) {
                        yg4Var.u0 = 1.0f;
                        f3 = 1.0f;
                    }
                    if (f3 < 1.0f) {
                        pm.h3(yg4Var.A0);
                        return;
                    }
                    yg4Var.T = false;
                    yg4Var.setEnabled(true);
                    tg4 tg4Var = yg4Var.N;
                    if (tg4Var != null) {
                        tg4Var.e(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                oh4 oh4Var = (oh4) this.b;
                if (oh4Var.Q) {
                    oh4Var.f.clear();
                    oh4Var.n.clear();
                    oh4Var.r.clear();
                    z79 z79Var = oh4Var.d;
                    if (z79Var != null) {
                        z79Var.f();
                        return;
                    }
                    return;
                }
                return;
            case 10:
                pi4 pi4Var = (pi4) this.b;
                Context n = pi4Var.n();
                if (n == null) {
                    Log.w("FingerprintFragment", "Not resetting the dialog. Context is null.");
                    return;
                }
                pi4Var.G0.d(1);
                cl0 cl0Var = pi4Var.G0;
                String string = n.getString(R.string.fingerprint_dialog_touch_sensor);
                sk7 sk7Var = cl0Var.y;
                if (sk7Var == null) {
                    sk7Var = new sk7();
                    cl0Var.y = sk7Var;
                }
                cl0.f(sk7Var, string);
                return;
            case 11:
                wm4 wm4Var = (wm4) this.b;
                wm4Var.k();
                wm4Var.j();
                wm4Var.f.setAlpha(1.0f);
                return;
            case 12:
                sp4 sp4Var = (sp4) this.b;
                if (sp4Var.c0 != null) {
                    sp4Var.j();
                    return;
                }
                return;
            case 13:
                ((uq4) this.b).A(true);
                return;
            case 14:
                es4 es4Var = (es4) this.b;
                if (es4Var.J.get()) {
                    es4Var.invalidate();
                    es4Var.L.postDelayed(this, 300L);
                    return;
                }
                return;
            case 15:
                z65 z65Var = (z65) this.b;
                if (z65Var.d && z65Var.e && z65Var.k != null) {
                    if (SystemClock.elapsedRealtime() - z65Var.l >= 30000) {
                        z65Var.f("heartbeat timed out");
                        return;
                    }
                    z65Var.d("sending ping; last pong " + (SystemClock.elapsedRealtime() - z65Var.l) + " ms ago");
                    z65Var.g("{\"operation\":\"ping\",\"id\":\"heartbeat\"}");
                    pm.i3(this, 15000L);
                    return;
                }
                return;
            case 16:
                vb5 vb5Var = (vb5) ((yc3) this.b).c;
                vb5Var.v1.setAnimation(vb5Var.C2);
                vb5Var.E2 = false;
                return;
            case 17:
                vb5 vb5Var2 = (vb5) this.b;
                nka nkaVar = vb5Var2.M1;
                fb5 fb5Var = vb5Var2.N1;
                if (fb5Var == null || vb5Var2.L) {
                    return;
                }
                jc2 jc2Var = vb5Var2.S2;
                int i3 = jc2Var != null ? jc2Var.b.schedule_date : vb5Var2.b4;
                if (i3 != 0) {
                    int currentTime = i3 - ConnectionsManager.getInstance(vb5Var2.m1.a).getCurrentTime();
                    if (currentTime >= 86400) {
                        fb5Var.l(md6.G(Math.round(currentTime / 86400.0f), "Days", new Object[0]), false);
                    } else {
                        fb5Var.l(pm.k0(Math.abs(currentTime)), false);
                        if (currentTime < 0 && nkaVar.getTag() == null) {
                            nkaVar.setTag(1);
                            nkaVar.l(md6.M0(2131742787, null), false);
                        }
                    }
                    vb5Var2.O1.l(md6.W(3, i3, true), false);
                    pm.i3(vb5Var2.n4, 1000L);
                    return;
                }
                return;
            case 18:
                yc5 yc5Var = (yc5) this.b;
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance == null || !sharedInstance.isMicMute()) {
                    return;
                }
                pwb pwbVar = (pwb) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
                if (pwbVar == null || pwbVar.can_self_unmute || !pwbVar.muted || lc2.w(14, sharedInstance.getChat())) {
                    pm.i3(yc5Var.f, 90L);
                    try {
                        yc5Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    yc5Var.c = true;
                    return;
                }
                return;
            case 19:
                gd5 gd5Var = (gd5) this.b;
                if (gd5Var.w) {
                    gd5Var.i(false);
                    pm.i3(this, 250L);
                    return;
                }
                return;
            case 20:
                ha5 ha5Var = (ha5) this.b;
                if (!ha5Var.b || ha5Var.U0.s2 != null) {
                    pm.i3(ha5Var.l0, 3000L);
                    return;
                } else {
                    ha5Var.k0 = false;
                    ha5Var.setUiVisible(false);
                    return;
                }
            case 21:
                qt5 qt5Var = (qt5) this.b;
                try {
                    int v0 = eve.v0(null, eve.X5, false);
                    pt5 pt5Var = qt5Var.M;
                    if (pt5Var == null || qt5Var.fragmentView == null || qt5Var.S == v0) {
                        return;
                    }
                    qt5Var.S = v0;
                    pt5Var.postRunnable(new wz2((Object) pt5Var, v0, (byte) 17));
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 22:
                if (((pt5) this.b).h) {
                    long currentTimeMillis = System.currentTimeMillis();
                    pt5 pt5Var2 = (pt5) this.b;
                    if (pt5Var2.e.equals(pt5Var2.b.eglGetCurrentContext())) {
                        pt5 pt5Var3 = (pt5) this.b;
                        break;
                    }
                    pt5 pt5Var4 = (pt5) this.b;
                    EGL10 egl10 = pt5Var4.b;
                    EGLDisplay eGLDisplay = pt5Var4.c;
                    EGLSurface eGLSurface = pt5Var4.f;
                    if (!egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, pt5Var4.e)) {
                        if (i21.a) {
                            b50.x(((pt5) this.b).b, new StringBuilder("eglMakeCurrent failed "));
                            return;
                        }
                        return;
                    }
                    int min = (int) Math.min(currentTimeMillis - ((pt5) this.b).s, 16L);
                    Intro.setPage(((pt5) this.b).y.L);
                    Intro.setDate((currentTimeMillis - r6.N) / 1000.0f);
                    Intro.onDrawFrame(min);
                    pt5 pt5Var5 = (pt5) this.b;
                    pt5Var5.b.eglSwapBuffers(pt5Var5.c, pt5Var5.f);
                    pt5 pt5Var6 = (pt5) this.b;
                    pt5Var6.s = currentTimeMillis;
                    if (pt5Var6.r == 0.0f) {
                        float[] supportedRefreshRates = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getSupportedRefreshRates();
                        int length = supportedRefreshRates.length;
                        while (i2 < length) {
                            float f4 = supportedRefreshRates[i2];
                            if (f4 > f) {
                                f = f4;
                            }
                            i2++;
                        }
                        ((pt5) this.b).r = f;
                    }
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    pt5 pt5Var7 = (pt5) this.b;
                    pt5Var7.postRunnable(pt5Var7.x, Math.max(((long) (1000.0f / pt5Var7.r)) - currentTimeMillis2, 0L));
                    return;
                }
                return;
            case 23:
                nu5 nu5Var = (nu5) this.b;
                ou5 ou5Var = nu5Var.H;
                eu5 eu5Var = ou5Var.O1;
                if (eu5Var != null && eu5Var.getAdapter() != null) {
                    ou5Var.O1.getClass();
                    int U = RecyclerView.U(nu5Var);
                    if (U >= 0) {
                        ou5Var.M1.t(ou5Var.O1.W(nu5Var), U);
                    }
                }
                pm.h3(this);
                return;
            case 24:
                zv5 zv5Var = (zv5) this.b;
                xv5 xv5Var = zv5Var.y;
                if (zv5Var.c != null) {
                    long currentTimeMillis3 = System.currentTimeMillis();
                    long j = zv5Var.V;
                    long j2 = j != Long.MIN_VALUE ? currentTimeMillis3 - j : 0L;
                    k89 layoutManager = zv5Var.L.getLayoutManager();
                    Rect rect = zv5Var.U;
                    if (rect == null) {
                        rect = new Rect();
                        zv5Var.U = rect;
                    }
                    layoutManager.c(zv5Var.c.a, rect);
                    if (layoutManager.d()) {
                        int i4 = (int) (zv5Var.s + zv5Var.n);
                        i = (i4 - zv5Var.U.left) - zv5Var.L.getPaddingLeft();
                        float f5 = zv5Var.n;
                        if (f5 < 0.0f) {
                        }
                        if (f5 > 0.0f) {
                            i = ((zv5Var.c.a.getWidth() + i4) + zv5Var.U.right) - (zv5Var.L.getWidth() - zv5Var.L.getPaddingRight());
                            break;
                        }
                    }
                    i = 0;
                    if (layoutManager.e()) {
                        int i5 = (int) (zv5Var.w + zv5Var.r);
                        int paddingTop = (i5 - zv5Var.U.top) - zv5Var.L.getPaddingTop();
                        float f6 = zv5Var.r;
                        if (f6 < 0.0f && paddingTop < 0) {
                            i2 = paddingTop;
                        } else if (f6 > 0.0f && (height = ((zv5Var.c.a.getHeight() + i5) + zv5Var.U.bottom) - (zv5Var.L.getHeight() - zv5Var.L.getPaddingBottom())) > 0) {
                            i2 = height;
                        }
                    }
                    if (i != 0) {
                        int width = zv5Var.c.a.getWidth();
                        zv5Var.L.getWidth();
                        i = xv5Var.j(width, i, j2);
                    }
                    if (i2 != 0) {
                        int height2 = zv5Var.c.a.getHeight();
                        zv5Var.L.getHeight();
                        i2 = xv5Var.j(height2, i2, j2);
                    }
                    if (i == 0 && i2 == 0) {
                        zv5Var.V = Long.MIN_VALUE;
                        return;
                    }
                    if (zv5Var.V == Long.MIN_VALUE) {
                        zv5Var.V = currentTimeMillis3;
                    }
                    zv5Var.L.scrollBy(i, i2);
                    z89 z89Var = zv5Var.c;
                    if (z89Var != null) {
                        zv5Var.p(z89Var);
                    }
                    zv5Var.L.removeCallbacks(zv5Var.M);
                    RecyclerView recyclerView = zv5Var.L;
                    WeakHashMap weakHashMap = eqf.a;
                    recyclerView.postOnAnimation(this);
                    return;
                }
                return;
            case 25:
                y34 y34Var = ((ue8) this.b).w0;
                if (y34Var instanceof wse) {
                    ((wse) y34Var).getEditText();
                    return;
                }
                return;
            case 26:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                if (launchActivity.c1 == this) {
                    if (pm.r2(true)) {
                        if (i21.a) {
                            xc4.b("lock app");
                        }
                        launchActivity.L0(true, false, -1, -1, null);
                        try {
                            is7.o(yhf.w0).d0();
                        } catch (Exception e2) {
                            xc4.g(e2, true);
                        }
                    } else if (i21.a) {
                        xc4.b("didn't pass lock check");
                    }
                    launchActivity.c1 = null;
                    return;
                }
                return;
            case 27:
                z36 z36Var = (z36) this.b;
                z36Var.f.animate().setDuration(120L).alpha(0.0f);
                RadialProgressView radialProgressView = z36Var.h;
                radialProgressView.animate().setListener(null).start();
                if (radialProgressView.getVisibility() != 0) {
                    radialProgressView.setVisibility(0);
                    radialProgressView.setAlpha(0.0f);
                }
                radialProgressView.animate().setDuration(120L).alpha(1.0f).start();
                return;
            case 28:
                synchronized (((sk7) this.b).a) {
                    obj = ((sk7) this.b).f;
                    ((sk7) this.b).f = sk7.k;
                }
                ((sk7) this.b).i(obj);
                return;
            default:
                ((yb6) this.b).c();
                return;
        }
    }
}
