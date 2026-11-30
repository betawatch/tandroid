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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xw0 extends Dialog implements ap7, ey0 {
    public static final HashSet b1 = new HashSet();
    public static final noa c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public wr0 D0;
    public final pw0 E;
    public boolean E0;
    public final vw0 F;
    public yx0 F0;
    public final kqb G;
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
    public wqb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public gv5 P0;
    public final Paint Q;
    public lp0 Q0;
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
    public final uw0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public cw Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public xp0 c0;
    public hsa d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final ww0 f;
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
    public final tw0 n0;
    public final yp0 o0;
    public w21 p0;
    public kp0 q0;
    public int r;
    public final FrameLayout r0;
    public final zx0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final e18 u0;
    public final wv0 v0;
    public final vx0 w;
    public int w0;
    public final ow0 x;
    public d2d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        noa noaVar = new noa(new rm0((byte) 8), new rm0((byte) 9));
        noaVar.c = 100.0f;
        c1 = noaVar;
        d1 = 0;
    }

    public xw0(Context context, kqb kqbVar) {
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
        this.v0 = new wv0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = kqbVar;
        int w0 = pqb.w0(null, pqb.zj, false);
        this.b = w0;
        this.a = w0;
        ow0 ow0Var = new ow0(b, context, this);
        this.x = ow0Var;
        ow0Var.setAllowFullSizeSwipe(true);
        ow0Var.setShouldWaitWebViewScroll(true);
        int i = pqb.d6;
        pw0 pw0Var = new pw0(this, context, kqbVar, pqb.v0(i, kqbVar), (byte) 0);
        this.E = pw0Var;
        pw0Var.setOnVerifiedAge(this.M0);
        pw0Var.setDelegate(new sw0(this, context, kqbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(gl.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = pqb.v0(i, kqbVar);
        int v0 = pqb.v0(pqb.a7, kqbVar);
        this.T = v0;
        gl.p3(this, v0, false, null);
        ww0 ww0Var = new ww0(this, context);
        this.f = ww0Var;
        ww0Var.setDelegate(new yv0(this, b));
        FrameLayout.LayoutParams e = que.e(-1, -1, 49);
        this.y = e;
        ww0Var.addView(ow0Var, e);
        tw0 tw0Var = new tw0(this, getContext(), kqbVar);
        this.n0 = tw0Var;
        tw0Var.setOnButtonClickListener(new zv0(this, b));
        tw0Var.setOnResizeListener(new wv0(this, (byte) 3));
        ww0Var.addView(tw0Var, que.e(-1, -2, 81));
        yp0 yp0Var = new yp0(getContext());
        this.o0 = yp0Var;
        yp0Var.setAlpha(0.0f);
        byte b3 = 8;
        yp0Var.setVisibility(8);
        boolean z = !ce7.s1(this.I).l4.N1.f && kha.o() >= 2;
        this.g0 = z;
        yp0Var.setParentRenderNode(z ? ow0Var.getRenderNode() : null);
        ww0Var.addView(yp0Var, que.e(-1, -1, ep7.D1));
        yp0Var.setOnCloseClickListener(new wv0(this, (byte) 4));
        yp0Var.setOnCollapseClickListener(new wv0(this, (byte) 5));
        yp0Var.setOnMenuClickListener(new wv0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = que.e(-1, ep7.d3, 55);
        this.s0 = e2;
        ww0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        uw0 uw0Var = new uw0(context, kqbVar);
        this.Y = uw0Var;
        uw0Var.setBackgroundColor(0);
        uw0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        uw0Var.setActionBarMenuOnItemClick(new hw0(this, b2));
        uw0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = que.e(-1, -2, 49);
        this.Z = e3;
        ww0Var.addView(uw0Var, e3);
        vw0 vw0Var = new vw0(context, kqbVar);
        this.F = vw0Var;
        ww0Var.addView(vw0Var, que.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        pw0Var.setWebViewProgressListener(new gw(this, b2));
        ow0Var.addView(pw0Var, que.c(-1.0f, -1));
        ow0Var.setScrollListener(new wv0(this, (byte) 7));
        ow0Var.setScrollEndListener(new wv0(this, b3));
        ow0Var.setDelegate(new xv0(this));
        ow0Var.setIsKeyboardVisible(new xv0(this));
        e18 e18Var = new e18(context);
        this.u0 = e18Var;
        ww0Var.addView(e18Var, que.c(-1.0f, -1));
        setContentView(ww0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        zx0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            byte b4 = 2;
            fv0 fv0Var = new fv0(ww0Var, b4);
            wv0 wv0Var = new wv0(this, b4);
            O.J.add(fv0Var);
            O.K.add(wv0Var);
            this.w = new vx0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = ot6.d0(i).b.bots;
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
        String a0 = sc6.a0(null, null, 2131752975, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = sc6.M0(2131752974, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(a0);
        alertDialog$Builder.j(sc6.M0(2131747550, null), new ef(i, j, tL_attachMenuBot, runnable));
        km8.y(null, 2131752562, alertDialog$Builder, null);
    }

    public static JSONObject u(kqb kqbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = pqb.v(-16777216, pqb.v0(pqb.h5, kqbVar));
            hfc hfcVar = new hfc() { // from class: aw0
                @Override // hfc
                public final Object a(Object obj) {
                    int v2 = pqb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", hfcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.d6, kqbVar))));
            int i = pqb.a7;
            jSONObject.put("secondary_bg_color", hfcVar.a(Integer.valueOf(pqb.v0(i, kqbVar))));
            jSONObject.put("text_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.G6, kqbVar))));
            jSONObject.put("hint_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.H6, kqbVar))));
            jSONObject.put("link_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.J6, kqbVar))));
            jSONObject.put("button_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.Fi, kqbVar))));
            jSONObject.put("button_text_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.Ji, kqbVar))));
            jSONObject.put("header_bg_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.s8, kqbVar))));
            jSONObject.put("accent_text_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.q6, kqbVar))));
            jSONObject.put("section_header_text_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.L6, kqbVar))));
            jSONObject.put("subtitle_text_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.z6, kqbVar))));
            jSONObject.put("destructive_text_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.p7, kqbVar))));
            jSONObject.put("section_separator_color", hfcVar.a(Integer.valueOf(pqb.v0(pqb.d7, kqbVar))));
            jSONObject.put("bottom_bar_bg_color", hfcVar.a(Integer.valueOf(pqb.v0(i, kqbVar))));
            return jSONObject;
        } catch (Exception e) {
            yc4.g(e, true);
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
            duration.setInterpolator(t43.f);
            this.U0.addUpdateListener(new uv0(this, color, i, b));
            this.U0.addListener(new cn(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        cw cwVar = this.Z0;
        if (cwVar != null) {
            cwVar.b(gl.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            ow0 ow0Var = this.x;
            if (ow0Var != null) {
                ow0Var.setFullSize(p());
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
        this.g0 = z3 && !ce7.s1(this.I).l4.N1.f && kha.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        yp0 yp0Var = this.o0;
        if (yp0Var != null) {
            oz ozVar = yp0Var.b0;
            gl.r(ozVar);
            yp0Var.N = z;
            if (!z2) {
                yp0Var.O.f(z, true);
            }
            yp0Var.invalidate();
            if (z) {
                gl.e3(ozVar, 2500L);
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
        if (!gl.P1() || gl.E || gl.O1()) {
            f = 0.0f;
        } else {
            int i = gl.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -gl.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -gl.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + gl.m) - gl.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + gl.m;
        ow0 ow0Var = this.x;
        hsa hsaVar = ow0Var.w;
        if (hsaVar != null) {
            hsaVar.d();
        }
        hsa hsaVar2 = ow0Var.H;
        if (hsaVar2 != null) {
            hsaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        ow0 ow0Var2 = this.x;
        if (z) {
            ow0Var2.setTopActionBarOffsetY(-gl.M(24.0f));
        } else {
            ow0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - gl.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(gl.S1(f3, f4, this.i0));
        this.x.setTranslationX(gl.S1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(gl.S1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new kw0(this, z, f3, f4, f6, f));
        this.W0.addListener(new lw0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(t43.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        tw0 tw0Var = this.n0;
        Paint paint = tw0Var.a;
        tw0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t43.f);
            duration.addUpdateListener(new uv0(this, i2, i, b2));
            duration.addListener(new mw0(this, i2, i, b));
            duration.start();
        } else {
            tw0Var.d.a(i, true);
            this.T = i;
            h();
        }
        gl.p3(this, this.T, false, null);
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
        this.T0.addUpdateListener(new vv0(this, (byte) 0));
        this.T0.setInterpolator(t43.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = pqb.G6;
            kqb kqbVar = this.G;
            int v0 = pqb.v0(i, kqbVar);
            uw0 uw0Var = this.Y;
            uw0Var.setTitleColor(v0);
            uw0Var.H(pqb.v0(i, kqbVar), false);
            uw0Var.G(pqb.v0(pqb.u8, kqbVar), false);
            uw0Var.I(pqb.v0(pqb.G8, kqbVar), false);
            uw0Var.J(pqb.v0(pqb.E8, kqbVar), false, false);
            uw0Var.J(pqb.v0(pqb.F8, kqbVar), true, false);
            uw0Var.K(pqb.v0(pqb.I5, kqbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        w21 w21Var;
        boolean z;
        mp0 c = mp0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        lp0 lp0Var = c.f;
        boolean z2 = true;
        if (lp0Var == null) {
            w21 w21Var2 = this.p0;
            if (w21Var2 != null) {
                w21Var2.b();
                this.p0 = null;
            }
        } else if ((!lp0Var.c() || lp0Var.l) && !lp0Var.k) {
            kp0 kp0Var = this.q0;
            if (kp0Var != null) {
                this.Q0 = lp0Var;
                if (kp0Var.g(lp0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != lp0Var && (w21Var = this.p0) != null) {
                w21Var.b();
                this.p0 = null;
            }
            w21 w21Var3 = this.p0;
            if (w21Var3 == null || !w21Var3.m) {
                this.Q0 = lp0Var;
                kp0 kp0Var2 = new kp0(getContext(), this.G);
                this.q0 = kp0Var2;
                w21 f = w21.f(this.r0, kp0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(lp0Var)) {
                this.p0 = null;
            }
            lp0Var.k = false;
            lp0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            lp0 lp0Var2 = (lp0) entry.getKey();
            a8Var.setText(lp0Var2.c);
            if (lp0Var2.c()) {
                Pair b = lp0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    a8Var.setSubtext(gl.j0(((Long) obj).longValue(), false, false) + " / " + gl.j0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(gl.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                a8Var.setSubtext(gl.j0(lp0Var2.g, false, false));
            }
            if (lp0Var2.c()) {
                a8Var.setRightIcon(R.drawable.msg_close);
                a8Var.b.setPadding(0, 0, gl.M(32.0f), 0);
            } else if (lp0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, lp0Var2, (byte) 25));
        }
        xp0 xp0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((lp0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (xp0Var.e != z) {
            xp0Var.e = z;
            xp0Var.invalidateSelf();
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
            if (((lp0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        kp0 kp0Var = this.q0;
        if (kp0Var == null) {
            return;
        }
        if (this.f0) {
            kp0Var.setArrow(gl.V1(this.h0, gl.M(24.0f), gl.M(26.0f)));
        } else if (this.c > 0.5f) {
            kp0Var.setArrow(gl.M(24.0f));
        } else {
            kp0Var.setArrow(-1);
        }
    }

    public final void I() {
        yp0 yp0Var = this.o0;
        Rect rect = this.n;
        yp0Var.setInsets(rect);
        boolean z = this.f0;
        pw0 pw0Var = this.E;
        ww0 ww0Var = this.f;
        tw0 tw0Var = this.n0;
        if (z) {
            int i = (tw0Var == null || tw0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (tw0Var != null && tw0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = gl.M(46.0f);
            pw0Var.N(rect2, false);
            pw0Var.M(M, false);
            ww0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            pw0Var.N(new Rect(0, 0, 0, 0), false);
            pw0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            zx0 zx0Var = this.s;
            ww0Var.setPadding(i2, 0, i3, Math.max(i4, (zx0Var != null ? zx0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = gl.M(24.0f);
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
        ow0 ow0Var = this.x;
        if (!z3) {
            ow0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                ow0Var.setTopActionBarOffsetY(-gl.M(24.0f));
            } else {
                ow0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + gl.m) - gl.M(24.0f));
            }
            ow0Var.setSwipeOffsetAnimationDisallowed(false);
            ow0Var.c();
            ow0Var.invalidate();
            ow0Var.requestLayout();
        }
        if (ow0Var != null) {
            ow0Var.setFullSize(p());
        }
        tw0Var.requestLayout();
        ww0Var.requestLayout();
        yp0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !gl.P1() && en2.h(pqb.w0(null, pqb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            ww0 ww0Var = this.f;
            int systemUiVisibility = ww0Var.getSystemUiVisibility();
            ww0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        nv0 webView;
        pw0 pw0Var = this.E;
        if (pw0Var == null || (webView = pw0Var.getWebView()) == null) {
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
            ww0 ww0Var = this.f;
            if (z) {
                attributes.flags |= i;
                tw0 tw0Var = this.n0;
                if ((tw0Var == null || tw0Var.getTotalHeight() <= 0) && !ww0Var.h0) {
                    ww0Var.setSystemUiVisibility(ww0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            ww0Var.setSystemUiVisibility(ww0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // ey0
    public final void a(boolean z) {
        m(false);
    }

    @Override // ey0
    public final yx0 c() {
        yx0 yx0Var = new yx0();
        yx0Var.q = this.S;
        yx0Var.p = this.w0;
        yx0Var.n = this.W;
        yx0Var.o = this.X;
        yx0Var.r = this.R.getColor();
        yx0Var.a = this.x0;
        pw0 pw0Var = this.E;
        yx0Var.t = pw0Var != null && pw0Var.O;
        yx0Var.D = pqb.I.o();
        yx0Var.x = pw0Var != null ? pw0Var.getUrlLoaded() : null;
        yx0Var.e = pw0Var != null && pw0Var.u0;
        yx0Var.f = pw0Var != null ? pw0Var.getTrustedOrigin() : null;
        ow0 ow0Var = this.x;
        yx0Var.j = (ow0Var != null && ow0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        yx0Var.z = this.f0;
        yx0Var.A = this.g0;
        Boolean bool = this.B0;
        yx0Var.B = bool == null ? this.A0 : bool.booleanValue();
        yx0Var.k = ow0Var != null ? ow0Var.getOffsetY() : Float.MAX_VALUE;
        yx0Var.C = this.C0;
        yx0Var.u = this.y0;
        yx0Var.y = this.t0;
        yx0Var.v = this.d0;
        yx0Var.l = ow0Var == null || ow0Var.N;
        yx0Var.w = this.n0.e;
        yx0Var.s = this.T;
        wr0 wr0Var = this.D0;
        if (wr0Var != null) {
            wr0Var.b();
        }
        yx0Var.K = this.D0;
        nv0 webView = pw0Var != null ? pw0Var.getWebView() : null;
        if (webView != null) {
            pw0Var.J();
            yx0Var.b = webView;
            yx0Var.d = pw0Var.getBotProxy();
            yx0Var.g = webView.getWidth();
            yx0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        yx0Var.G = z;
        if (z) {
            yx0Var.H = this.Y0;
        }
        yx0Var.L = this.E0;
        this.F0 = yx0Var;
        return yx0Var;
    }

    @Override // ey0
    public final fy0 d() {
        return this.f;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != ep7.q4) {
            if (i == ep7.M3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(pqb.v0(pqb.d6, this.G), ep7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // ey0
    public final int e(int i) {
        return en2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = pqb.I.o();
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

    public final void h() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        ww0 ww0Var = this.f;
        if (ww0Var != null) {
            ww0Var.invalidate();
        }
    }

    @Override // ey0
    public final boolean i() {
        return false;
    }

    public final void j() {
        if (this.Z0 == null) {
            cw cwVar = new cw(getContext());
            this.Z0 = cwVar;
            this.x.addView(cwVar, que.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new bw0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            gl.U3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // ey0
    public final boolean k(tx0 tx0Var) {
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
        gl.r(this.v0);
        ep7.f(this.I).n(this, ep7.z1);
        ep7.f(this.I).n(this, ep7.M3);
        ep7.e().n(this, ep7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            hsa hsaVar = this.d;
            if (hsaVar != null) {
                hsaVar.m.i = 0.0d;
                hsaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            tw0 tw0Var = this.n0;
            if (tw0Var != null) {
                tw0Var.animate().translationY(tw0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(t43.h).start();
            }
            this.E.f();
            ow0 ow0Var = this.x;
            int height = ow0Var.getHeight() + (tw0Var != null ? tw0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            ow0Var.e(this.f.Q() + height + rect.top + rect.bottom + (p() ? gl.M(200.0f) : 0), true, new wv0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? gl.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        d2d d2dVar = this.x0;
        return d2dVar != null && d2dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            hsa hsaVar = new hsa(this, c1);
            isa isaVar = new isa();
            isaVar.b(1200.0f);
            isaVar.a(1.0f);
            hsaVar.m = isaVar;
            this.d = hsaVar;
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
        tw0 tw0Var;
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
        ww0 ww0Var = this.f;
        ww0Var.setFitsSystemWindows(true);
        ww0Var.setSystemUiVisibility(1792);
        ww0Var.setOnApplyWindowInsetsListener(new ew0(this, (byte) 0));
        if (!this.f0 || ((tw0Var = this.n0) != null && tw0Var.getTotalHeight() > 0)) {
            ww0Var.setSystemUiVisibility(ww0Var.getSystemUiVisibility() & (-3));
        } else {
            ww0Var.setSystemUiVisibility(ww0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            gl.j3(this, en2.h(this.T) >= 0.7210000157356262d);
        }
        ep7.e().b(this, ep7.q4);
        ep7.f(this.I).b(this, ep7.M3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        hsa hsaVar = this.d;
        if (hsaVar != null) {
            hsaVar.d();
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
        f5d f5dVar = i5d.h(view, windowInsets).a;
        lr5 f = f5dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        lr5 f2 = f5dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = gl.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = gl.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = f5dVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= gl.M(20.0f)) {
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

    @Override // ey0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            yc4.g(e, true);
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
                ot6 d0 = ot6.d0(this.I);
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
                    tL_topPeer.rating = Math.exp(max2 / d0.getMessagesController().S2) + tL_topPeer.rating;
                    Collections.sort(d0.m1, new am6((byte) 5));
                    if (d0.m1.size() > 20) {
                        me4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.c(new gs6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(ep7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            gl.e3(this.v0, max);
            ow0 ow0Var = this.x;
            if (ow0Var != null) {
                ow0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (gl.L1(getContext())) {
            E(true);
            ww0 ww0Var = this.f;
            ww0Var.setAlpha(0.0f);
            ww0Var.addOnLayoutChangeListener(new jw0(this, (byte) 0));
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
            gl.e2(n());
        } else {
            gl.L3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User X1 = ce7.s1(this.I).X1(Long.valueOf(this.J));
        String m = X1 != null ? uv2.m(0, X1.first_name, X1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = m;
        hdVar.U = sc6.M0(2131752890, null);
        alertDialog$Builder.j(sc6.M0(2131752889, null), new xv0(this));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        hdVar.show();
        ((TextView) hdVar.c(-1)).setTextColor(pqb.v0(pqb.q7, this.G));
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
        TLRPC.User X1 = ce7.s1(this.I).X1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = ot6.d0(this.I).b.bots;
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
        gv5 gv5Var = this.P0;
        if (gv5Var != null) {
            gv5Var.v();
        }
        gv5 J = gv5.J(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = J;
        ArrayList arrayList3 = mp0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            gv5 M = J.M();
            M.b(R.drawable.msg_arrow_back, sc6.M0(2131753741, null), new xn1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                lp0 lp0Var = (lp0) obj;
                String str = lp0Var.c;
                jc jcVar = new jc(b2);
                kqb kqbVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    a8 a8Var = new a8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    a8Var.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                    a8Var.setText(str);
                    a8Var.setSubtext("");
                    Integer num2 = M.u0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.v0 == null) {
                        a8Var.c(pqb.E8, pqb.F8);
                        num = M.w0;
                        if (num == null) {
                            a8Var.setSelectorColor(num.intValue());
                        } else {
                            a8Var.h(0.12f, pqb.E8);
                        }
                        a8Var.setOnClickListener(new sn1(M, jcVar));
                        i3 = M.d0;
                        if (i3 <= 0) {
                            a8Var.setMinimumWidth(gl.M(i3));
                            M.r(a8Var, que.o(M.d0, -2));
                        } else {
                            M.r(a8Var, que.o(-1, -2));
                        }
                    } else {
                        intValue = pqb.v0(pqb.E8, kqbVar);
                    }
                    Integer num3 = M.v0;
                    a8Var.d(intValue, num3 != null ? num3.intValue() : pqb.v0(pqb.F8, kqbVar));
                    num = M.w0;
                    if (num == null) {
                    }
                    a8Var.setOnClickListener(new sn1(M, jcVar));
                    i3 = M.d0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(lp0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            M.d0 = gl.M(180.0f);
            J.b(R.drawable.menu_download_round, sc6.M0(2131753079, null), new b10(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, sc6.M0(2131752885, null), new wv0(this, (byte) 9), this.M0 == null && !o);
        J.l(R.drawable.msg_settings, sc6.M0(2131752870, null), new wv0(this, (byte) 10), this.M0 == null && this.d0);
        J.b(R.drawable.msg_retry, sc6.M0(2131752884, null), new odc((byte) 5, this, o), false);
        J.l(R.drawable.msg_home, sc6.M0(2131754383, null), new wv0(this, (byte) 11), this.M0 == null && X1 != null && X1.bot_has_main_app);
        J.l(R.drawable.menu_intro, sc6.M0(2131752867, null), new wv0(this, (byte) 12), this.M0 == null && !o);
        J.l(R.drawable.msg_report, sc6.M0(2131752883, null), new wv0(this, (byte) 13), this.M0 == null && !o);
        J.l(R.drawable.msg_delete, sc6.M0(2131752888, null), new wv0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != pqb.w0(null, pqb.d6, false)) {
            int i6 = gl.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = gl.B(i6) >= 0.721f ? -16777216 : i;
            int p1 = pqb.p1(0.85f, i7);
            int p12 = pqb.p1(0.1f, i7);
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

    public final void x(e eVar, d2d d2dVar) {
        TLRPC.User X1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        uw0 uw0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        TLRPC.InputPeer n1;
        TLRPC.InputPeer j1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = d2dVar;
        int i = d2dVar.a;
        this.I = i;
        this.K = d2dVar.b;
        this.J = d2dVar.c;
        this.M = d2dVar.h;
        this.N = d2dVar.i;
        String str = d2dVar.e;
        this.O = str;
        boolean z3 = d2dVar.g == 6;
        if (z3) {
            X1 = null;
            charSequence = str;
        } else {
            X1 = ce7.s1(i).X1(Long.valueOf(this.J));
            charSequence = cec.r(X1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(gl.M(20.0f));
            charSequence = yv3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        uw0 uw0Var2 = this.Y;
        uw0Var2.setTitle(charSequence);
        TLRPC.UserFull Y1 = z3 ? null : ce7.s1(this.I).Y1(this.J);
        kqb kqbVar = this.G;
        byte b2 = 2;
        if ((X1 != null && X1.verified) || (Y1 != null && (user = Y1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            nrb.x(uw0Var2.getTitleTextView(), this.N0, pqb.Fi, kqbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(ep7.d4);
            uw0Var2.getTitleTextView().setDrawablePadding(gl.M(2.0f));
            uw0Var2.getTitleTextView().i(new ih5(this, b2));
        }
        yp0 yp0Var = this.o0;
        if (yp0Var != null) {
            String r = z3 ? d2dVar.e : cec.r(X1);
            boolean z4 = X1 != null && X1.verified;
            b = 2;
            yp0Var.U = new enb(r, 13.0f, gl.o());
            if (z4) {
                yp0Var.V = yp0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                yp0Var.W = yp0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                yp0Var.V = null;
                yp0Var.W = null;
            }
        } else {
            b = 2;
        }
        r6 u = uw0Var2.u();
        u.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = ot6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        uw0 uw0Var3 = uw0Var2;
        while (true) {
            if (i2 >= size) {
                r6Var = u;
                uw0Var = uw0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            r6Var = u;
            uw0Var = uw0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            u = r6Var;
            uw0Var3 = uw0Var;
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
                ce7.s1(this.I).f3(X1, 0, true, new zv0(this, true ? 1 : 0));
            }
            if (d2dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            r6Var2 = r6Var;
        }
        xp0 xp0Var = new xp0(getContext());
        this.c0 = xp0Var;
        r7 d = r6Var2.d(0, xp0Var);
        this.b0 = d;
        d.setOnClickListener(new bw0(this, (byte) 1));
        uw0Var.setActionBarMenuOnItemClick(new hw0(this, (byte) 0));
        JSONObject u2 = u(kqbVar, false);
        pw0 pw0Var = this.E;
        pw0Var.setBotUser(X1);
        if (!z3) {
            pw0Var.p(this.I, this.J);
            TLRPC.User user2 = d2dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                ot6.d0(this.I);
                if (!ot6.B0(ot6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = ce7.s1(this.I).X1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        tc4.H(this.I);
                        if (!tc4.K(user2.photo.photo_small, null, true, true).exists()) {
                            ot6.d0(this.I).n1(io5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (d2dVar.q != null) {
            s();
            return;
        }
        int i3 = d2dVar.g;
        int i4 = ep7.z1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = ce7.s1(this.I).j1(this.K);
                tL_messages_requestWebView.bot = ce7.s1(this.I).o1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = d2dVar.o;
                tL_messages_requestWebView.fullscreen = d2dVar.p;
                String str2 = d2dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    eaa.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = ce7.s1(this.I).j1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = ce7.s1(this.I).j1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u2.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new tv0(this, b3));
                ep7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (d2dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = ce7.s1(this.I).o1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (d2dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = d2dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = d2dVar.p;
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u2.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(d2dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = d2dVar.f;
                }
                if (!TextUtils.isEmpty(d2dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = d2dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new tv0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = ce7.s1(this.I).o1(this.J);
                tL_messages_requestWebView2.peer = ce7.s1(this.I).j1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = d2dVar.o;
                tL_messages_requestWebView2.fullscreen = d2dVar.p;
                tL_messages_requestWebView2.url = d2dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u2.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new tv0(this, b));
                ep7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = d2dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = d2dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar;
                    n1 = cv1Var.h() != null ? ce7.n1(cv1Var.h()) : ce7.l1(cv1Var.e);
                } else {
                    n1 = ce7.n1(d2dVar.m);
                }
                tL_messages_requestAppWebView.peer = n1;
                tL_messages_requestAppWebView.compact = d2dVar.o;
                tL_messages_requestAppWebView.fullscreen = d2dVar.p;
                if (!TextUtils.isEmpty(d2dVar.l)) {
                    tL_messages_requestAppWebView.start_param = d2dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u2.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new tv0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = ce7.s1(this.I).o1(d2dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof cv1) {
                    cv1 cv1Var2 = (cv1) eVar;
                    j1 = cv1Var2.h() != null ? ce7.n1(cv1Var2.h()) : ce7.l1(cv1Var2.e);
                } else {
                    j1 = ce7.s1(this.I).j1(d2dVar.b);
                }
                tL_messages_requestMainWebView.peer = j1;
                tL_messages_requestMainWebView.compact = d2dVar.o;
                tL_messages_requestMainWebView.fullscreen = d2dVar.p;
                if (!TextUtils.isEmpty(d2dVar.l)) {
                    tL_messages_requestMainWebView.start_param = d2dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u2.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new tv0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = d2dVar.d;
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u2.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new hc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    pw0Var.q(this.I, d2dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        pqb.a(0.35f, -0.1f, i);
        final sv0 sv0Var = new sv0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = sv0Var.a;
        kqb kqbVar = this.G;
        sv0Var.c(sparseIntArray, i3, kqbVar);
        this.W = z;
        this.U = en2.h(i) < 0.7210000157356262d;
        sv0Var.c(sv0Var.b, this.W ? i : 0, kqbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(t43.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: cw0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = en2.f(floatValue, i2, i);
                    xw0 xw0Var = xw0.this;
                    xw0Var.S = f;
                    xw0Var.h();
                    ww0 ww0Var = xw0Var.f;
                    ww0Var.invalidate();
                    uw0 uw0Var = xw0Var.Y;
                    uw0Var.setBackgroundColor(xw0Var.S);
                    sv0 sv0Var2 = sv0Var;
                    sv0Var2.b(uw0Var, floatValue);
                    xw0Var.a = sv0Var2.a(pqb.zj);
                    ww0Var.invalidate();
                }
            });
            duration.addListener(new nw0(this, i2, i, sv0Var));
            duration.start();
        } else {
            this.S = i;
            h();
            ww0 ww0Var = this.f;
            ww0Var.invalidate();
            int i4 = this.S;
            uw0 uw0Var = this.Y;
            uw0Var.setBackgroundColor(i4);
            sv0Var.b(uw0Var, 1.0f);
            this.a = sv0Var.a(pqb.zj);
            ww0Var.invalidate();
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
            gl.e2(n());
        } else {
            gl.L3(n());
        }
    }

    @Override // ey0
    public final void b(boolean z) {
    }
}
