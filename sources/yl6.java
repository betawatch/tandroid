// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class yl6 implements uv7, pq, jv7, n3a, ya1, d57, ib9, tpa, bu5, bd9, hq2, l33, g53, e40, k0a, xi8 {
    public static yl6 d;
    public final /* synthetic */ byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final zxe e = new zxe(1);

    public yl6(byte b) {
        m4f m4fVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT < 26) {
                    this.b = new w4(this);
                    break;
                } else {
                    this.b = new x4(this);
                    break;
                }
            case 26:
                this.b = new ConcurrentHashMap(16);
                break;
            default:
                try {
                    m4fVar = (m4f) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    m4fVar = e;
                }
                m4f[] m4fVarArr = {zxe.b, m4fVar};
                e3f e3fVar = new e3f();
                e3fVar.a = m4fVarArr;
                Charset charset = pye.a;
                this.b = e3fVar;
                break;
        }
    }

    public static yl6 I0() {
        yl6 yl6Var;
        synchronized (c) {
            yl6Var = d;
            if (yl6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                yl6 yl6Var2 = new yl6(handlerThread.getLooper());
                d = yl6Var2;
                yl6Var = yl6Var2;
            }
        }
        return yl6Var;
    }

    public static yl6 J0(int i) {
        Point point = gl.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new yl6(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new yl6(i2, i3, new int[]{i3, i2});
        }
        return (i == 1) == (i2 < i3) ? new yl6(i2, i3, new int[0]) : new yl6(i3, i2, new int[0]);
    }

    public static Task O0(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        nsb.c(1, new dwd(callable, taskCompletionSource, (byte) 18));
        return taskCompletionSource.getTask();
    }

    @Override // e40
    public final void A0(long j, int i, long j2) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new v30((Object) ni2Var, i, j, j2, (byte) 0));
        }
    }

    @Override // xi8
    public final boolean B() {
        sw3 sw3Var = (sw3) this.b;
        return (sw3Var.J1 == sw3Var.h1 && sw3Var.t1 && "inapp".equals(fg7.s1(sw3Var.a).l4.R0.f)) ? false : true;
    }

    @Override // xi8
    public final boolean B0() {
        return false;
    }

    @Override // xi8
    public final boolean C(boolean z, float f, w3a w3aVar) {
        return false;
    }

    @Override // jv7
    public final void C0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        mj0 mj0Var = (mj0) this.b;
        if (charSequence != null) {
            if (mj0Var.S()) {
                mj0Var.X(charSequence);
            }
            xj0 xj0Var = mj0Var.m0;
            cn7 cn7Var = xj0Var.q;
            if (cn7Var == null) {
                cn7Var = new cn7();
                xj0Var.q = cn7Var;
            }
            xj0.f(cn7Var, null);
        }
    }

    @Override // xi8
    public final boolean D() {
        return false;
    }

    @Override // xi8
    public final void E(Rect rect) {
        rect.setEmpty();
    }

    @Override // xi8
    public final View F(LaunchActivity launchActivity) {
        return null;
    }

    public v4 F0(int i) {
        return null;
    }

    @Override // k0a
    public final boolean F1(int i) {
        return i == ((b2a) this.b).e0;
    }

    @Override // k0a
    public final gl6 G0() {
        return null;
    }

    public v4 H0(int i) {
        return null;
    }

    @Override // ya1
    public final boolean I(String str, ra1 ra1Var) {
        return false;
    }

    @Override // e40
    public final void J(qi5 qi5Var) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, qi5Var, (byte) 1));
        }
    }

    @Override // xi8
    public final View L() {
        return ((sw3) this.b).J1;
    }

    public final void L0(uc1 uc1Var, Thread thread, Throwable th) {
        b03 b03Var = (b03) this.b;
        synchronized (b03Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            nke.a();
            try {
                try {
                    xhc.a(((l13) b03Var.e.b).b(new zz2(b03Var, System.currentTimeMillis(), th, thread, uc1Var)));
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    @Override // xi8
    public final boolean M() {
        return false;
    }

    public boolean M0(int i, int i2, Bundle bundle) {
        return false;
    }

    public final JSONObject N0() {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Checking for cached settings...", null);
        }
        try {
            File file = (File) this.b;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(lo2.l(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        lo2.b(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    lo2.b(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", "Settings file does not exist.", null);
                }
                jSONObject = null;
            }
            lo2.b(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            lo2.b(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    @Override // xi8
    public final int O() {
        return 0;
    }

    @Override // g53
    public final void P() {
        ((w43) this.b).e.invalidate();
    }

    @Override // xi8
    public final int R() {
        return ((sw3) this.b).K1;
    }

    @Override // xi8
    public final boolean T() {
        return false;
    }

    @Override // xi8
    public final boolean U() {
        return false;
    }

    @Override // ya1
    public final String V() {
        return ((cw0) this.b).j0;
    }

    @Override // e40
    public final void W() {
        ((FfmpegAudioRenderer) this.b).u();
    }

    @Override // d57
    public final Paint.FontMetricsInt X() {
        return ((dc1) this.b).f.getEditText().getPaint().getFontMetricsInt();
    }

    @Override // xi8
    public final rk8 Y() {
        return null;
    }

    @Override // l33
    public final void a(Object obj) {
        z13 z13Var = (z13) obj;
        z13Var.getClass();
        jb1 jb1Var = (jb1) this.b;
        if (jb1Var.r() instanceof wq7) {
            jb1Var.resumeWith(new bj9(z13Var));
        }
    }

    @Override // k0a
    public final void a2(ArrayList arrayList) {
        b2a b2aVar = (b2a) this.b;
        for (int i = 0; i < arrayList.size(); i++) {
            b2aVar.K.add(((j0a) arrayList.get(i)).a);
        }
        hk3 hk3Var = b2aVar.V;
        if (hk3Var != null) {
            hk3Var.d(b2aVar.E0 > 0, false);
        }
        b2aVar.f();
    }

    @Override // xi8
    public final void b() {
        z3d z3dVar = ((sw3) this.b).i1;
        if (z3dVar == null || !z3dVar.x) {
            return;
        }
        z3dVar.a.f0();
        z3dVar.n();
        z3dVar.g0.d(true, true);
    }

    @Override // xi8
    public final boolean b0() {
        return false;
    }

    @Override // hq2
    public final void c(long j) {
        ((lp2) this.b).presentFragment(ov1.fa(j));
    }

    @Override // tpa
    public final float c0() {
        return m00.d(9.66f, pg0.h(((wj1) this.b).U0), 0);
    }

    @Override // hq2
    public final void close() {
        ((lp2) this.b).finishFragment();
    }

    @Override // xi8
    public final void d0() {
        sw3 sw3Var = (sw3) this.b;
        sw3Var.I1 = null;
        sw3Var.z0();
    }

    @Override // hq2
    public final void e() {
        lp2 lp2Var = (lp2) this.b;
        qm0 qm0Var = lp2Var.a;
        iq2 iq2Var = lp2Var.w;
        qm0Var.a(iq2Var.n && iq2Var.l == 0, true);
        lp2Var.d.g3.O(true);
    }

    @Override // e40
    public final void e0(Exception exc) {
        ald.d("DecoderAudioRenderer", "Audio sink error", exc);
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new t30(ni2Var, exc, (byte) 1));
        }
    }

    @Override // k0a
    public final gl6 e1() {
        return null;
    }

    @Override // e40
    public final void f(int i) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new yd((Object) ni2Var, i, (byte) 4));
        }
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // xi8
    public final boolean g() {
        return false;
    }

    @Override // n3a
    public final CharSequence getContentDescription() {
        switch (this.a) {
            case 10:
                return null;
            default:
                return " ";
        }
    }

    @Override // xi8
    public final long getDuration() {
        return 0L;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        a87 messageObject;
        kg1 kg1Var = (kg1) this.b;
        HashSet hashSet = kg1Var.r0;
        if ((view instanceof rl1) && (messageObject = ((rl1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                kg1Var.Z0(true);
                kg1Var.N0();
                kg1Var.F.f();
                return;
            }
        }
        kg1Var.L0(view, f, f2);
    }

    @Override // tpa
    public final int h0() {
        wj1 wj1Var = (wj1) this.b;
        return wj1Var.V0 + wj1Var.W0;
    }

    @Override // e40
    public final void i(boolean z) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new agc((byte) 3, ni2Var, z));
        }
    }

    @Override // e40
    public final void i0() {
        ((FfmpegAudioRenderer) this.b).b0 = true;
    }

    @Override // n3a
    public final int j0() {
        byte b = this.a;
        return 0;
    }

    @Override // xi8
    public final long k() {
        return 0L;
    }

    @Override // bd9
    public final void k0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).W && (view instanceof mc8)) {
            mc8 mc8Var = (mc8) view;
            mc8Var.y.d(mc8Var);
        }
    }

    @Override // e40
    public final void m(long j) {
        FfmpegAudioRenderer ffmpegAudioRenderer = (FfmpegAudioRenderer) this.b;
        ffmpegAudioRenderer.i0 = true;
        ni2 ni2Var = ffmpegAudioRenderer.K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new ht((Object) ni2Var, j, (byte) 2));
        }
    }

    @Override // xi8
    public final void m0() {
        ((sw3) this.b).A0();
    }

    @Override // n3a
    public final void n(boolean z, float f) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 10:
                jl0.j1 = f;
                vra vraVar = ((jl0) obj).h1;
                vraVar.K();
                vraVar.M();
                break;
            default:
                ptb ptbVar = (ptb) ((oz0) obj);
                int i = (int) (ctb.q * 100.0f);
                int i2 = (int) (f * 100.0f);
                ctb.q = f;
                if (i != i2) {
                    ThemeActivity themeActivity = ptbVar.f.e;
                    db9 db9Var = (db9) themeActivity.b.L(themeActivity.g0);
                    if (db9Var != null) {
                        ((lqb) db9Var.a).setText(ve6.a0("AutoNightBrightnessInfo", null, 2131753779, Integer.valueOf((int) (ctb.q * 100.0f))));
                    }
                    ctb.E(true);
                    break;
                }
                break;
        }
    }

    @Override // xi8
    public final int n0() {
        return ((sw3) this.b).L1;
    }

    @Override // k0a
    public final void o(int i) {
        b2a b2aVar = (b2a) this.b;
        b2aVar.E0--;
        b2aVar.f0 = i;
        if (b2aVar.g0 != i) {
            b2aVar.s.clear();
        }
        if (b2aVar.h0 != i) {
            b2aVar.J.clear();
        }
        b2aVar.O = true;
        hk3 hk3Var = b2aVar.V;
        if (hk3Var != null) {
            hk3Var.d(b2aVar.E0 > 0, true);
        }
        b2aVar.f();
        hk3 hk3Var2 = b2aVar.V;
        if (hk3Var2 != null) {
            hk3Var2.c();
        }
    }

    @Override // xi8
    public final float o0() {
        return 0.0f;
    }

    @Override // ya1
    public final void onDismiss() {
        cw0 cw0Var = (cw0) this.b;
        cw0Var.v("scan_qr_popup_closed", null);
        cw0Var.i0 = false;
    }

    @Override // l33
    public final void onResult(Object obj) {
        h23 h23Var = (h23) obj;
        h23Var.getClass();
        jb1 jb1Var = (jb1) this.b;
        if (jb1Var.r() instanceof wq7) {
            jb1Var.resumeWith(h23Var);
        }
    }

    @Override // xi8
    public final int p() {
        return 0;
    }

    @Override // bd9
    public final void q(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.a0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.Q.i1(true);
    }

    @Override // uv7
    public final e8d q0(View view, e8d e8dVar) {
        boolean z;
        int b;
        int c2;
        boolean z2;
        int d2 = e8dVar.d();
        ap apVar = (ap) this.b;
        Context context = apVar.e;
        int d3 = e8dVar.d();
        ActionBarContextView actionBarContextView = apVar.E;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) apVar.E.getLayoutParams();
            if (apVar.E.isShown()) {
                if (apVar.m0 == null) {
                    apVar.m0 = new Rect();
                    apVar.n0 = new Rect();
                }
                Rect rect = apVar.m0;
                Rect rect2 = apVar.n0;
                rect.set(e8dVar.b(), e8dVar.d(), e8dVar.c(), e8dVar.a());
                ViewGroup viewGroup = apVar.K;
                Method method = ioc.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i = rect.top;
                int i2 = rect.left;
                int i3 = rect.right;
                ViewGroup viewGroup2 = apVar.K;
                WeakHashMap weakHashMap = lmc.a;
                e8d a = emc.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i;
                    marginLayoutParams.leftMargin = i2;
                    marginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || apVar.M != null) {
                    View view2 = apVar.M;
                    if (view2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
                        int i4 = marginLayoutParams2.height;
                        int i5 = marginLayoutParams.topMargin;
                        if (i4 != i5 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i5;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            apVar.M.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view3 = new View(context);
                    apVar.M = view3;
                    view3.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    apVar.K.addView(apVar.M, -1, layoutParams);
                }
                View view4 = apVar.M;
                r7 = view4 != null;
                if (r7 && view4.getVisibility() != 0) {
                    View view5 = apVar.M;
                    view5.setBackgroundColor((view5.getWindowSystemUiVisibility() & TLObject.FLAG_13) != 0 ? context.getColor(R.color.abc_decor_view_status_guard_light) : context.getColor(R.color.abc_decor_view_status_guard));
                }
                if (!apVar.R && r7) {
                    d3 = 0;
                }
                z = r7;
                r7 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                r7 = false;
            }
            if (r7) {
                apVar.E.setLayoutParams(marginLayoutParams);
            }
        }
        View view6 = apVar.M;
        if (view6 != null) {
            view6.setVisibility(z ? 0 : 8);
        }
        return lmc.i(view, d2 != d3 ? e8dVar.f(e8dVar.b(), d3, e8dVar.c(), e8dVar.a()) : e8dVar);
    }

    @Override // tpa
    public final void s(boolean z) {
        Runnable runnable = ((wj1) this.b).S0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // bd9
    public final boolean s0(int i) {
        sr6 M = ((ChatAttachAlertPhotoLayout) this.b).S.M(i);
        return M != null && ChatAttachAlertPhotoLayout.L1.containsKey(Integer.valueOf(M.C));
    }

    @Override // e40
    public final void t(qi5 qi5Var) {
        ni2 ni2Var = ((FfmpegAudioRenderer) this.b).K;
        Handler handler = (Handler) ni2Var.b;
        if (handler != null) {
            handler.post(new w30(ni2Var, qi5Var, (byte) 0));
        }
    }

    @Override // xi8
    public final boolean u() {
        return false;
    }

    @Override // ya1
    public final void v(String str) {
        cw0 cw0Var = (cw0) this.b;
        try {
            cw0Var.Q = System.currentTimeMillis();
            cw0Var.v("qr_text_received", new JSONObject().put("data", str));
        } catch (JSONException e2) {
            ae4.g(e2, true);
        }
    }

    @Override // bd9
    public final boolean w(int i) {
        return ((ChatAttachAlertPhotoLayout) this.b).S.d(i) == 0;
    }

    @Override // n3a
    public final void x() {
        switch (this.a) {
            case 10:
                ((jl0) this.b).h1.M();
                break;
        }
    }

    @Override // e40
    public final void y() {
        ((FfmpegAudioRenderer) this.b).h0 = true;
    }

    @Override // xi8
    public final boolean y0() {
        return true;
    }

    @Override // d57
    public final void z0(int i, int i2, CharSequence charSequence, boolean z) {
        xb1 xb1Var = ((dc1) this.b).f;
        if (xb1Var == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(xb1Var.getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                zw3.l(spannableStringBuilder, xb1Var.getEditText().getPaint().getFontMetricsInt(), false);
            }
            xb1Var.setText(spannableStringBuilder);
            xb1Var.setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    private final void K0() {
    }

    @Override // e40
    public final void A() {
    }

    @Override // xi8
    public final void Q() {
    }

    @Override // xi8
    public final void j() {
    }

    @Override // e40
    public final void v0() {
    }

    @Override // g53
    public final void x0() {
    }

    @Override // xi8
    public final void D0(int i) {
    }

    @Override // d57
    public final void E0(String str) {
    }

    @Override // xi8
    public final void G(View view) {
    }

    @Override // xi8
    public final void K(View view) {
    }

    @Override // xi8
    public final void N(bj8 bj8Var) {
    }

    @Override // xi8
    public final void S(float f) {
    }

    public void Z(int i) {
    }

    @Override // g53
    public final void a0(boolean z) {
    }

    @Override // xi8
    public final void d(long j) {
    }

    @Override // xi8
    public final void g0(View view) {
    }

    @Override // xi8
    public final void l(View view) {
    }

    public void p0(int i) {
    }

    @Override // g53
    public final void r0(boolean z) {
    }

    @Override // ya1
    public final void u0(rl7 rl7Var) {
    }

    @Override // xi8
    public final void r(SurfaceTexture surfaceTexture, Bitmap bitmap) {
    }

    @Override // xi8
    public final void t0(int i, ArrayList arrayList) {
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }

    @Override // d57
    public final void l0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override // xi8
    public final void w0(Canvas canvas, int i, int i2) {
    }

    @Override // d57
    public final void z(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public yl6(Looper looper) {
        this.a = (byte) 0;
        ud9 ud9Var = new ud9(looper);
        Looper.getMainLooper();
        this.b = ud9Var;
    }

    public /* synthetic */ yl6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yl6(ef4 ef4Var) {
        this.a = (byte) 13;
        this.b = new File((File) ef4Var.c, "com.crashlytics.settings.json");
    }

    public yl6(boolean z) {
        this.a = (byte) 6;
        this.b = new AtomicBoolean(z);
    }

    public yl6(int i, int i2, int[] iArr) {
        this.a = (byte) 8;
        mu5[] mu5VarArr = new mu5[(iArr.length / 2) + 1];
        this.b = mu5VarArr;
        mu5 mu5Var = new mu5(i, i2);
        int i3 = 0;
        mu5VarArr[0] = mu5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((mu5[]) this.b)[i4] = new mu5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }
}
