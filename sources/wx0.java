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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class wx0 extends Dialog implements kp7, dz0 {
    public static final HashSet b1 = new HashSet();
    public static final voa c1;
    public static int d1;
    public boolean A0;
    public Boolean B0;
    public boolean C0;
    public xs0 D0;
    public final ox0 E;
    public boolean E0;
    public final ux0 F;
    public xy0 F0;
    public final wqb G;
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
    public irb M0;
    public long N;
    public Drawable N0;
    public String O;
    public final HashMap O0;
    public final Paint P;
    public bw5 P0;
    public final Paint Q;
    public lq0 Q0;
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
    public final tx0 Y;
    public String Y0;
    public final FrameLayout.LayoutParams Z;
    public cx Z0;
    public int a;
    public final Drawable a0;
    public boolean a1;
    public int b;
    public r7 b0;
    public float c;
    public xq0 c0;
    public qsa d;
    public boolean d0;
    public Boolean e;
    public boolean e0;
    public final vx0 f;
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
    public final sx0 n0;
    public final yq0 o0;
    public v31 p0;
    public kq0 q0;
    public int r;
    public final FrameLayout r0;
    public final yy0 s;
    public final FrameLayout.LayoutParams s0;
    public boolean t0;
    public final o18 u0;
    public final vw0 v0;
    public final uy0 w;
    public int w0;
    public final nx0 x;
    public n2d x0;
    public final FrameLayout.LayoutParams y;
    public boolean y0;
    public boolean z0;

    static {
        voa voaVar = new voa(new rn0((byte) 8), new rn0((byte) 9));
        voaVar.c = 100.0f;
        c1 = voaVar;
        d1 = 0;
    }

    public wx0(Context context, wqb wqbVar) {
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
        this.v0 = new vw0(this, b2);
        this.w0 = -1;
        this.A0 = false;
        this.B0 = null;
        this.J0 = true;
        this.O0 = new HashMap();
        this.R0 = false;
        this.V0 = true;
        this.a1 = false;
        this.G = wqbVar;
        int w0 = brb.w0(null, brb.zj, false);
        this.b = w0;
        this.a = w0;
        nx0 nx0Var = new nx0(b, context, this);
        this.x = nx0Var;
        nx0Var.setAllowFullSizeSwipe(true);
        nx0Var.setShouldWaitWebViewScroll(true);
        int i = brb.d6;
        ox0 ox0Var = new ox0(this, context, wqbVar, brb.v0(i, wqbVar), (byte) 0);
        this.E = ox0Var;
        ox0Var.setOnVerifiedAge(this.M0);
        ox0Var.setDelegate(new rx0(this, context, wqbVar));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(hm.L(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.S = brb.v0(i, wqbVar);
        int v0 = brb.v0(brb.a7, wqbVar);
        this.T = v0;
        hm.o3(this, v0, false, null);
        vx0 vx0Var = new vx0(this, context);
        this.f = vx0Var;
        vx0Var.setDelegate(new xw0(this, b));
        FrameLayout.LayoutParams e = dve.e(-1, -1, 49);
        this.y = e;
        vx0Var.addView(nx0Var, e);
        sx0 sx0Var = new sx0(this, getContext(), wqbVar);
        this.n0 = sx0Var;
        sx0Var.setOnButtonClickListener(new yw0(this, b));
        sx0Var.setOnResizeListener(new vw0(this, (byte) 3));
        vx0Var.addView(sx0Var, dve.e(-1, -2, 81));
        yq0 yq0Var = new yq0(getContext());
        this.o0 = yq0Var;
        yq0Var.setAlpha(0.0f);
        byte b3 = 8;
        yq0Var.setVisibility(8);
        boolean z = !ye7.t1(this.I).m4.N1.f && rha.o() >= 2;
        this.g0 = z;
        yq0Var.setParentRenderNode(z ? nx0Var.getRenderNode() : null);
        vx0Var.addView(yq0Var, dve.e(-1, -1, op7.D1));
        yq0Var.setOnCloseClickListener(new vw0(this, (byte) 4));
        yq0Var.setOnCollapseClickListener(new vw0(this, (byte) 5));
        yq0Var.setOnMenuClickListener(new vw0(this, (byte) 6));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r0 = frameLayout;
        FrameLayout.LayoutParams e2 = dve.e(-1, op7.d3, 55);
        this.s0 = e2;
        vx0Var.addView(frameLayout, e2);
        this.a0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        tx0 tx0Var = new tx0(context, wqbVar);
        this.Y = tx0Var;
        tx0Var.setBackgroundColor(0);
        tx0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        tx0Var.setActionBarMenuOnItemClick(new gx0(this, b2));
        tx0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = dve.e(-1, -2, 49);
        this.Z = e3;
        vx0Var.addView(tx0Var, e3);
        ux0 ux0Var = new ux0(context, wqbVar);
        this.F = ux0Var;
        vx0Var.addView(ux0Var, dve.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ox0Var.setWebViewProgressListener(new gx(this, b2));
        nx0Var.addView(ox0Var, dve.c(-1.0f, -1));
        nx0Var.setScrollListener(new vw0(this, (byte) 7));
        nx0Var.setScrollEndListener(new vw0(this, b3));
        nx0Var.setDelegate(new ww0(this));
        nx0Var.setIsKeyboardVisible(new ww0(this));
        o18 o18Var = new o18(context);
        this.u0 = o18Var;
        vx0Var.addView(o18Var, dve.c(-1.0f, -1));
        setContentView(vx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.H1;
        yy0 O = launchActivity != null ? launchActivity.O() : null;
        this.s = O;
        if (O != null) {
            vs0 vs0Var = new vs0(vx0Var, (byte) 4);
            vw0 vw0Var = new vw0(this, (byte) 2);
            O.J.add(vs0Var);
            O.K.add(vw0Var);
            this.w = new uy0(O);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(i).b.bots;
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
        String a0 = nd6.a0(null, null, 2131752951, tL_attachMenuBot.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.Q().getContext());
        String M0 = nd6.M0(2131752950, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = hm.S2(a0);
        alertDialog$Builder.j(nd6.M0(2131747526, null), new gg(i, j, tL_attachMenuBot, runnable));
        um8.y(null, 2131752538, alertDialog$Builder, null);
    }

    public static JSONObject u(wqb wqbVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int v = brb.v(-16777216, brb.v0(brb.h5, wqbVar));
            sfc sfcVar = new sfc() { // from class: zw0
                @Override // sfc
                public final Object a(Object obj) {
                    int v2 = brb.v(v, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(v2)), Integer.valueOf(Color.green(v2)), Integer.valueOf(Color.blue(v2))) : Integer.valueOf(v2);
                }
            };
            jSONObject.put("bg_color", sfcVar.a(Integer.valueOf(v)));
            jSONObject.put("section_bg_color", sfcVar.a(Integer.valueOf(brb.v0(brb.d6, wqbVar))));
            int i = brb.a7;
            jSONObject.put("secondary_bg_color", sfcVar.a(Integer.valueOf(brb.v0(i, wqbVar))));
            jSONObject.put("text_color", sfcVar.a(Integer.valueOf(brb.v0(brb.G6, wqbVar))));
            jSONObject.put("hint_color", sfcVar.a(Integer.valueOf(brb.v0(brb.H6, wqbVar))));
            jSONObject.put("link_color", sfcVar.a(Integer.valueOf(brb.v0(brb.J6, wqbVar))));
            jSONObject.put("button_color", sfcVar.a(Integer.valueOf(brb.v0(brb.Fi, wqbVar))));
            jSONObject.put("button_text_color", sfcVar.a(Integer.valueOf(brb.v0(brb.Ji, wqbVar))));
            jSONObject.put("header_bg_color", sfcVar.a(Integer.valueOf(brb.v0(brb.s8, wqbVar))));
            jSONObject.put("accent_text_color", sfcVar.a(Integer.valueOf(brb.v0(brb.q6, wqbVar))));
            jSONObject.put("section_header_text_color", sfcVar.a(Integer.valueOf(brb.v0(brb.L6, wqbVar))));
            jSONObject.put("subtitle_text_color", sfcVar.a(Integer.valueOf(brb.v0(brb.z6, wqbVar))));
            jSONObject.put("destructive_text_color", sfcVar.a(Integer.valueOf(brb.v0(brb.p7, wqbVar))));
            jSONObject.put("section_separator_color", sfcVar.a(Integer.valueOf(brb.v0(brb.d7, wqbVar))));
            jSONObject.put("bottom_bar_bg_color", sfcVar.a(Integer.valueOf(brb.v0(i, wqbVar))));
            return jSONObject;
        } catch (Exception e) {
            fd4.g(e, true);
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
            duration.setInterpolator(r53.f);
            this.U0.addUpdateListener(new tw0(this, color, i, b));
            this.U0.addListener(new eo(this, i, c == true ? 1 : 0));
            this.U0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        cx cxVar = this.Z0;
        if (cxVar != null) {
            cxVar.b(hm.B(paint.getColor()) <= 0.721f, false);
            this.Z0.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.A0 != z) {
            this.A0 = z;
            nx0 nx0Var = this.x;
            if (nx0Var != null) {
                nx0Var.setFullSize(p());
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
        this.g0 = z3 && !ye7.t1(this.I).m4.N1.f && rha.o() >= 2;
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        yq0 yq0Var = this.o0;
        if (yq0Var != null) {
            f00 f00Var = yq0Var.b0;
            hm.r(f00Var);
            yq0Var.N = z;
            if (!z2) {
                yq0Var.O.f(z, true);
            }
            yq0Var.invalidate();
            if (z) {
                hm.d3(f00Var, 2500L);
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
        if (!hm.O1() || hm.E || hm.N1()) {
            f = 0.0f;
        } else {
            int i = hm.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -hm.L(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -hm.L(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + hm.m) - hm.L(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + hm.m;
        nx0 nx0Var = this.x;
        qsa qsaVar = nx0Var.w;
        if (qsaVar != null) {
            qsaVar.d();
        }
        qsa qsaVar2 = nx0Var.H;
        if (qsaVar2 != null) {
            qsaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.Y.setVisibility(0);
        nx0 nx0Var2 = this.x;
        if (z) {
            nx0Var2.setTopActionBarOffsetY(-hm.L(24.0f));
        } else {
            nx0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - hm.L(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.i0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.h0 = f5;
        this.Y.setAlpha(1.0f - f5);
        this.Y.setTranslationY((-a.getCurrentActionBarHeight()) * this.h0);
        this.x.setTranslationY(hm.R1(f3, f4, this.i0));
        this.x.setTranslationX(hm.R1(f2, 0.0f, this.i0));
        this.n0.setTranslationX(hm.R1(f, 0.0f, this.i0));
        this.o0.setAlpha(this.h0);
        this.f.invalidate();
        this.E.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.E.l(false, false);
        this.j0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.W0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new jx0(this, z, f3, f4, f6, f));
        this.W0.addListener(new kx0(this, z, currentActionBarHeight2, f6));
        this.W0.setDuration(280L);
        this.W0.setInterpolator(r53.h);
        this.W0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.J0 = false;
        int i2 = this.T;
        sx0 sx0Var = this.n0;
        Paint paint = sx0Var.a;
        sx0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(r53.f);
            duration.addUpdateListener(new tw0(this, i2, i, b2));
            duration.addListener(new lx0(this, i2, i, b));
            duration.start();
        } else {
            sx0Var.d.a(i, true);
            this.T = i;
            i();
        }
        hm.o3(this, this.T, false, null);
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
        this.T0.addUpdateListener(new uw0(this, (byte) 0));
        this.T0.setInterpolator(r53.h);
        this.T0.setDuration(220L);
        this.T0.start();
    }

    public final void F() {
        if (!this.W) {
            int i = brb.G6;
            wqb wqbVar = this.G;
            int v0 = brb.v0(i, wqbVar);
            tx0 tx0Var = this.Y;
            tx0Var.setTitleColor(v0);
            tx0Var.I(brb.v0(i, wqbVar), false);
            tx0Var.H(brb.v0(brb.u8, wqbVar), false);
            tx0Var.J(brb.v0(brb.G8, wqbVar), false);
            tx0Var.K(brb.v0(brb.E8, wqbVar), false, false);
            tx0Var.K(brb.v0(brb.F8, wqbVar), true, false);
            tx0Var.L(brb.v0(brb.I5, wqbVar), false);
        }
        this.E.setFlickerViewColor(this.R.getColor());
    }

    public final void G() {
        v31 v31Var;
        boolean z;
        mq0 c = mq0.c(getContext(), this.I, this.J);
        ArrayList arrayList = c.e;
        lq0 lq0Var = c.f;
        boolean z2 = true;
        if (lq0Var == null) {
            v31 v31Var2 = this.p0;
            if (v31Var2 != null) {
                v31Var2.b();
                this.p0 = null;
            }
        } else if ((!lq0Var.c() || lq0Var.l) && !lq0Var.k) {
            kq0 kq0Var = this.q0;
            if (kq0Var != null) {
                this.Q0 = lq0Var;
                if (kq0Var.g(lq0Var)) {
                    this.p0 = null;
                }
            }
        } else {
            if (this.Q0 != lq0Var && (v31Var = this.p0) != null) {
                v31Var.b();
                this.p0 = null;
            }
            v31 v31Var3 = this.p0;
            if (v31Var3 == null || !v31Var3.m) {
                this.Q0 = lq0Var;
                kq0 kq0Var2 = new kq0(getContext(), this.G);
                this.q0 = kq0Var2;
                v31 f = v31.f(this.r0, kq0Var2, 5000);
                this.p0 = f;
                f.k(true);
            }
            if (this.q0.g(lq0Var)) {
                this.p0 = null;
            }
            lq0Var.k = false;
            lq0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.O0.entrySet()) {
            a8 a8Var = (a8) entry.getValue();
            lq0 lq0Var2 = (lq0) entry.getKey();
            a8Var.setText(lq0Var2.c);
            if (lq0Var2.c()) {
                Pair b = lq0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    a8Var.setSubtext(hm.i0(((Long) obj).longValue(), false, false) + " / " + hm.i0(((Long) b.second).longValue(), false, false));
                } else {
                    a8Var.setSubtext(hm.i0(((Long) obj).longValue(), false, false));
                }
            } else {
                a8Var.setSubtext(hm.i0(lq0Var2.g, false, false));
            }
            if (lq0Var2.c()) {
                a8Var.setRightIcon(R.drawable.msg_close);
                a8Var.b.setPadding(0, 0, hm.L(32.0f), 0);
            } else if (lq0Var2.i) {
                a8Var.setVisibility(8);
            } else {
                a8Var.setRightIcon(0);
                a8Var.b.setPadding(0, 0, 0, 0);
            }
            a8Var.setOnClickListener(new t(this, lq0Var2, (byte) 25));
        }
        xq0 xq0Var = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((lq0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (xq0Var.e != z) {
            xq0Var.e = z;
            xq0Var.invalidateSelf();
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
            if (((lq0) obj3).c()) {
                break;
            }
        }
        this.o0.setDownloading(z2);
    }

    public final void H() {
        kq0 kq0Var = this.q0;
        if (kq0Var == null) {
            return;
        }
        if (this.f0) {
            kq0Var.setArrow(hm.U1(this.h0, hm.L(24.0f), hm.L(26.0f)));
        } else if (this.c > 0.5f) {
            kq0Var.setArrow(hm.L(24.0f));
        } else {
            kq0Var.setArrow(-1);
        }
    }

    public final void I() {
        yq0 yq0Var = this.o0;
        Rect rect = this.n;
        yq0Var.setInsets(rect);
        boolean z = this.f0;
        ox0 ox0Var = this.E;
        vx0 vx0Var = this.f;
        sx0 sx0Var = this.n0;
        if (z) {
            int i = (sx0Var == null || sx0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (sx0Var != null && sx0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int L = hm.L(46.0f);
            ox0Var.N(rect2, false);
            ox0Var.M(L, false);
            vx0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            ox0Var.N(new Rect(0, 0, 0, 0), false);
            ox0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            yy0 yy0Var = this.s;
            vx0Var.setPadding(i2, 0, i3, Math.max(i4, (yy0Var != null ? yy0Var.I : 0) + rect.bottom));
        }
        this.y.topMargin = hm.L(24.0f);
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
        nx0 nx0Var = this.x;
        if (!z3) {
            nx0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.f0) {
                nx0Var.setTopActionBarOffsetY(-hm.L(24.0f));
            } else {
                nx0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + hm.m) - hm.L(24.0f));
            }
            nx0Var.setSwipeOffsetAnimationDisallowed(false);
            nx0Var.c();
            nx0Var.invalidate();
            nx0Var.requestLayout();
        }
        if (nx0Var != null) {
            nx0Var.setFullSize(p());
        }
        sx0Var.requestLayout();
        vx0Var.requestLayout();
        yq0Var.setVisibility(this.f0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.W) {
            z = !this.U;
        } else {
            z = !hm.O1() && co2.h(brb.w0(null, brb.d6, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            vx0 vx0Var = this.f;
            int systemUiVisibility = vx0Var.getSystemUiVisibility();
            vx0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        mw0 webView;
        ox0 ox0Var = this.E;
        if (ox0Var == null || (webView = ox0Var.getWebView()) == null) {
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
            vx0 vx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                sx0 sx0Var = this.n0;
                if ((sx0Var == null || sx0Var.getTotalHeight() <= 0) && !vx0Var.n0) {
                    vx0Var.setSystemUiVisibility(vx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            vx0Var.setSystemUiVisibility(vx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // dz0
    public final void a(boolean z) {
        m(false);
    }

    @Override // dz0
    public final xy0 c() {
        xy0 xy0Var = new xy0();
        xy0Var.q = this.S;
        xy0Var.p = this.w0;
        xy0Var.n = this.W;
        xy0Var.o = this.X;
        xy0Var.r = this.R.getColor();
        xy0Var.a = this.x0;
        ox0 ox0Var = this.E;
        xy0Var.t = ox0Var != null && ox0Var.O;
        xy0Var.D = brb.I.o();
        xy0Var.x = ox0Var != null ? ox0Var.getUrlLoaded() : null;
        xy0Var.e = ox0Var != null && ox0Var.u0;
        xy0Var.f = ox0Var != null ? ox0Var.getTrustedOrigin() : null;
        nx0 nx0Var = this.x;
        xy0Var.j = (nx0Var != null && nx0Var.getSwipeOffsetY() < 0.0f) || this.z0 || p() || this.f0;
        xy0Var.z = this.f0;
        xy0Var.A = this.g0;
        Boolean bool = this.B0;
        xy0Var.B = bool == null ? this.A0 : bool.booleanValue();
        xy0Var.k = nx0Var != null ? nx0Var.getOffsetY() : Float.MAX_VALUE;
        xy0Var.C = this.C0;
        xy0Var.u = this.y0;
        xy0Var.y = this.t0;
        xy0Var.v = this.d0;
        xy0Var.l = nx0Var == null || nx0Var.N;
        xy0Var.w = this.n0.e;
        xy0Var.s = this.T;
        xs0 xs0Var = this.D0;
        if (xs0Var != null) {
            xs0Var.b();
        }
        xy0Var.K = this.D0;
        mw0 webView = ox0Var != null ? ox0Var.getWebView() : null;
        if (webView != null) {
            ox0Var.J();
            xy0Var.b = webView;
            xy0Var.d = ox0Var.getBotProxy();
            xy0Var.g = webView.getWidth();
            xy0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.X0;
        xy0Var.G = z;
        if (z) {
            xy0Var.H = this.Y0;
        }
        xy0Var.L = this.E0;
        this.F0 = xy0Var;
        return xy0Var;
    }

    @Override // dz0
    public final ez0 d() {
        return this.f;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.z1) {
            if (this.L == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != op7.q4) {
            if (i == op7.L3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.E.n.b(brb.v0(brb.d6, this.G), op7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // dz0
    public final int e(int i) {
        return co2.f(this.S0, i, this.T);
    }

    public final void g(TL_bots.botAppSettings botappsettings, boolean z) {
        if (botappsettings != null) {
            boolean o = brb.I.o();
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

    @Override // dz0
    public final boolean h() {
        return false;
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.R0 && (launchActivity = LaunchActivity.H1) != null) {
            launchActivity.H(true, true, true);
        }
        vx0 vx0Var = this.f;
        if (vx0Var != null) {
            vx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.Z0 == null) {
            cx cxVar = new cx(getContext());
            this.Z0 = cxVar;
            this.x.addView(cxVar, dve.c(-1.0f, -1));
            this.Z0.setTranslationY(-1.0f);
            this.Z0.h.setOnClickListener(new ax0(this, (byte) 0));
            this.Z0.setBackgroundColor(this.R.getColor());
            hm.T3(this.Z0, this.X0, 1.0f, true, false);
        }
    }

    @Override // dz0
    public final boolean k(sy0 sy0Var) {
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
        hm.r(this.v0);
        op7.f(this.I).n(this, op7.z1);
        op7.f(this.I).n(this, op7.L3);
        op7.e().n(this, op7.q4);
        if (z && ((launchActivity = LaunchActivity.H1) == null || launchActivity.x0 == null)) {
            z = false;
        }
        if (z) {
            qsa qsaVar = this.d;
            if (qsaVar != null) {
                qsaVar.m.i = 0.0d;
                qsaVar.h();
            }
            LaunchActivity.H1.x0.b(this);
        } else {
            sx0 sx0Var = this.n0;
            if (sx0Var != null) {
                sx0Var.animate().translationY(sx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(r53.h).start();
            }
            this.E.f();
            nx0 nx0Var = this.x;
            int height = nx0Var.getHeight() + (sx0Var != null ? sx0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            nx0Var.e(this.f.Q() + height + rect.top + rect.bottom + (p() ? hm.L(200.0f) : 0), true, new vw0(this, b));
        }
        b1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.H1;
        }
        return ownerActivity == null ? hm.W(getContext()) : ownerActivity;
    }

    public final boolean o() {
        n2d n2dVar = this.x0;
        return n2dVar != null && n2dVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            qsa qsaVar = new qsa(this, c1);
            rsa rsaVar = new rsa();
            rsaVar.b(1200.0f);
            rsaVar.a(1.0f);
            qsaVar.m = rsaVar;
            this.d = qsaVar;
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
        sx0 sx0Var;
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
        vx0 vx0Var = this.f;
        vx0Var.setFitsSystemWindows(true);
        vx0Var.setSystemUiVisibility(1792);
        vx0Var.setOnApplyWindowInsetsListener(new dx0(this, (byte) 0));
        if (!this.f0 || ((sx0Var = this.n0) != null && sx0Var.getTotalHeight() > 0)) {
            vx0Var.setSystemUiVisibility(vx0Var.getSystemUiVisibility() & (-3));
        } else {
            vx0Var.setSystemUiVisibility(vx0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            hm.i3(this, co2.h(this.T) >= 0.7210000157356262d);
        }
        op7.e().b(this, op7.q4);
        op7.f(this.I).b(this, op7.L3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        qsa qsaVar = this.d;
        if (qsaVar != null) {
            qsaVar.d();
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
        q5d q5dVar = t5d.h(view, windowInsets).a;
        gs5 f = q5dVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        gs5 f2 = q5dVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity W = hm.W(getContext());
            WindowInsets rootWindowInsets = (W == null || W.getWindow() == null) ? null : W.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = hm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = q5dVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= hm.L(20.0f)) {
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

    @Override // dz0
    public final void release() {
        if (this.R0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            fd4.g(e, true);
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
                iu6 d0 = iu6.d0(this.I);
                long j = this.x0.c;
                TLRPC.User Y1 = d0.getMessagesController().Y1(Long.valueOf(j));
                if (Y1 != null && Y1.bot) {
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
                    Collections.sort(d0.m1, new cb6((byte) 5));
                    if (d0.m1.size() > 20) {
                        te4.v(1, d0.m1);
                    }
                    d0.getMessagesStorage().a.c(new at6(d0, j, 2, tL_topPeer.rating));
                    d0.getNotificationCenter().k(op7.V0, new Object[0]);
                }
                this.E.q(this.I, str, z);
            }
            hm.d3(this.v0, max);
            nx0 nx0Var = this.x;
            if (nx0Var != null) {
                nx0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (hm.K1(getContext())) {
            E(true);
            vx0 vx0Var = this.f;
            vx0Var.setAlpha(0.0f);
            vx0Var.addOnLayoutChangeListener(new ix0(this, (byte) 0));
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
            hm.d2(n());
        } else {
            hm.K3(n());
        }
    }

    public final boolean v() {
        if (!this.t0) {
            m(false);
            return true;
        }
        TLRPC.User Y1 = ye7.t1(this.I).Y1(Long.valueOf(this.J));
        String m = Y1 != null ? rw2.m(0, Y1.first_name, Y1.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = m;
        ieVar.U = nd6.M0(2131752866, null);
        alertDialog$Builder.j(nd6.M0(2131752865, null), new ww0(this));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        ieVar.show();
        ((TextView) ieVar.c(-1)).setTextColor(brb.v0(brb.q7, this.G));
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
        TLRPC.User Y1 = ye7.t1(this.I).Y1(Long.valueOf(this.J));
        ArrayList<TLRPC.TL_attachMenuBot> arrayList2 = iu6.d0(this.I).b.bots;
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
        bw5 bw5Var = this.P0;
        if (bw5Var != null) {
            bw5Var.u();
        }
        bw5 H = bw5.H(this.f, this.G, this.f0 ? this.o0 : this.b0, true);
        this.P0 = H;
        ArrayList arrayList3 = mq0.c(getContext(), this.I, this.J).e;
        HashMap hashMap = this.O0;
        hashMap.clear();
        byte b2 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            bw5 K = H.K();
            K.b(R.drawable.msg_arrow_back, nd6.M0(2131753717, null), new vo1(H, b), false);
            K.j();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                lq0 lq0Var = (lq0) obj;
                String str = lq0Var.c;
                kd kdVar = new kd(b2);
                wqb wqbVar = K.d;
                if (K.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    a8 a8Var = new a8(0, K.d, K.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    a8Var.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                    a8Var.setText(str);
                    a8Var.setSubtext("");
                    Integer num2 = K.p0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (K.q0 == null) {
                        a8Var.c(brb.E8, brb.F8);
                        num = K.r0;
                        if (num == null) {
                            a8Var.setSelectorColor(num.intValue());
                        } else {
                            a8Var.h(0.12f, brb.E8);
                        }
                        a8Var.setOnClickListener(new qo1(K, kdVar));
                        i3 = K.Y;
                        if (i3 <= 0) {
                            a8Var.setMinimumWidth(hm.L(i3));
                            K.q(a8Var, dve.o(K.Y, -2));
                        } else {
                            K.q(a8Var, dve.o(-1, -2));
                        }
                    } else {
                        intValue = brb.v0(brb.E8, wqbVar);
                    }
                    Integer num3 = K.q0;
                    a8Var.d(intValue, num3 != null ? num3.intValue() : brb.v0(brb.F8, wqbVar));
                    num = K.r0;
                    if (num == null) {
                    }
                    a8Var.setOnClickListener(new qo1(K, kdVar));
                    i3 = K.Y;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(lq0Var, K.z());
                size2 = i2;
                arrayList3 = arrayList;
                b2 = 10;
            }
            i = -1;
            G();
            K.Y = hm.L(180.0f);
            H.b(R.drawable.menu_download_round, nd6.M0(2131753055, null), new b20(H, K, (byte) 2), false);
            H.j();
        }
        H.k(R.drawable.msg_bot, nd6.M0(2131752861, null), new vw0(this, (byte) 9), this.M0 == null && !o);
        H.k(R.drawable.msg_settings, nd6.M0(2131752846, null), new vw0(this, (byte) 10), this.M0 == null && this.d0);
        H.b(R.drawable.msg_retry, nd6.M0(2131752860, null), new zdc((byte) 5, this, o), false);
        H.k(R.drawable.msg_home, nd6.M0(2131754383, null), new vw0(this, (byte) 11), this.M0 == null && Y1 != null && Y1.bot_has_main_app);
        H.k(R.drawable.menu_intro, nd6.M0(2131752843, null), new vw0(this, (byte) 12), this.M0 == null && !o);
        H.k(R.drawable.msg_report, nd6.M0(2131752859, null), new vw0(this, (byte) 13), this.M0 == null && !o);
        H.k(R.drawable.msg_delete, nd6.M0(2131752864, null), new vw0(this, (byte) 14), this.M0 == null && tL_attachMenuBot != null && (tL_attachMenuBot.show_in_side_menu || tL_attachMenuBot.show_in_attach_menu));
        if (this.S != brb.w0(null, brb.d6, false)) {
            int i6 = hm.B(this.S) >= 0.721f ? i : -15198183;
            int i7 = hm.B(i6) >= 0.721f ? -16777216 : i;
            int p1 = brb.p1(0.85f, i7);
            int p12 = brb.p1(0.1f, i7);
            H.Q(i6);
            for (int i8 = 0; i8 < H.y(); i8++) {
                View x = H.x(i8);
                if (x instanceof a8) {
                    a8 a8Var2 = (a8) x;
                    a8Var2.d(i7, p1);
                    a8Var2.setSelectorColor(p12);
                }
            }
        }
        H.W(5);
        H.b0(-this.n.right, 0.0f);
        H.a0 = true;
        H.t = false;
        H.s = (short) 0;
        H.a0();
    }

    public final void x(e eVar, n2d n2dVar) {
        TLRPC.User Y1;
        CharSequence charSequence;
        TLRPC.User user;
        byte b;
        r6 r6Var;
        tx0 tx0Var;
        TLRPC.TL_attachMenuBot tL_attachMenuBot;
        r6 r6Var2;
        TLRPC.InputPeer o1;
        TLRPC.InputPeer k1;
        boolean z;
        boolean z2;
        TL_bots.botAppSettings botappsettings;
        this.x0 = n2dVar;
        int i = n2dVar.a;
        this.I = i;
        this.K = n2dVar.b;
        this.J = n2dVar.c;
        this.M = n2dVar.h;
        this.N = n2dVar.i;
        String str = n2dVar.e;
        this.O = str;
        boolean z3 = n2dVar.g == 6;
        if (z3) {
            Y1 = null;
            charSequence = str;
        } else {
            Y1 = ye7.t1(i).Y1(Long.valueOf(this.J));
            charSequence = nec.r(Y1);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(hm.L(20.0f));
            charSequence = uw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        tx0 tx0Var2 = this.Y;
        tx0Var2.setTitle(charSequence);
        TLRPC.UserFull Z1 = z3 ? null : ye7.t1(this.I).Z1(this.J);
        wqb wqbVar = this.G;
        byte b2 = 2;
        if ((Y1 != null && Y1.verified) || (Z1 != null && (user = Z1.user) != null && user.verified)) {
            this.N0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            asb.x(tx0Var2.getTitleTextView(), this.N0, brb.Fi, wqbVar, PorterDuff.Mode.SRC_IN);
            this.N0.setAlpha(op7.d4);
            tx0Var2.getTitleTextView().setDrawablePadding(hm.L(2.0f));
            tx0Var2.getTitleTextView().i(new di5(this, b2));
        }
        yq0 yq0Var = this.o0;
        if (yq0Var != null) {
            String r = z3 ? n2dVar.e : nec.r(Y1);
            boolean z4 = Y1 != null && Y1.verified;
            b = 2;
            yq0Var.U = new qnb(r, 13.0f, hm.o());
            if (z4) {
                yq0Var.V = yq0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                yq0Var.W = yq0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                yq0Var.V = null;
                yq0Var.W = null;
            }
        } else {
            b = 2;
        }
        r6 u = tx0Var2.u();
        u.removeAllViews();
        ArrayList<TLRPC.TL_attachMenuBot> arrayList = iu6.d0(this.I).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        tx0 tx0Var3 = tx0Var2;
        while (true) {
            if (i2 >= size) {
                r6Var = u;
                tx0Var = tx0Var3;
                tL_attachMenuBot = null;
                break;
            }
            TLRPC.TL_attachMenuBot tL_attachMenuBot2 = arrayList.get(i2);
            i2++;
            tL_attachMenuBot = tL_attachMenuBot2;
            r6Var = u;
            tx0Var = tx0Var3;
            if (tL_attachMenuBot.bot_id == this.J) {
                break;
            }
            u = r6Var;
            tx0Var3 = tx0Var;
        }
        if (!this.G0 && !z3) {
            if (Z1 != null) {
                TL_bots.BotInfo botInfo = Z1.bot_info;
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
                ye7.t1(this.I).g3(Y1, 0, true, new yw0(this, true ? 1 : 0));
            }
            if (n2dVar.p) {
                C(z2, z, this.g0);
            }
        }
        if (this.M0 == null) {
            r6Var2 = r6Var;
            r6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            r6Var2 = r6Var;
        }
        xq0 xq0Var = new xq0(getContext());
        this.c0 = xq0Var;
        r7 d = r6Var2.d(0, xq0Var);
        this.b0 = d;
        d.setOnClickListener(new ax0(this, (byte) 1));
        tx0Var.setActionBarMenuOnItemClick(new gx0(this, (byte) 0));
        JSONObject u2 = u(wqbVar, false);
        ox0 ox0Var = this.E;
        ox0Var.setBotUser(Y1);
        if (!z3) {
            ox0Var.p(this.I, this.J);
            TLRPC.User user2 = n2dVar.m;
            if (tL_attachMenuBot != null && tL_attachMenuBot.show_in_side_menu) {
                iu6.d0(this.I);
                if (!iu6.B0(iu6.f2 ? 1 : 0, this.J)) {
                    if (user2 == null) {
                        user2 = ye7.t1(this.I).Y1(Long.valueOf(this.J));
                    }
                    if (user2 != null && user2.photo != null) {
                        ad4.G(this.I);
                        if (!ad4.J(user2.photo.photo_small, null, true, true).exists()) {
                            iu6.d0(this.I).n1(ep5.l(this.I, 1, user2), 0);
                        }
                    }
                }
            }
        }
        if (n2dVar.q != null) {
            s();
            return;
        }
        int i3 = n2dVar.g;
        int i4 = op7.z1;
        byte b3 = 4;
        switch (i3) {
            case 0:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView.peer = ye7.t1(this.I).k1(this.K);
                tL_messages_requestWebView.bot = ye7.t1(this.I).p1(this.J);
                tL_messages_requestWebView.platform = "android";
                tL_messages_requestWebView.compact = n2dVar.o;
                tL_messages_requestWebView.fullscreen = n2dVar.p;
                String str2 = n2dVar.f;
                if (str2 != null) {
                    tL_messages_requestWebView.url = str2;
                    tL_messages_requestWebView.flags |= 2;
                }
                if (this.M != 0) {
                    jaa.B(this.I);
                    int i5 = this.M;
                    TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                    tL_inputReplyToMessage.reply_to_msg_id = i5;
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMessage;
                    if (this.N != 0) {
                        tL_inputReplyToMessage.monoforum_peer_id = ye7.t1(this.I).k1(this.N);
                        tL_messages_requestWebView.reply_to.flags |= 32;
                    }
                    tL_messages_requestWebView.flags |= 1;
                } else if (this.N != 0) {
                    TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                    tL_messages_requestWebView.reply_to = tL_inputReplyToMonoForum;
                    tL_inputReplyToMonoForum.monoforum_peer_id = ye7.t1(this.I).k1(this.N);
                    tL_messages_requestWebView.flags |= 1;
                }
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView.theme_params = tL_dataJSON;
                    tL_dataJSON.data = u2.toString();
                    tL_messages_requestWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView, new sw0(this, b3));
                op7.f(this.I).b(this, i4);
                break;
            case 1:
                TLRPC.TL_messages_requestSimpleWebView tL_messages_requestSimpleWebView = new TLRPC.TL_messages_requestSimpleWebView();
                tL_messages_requestSimpleWebView.from_switch_webview = (n2dVar.n & 1) != 0;
                tL_messages_requestSimpleWebView.bot = ye7.t1(this.I).p1(this.J);
                tL_messages_requestSimpleWebView.platform = "android";
                tL_messages_requestSimpleWebView.from_side_menu = (n2dVar.n & 2) != 0;
                tL_messages_requestSimpleWebView.compact = n2dVar.o;
                tL_messages_requestSimpleWebView.fullscreen = n2dVar.p;
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON2 = new TLRPC.TL_dataJSON();
                    tL_messages_requestSimpleWebView.theme_params = tL_dataJSON2;
                    tL_dataJSON2.data = u2.toString();
                    tL_messages_requestSimpleWebView.flags |= 1;
                }
                if (!TextUtils.isEmpty(n2dVar.f)) {
                    tL_messages_requestSimpleWebView.flags |= 8;
                    tL_messages_requestSimpleWebView.url = n2dVar.f;
                }
                if (!TextUtils.isEmpty(n2dVar.l)) {
                    tL_messages_requestSimpleWebView.start_param = n2dVar.l;
                    tL_messages_requestSimpleWebView.flags |= 16;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestSimpleWebView, new sw0(this, (byte) 3));
                break;
            case 2:
                TLRPC.TL_messages_requestWebView tL_messages_requestWebView2 = new TLRPC.TL_messages_requestWebView();
                tL_messages_requestWebView2.bot = ye7.t1(this.I).p1(this.J);
                tL_messages_requestWebView2.peer = ye7.t1(this.I).k1(this.J);
                tL_messages_requestWebView2.platform = "android";
                tL_messages_requestWebView2.compact = n2dVar.o;
                tL_messages_requestWebView2.fullscreen = n2dVar.p;
                tL_messages_requestWebView2.url = n2dVar.f;
                tL_messages_requestWebView2.flags |= 2;
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON3 = new TLRPC.TL_dataJSON();
                    tL_messages_requestWebView2.theme_params = tL_dataJSON3;
                    tL_dataJSON3.data = u2.toString();
                    tL_messages_requestWebView2.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestWebView2, new sw0(this, b));
                op7.f(this.I).b(this, i4);
                break;
            case 3:
                TLRPC.TL_messages_requestAppWebView tL_messages_requestAppWebView = new TLRPC.TL_messages_requestAppWebView();
                TLRPC.TL_inputBotAppID tL_inputBotAppID = new TLRPC.TL_inputBotAppID();
                TLRPC.BotApp botApp = n2dVar.j;
                tL_inputBotAppID.id = botApp.id;
                tL_inputBotAppID.access_hash = botApp.access_hash;
                tL_messages_requestAppWebView.app = tL_inputBotAppID;
                tL_messages_requestAppWebView.write_allowed = n2dVar.k;
                tL_messages_requestAppWebView.platform = "android";
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    o1 = zv1Var.i() != null ? ye7.o1(zv1Var.i()) : ye7.m1(zv1Var.e);
                } else {
                    o1 = ye7.o1(n2dVar.m);
                }
                tL_messages_requestAppWebView.peer = o1;
                tL_messages_requestAppWebView.compact = n2dVar.o;
                tL_messages_requestAppWebView.fullscreen = n2dVar.p;
                if (!TextUtils.isEmpty(n2dVar.l)) {
                    tL_messages_requestAppWebView.start_param = n2dVar.l;
                    tL_messages_requestAppWebView.flags |= 2;
                }
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON4 = new TLRPC.TL_dataJSON();
                    tL_messages_requestAppWebView.theme_params = tL_dataJSON4;
                    tL_dataJSON4.data = u2.toString();
                    tL_messages_requestAppWebView.flags |= 4;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestAppWebView, new sw0(this, (byte) 5), 66);
                break;
            case 4:
                TLRPC.TL_messages_requestMainWebView tL_messages_requestMainWebView = new TLRPC.TL_messages_requestMainWebView();
                tL_messages_requestMainWebView.bot = ye7.t1(this.I).p1(n2dVar.c);
                tL_messages_requestMainWebView.platform = "android";
                if (eVar instanceof zv1) {
                    zv1 zv1Var2 = (zv1) eVar;
                    k1 = zv1Var2.i() != null ? ye7.o1(zv1Var2.i()) : ye7.m1(zv1Var2.e);
                } else {
                    k1 = ye7.t1(this.I).k1(n2dVar.b);
                }
                tL_messages_requestMainWebView.peer = k1;
                tL_messages_requestMainWebView.compact = n2dVar.o;
                tL_messages_requestMainWebView.fullscreen = n2dVar.p;
                if (!TextUtils.isEmpty(n2dVar.l)) {
                    tL_messages_requestMainWebView.start_param = n2dVar.l;
                    tL_messages_requestMainWebView.flags |= 2;
                }
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON5 = new TLRPC.TL_dataJSON();
                    tL_messages_requestMainWebView.theme_params = tL_dataJSON5;
                    tL_dataJSON5.data = u2.toString();
                    tL_messages_requestMainWebView.flags |= 1;
                }
                ConnectionsManager.getInstance(this.I).sendRequest(tL_messages_requestMainWebView, new sw0(this, (byte) 0), 66);
                break;
            case 5:
                TLRPC.TL_messages_requestChatJoinWebView tL_messages_requestChatJoinWebView = new TLRPC.TL_messages_requestChatJoinWebView();
                tL_messages_requestChatJoinWebView.platform = "android";
                tL_messages_requestChatJoinWebView.query_id = n2dVar.d;
                if (u2 != null) {
                    TLRPC.TL_dataJSON tL_dataJSON6 = new TLRPC.TL_dataJSON();
                    tL_messages_requestChatJoinWebView.theme_params = tL_dataJSON6;
                    tL_dataJSON6.data = u2.toString();
                }
                ConnectionsManager.getInstance(this.I).sendRequestTyped(tL_messages_requestChatJoinWebView, new lc((byte) 0), new c(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.G0) {
                    ox0Var.q(this.I, n2dVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.S;
        brb.a(0.35f, -0.1f, i);
        final rw0 rw0Var = new rw0();
        int i3 = this.W ? this.S : 0;
        SparseIntArray sparseIntArray = rw0Var.a;
        wqb wqbVar = this.G;
        rw0Var.c(sparseIntArray, i3, wqbVar);
        this.W = z;
        this.U = co2.h(i) < 0.7210000157356262d;
        rw0Var.c(rw0Var.b, this.W ? i : 0, wqbVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(r53.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bx0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = co2.f(floatValue, i2, i);
                    wx0 wx0Var = wx0.this;
                    wx0Var.S = f;
                    wx0Var.i();
                    vx0 vx0Var = wx0Var.f;
                    vx0Var.invalidate();
                    tx0 tx0Var = wx0Var.Y;
                    tx0Var.setBackgroundColor(wx0Var.S);
                    rw0 rw0Var2 = rw0Var;
                    rw0Var2.b(tx0Var, floatValue);
                    wx0Var.a = rw0Var2.a(brb.zj);
                    vx0Var.invalidate();
                }
            });
            duration.addListener(new mx0(this, i2, i, rw0Var));
            duration.start();
        } else {
            this.S = i;
            i();
            vx0 vx0Var = this.f;
            vx0Var.invalidate();
            int i4 = this.S;
            tx0 tx0Var = this.Y;
            tx0Var.setBackgroundColor(i4);
            rw0Var.b(tx0Var, 1.0f);
            this.a = rw0Var.a(brb.zj);
            vx0Var.invalidate();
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
            hm.d2(n());
        } else {
            hm.K3(n());
        }
    }

    @Override // dz0
    public final void b(boolean z) {
    }
}
