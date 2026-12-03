// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class vx0 extends Dialog implements as7, cz0 {
    public static final HashSet b1 = new HashSet();
    public static final rra c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public vs0 D0;
    public final nx0 E;
    public boolean E0;
    public final tx0 F;
    public wy0 F0;
    public final stb G;
    public boolean G0;
    public boolean H;
    public boolean H0;
    public int I;
    public float I0;
    public long J;
    public boolean J0;
    public long K;
    public boolean K0;
    public long L;
    public int L0;
    public int M;
    public dub M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public dy5 P0;
    public final Paint Q;
    public jq0 Q0;
    public final Paint R;
    public boolean R0;
    public int S;
    public float S0;
    public int T;
    public ValueAnimator T0;
    public boolean U;
    public ValueAnimator U0;
    public final Paint V;
    public boolean V0;
    public boolean W;
    public ValueAnimator W0;
    public boolean X;
    public boolean X0;
    public final sx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public pw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public vq0 c0;
    public nva d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final ux0 f;
    public boolean f0;
    public boolean g0;
    public final Rect h;
    public float h0;
    public float i0;
    public boolean j0;
    public int k0;
    public int l0;
    public Activity m0;
    public final Rect n;
    public final rx0 n0;
    public final wq0 o0;
    public u31 p0;
    public iq0 q0;
    public int r;
    public final FrameLayout r0;
    public final xy0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final e48 u0;
    public final uw0 v0;
    public final ty0 w;
    public int w0;
    public final mx0 x;
    public x5d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        rra rraVar = new rra(new pn0((byte) 8), new pn0((byte) 9));
        rraVar.c = 100.0f;
        c1 = rraVar;
        d1 = 0;
    }

    public vx0(Context context, stb stbVar) {
        super(context, R.style.TransparentDialog);
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        byte b = 0;
        this.r = 0;
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.P = paint;
        Paint paint2 = new Paint();
        this.Q = paint2;
        this.R = new Paint(1);
        this.V = new Paint(1);
        this.v0 = new uw0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = stbVar;
        int w0 = wtb.w0(null, wtb.zj, false);
        this.b = w0;
        this.a = w0;
        mx0 mx0Var = new mx0(b, context, this);
        this.x = mx0Var;
        mx0Var.setAllowFullSizeSwipe(true);
        mx0Var.setShouldWaitWebViewScroll(true);
        int i = wtb.d6;
        nx0 nx0Var = new nx0(this, context, stbVar, wtb.v0(i, stbVar), (byte) 0);
        this.E = nx0Var;
        nx0Var.setOnVerifiedAge(this.M0);
        nx0Var.setDelegate(new qx0(this, context, stbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pl.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = wtb.v0(i, stbVar);
        int v0 = wtb.v0(wtb.a7, stbVar);
        this.T = v0;
        pl.q3(this, v0, false, null);
        ux0 ux0Var = new ux0(this, context);
        this.f = ux0Var;
        ux0Var.setDelegate(new ww0(this, b));
        FrameLayout.LayoutParams e = sye.e(-1, -1, 49);
        this.y = e;
        ux0Var.addView(mx0Var, e);
        rx0 rx0Var = new rx0(this, getContext(), stbVar);
        this.n0 = rx0Var;
        rx0Var.setOnButtonClickListener(new xw0(this, b));
        rx0Var.setOnResizeListener(new uw0(this, (byte) 3));
        ux0Var.addView(rx0Var, sye.e(-1, -2, 81));
        wq0 wq0Var = new wq0(getContext());
        this.o0 = wq0Var;
        wq0Var.setAlpha(0.0f);
        byte b3 = 8;
        wq0Var.setVisibility(8);
        boolean z = !ah7.s1(this.I).n4.P1.f && mka.o() >= 2;
        this.g0 = z;
        wq0Var.setParentRenderNode(z ? mx0Var.getRenderNode() : null);
        ux0Var.addView(wq0Var, sye.e(-1, -1, es7.D1));
        wq0Var.setOnCloseClickListener(new uw0(this, (byte) 4));
        wq0Var.setOnCollapseClickListener(new uw0(this, (byte) 5));
        wq0Var.setOnMenuClickListener(new uw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = sye.e(-1, es7.d3, 55);
        this.s0 = e2;
        ux0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        sx0 sx0Var = new sx0(context, stbVar);
        this.Y = sx0Var;
        sx0Var.setBackgroundColor(0);
        sx0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        sx0Var.setActionBarMenuOnItemClick(new fx0(this, b2));
        sx0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = sye.e(-1, -2, 49);
        this.Z = e3;
        ux0Var.addView(sx0Var, e3);
        tx0 tx0Var = new tx0(context, stbVar);
        this.F = tx0Var;
        ux0Var.addView(tx0Var, sye.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        nx0Var.setWebViewProgressListener(new tw(this, b2));
        mx0Var.addView(nx0Var, sye.c(-1.0f, -1));
        mx0Var.setScrollListener(new uw0(this, (byte) 7));
        mx0Var.setScrollEndListener(new uw0(this, b3));
        mx0Var.setDelegate(new vw0(this));
        mx0Var.setIsKeyboardVisible(new vw0(this));
        e48 e48Var = new e48(context);
        this.u0 = e48Var;
        ux0Var.addView(e48Var, sye.c(-1.0f, -1));
        setContentView(ux0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        xy0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            ts0 ts0Var = new ts0(ux0Var, (byte) 4);
            uw0 uw0Var = new uw0(this, (byte) 2);
            O.J.add(ts0Var);
            O.K.add(uw0Var);
            this.w = new ty0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            TLRPC.TL_attachMenuBot tL_attachMenuBot3 = tL_attachMenuBot2;
            if (tL_attachMenuBot3.bot_id == j) {
                tL_attachMenuBot = tL_attachMenuBot3;
                break;
            }
        }
        if (tL_attachMenuBot == null) {
            return;
        }
        String a0 = qf6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = qf6.M0(2131752974, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = pl.U2(a0);
        alertDialog$Builder.j(qf6.M0(2131747545, null), new of(i, j, tL_attachMenuBot, runnable));
        op8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(stb stbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = wtb.v(-16777216, wtb.v0(wtb.h5, stbVar));
            ric ricVar = new ric() { // from class: yw0
                @Override // ric
                public final Object a(Object obj) {
                    int v2 = wtb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", ricVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.d6, stbVar))));
            int i = wtb.a7;
            jSONObject.put("secondary_bg_color", ricVar.a(Integer.valueOf(wtb.v0(i, stbVar))));
            jSONObject.put("text_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.G6, stbVar))));
            jSONObject.put("hint_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.H6, stbVar))));
            jSONObject.put("link_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.J6, stbVar))));
            jSONObject.put("button_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.Fi, stbVar))));
            jSONObject.put("button_text_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.Ji, stbVar))));
            jSONObject.put("header_bg_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.s8, stbVar))));
            jSONObject.put("accent_text_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.q6, stbVar))));
            jSONObject.put("section_header_text_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.L6, stbVar))));
            jSONObject.put("subtitle_text_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.z6, stbVar))));
            jSONObject.put("destructive_text_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.p7, stbVar))));
            jSONObject.put("section_separator_color", ricVar.a(Integer.valueOf(wtb.v0(wtb.d7, stbVar))));
            jSONObject.put("bottom_bar_bg_color", ricVar.a(Integer.valueOf(wtb.v0(i, stbVar))));
            return jSONObject;
        } catch (Exception e) {
            ve4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.R;
        int color = paint.getColor();
        char c = 1;
        this.X = true;
        ValueAnimator valueAnimator = this.U0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        byte b = 0;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.U0 = duration;
            duration.setInterpolator(k63.f);
            this.U0.addUpdateListener(new sw0(this, color, i, b));
            this.U0.addListener(new qn(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        pw pwVar = this.Z0;
        if (pwVar != null) {
            pwVar.b(pl.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            mx0 mx0Var = this.x;
            if (mx0Var != null) {
                mx0Var.setFullSize(p());
            }
        }
    }

    public final void C(boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        float f3;
        int currentActionBarHeight;
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        this.g0 = z3 && !ah7.s1(this.I).n4.P1.f && mka.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        wq0 wq0Var = this.o0;
        if (wq0Var != null) {
            f00 f00Var = wq0Var.b0;
            pl.r(f00Var);
            wq0Var.N = z;
            if (!z2) {
                wq0Var.O.f(z, true);
            }
            wq0Var.invalidate();
            if (z) {
                pl.f3(f00Var, 2500L);
            }
            this.o0.setParentRenderNode(this.g0 ? this.x.getRenderNode() : null);
        }
        this.k0 = this.x.getWidth();
        this.l0 = this.x.getHeight();
        this.V0 = false;
        if (!z2) {
            this.j0 = false;
            this.h0 = z ? 1.0f : 0.0f;
            this.i0 = 0.0f;
            I();
            L();
            this.Y.setVisibility(z ? 8 : 0);
            this.Y.setAlpha(1.0f - this.h0);
            this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
            this.n0.setTranslationX(0.0f);
            this.o0.setAlpha(this.h0);
            this.E.setViewPortHeightOffset(0.0f);
            this.E.l(true, true);
            H();
            return;
        }
        I();
        L();
        H();
        if (!pl.Q1() || pl.E || pl.P1()) {
            f = 0.0f;
        } else {
            int i = pl.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -pl.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -pl.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + pl.m) - pl.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + pl.m;
        mx0 mx0Var = this.x;
        nva nvaVar = mx0Var.w;
        if (nvaVar != null) {
            nvaVar.d();
        }
        nva nvaVar2 = mx0Var.H;
        if (nvaVar2 != null) {
            nvaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        mx0 mx0Var2 = this.x;
        if (z) {
            mx0Var2.setTopActionBarOffsetY(-pl.M(24.0f));
        } else {
            mx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - pl.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(pl.T1(f3, f4, this.i0));
        this.x.setTranslationX(pl.T1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(pl.T1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new ix0(this, z, f3, f4, f6, f));
        this.W0.addListener(new jx0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(k63.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        rx0 rx0Var = this.n0;
        Paint paint = rx0Var.a;
        rx0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(k63.f);
            duration.addUpdateListener(new sw0(this, i2, i, b2));
            duration.addListener(new kx0(this, i2, i, b));
            duration.start();
        } else {
            rx0Var.d.a(i, true);
            this.T = i;
            i();
        }
        pl.q3(this, this.T, false, null);
    }

    public final void E(boolean z) {
        ValueAnimator valueAnimator = this.T0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (Math.abs(this.S0 - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.S0, z ? 1.0f : 0.0f);
        this.T0 = ofFloat;
        ofFloat.addListener(new y7((byte) 8, (Object) this, z));
        this.T0.addUpdateListener(new tw0(this, (byte) 0));
        this.T0.setInterpolator(k63.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = wtb.G6;
            stb stbVar = this.G;
            int v0 = wtb.v0(i, stbVar);
            sx0 sx0Var = this.Y;
            sx0Var.setTitleColor(v0);
            sx0Var.L(wtb.v0(i, stbVar), false);
            sx0Var.K(wtb.v0(wtb.u8, stbVar), false);
            sx0Var.M(wtb.v0(wtb.G8, stbVar), false);
            sx0Var.N(wtb.v0(wtb.E8, stbVar), false, false);
            sx0Var.N(wtb.v0(wtb.F8, stbVar), true, false);
            sx0Var.O(wtb.v0(wtb.I5, stbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        u31 u31Var;
        boolean z;
        kq0 c = kq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        jq0 jq0Var = c.f;
        boolean z2 = true;
        if (jq0Var == null) {
            u31 u31Var2 = this.p0;
            if (u31Var2 != null) {
                u31Var2.b();
                this.p0 = null;
            }
        } else if ((!jq0Var.c() || jq0Var.l) && !jq0Var.k) {
            iq0 iq0Var = this.q0;
            if (iq0Var != null) {
                this.Q0 = jq0Var;
                if (iq0Var.g(jq0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != jq0Var && (u31Var = this.p0) != null) {
                u31Var.b();
                this.p0 = null;
            }
            u31 u31Var3 = this.p0;
            if (u31Var3 == null || !u31Var3.m) {
                this.Q0 = jq0Var;
                iq0 iq0Var2 = new iq0(getContext(), this.G);
                this.q0 = iq0Var2;
                u31 f = u31.f(this.r0, iq0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(jq0Var)) {
                this.p0 = null;
            }
            jq0Var.k = false;
            jq0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            jq0 jq0Var2 = (jq0) entry.getKey();
            a8Var.setText(jq0Var2.c);
            if (jq0Var2.c()) {
                Pair b = jq0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    a8Var.setSubtext(pl.j0(((Long) obj).longValue(), false, false) + " / " + pl.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(pl.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                a8Var.setSubtext(pl.j0(jq0Var2.g, false, false));
            }
            if (jq0Var2.c()) {
                a8Var.setRightIcon(R.drawable.msg_close);
                a8Var.b.setPadding(0, 0, pl.M(32.0f), 0);
            } else if (jq0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, jq0Var2, (byte) 25));
        }
        vq0 vq0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((jq0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (vq0Var.e != z) {
            vq0Var.e = z;
            vq0Var.invalidateSelf();
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size2) {
                z2 = false;
                break;
            }
            Object obj3 = arrayList.get(i2);
            i2++;
            if (((jq0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        iq0 iq0Var = this.q0;
        if (iq0Var == null) {
            return;
        }
        if (this.f0) {
            iq0Var.setArrow(pl.W1(this.h0, pl.M(24.0f), pl.M(26.0f)));
        } else if (this.c > 0.5f) {
            iq0Var.setArrow(pl.M(24.0f));
        } else {
            iq0Var.setArrow(-1);
        }
    }

    public final void I() {
        wq0 wq0Var = this.o0;
        Rect rect = this.n;
        wq0Var.setInsets(rect);
        boolean z = this.f0;
        nx0 nx0Var = this.E;
        ux0 ux0Var = this.f;
        rx0 rx0Var = this.n0;
        if (z) {
            int i = (rx0Var == null || rx0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (rx0Var != null && rx0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = pl.M(46.0f);
            nx0Var.N(rect2, false);
            nx0Var.M(M, false);
            ux0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            nx0Var.N(new Rect(0, 0, 0, 0), false);
            nx0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            xy0 xy0Var = this.s;
            ux0Var.setPadding(i2, 0, i3, Math.max(i4, (xy0Var != null ? xy0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = pl.M(24.0f);
        boolean z2 = this.f0;
        int i5 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams = this.Z;
        layoutParams.leftMargin = i5;
        layoutParams.rightMargin = 0;
        int i6 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams2 = this.s0;
        layoutParams2.leftMargin = i6;
        layoutParams2.rightMargin = !z2 ? 0 : rect.right;
        boolean z3 = this.j0;
        mx0 mx0Var = this.x;
        if (!z3) {
            mx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                mx0Var.setTopActionBarOffsetY(-pl.M(24.0f));
            } else {
                mx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + pl.m) - pl.M(24.0f));
            }
            mx0Var.setSwipeOffsetAnimationDisallowed(false);
            mx0Var.c();
            mx0Var.invalidate();
            mx0Var.requestLayout();
        }
        if (mx0Var != null) {
            mx0Var.setFullSize(p());
        }
        rx0Var.requestLayout();
        ux0Var.requestLayout();
        wq0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !pl.Q1() && mo2.h(wtb.w0(null, wtb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            ux0 ux0Var = this.f;
            int systemUiVisibility = ux0Var.getSystemUiVisibility();
            ux0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        lw0 webView;
        nx0 nx0Var = this.E;
        if (nx0Var == null || (webView = nx0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.R.getColor());
    }

    public final void L() {
        try {
            Window window = getWindow();
            if (window == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = Build.VERSION.SDK_INT <= 28 ? 1024 : 512;
            boolean z = this.f0;
            ux0 ux0Var = this.f;
            if (z) {
                attributes.flags |= i;
                rx0 rx0Var = this.n0;
                if ((rx0Var == null || rx0Var.getTotalHeight() <= 0) && !ux0Var.r0) {
                    ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // cz0
    public final void a(boolean z) {
        m(false);
    }

    @Override // cz0
    public final wy0 c() {
        wy0 wy0Var = new wy0();
        wy0Var.q = this.S;
        wy0Var.p = this.w0;
        wy0Var.n = this.W;
        wy0Var.o = this.X;
        wy0Var.r = this.R.getColor();
        wy0Var.a = this.x0;
        nx0 nx0Var = this.E;
        wy0Var.t = nx0Var != null && nx0Var.O;
        wy0Var.D = wtb.I.o();
        wy0Var.x = nx0Var != null ? nx0Var.getUrlLoaded() : null;
        wy0Var.e = nx0Var != null && nx0Var.u0;
        wy0Var.f = nx0Var != null ? nx0Var.getTrustedOrigin() : null;
        mx0 mx0Var = this.x;
        wy0Var.j = (mx0Var != null && mx0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        wy0Var.z = this.f0;
        wy0Var.A = this.g0;
        Boolean bool = this.B0;
        wy0Var.B = bool == null ? this.A0 : bool.booleanValue();
        wy0Var.k = mx0Var != null ? mx0Var.getOffsetY() : Float.MAX_VALUE;
        wy0Var.C = this.C0;
        wy0Var.u = this.y0;
        wy0Var.y = this.t0;
        wy0Var.v = this.d0;
        wy0Var.l = mx0Var == null || mx0Var.N;
        wy0Var.w = this.n0.e;
        wy0Var.s = this.T;
        vs0 vs0Var = this.D0;
        if (vs0Var != null) {
            vs0Var.b();
        }
        wy0Var.K = this.D0;
        lw0 webView = nx0Var != null ? nx0Var.getWebView() : null;
        if (webView != null) {
            nx0Var.J();
            wy0Var.b = webView;
            wy0Var.d = nx0Var.getBotProxy();
            wy0Var.g = webView.getWidth();
            wy0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        wy0Var.G = z;
        if (z) {
            wy0Var.H = this.Y0;
        }
        wy0Var.L = this.E0;
        this.F0 = wy0Var;
        return wy0Var;
    }

    @Override // cz0
    public final dz0 d() {
        return this.f;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != es7.q4) {
            if (i == es7.L3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(wtb.v0(wtb.d6, this.G), es7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // cz0
    public final int e(int i) {
        return mo2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = wtb.I.o();
            int i = botappsettings.flags;
            boolean z2 = ((o ? 4 : 2) & i) != 0;
            if ((i & (o ? 16 : 8)) != 0) {
                y((o ? botappsettings.header_dark_color : botappsettings.header_color) | (-16777216), true, z);
            }
            if (z2) {
                A((o ? botappsettings.background_dark_color : botappsettings.background_color) | (-16777216), z);
                D((o ? botappsettings.background_dark_color : botappsettings.background_color) | (-16777216), z);
            }
        }
    }

    @Override // cz0
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        ux0 ux0Var = this.f;
        if (ux0Var != null) {
            ux0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            pw pwVar = new pw(getContext());
            this.Z0 = pwVar;
            this.x.addView(pwVar, sye.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new zw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            pl.V3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // cz0
    public final boolean k(ry0 ry0Var) {
        return false;
    }

    public final void m(boolean z) {
        LaunchActivity launchActivity;
        if (this.e0) {
            return;
        }
        byte b = 0;
        if (this.M0 != null) {
            z = false;
        }
        this.e0 = true;
        E(false);
        pl.r(this.v0);
        es7.f(this.I).n(this, es7.z1);
        es7.f(this.I).n(this, es7.L3);
        es7.e().n(this, es7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            nva nvaVar = this.d;
            if (nvaVar != null) {
                nvaVar.m.i = 0.0d;
                nvaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            rx0 rx0Var = this.n0;
            if (rx0Var != null) {
                rx0Var.animate().translationY(rx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(k63.h).start();
            }
            this.E.f();
            mx0 mx0Var = this.x;
            int height = mx0Var.getHeight() + (rx0Var != null ? rx0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            mx0Var.e(this.f.R() + height + rect.top + rect.bottom + (p() ? pl.M(200.0f) : 0), true, new uw0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? pl.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        x5d x5dVar = this.x0;
        return x5dVar != null && x5dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            nva nvaVar = new nva(this, c1);
            ova ovaVar = new ova();
            ovaVar.b(1200.0f);
            ovaVar.a(1.0f);
            nvaVar.m = ovaVar;
            this.d = nvaVar;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.u0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else {
            if (this.E.A()) {
                return;
            }
            m(true);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        rx0 rx0Var;
        super.onCreate(bundle);
        Window window = getWindow();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            window.addFlags(-2147483392);
        } else {
            window.addFlags(-2147417856);
        }
        window.setWindowAnimations(R.style.DialogNoAnimation);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.gravity = 51;
        attributes.dimAmount = 0.0f;
        int i2 = attributes.flags;
        int i3 = i2 & (-3);
        attributes.flags = i3;
        attributes.softInputMode = 16;
        attributes.height = -1;
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        if (this.f0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        ux0 ux0Var = this.f;
        ux0Var.setFitsSystemWindows(true);
        ux0Var.setSystemUiVisibility(1792);
        ux0Var.setOnApplyWindowInsetsListener(new cx0(this, (byte) 0));
        if (!this.f0 || ((rx0Var = this.n0) != null && rx0Var.getTotalHeight() > 0)) {
            ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() & (-3));
        } else {
            ux0Var.setSystemUiVisibility(ux0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            pl.k3(this, mo2.h(this.T) >= 0.7210000157356262d);
        }
        es7.e().b(this, es7.q4);
        es7.f(this.I).b(this, es7.L3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        nva nvaVar = this.d;
        if (nvaVar != null) {
            nvaVar.d();
            this.d = null;
        }
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.add(this.u0);
        }
    }

    @Override // android.app.Dialog
    public final void onStop() {
        super.onStop();
        Context context = getContext();
        if ((context instanceof ContextWrapper) && !(context instanceof LaunchActivity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        if (context instanceof LaunchActivity) {
            ((LaunchActivity) context).A0.remove(this.u0);
        }
    }

    public final boolean p() {
        if (this.f0) {
            return true;
        }
        Boolean bool = this.B0;
        return bool == null ? this.A0 : bool.booleanValue();
    }

    public final /* synthetic */ void q() {
        if (this.R0) {
            return;
        }
        super.dismiss();
        this.R0 = true;
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        a9d a9dVar = d9d.h(view, windowInsets).a;
        gu5 f = a9dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        gu5 f2 = a9dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = pl.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = pl.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = a9dVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= pl.M(20.0f)) {
            this.r = 0;
        } else {
            this.r = i3;
        }
        I();
        if (i < 30) {
            return windowInsets.consumeSystemWindowInsets();
        }
        windowInsets2 = WindowInsets.CONSUMED;
        return windowInsets2;
    }

    @Override // cz0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            ve4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        if (this.x0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.x0.r));
            TLRPC.TL_topPeer tL_topPeer = null;
            this.B0 = null;
            TLObject tLObject = this.x0.q;
            if (tLObject instanceof TLRPC.TL_webViewResultUrl) {
                TLRPC.TL_webViewResultUrl tL_webViewResultUrl = (TLRPC.TL_webViewResultUrl) tLObject;
                this.L = tL_webViewResultUrl.query_id;
                str = tL_webViewResultUrl.url;
                z = tL_webViewResultUrl.same_origin;
                this.B0 = Boolean.valueOf(tL_webViewResultUrl.fullsize);
                boolean z2 = this.G0;
                if (!z2) {
                    C(tL_webViewResultUrl.fullscreen, !z2, this.g0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.L = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.G0) {
                iw6 d0 = iw6.d0(this.I);
                long j = this.x0.c;
                TLRPC.User X1 = d0.getMessagesController().X1(Long.valueOf(j));
                if (X1 != null && X1.bot) {
                    int max2 = d0.getUserConfig().H != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - d0.getUserConfig().H) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= d0.m1.size()) {
                            break;
                        }
                        TLRPC.TL_topPeer tL_topPeer2 = (TLRPC.TL_topPeer) d0.m1.get(i);
                        if (tL_topPeer2.peer.user_id == j) {
                            tL_topPeer = tL_topPeer2;
                            break;
                        }
                        i++;
                    }
                    if (tL_topPeer == null) {
                        tL_topPeer = new TLRPC.TL_topPeer();
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        tL_topPeer.peer = tL_peerUser;
                        tL_peerUser.user_id = j;
                        d0.m1.add(tL_topPeer);
                    }
                    tL_topPeer.rating = Math.exp(max2 / d0.getMessagesController().U2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new ed6((byte) 5));
                    if (d0.m1.size() > 20) {
                        en4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.b(new av6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(es7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            pl.f3(this.v0, max);
            mx0 mx0Var = this.x;
            if (mx0Var != null) {
                mx0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pl.M1(getContext())) {
            E(true);
            ux0 ux0Var = this.f;
            ux0Var.setAlpha(0.0f);
            ux0Var.addOnLayoutChangeListener(new hx0(this, (byte) 0));
            super.show();
            this.R0 = false;
            b1.add(this);
        }
    }

    public final void t(boolean z) {
        if (this.E0 == z) {
            return;
        }
        this.E0 = z;
        if (this.a1) {
            int i = d1;
            if (z) {
                d1 = i + 1;
            } else {
                d1 = i - 1;
            }
        }
        if (d1 > 0) {
            pl.f2(n());
        } else {
            pl.M3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = ah7.s1(this.I).X1(Long.valueOf(this.J));
        String m = X1 != null ? jx2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = m;
        qdVar.U = qf6.M0(2131752890, null);
        alertDialog$Builder.j(qf6.M0(2131752889, null), new vw0(this));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
        qdVar.show();
        ((TextView) qdVar.c(-1)).setTextColor(wtb.v0(wtb.q7, this.G));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w() {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        int i;
        ArrayList arrayList;
        int i2;
        int intValue;
        Integer num;
        int i3;
        boolean o = o();
        TLRPC.User X1 = ah7.s1(this.I).X1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = iw6.d0(this.I).b.bots;
        int size = arrayList2.size();
        byte b = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList2.get(i4);
            i4++;
            tL_attachMenuBot = tL_attachMenuBot2;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
        }
        dy5 dy5Var = this.P0;
        if (dy5Var != null) {
            dy5Var.v();
        }
        dy5 J = dy5.J(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = J;
        ArrayList arrayList3 = kq0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            dy5 M = J.M();
            M.b(R.drawable.msg_arrow_back, qf6.M0(2131753741, null), new jo1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                jq0 jq0Var = (jq0) obj;
                String str = jq0Var.c;
                sc scVar = new sc(b2);
                stb stbVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    a8 a8Var = new a8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    a8Var.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                    a8Var.setText(str);
                    a8Var.setSubtext("");
                    Integer num2 = M.u0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.v0 == null) {
                        a8Var.c(wtb.E8, wtb.F8);
                        num = M.w0;
                        if (num == null) {
                            a8Var.setSelectorColor(num.intValue());
                        } else {
                            a8Var.h(0.12f, wtb.E8);
                        }
                        a8Var.setOnClickListener(new yo1(M, scVar));
                        i3 = M.d0;
                        if (i3 <= 0) {
                            a8Var.setMinimumWidth(pl.M(i3));
                            M.r(a8Var, sye.o(M.d0, -2));
                        } else {
                            M.r(a8Var, sye.o(-1, -2));
                        }
                    } else {
                        intValue = wtb.v0(wtb.E8, stbVar);
                    }
                    Integer num3 = M.v0;
                    a8Var.d(intValue, num3 != null ? num3.intValue() : wtb.v0(wtb.F8, stbVar));
                    num = M.w0;
                    if (num == null) {
                    }
                    a8Var.setOnClickListener(new yo1(M, scVar));
                    i3 = M.d0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(jq0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.d0 = pl.M(180.0f);
            J.b(R.drawable.menu_download_round, qf6.M0(2131753079, null), new a20(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, qf6.M0(2131752885, null), new uw0(this, (byte) 9), this.M0 == null && !o);
        J.l(R.drawable.msg_settings, qf6.M0(2131752870, null), new uw0(this, (byte) 10), this.M0 == null && this.d0);
        J.b(R.drawable.msg_retry, qf6.M0(2131752884, null), new xgc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, qf6.M0(2131754383, null), new uw0(this, (byte) 11), this.M0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, qf6.M0(2131752867, null), new uw0(this, (byte) 12), this.M0 == null && !o);
        J.l(R.drawable.msg_report, qf6.M0(2131752883, null), new uw0(this, (byte) 13), this.M0 == null && !o);
        J.l(R.drawable.msg_delete, qf6.M0(2131752888, null), new uw0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != wtb.w0(null, wtb.d6, false)) {
            int i6 = pl.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = pl.B(i6) >= 0.721f ? -16777216 : i;
            int p1 = wtb.p1(0.85f, i7);
            int p12 = wtb.p1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof a8) {
                    a8 a8Var2 = (a8) z;
                    a8Var2.d(i7, p1);
                    a8Var2.setSelectorColor(p12);
                }
            }
        }
        J.Y(5);
        J.d0(-this.n.right, 0.0f);
        J.f0 = true;
        J.t = false;
        J.s = (short) 0;
        J.c0();
    }

    public final void x(e eVar, x5d x5dVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        sx0 sx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = x5dVar;
        int i = x5dVar.a;
        this.I = i;
        this.K = x5dVar.b;
        this.J = x5dVar.c;
        this.M = x5dVar.h;
        this.N = x5dVar.i;
        String str = x5dVar.e;
        this.O = str;
        boolean z3 = x5dVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = ah7.s1(i).X1(Long.valueOf(this.J));
            charSequence = mhc.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pl.M(20.0f));
            charSequence = tx3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        sx0 sx0Var2 = this.Y;
        sx0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : ah7.s1(this.I).Y1(this.J);
        stb stbVar = this.G;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            uub.x(sx0Var2.getTitleTextView(), this.N0, wtb.Fi, stbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(es7.d4);
            sx0Var2.getTitleTextView().setDrawablePadding(pl.M(2.0f));
            sx0Var2.getTitleTextView().i(new fk5(this, b2));
        }
        wq0 wq0Var = this.o0;
        if (wq0Var != null) {
            String r = z3 ? x5dVar.e : mhc.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            wq0Var.U = new nqb(r, 13.0f, pl.o());
            if (z4) {
                wq0Var.V = wq0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                wq0Var.W = wq0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                wq0Var.V = null;
                wq0Var.W = null;
            }
        } else {
            b = 2;
        }
        r6 w = sx0Var2.w();
        w.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iw6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        sx0 sx0Var3 = sx0Var2;
        while (true) {
            if (i2 >= size) {
                r6Var = w;
                sx0Var = sx0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            r6Var = w;
            sx0Var = sx0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            w = r6Var;
            sx0Var3 = sx0Var;
        }
        if (!this.G0 && !z3) {
            if (Y1 != null) {
                TL_bots.BotInfo botInfo = Y1.bot_info;
                if (botInfo == null || (botappsettings = botInfo.app_settings) == null) {
                    z = false;
                } else {
                    z = false;
                    g(botappsettings, false);
                }
                z2 = true;
            } else {
                z = false;
                z2 = true;
                ah7.s1(this.I).f3(X1, 0, true, new xw0(this, true ? 1 : 0));
            }
            if (x5dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            r6Var2 = r6Var;
        }
        vq0 vq0Var = new vq0(getContext());
        this.c0 = vq0Var;
        r7 d = r6Var2.d(0, vq0Var);
        this.b0 = d;
        d.setOnClickListener(new zw0(this, (byte) 1));
        sx0Var.setActionBarMenuOnItemClick(new fx0(this, (byte) 0));
        JSONObject u = u(stbVar, false);
        nx0 nx0Var = this.E;
        nx0Var.setBotUser(X1);
        if (!z3) {
            nx0Var.p(this.I, this.J);
            TLRPC.User user2 = x5dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                iw6.d0(this.I);
                if (!iw6.B0(iw6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = ah7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        qe4.H(this.I);
                        if (!qe4.L(user2.photo.photo_small, null, true, true).exists()) {
                            iw6.d0(this.I).n1(er5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (x5dVar.q != null) {
            s();
            return;
        }
        int i3 = x5dVar.g;
        int i4 = es7.z1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = ah7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = ah7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = x5dVar.o;
                tL_messages_requestWebView.fullscreen = x5dVar.p;
                String str2 = x5dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    dda.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = ah7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = ah7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new rw0(this, b3));
                es7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (x5dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = ah7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (x5dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = x5dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = x5dVar.p;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(x5dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = x5dVar.f;
                }
                if (!TextUtils.isEmpty(x5dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = x5dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new rw0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = ah7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = ah7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = x5dVar.o;
                tL_messages_requestWebView2.fullscreen = x5dVar.p;
                tL_messages_requestWebView2.url = x5dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new rw0(this, b));
                es7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = x5dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = x5dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof cw1) {
                    cw1 cw1Var = (cw1) eVar;
                    n1 = cw1Var.i() != null ? ah7.n1(cw1Var.i()) : ah7.l1(cw1Var.e);
                } else {
                    n1 = ah7.n1(x5dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = x5dVar.o;
                tL_messages_requestAppWebView.fullscreen = x5dVar.p;
                if (!TextUtils.isEmpty(x5dVar.l)) {
                    tL_messages_requestAppWebView.start_param = x5dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new rw0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = ah7.s1(this.I).o1(x5dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof cw1) {
                    cw1 cw1Var2 = (cw1) eVar;
                    j1 = cw1Var2.i() != null ? ah7.n1(cw1Var2.i()) : ah7.l1(cw1Var2.e);
                } else {
                    j1 = ah7.s1(this.I).j1(x5dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = x5dVar.o;
                tL_messages_requestMainWebView.fullscreen = x5dVar.p;
                if (!TextUtils.isEmpty(x5dVar.l)) {
                    tL_messages_requestMainWebView.start_param = x5dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new rw0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = x5dVar.d;
                if (u != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new qc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    nx0Var.q(this.I, x5dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        wtb.a(0.35f, -0.1f, i);
        final qw0 qw0Var = new qw0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = qw0Var.a;
        stb stbVar = this.G;
        qw0Var.c(sparseIntArray, i3, stbVar);
        this.W = z;
        this.U = mo2.h(i) < 0.7210000157356262d;
        qw0Var.c(qw0Var.b, this.W ? i : 0, stbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(k63.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ax0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = mo2.f(floatValue, i2, i);
                    vx0 vx0Var = vx0.this;
                    vx0Var.S = f;
                    vx0Var.i();
                    ux0 ux0Var = vx0Var.f;
                    ux0Var.invalidate();
                    sx0 sx0Var = vx0Var.Y;
                    sx0Var.setBackgroundColor(vx0Var.S);
                    qw0 qw0Var2 = qw0Var;
                    qw0Var2.b(sx0Var, floatValue);
                    vx0Var.a = qw0Var2.a(wtb.zj);
                    ux0Var.invalidate();
                }
            });
            duration.addListener(new lx0(this, i2, i, qw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            ux0 ux0Var = this.f;
            ux0Var.invalidate();
            int i4 = this.S;
            sx0 sx0Var = this.Y;
            sx0Var.setBackgroundColor(i4);
            qw0Var.b(sx0Var, 1.0f);
            this.a = qw0Var.a(wtb.zj);
            ux0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.a1 == z) {
            return;
        }
        this.a1 = z;
        boolean z2 = this.E0;
        if (z) {
            if (z2) {
                d1++;
            }
        } else if (z2) {
            d1--;
        }
        if (d1 > 0) {
            pl.f2(n());
        } else {
            pl.M3(n());
        }
    }

    @Override // cz0
    public final void b(boolean z) {
    }
}
