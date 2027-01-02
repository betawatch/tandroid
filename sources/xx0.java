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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class xx0 extends Dialog implements fq7, ez0 {
    public static final HashSet e1 = new HashSet();
    public static final kka f1;
    public static int g1;
    public g8g A0;
    public boolean B0;
    public boolean C0;
    public boolean D0;
    public Boolean E0;
    public boolean F0;
    public ct0 G0;
    public final qx0 H;
    public boolean H0;
    public final vx0 I;
    public xy0 I0;
    public final ave J;
    public boolean J0;
    public boolean K;
    public boolean K0;
    public int L;
    public float L0;
    public long M;
    public boolean M0;
    public long N;
    public boolean N0;
    public long O;
    public int O0;
    public int P;
    public lve P0;
    public long Q;
    public Drawable Q0;
    public String R;
    public final HashMap R0;
    public final Paint S;
    public uv5 S0;
    public final Paint T;
    public wq0 T0;
    public final Paint U;
    public boolean U0;
    public int V;
    public float V0;
    public int W;
    public ValueAnimator W0;
    public boolean X;
    public ValueAnimator X0;
    public final Paint Y;
    public boolean Y0;
    public boolean Z;
    public ValueAnimator Z0;
    public int a;
    public boolean a0;
    public boolean a1;
    public int b;
    public final ux0 b0;
    public String b1;
    public float c;
    public final FrameLayout.LayoutParams c0;
    public hx c1;
    public eoa d;
    public final Drawable d0;
    public boolean d1;
    public Boolean e;
    public t7 e0;
    public final wx0 f;
    public ir0 f0;
    public boolean g0;
    public final Rect h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public float k0;
    public float l0;
    public boolean m0;
    public final Rect n;
    public int n0;
    public int o0;
    public Activity p0;
    public final tx0 q0;
    public int r;
    public final jr0 r0;
    public final yy0 s;
    public w31 s0;
    public vq0 t0;
    public final FrameLayout u0;
    public final FrameLayout.LayoutParams v0;
    public final uy0 w;
    public boolean w0;
    public final px0 x;
    public final q28 x0;
    public final FrameLayout.LayoutParams y;
    public final xw0 y0;
    public int z0;

    static {
        kka kkaVar = new kka(new gn0((byte) 10), new gn0((byte) 11));
        kkaVar.c = 100.0f;
        f1 = kkaVar;
        g1 = 0;
    }

    public xx0(Context context, ave aveVar) {
        super(context, R.style.TransparentDialog);
        this.c = 0.0f;
        this.h = new Rect();
        this.n = new Rect();
        byte b = 0;
        this.r = 0;
        byte b2 = 1;
        Paint paint = new Paint(1);
        this.S = paint;
        Paint paint2 = new Paint();
        this.T = paint2;
        this.U = new Paint(1);
        this.Y = new Paint(1);
        this.y0 = new xw0(this, b2);
        this.z0 = -1;
        this.D0 = false;
        this.E0 = null;
        this.M0 = true;
        this.R0 = new HashMap();
        this.U0 = false;
        this.Y0 = true;
        this.d1 = false;
        this.J = aveVar;
        int v0 = eve.v0(null, eve.rj, false);
        this.b = v0;
        this.a = v0;
        px0 px0Var = new px0(b, context, this);
        this.x = px0Var;
        px0Var.setAllowFullSizeSwipe(true);
        px0Var.setShouldWaitWebViewScroll(true);
        int i = eve.X5;
        qx0 qx0Var = new qx0(this, context, aveVar, eve.u0(i, aveVar), (byte) 0);
        this.H = qx0Var;
        qx0Var.setOnVerifiedAge(this.P0);
        byte b3 = 4;
        qx0Var.setDelegate(new mi4(this, context, aveVar, b3));
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(pm.M(4.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint2.setColor(TLObject.FLAG_30);
        this.V = eve.u0(i, aveVar);
        int u0 = eve.u0(eve.U6, aveVar);
        this.W = u0;
        pm.t3(this, u0, false, null);
        wx0 wx0Var = new wx0(this, context);
        this.f = wx0Var;
        wx0Var.setDelegate(new zw0(this, b));
        FrameLayout.LayoutParams e = f2i.e(-1, -1, 49);
        this.y = e;
        wx0Var.addView(px0Var, e);
        tx0 tx0Var = new tx0(this, getContext(), aveVar);
        this.q0 = tx0Var;
        tx0Var.setOnButtonClickListener(new ax0(this, b));
        tx0Var.setOnResizeListener(new xw0(this, (byte) 3));
        wx0Var.addView(tx0Var, f2i.e(-1, -2, 81));
        jr0 jr0Var = new jr0(getContext());
        this.r0 = jr0Var;
        jr0Var.setAlpha(0.0f);
        jr0Var.setVisibility(8);
        boolean z = !rd7.w1(this.L).r4.X1.f && yda.o() >= 2;
        this.j0 = z;
        jr0Var.setParentRenderNode(z ? px0Var.getRenderNode() : null);
        wx0Var.addView(jr0Var, f2i.e(-1, -1, jq7.D1));
        jr0Var.setOnCloseClickListener(new xw0(this, b3));
        jr0Var.setOnCollapseClickListener(new xw0(this, (byte) 5));
        byte b4 = 6;
        jr0Var.setOnMenuClickListener(new xw0(this, b4));
        FrameLayout frameLayout = new FrameLayout(context);
        this.u0 = frameLayout;
        FrameLayout.LayoutParams e2 = f2i.e(-1, jq7.d3, 55);
        this.v0 = e2;
        wx0Var.addView(frameLayout, e2);
        this.d0 = getContext().getDrawable(R.drawable.header_shadow).mutate();
        ux0 ux0Var = new ux0(context, aveVar);
        this.b0 = ux0Var;
        ux0Var.setBackgroundColor(0);
        ux0Var.setBackButtonImage(R.drawable.ic_close_white);
        F();
        ux0Var.setActionBarMenuOnItemClick(new ix0(this, b2));
        ux0Var.setAlpha(0.0f);
        FrameLayout.LayoutParams e3 = f2i.e(-1, -2, 49);
        this.c0 = e3;
        wx0Var.addView(ux0Var, e3);
        vx0 vx0Var = new vx0(context, aveVar);
        this.I = vx0Var;
        wx0Var.addView(vx0Var, f2i.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        qx0Var.setWebViewProgressListener(new lx(this, b2));
        px0Var.addView(qx0Var, f2i.c(-1.0f, -1));
        px0Var.setScrollListener(new xw0(this, (byte) 7));
        px0Var.setScrollEndListener(new xw0(this, (byte) 8));
        px0Var.setDelegate(new yw0(this));
        px0Var.setIsKeyboardVisible(new yw0(this));
        q28 q28Var = new q28(context);
        this.x0 = q28Var;
        wx0Var.addView(q28Var, f2i.c(-1.0f, -1));
        setContentView(wx0Var, new ViewGroup.LayoutParams(-1, -1));
        I();
        LaunchActivity launchActivity = LaunchActivity.N1;
        yy0 P = launchActivity != null ? launchActivity.P() : null;
        this.s = P;
        if (P != null) {
            zs0 zs0Var = new zs0(wx0Var, b4);
            xw0 xw0Var = new xw0(this, (byte) 2);
            P.M.add(zs0Var);
            P.N.add(xw0Var);
            this.w = new uy0(P);
        }
    }

    public static void l(int i, long j, Runnable runnable) {
        efb efbVar;
        ArrayList<efb> arrayList = ut6.e0(i).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                efbVar = null;
                break;
            }
            efb efbVar2 = arrayList.get(i2);
            i2++;
            efb efbVar3 = efbVar2;
            if (efbVar3.bot_id == j) {
                efbVar = efbVar3;
                break;
            }
        }
        if (efbVar == null) {
            return;
        }
        String a0 = md6.a0(null, null, 2131752945, efbVar.short_name);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(LaunchActivity.R().getContext());
        String M0 = md6.M0(2131752944, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(a0);
        alertDialog$Builder.j(md6.M0(2131747363, null), new bh(i, j, efbVar, runnable));
        qm8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public static JSONObject u(ave aveVar, final boolean z) {
        try {
            JSONObject jSONObject = new JSONObject();
            final int s = eve.s(-16777216, eve.u0(eve.b5, aveVar));
            yjf yjfVar = new yjf() { // from class: bx0
                @Override // yjf
                public final Object a(Object obj) {
                    int s2 = eve.s(s, ((Integer) obj).intValue());
                    return z ? String.format(Locale.US, "#%02X%02X%02X", Integer.valueOf(Color.red(s2)), Integer.valueOf(Color.green(s2)), Integer.valueOf(Color.blue(s2))) : Integer.valueOf(s2);
                }
            };
            jSONObject.put("bg_color", yjfVar.a(Integer.valueOf(s)));
            jSONObject.put("section_bg_color", yjfVar.a(Integer.valueOf(eve.u0(eve.X5, aveVar))));
            int i = eve.U6;
            jSONObject.put("secondary_bg_color", yjfVar.a(Integer.valueOf(eve.u0(i, aveVar))));
            jSONObject.put("text_color", yjfVar.a(Integer.valueOf(eve.u0(eve.A6, aveVar))));
            jSONObject.put("hint_color", yjfVar.a(Integer.valueOf(eve.u0(eve.B6, aveVar))));
            jSONObject.put("link_color", yjfVar.a(Integer.valueOf(eve.u0(eve.D6, aveVar))));
            jSONObject.put("button_color", yjfVar.a(Integer.valueOf(eve.u0(eve.xi, aveVar))));
            jSONObject.put("button_text_color", yjfVar.a(Integer.valueOf(eve.u0(eve.Bi, aveVar))));
            jSONObject.put("header_bg_color", yjfVar.a(Integer.valueOf(eve.u0(eve.m8, aveVar))));
            jSONObject.put("accent_text_color", yjfVar.a(Integer.valueOf(eve.u0(eve.k6, aveVar))));
            jSONObject.put("section_header_text_color", yjfVar.a(Integer.valueOf(eve.u0(eve.F6, aveVar))));
            jSONObject.put("subtitle_text_color", yjfVar.a(Integer.valueOf(eve.u0(eve.t6, aveVar))));
            jSONObject.put("destructive_text_color", yjfVar.a(Integer.valueOf(eve.u0(eve.j7, aveVar))));
            jSONObject.put("section_separator_color", yjfVar.a(Integer.valueOf(eve.u0(eve.X6, aveVar))));
            jSONObject.put("bottom_bar_bg_color", yjfVar.a(Integer.valueOf(eve.u0(i, aveVar))));
            return jSONObject;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public final void A(int i, boolean z) {
        Paint paint = this.U;
        int color = paint.getColor();
        char c = 1;
        this.a0 = true;
        ValueAnimator valueAnimator = this.X0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        byte b = 0;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            this.X0 = duration;
            duration.setInterpolator(q33.f);
            this.X0.addUpdateListener(new vw0(this, color, i, b));
            this.X0.addListener(new so(this, i, c == true ? 1 : 0));
            this.X0.start();
            return;
        }
        paint.setColor(i);
        F();
        this.f.invalidate();
        hx hxVar = this.c1;
        if (hxVar != null) {
            hxVar.b(pm.B(paint.getColor()) <= 0.721f, false);
            this.c1.setBackgroundColor(paint.getColor());
        }
        K();
    }

    public final void B(boolean z) {
        if (this.D0 != z) {
            this.D0 = z;
            px0 px0Var = this.x;
            if (px0Var != null) {
                px0Var.setFullSize(p());
            }
        }
    }

    public final void C(boolean z, boolean z2, boolean z3) {
        float f;
        float f2;
        float f3;
        int currentActionBarHeight;
        if (this.i0 == z) {
            return;
        }
        this.i0 = z;
        this.j0 = z3 && !rd7.w1(this.L).r4.X1.f && yda.o() >= 2;
        ValueAnimator valueAnimator = this.Z0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        jr0 jr0Var = this.r0;
        if (jr0Var != null) {
            lz lzVar = jr0Var.e0;
            pm.r(lzVar);
            jr0Var.Q = z;
            if (!z2) {
                jr0Var.R.g(z, true);
            }
            jr0Var.invalidate();
            if (z) {
                pm.i3(lzVar, 2500L);
            }
            this.r0.setParentRenderNode(this.j0 ? this.x.getRenderNode() : null);
        }
        this.n0 = this.x.getWidth();
        this.o0 = this.x.getHeight();
        this.Y0 = false;
        if (!z2) {
            this.m0 = false;
            this.k0 = z ? 1.0f : 0.0f;
            this.l0 = 0.0f;
            I();
            L();
            this.b0.setVisibility(z ? 8 : 0);
            this.b0.setAlpha(1.0f - this.k0);
            this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
            this.q0.setTranslationX(0.0f);
            this.r0.setAlpha(this.k0);
            this.H.setViewPortHeightOffset(0.0f);
            this.H.l(true, true);
            H();
            return;
        }
        I();
        L();
        H();
        if (!pm.S1() || pm.E || pm.R1()) {
            f = 0.0f;
        } else {
            int i = pm.q.x;
            f = (i - ((int) (Math.min(i, r6.y) * 0.8f))) / 2.0f;
        }
        int i2 = this.n.left;
        if (z) {
            f2 = i2 + f;
            f3 = this.x.getTranslationY();
            currentActionBarHeight = -pm.M(24.0f);
        } else {
            f2 = (-i2) - f;
            f = -f;
            f3 = -pm.M(24.0f);
            currentActionBarHeight = (a.getCurrentActionBarHeight() + pm.m) - pm.M(24.0f);
        }
        float f4 = currentActionBarHeight;
        float currentActionBarHeight2 = a.getCurrentActionBarHeight() + pm.m;
        px0 px0Var = this.x;
        eoa eoaVar = px0Var.w;
        if (eoaVar != null) {
            eoaVar.d();
        }
        eoa eoaVar2 = px0Var.K;
        if (eoaVar2 != null) {
            eoaVar2.d();
        }
        this.x.setSwipeOffsetAnimationDisallowed(true);
        this.b0.setVisibility(0);
        px0 px0Var2 = this.x;
        if (z) {
            px0Var2.setTopActionBarOffsetY(-pm.M(24.0f));
        } else {
            px0Var2.setTopActionBarOffsetY(currentActionBarHeight2 - pm.M(24.0f));
        }
        this.x.c();
        this.x.invalidate();
        this.l0 = 0.0f;
        float f5 = z ? 0.0f : 1.0f;
        this.k0 = f5;
        this.b0.setAlpha(1.0f - f5);
        this.b0.setTranslationY((-a.getCurrentActionBarHeight()) * this.k0);
        this.x.setTranslationY(pm.V1(f3, f4, this.l0));
        this.x.setTranslationX(pm.V1(f2, 0.0f, this.l0));
        this.q0.setTranslationX(pm.V1(f, 0.0f, this.l0));
        this.r0.setAlpha(this.k0);
        this.f.invalidate();
        this.H.setViewPortHeightOffset(this.x.getTranslationY() - f4);
        this.H.l(false, false);
        this.m0 = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.Z0 = ofFloat;
        float f6 = f2;
        ofFloat.addUpdateListener(new lx0(this, z, f3, f4, f6, f));
        this.Z0.addListener(new mx0(this, z, currentActionBarHeight2, f6));
        this.Z0.setDuration(280L);
        this.Z0.setInterpolator(q33.h);
        this.Z0.start();
    }

    public final void D(int i, boolean z) {
        byte b = 0;
        this.M0 = false;
        int i2 = this.W;
        tx0 tx0Var = this.q0;
        Paint paint = tx0Var.a;
        tx0Var.e.b = i;
        paint.setColor(i);
        byte b2 = 1;
        if (z) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(q33.f);
            duration.addUpdateListener(new vw0(this, i2, i, b2));
            duration.addListener(new nx0(this, i2, i, b));
            duration.start();
        } else {
            tx0Var.d.a(i, true);
            this.W = i;
            i();
        }
        pm.t3(this, this.W, false, null);
    }

    public final void E(boolean z) {
        ValueAnimator valueAnimator = this.W0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (Math.abs(this.V0 - (z ? 1.0f : 0.0f)) < 0.01f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.V0, z ? 1.0f : 0.0f);
        this.W0 = ofFloat;
        ofFloat.addListener(new a8((Object) this, z, (byte) 7));
        this.W0.addUpdateListener(new ww0(this, (byte) 0));
        this.W0.setInterpolator(q33.h);
        this.W0.setDuration(220L);
        this.W0.start();
    }

    public final void F() {
        if (!this.Z) {
            int i = eve.A6;
            ave aveVar = this.J;
            int u0 = eve.u0(i, aveVar);
            ux0 ux0Var = this.b0;
            ux0Var.setTitleColor(u0);
            ux0Var.M(eve.u0(i, aveVar), false);
            ux0Var.L(eve.u0(eve.o8, aveVar), false);
            ux0Var.N(eve.u0(eve.A8, aveVar), false);
            ux0Var.O(eve.u0(eve.y8, aveVar), false, false);
            ux0Var.O(eve.u0(eve.z8, aveVar), true, false);
            ux0Var.P(eve.u0(eve.C5, aveVar), false);
        }
        this.H.setFlickerViewColor(this.U.getColor());
    }

    public final void G() {
        w31 w31Var;
        boolean z;
        xq0 c = xq0.c(getContext(), this.L, this.M);
        ArrayList arrayList = c.e;
        wq0 wq0Var = c.f;
        boolean z2 = true;
        if (wq0Var == null) {
            w31 w31Var2 = this.s0;
            if (w31Var2 != null) {
                w31Var2.b();
                this.s0 = null;
            }
        } else if ((!wq0Var.c() || wq0Var.l) && !wq0Var.k) {
            vq0 vq0Var = this.t0;
            if (vq0Var != null) {
                this.T0 = wq0Var;
                if (vq0Var.g(wq0Var)) {
                    this.s0 = null;
                }
            }
        } else {
            if (this.T0 != wq0Var && (w31Var = this.s0) != null) {
                w31Var.b();
                this.s0 = null;
            }
            w31 w31Var3 = this.s0;
            if (w31Var3 == null || !w31Var3.m) {
                this.T0 = wq0Var;
                vq0 vq0Var2 = new vq0(getContext(), this.J);
                this.t0 = vq0Var2;
                w31 f = w31.f(this.u0, vq0Var2, 5000);
                this.s0 = f;
                f.k(true);
            }
            if (this.t0.g(wq0Var)) {
                this.s0 = null;
            }
            wq0Var.k = false;
            wq0Var.l = true;
        }
        H();
        for (Map.Entry entry : this.R0.entrySet()) {
            c8 c8Var = (c8) entry.getValue();
            wq0 wq0Var2 = (wq0) entry.getKey();
            c8Var.setText(wq0Var2.c);
            if (wq0Var2.c()) {
                Pair b = wq0Var2.b();
                long longValue = ((Long) b.second).longValue();
                Object obj = b.first;
                if (longValue > 0) {
                    c8Var.setSubtext(pm.j0(((Long) obj).longValue(), false, false) + " / " + pm.j0(((Long) b.second).longValue(), false, false));
                } else {
                    c8Var.setSubtext(pm.j0(((Long) obj).longValue(), false, false));
                }
            } else {
                c8Var.setSubtext(pm.j0(wq0Var2.g, false, false));
            }
            if (wq0Var2.c()) {
                c8Var.setRightIcon(R.drawable.msg_close);
                c8Var.b.setPadding(0, 0, pm.M(32.0f), 0);
            } else if (wq0Var2.i) {
                c8Var.setVisibility(8);
            } else {
                c8Var.setRightIcon(0);
                c8Var.b.setPadding(0, 0, 0, 0);
            }
            c8Var.setOnClickListener(new s(this, wq0Var2, (byte) 25));
        }
        ir0 ir0Var = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                z = false;
                break;
            }
            Object obj2 = arrayList.get(i);
            i++;
            if (((wq0) obj2).c()) {
                z = true;
                break;
            }
        }
        if (ir0Var.e != z) {
            ir0Var.e = z;
            ir0Var.invalidateSelf();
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
            if (((wq0) obj3).c()) {
                break;
            }
        }
        this.r0.setDownloading(z2);
    }

    public final void H() {
        vq0 vq0Var = this.t0;
        if (vq0Var == null) {
            return;
        }
        if (this.i0) {
            vq0Var.setArrow(pm.Y1(this.k0, pm.M(24.0f), pm.M(26.0f)));
        } else if (this.c > 0.5f) {
            vq0Var.setArrow(pm.M(24.0f));
        } else {
            vq0Var.setArrow(-1);
        }
    }

    public final void I() {
        jr0 jr0Var = this.r0;
        Rect rect = this.n;
        jr0Var.setInsets(rect);
        boolean z = this.i0;
        qx0 qx0Var = this.H;
        wx0 wx0Var = this.f;
        tx0 tx0Var = this.q0;
        if (z) {
            int i = (tx0Var == null || tx0Var.getTotalHeight() <= 0) ? 0 : rect.bottom;
            Rect rect2 = new Rect(rect.left, rect.top, rect.right, (this.r > i || (tx0Var != null && tx0Var.getTotalHeight() > 0)) ? 0 : rect.bottom);
            int M = pm.M(46.0f);
            qx0Var.N(rect2, false);
            qx0Var.M(M, false);
            wx0Var.setPadding(0, 0, 0, Math.max(this.r, i));
        } else {
            qx0Var.N(new Rect(0, 0, 0, 0), false);
            qx0Var.M(0, false);
            int i2 = rect.left;
            int i3 = rect.right;
            int i4 = this.r;
            yy0 yy0Var = this.s;
            wx0Var.setPadding(i2, 0, i3, Math.max(i4, (yy0Var != null ? yy0Var.L : 0) + rect.bottom));
        }
        this.y.topMargin = pm.M(24.0f);
        boolean z2 = this.i0;
        int i5 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams = this.c0;
        layoutParams.leftMargin = i5;
        layoutParams.rightMargin = 0;
        int i6 = !z2 ? 0 : rect.left;
        FrameLayout.LayoutParams layoutParams2 = this.v0;
        layoutParams2.leftMargin = i6;
        layoutParams2.rightMargin = !z2 ? 0 : rect.right;
        boolean z3 = this.m0;
        px0 px0Var = this.x;
        if (!z3) {
            px0Var.setSwipeOffsetAnimationDisallowed(true);
            if (this.i0) {
                px0Var.setTopActionBarOffsetY(-pm.M(24.0f));
            } else {
                px0Var.setTopActionBarOffsetY((a.getCurrentActionBarHeight() + pm.m) - pm.M(24.0f));
            }
            px0Var.setSwipeOffsetAnimationDisallowed(false);
            px0Var.c();
            px0Var.invalidate();
            px0Var.requestLayout();
        }
        if (px0Var != null) {
            px0Var.setFullSize(p());
        }
        tx0Var.requestLayout();
        wx0Var.requestLayout();
        jr0Var.setVisibility(this.i0 ? 0 : 8);
    }

    public final void J() {
        boolean z;
        if (this.Z) {
            z = !this.X;
        } else {
            z = !pm.S1() && im2.h(eve.v0(null, eve.X5, true)) >= 0.7210000157356262d && this.c >= 0.85f;
        }
        Boolean bool = this.e;
        if (bool == null || bool.booleanValue() != z) {
            this.e = Boolean.valueOf(z);
            wx0 wx0Var = this.f;
            int systemUiVisibility = wx0Var.getSystemUiVisibility();
            wx0Var.setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
    }

    public final void K() {
        ow0 webView;
        qx0 qx0Var = this.H;
        if (qx0Var == null || (webView = qx0Var.getWebView()) == null) {
            return;
        }
        webView.setBackgroundColor(this.U.getColor());
    }

    public final void L() {
        try {
            Window window = getWindow();
            if (window == null) {
                return;
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            int i = Build.VERSION.SDK_INT <= 28 ? 1024 : 512;
            boolean z = this.i0;
            wx0 wx0Var = this.f;
            if (z) {
                attributes.flags |= i;
                tx0 tx0Var = this.q0;
                if ((tx0Var == null || tx0Var.getTotalHeight() <= 0) && !wx0Var.b0) {
                    wx0Var.setSystemUiVisibility(wx0Var.getSystemUiVisibility() | 2);
                    window.setAttributes(attributes);
                }
            } else {
                attributes.flags &= ~i;
            }
            wx0Var.setSystemUiVisibility(wx0Var.getSystemUiVisibility() & (-3));
            window.setAttributes(attributes);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ez0
    public final void a(boolean z) {
        m(false);
    }

    @Override // ez0
    public final xy0 c() {
        xy0 xy0Var = new xy0();
        xy0Var.q = this.V;
        xy0Var.p = this.z0;
        xy0Var.n = this.Z;
        xy0Var.o = this.a0;
        xy0Var.r = this.U.getColor();
        xy0Var.a = this.A0;
        qx0 qx0Var = this.H;
        xy0Var.t = qx0Var != null && qx0Var.R;
        xy0Var.D = eve.I.o();
        xy0Var.x = qx0Var != null ? qx0Var.getUrlLoaded() : null;
        xy0Var.e = qx0Var != null && qx0Var.x0;
        xy0Var.f = qx0Var != null ? qx0Var.getTrustedOrigin() : null;
        px0 px0Var = this.x;
        xy0Var.j = (px0Var != null && px0Var.getSwipeOffsetY() < 0.0f) || this.C0 || p() || this.i0;
        xy0Var.z = this.i0;
        xy0Var.A = this.j0;
        Boolean bool = this.E0;
        xy0Var.B = bool == null ? this.D0 : bool.booleanValue();
        xy0Var.k = px0Var != null ? px0Var.getOffsetY() : Float.MAX_VALUE;
        xy0Var.C = this.F0;
        xy0Var.u = this.B0;
        xy0Var.y = this.w0;
        xy0Var.v = this.g0;
        xy0Var.l = px0Var == null || px0Var.Q;
        xy0Var.w = this.q0.e;
        xy0Var.s = this.W;
        ct0 ct0Var = this.G0;
        if (ct0Var != null) {
            ct0Var.b();
        }
        xy0Var.K = this.G0;
        ow0 webView = qx0Var != null ? qx0Var.getWebView() : null;
        if (webView != null) {
            qx0Var.J();
            xy0Var.b = webView;
            xy0Var.d = qx0Var.getBotProxy();
            xy0Var.g = webView.getWidth();
            xy0Var.h = webView.getHeight();
            webView.onPause();
        }
        boolean z = this.a1;
        xy0Var.G = z;
        if (z) {
            xy0Var.H = this.b1;
        }
        xy0Var.L = this.H0;
        this.I0 = xy0Var;
        return xy0Var;
    }

    @Override // ez0
    public final fz0 d() {
        return this.f;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.B1) {
            if (this.O == ((Long) objArr[0]).longValue()) {
                m(false);
                return;
            }
            return;
        }
        if (i != jq7.w4) {
            if (i == jq7.Q3) {
                G();
            }
        } else {
            this.f.invalidate();
            this.H.n.b(eve.u0(eve.X5, this.J), jq7.i2);
            F();
            J();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        m(false);
    }

    @Override // ez0
    public final int e(int i) {
        return im2.f(this.V0, i, this.W);
    }

    @Override // ez0
    public final boolean f() {
        return false;
    }

    public final void h(cgb cgbVar, boolean z) {
        if (cgbVar != null) {
            boolean o = eve.I.o();
            int i = cgbVar.flags;
            boolean z2 = ((o ? 4 : 2) & i) != 0;
            if ((i & (o ? 16 : 8)) != 0) {
                y((o ? cgbVar.header_dark_color : cgbVar.header_color) | (-16777216), true, z);
            }
            if (z2) {
                A((o ? cgbVar.background_dark_color : cgbVar.background_color) | (-16777216), z);
                D((o ? cgbVar.background_dark_color : cgbVar.background_color) | (-16777216), z);
            }
        }
    }

    public final void i() {
        LaunchActivity launchActivity;
        if (!this.U0 && (launchActivity = LaunchActivity.N1) != null) {
            launchActivity.H(true, true, true);
        }
        wx0 wx0Var = this.f;
        if (wx0Var != null) {
            wx0Var.invalidate();
        }
    }

    public final void j() {
        if (this.c1 == null) {
            hx hxVar = new hx(getContext());
            this.c1 = hxVar;
            this.x.addView(hxVar, f2i.c(-1.0f, -1));
            this.c1.setTranslationY(-1.0f);
            this.c1.h.setOnClickListener(new cx0(this, (byte) 0));
            this.c1.setBackgroundColor(this.U.getColor());
            pm.Y3(this.c1, this.a1, 1.0f, true, false);
        }
    }

    @Override // ez0
    public final boolean k(sy0 sy0Var) {
        return false;
    }

    public final void m(boolean z) {
        LaunchActivity launchActivity;
        if (this.h0) {
            return;
        }
        byte b = 0;
        if (this.P0 != null) {
            z = false;
        }
        this.h0 = true;
        E(false);
        pm.r(this.y0);
        jq7.f(this.L).n(this, jq7.B1);
        jq7.f(this.L).n(this, jq7.Q3);
        jq7.e().n(this, jq7.w4);
        if (z && ((launchActivity = LaunchActivity.N1) == null || launchActivity.A0 == null)) {
            z = false;
        }
        if (z) {
            eoa eoaVar = this.d;
            if (eoaVar != null) {
                eoaVar.m.i = 0.0d;
                eoaVar.h();
            }
            LaunchActivity.N1.A0.b(this);
        } else {
            tx0 tx0Var = this.q0;
            if (tx0Var != null) {
                tx0Var.animate().translationY(tx0Var.getTotalHeight()).alpha(0.0f).setDuration(160L).setInterpolator(q33.h).start();
            }
            this.H.f();
            px0 px0Var = this.x;
            int height = px0Var.getHeight() + (tx0Var != null ? tx0Var.getTotalHeight() : 0);
            Rect rect = this.n;
            px0Var.e(this.f.J() + height + rect.top + rect.bottom + (p() ? pm.M(200.0f) : 0), true, new xw0(this, b));
        }
        e1.remove(this);
    }

    public final Activity n() {
        Activity ownerActivity = getOwnerActivity();
        if (ownerActivity == null) {
            ownerActivity = LaunchActivity.N1;
        }
        return ownerActivity == null ? pm.X(getContext()) : ownerActivity;
    }

    public final boolean o() {
        g8g g8gVar = this.A0;
        return g8gVar != null && g8gVar.g == 6;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z(true);
        if (this.d == null) {
            eoa eoaVar = new eoa(this, f1);
            foa foaVar = new foa();
            foaVar.b(1200.0f);
            foaVar.a(1.0f);
            eoaVar.m = foaVar;
            this.d = eoaVar;
        }
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.x0.getVisibility() == 0) {
            if (getOwnerActivity() != null) {
                getOwnerActivity().finish();
            }
        } else {
            if (this.H.A()) {
                return;
            }
            m(true);
        }
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        tx0 tx0Var;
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
        if (this.i0) {
            attributes.flags = i3 | 512;
        } else {
            attributes.flags = i2 & (-515);
        }
        window.setAttributes(attributes);
        window.setStatusBarColor(0);
        wx0 wx0Var = this.f;
        wx0Var.setFitsSystemWindows(true);
        wx0Var.setSystemUiVisibility(1792);
        wx0Var.setOnApplyWindowInsetsListener(new fx0(this, (byte) 0));
        if (!this.i0 || ((tx0Var = this.q0) != null && tx0Var.getTotalHeight() > 0)) {
            wx0Var.setSystemUiVisibility(wx0Var.getSystemUiVisibility() & (-3));
        } else {
            wx0Var.setSystemUiVisibility(wx0Var.getSystemUiVisibility() | 2);
        }
        if (i >= 26) {
            pm.n3(this, im2.h(this.W) >= 0.7210000157356262d);
        }
        jq7.e().b(this, jq7.w4);
        jq7.f(this.L).b(this, jq7.Q3);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        z(false);
        eoa eoaVar = this.d;
        if (eoaVar != null) {
            eoaVar.d();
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
            ((LaunchActivity) context).D0.add(this.x0);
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
            ((LaunchActivity) context).D0.remove(this.x0);
        }
    }

    public final boolean p() {
        if (this.i0) {
            return true;
        }
        Boolean bool = this.E0;
        return bool == null ? this.D0 : bool.booleanValue();
    }

    public final /* synthetic */ void q() {
        if (this.U0) {
            return;
        }
        super.dismiss();
        this.U0 = true;
    }

    public final WindowInsets r(View view, WindowInsets windowInsets) {
        WindowInsets windowInsets2;
        jbg jbgVar = mbg.h(view, windowInsets).a;
        wr5 f = jbgVar.f(2);
        this.h.set(f.a, f.b, f.c, f.d);
        wr5 f2 = jbgVar.f(647);
        int max = Math.max(f2.a, windowInsets.getStableInsetLeft());
        int max2 = Math.max(f2.b, windowInsets.getStableInsetTop());
        int max3 = Math.max(f2.c, windowInsets.getStableInsetRight());
        int max4 = Math.max(f2.d, windowInsets.getStableInsetBottom());
        Rect rect = this.n;
        rect.set(max, max2, max3, max4);
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            Activity X = pm.X(getContext());
            WindowInsets rootWindowInsets = (X == null || X.getWindow() == null) ? null : X.getWindow().getDecorView().getRootWindowInsets();
            if (rootWindowInsets != null) {
                rect.set(Math.max(rect.left, rootWindowInsets.getStableInsetLeft()), Math.max(rect.top, rootWindowInsets.getStableInsetTop()), Math.max(rect.right, rootWindowInsets.getStableInsetRight()), Math.max(rect.bottom, rootWindowInsets.getStableInsetBottom()));
            }
        }
        if (i <= 29) {
            int i2 = rect.top;
            Context context = getContext();
            Typeface typeface = pm.a;
            int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
            rect.top = Math.max(i2, identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
        }
        int i3 = jbgVar.f(8).d;
        if (i3 <= rect.bottom || i3 <= pm.M(20.0f)) {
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

    @Override // ez0
    public final void release() {
        if (this.U0) {
            return;
        }
        try {
            super.dismiss();
        } catch (Exception e) {
            xc4.g(e, true);
        }
        E(false);
    }

    public final void s() {
        String str;
        boolean z;
        if (this.A0 != null) {
            long max = Math.max(0L, 60000 - (System.currentTimeMillis() - this.A0.r));
            z1d z1dVar = null;
            this.E0 = null;
            TLObject tLObject = this.A0.q;
            if (tLObject instanceof rdd) {
                rdd rddVar = (rdd) tLObject;
                this.O = rddVar.query_id;
                str = rddVar.url;
                z = rddVar.same_origin;
                this.E0 = Boolean.valueOf(rddVar.fullsize);
                boolean z2 = this.J0;
                if (!z2) {
                    C(rddVar.fullscreen, !z2, this.j0);
                }
            } else {
                if (tLObject instanceof TLRPC.TL_appWebViewResultUrl) {
                    this.O = 0L;
                    str = ((TLRPC.TL_appWebViewResultUrl) tLObject).url;
                } else if (tLObject instanceof TLRPC.TL_simpleWebViewResultUrl) {
                    this.O = 0L;
                    str = ((TLRPC.TL_simpleWebViewResultUrl) tLObject).url;
                } else {
                    str = null;
                }
                z = false;
            }
            if (str != null && !this.J0) {
                ut6 e0 = ut6.e0(this.L);
                long j = this.A0.c;
                w8d b2 = e0.getMessagesController().b2(Long.valueOf(j));
                if (b2 != null && b2.bot) {
                    int max2 = e0.getUserConfig().K != 0 ? Math.max(1, ((int) (System.currentTimeMillis() / 1000)) - e0.getUserConfig().K) : 60;
                    int i = 0;
                    while (true) {
                        if (i >= e0.p1.size()) {
                            break;
                        }
                        z1d z1dVar2 = (z1d) e0.p1.get(i);
                        if (z1dVar2.peer.user_id == j) {
                            z1dVar = z1dVar2;
                            break;
                        }
                        i++;
                    }
                    if (z1dVar == null) {
                        z1dVar = new z1d();
                        umc umcVar = new umc();
                        z1dVar.peer = umcVar;
                        umcVar.user_id = j;
                        e0.p1.add(z1dVar);
                    }
                    z1dVar.rating = Math.exp(max2 / e0.getMessagesController().X2) + z1dVar.rating;
                    Collections.sort(e0.p1, new ia6((byte) 11));
                    if (e0.p1.size() > 20) {
                        vd4.w(1, e0.p1);
                    }
                    e0.getMessagesStorage().a.b(new ms6(e0, j, 2, z1dVar.rating));
                    e0.getNotificationCenter().k(jq7.X0, new Object[0]);
                }
                this.H.q(this.L, str, z);
            }
            pm.i3(this.y0, max);
            px0 px0Var = this.x;
            if (px0Var != null) {
                px0Var.setFullSize(p());
            }
        }
    }

    @Override // android.app.Dialog
    public final void show() {
        if (pm.O1(getContext())) {
            E(true);
            wx0 wx0Var = this.f;
            wx0Var.setAlpha(0.0f);
            wx0Var.addOnLayoutChangeListener(new kx0(this, (byte) 0));
            super.show();
            this.U0 = false;
            e1.add(this);
        }
    }

    public final void t(boolean z) {
        if (this.H0 == z) {
            return;
        }
        this.H0 = z;
        if (this.d1) {
            int i = g1;
            if (z) {
                g1 = i + 1;
            } else {
                g1 = i - 1;
            }
        }
        if (g1 > 0) {
            pm.h2(n());
        } else {
            pm.P3(n());
        }
    }

    public final boolean v() {
        if (!this.w0) {
            m(false);
            return true;
        }
        w8d b2 = rd7.w1(this.L).b2(Long.valueOf(this.M));
        String m = b2 != null ? wu2.m(0, b2.first_name, b2.last_name) : null;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = m;
        bfVar.X = md6.M0(2131752860, null);
        alertDialog$Builder.j(md6.M0(2131752859, null), new yw0(this));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        bfVar.show();
        ((TextView) bfVar.d(-1)).setTextColor(eve.u0(eve.k7, this.J));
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
        efb efbVar;
        int i;
        ArrayList arrayList;
        int i2;
        int intValue;
        Integer num;
        int i3;
        boolean o = o();
        w8d b2 = rd7.w1(this.L).b2(Long.valueOf(this.M));
        ArrayList<efb> arrayList2 = ut6.e0(this.L).b.bots;
        int size = arrayList2.size();
        byte b = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                efbVar = null;
                break;
            }
            efb efbVar2 = arrayList2.get(i4);
            i4++;
            efbVar = efbVar2;
            if (efbVar.bot_id == this.M) {
                break;
            }
        }
        uv5 uv5Var = this.S0;
        if (uv5Var != null) {
            uv5Var.v();
        }
        uv5 J = uv5.J(this.f, this.J, this.i0 ? this.r0 : this.e0, true);
        this.S0 = J;
        ArrayList arrayList3 = xq0.c(getContext(), this.L, this.M).e;
        HashMap hashMap = this.R0;
        hashMap.clear();
        byte b3 = 10;
        if (arrayList3.isEmpty()) {
            i = -1;
        } else {
            uv5 M = J.M();
            M.b(R.drawable.msg_arrow_back, md6.M0(2131753710, null), new io1(J, b), false);
            M.k();
            int size2 = arrayList3.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList3.get(i5);
                i5++;
                wq0 wq0Var = (wq0) obj;
                String str = wq0Var.c;
                ud udVar = new ud(b3);
                ave aveVar = M.d;
                if (M.e == null) {
                    arrayList = arrayList3;
                    i2 = size2;
                } else {
                    c8 c8Var = new c8(0, M.d, M.e, false, false);
                    arrayList = arrayList3;
                    i2 = size2;
                    c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
                    c8Var.setText(str);
                    c8Var.setSubtext("");
                    Integer num2 = M.C0;
                    if (num2 != null) {
                        intValue = num2.intValue();
                    } else if (M.D0 == null) {
                        c8Var.c(eve.y8, eve.z8);
                        num = M.E0;
                        if (num == null) {
                            c8Var.setSelectorColor(num.intValue());
                        } else {
                            c8Var.i(0.12f, eve.y8);
                        }
                        c8Var.setOnClickListener(new xn1(M, udVar));
                        i3 = M.j0;
                        if (i3 <= 0) {
                            c8Var.setMinimumWidth(pm.M(i3));
                            M.r(c8Var, f2i.o(M.j0, -2));
                        } else {
                            M.r(c8Var, f2i.o(-1, -2));
                        }
                    } else {
                        intValue = eve.u0(eve.y8, aveVar);
                    }
                    Integer num3 = M.D0;
                    c8Var.d(intValue, num3 != null ? num3.intValue() : eve.u0(eve.z8, aveVar));
                    num = M.E0;
                    if (num == null) {
                    }
                    c8Var.setOnClickListener(new xn1(M, udVar));
                    i3 = M.j0;
                    if (i3 <= 0) {
                    }
                }
                hashMap.put(wq0Var, M.B());
                size2 = i2;
                arrayList3 = arrayList;
                b3 = 10;
            }
            i = -1;
            G();
            M.j0 = pm.M(180.0f);
            J.b(R.drawable.menu_download_round, md6.M0(2131753049, null), new x20(J, M, (byte) 2), false);
            J.k();
        }
        J.l(R.drawable.msg_bot, md6.M0(2131752855, null), new xw0(this, (byte) 9), this.P0 == null && !o);
        J.l(R.drawable.msg_settings, md6.M0(2131752840, null), new xw0(this, (byte) 10), this.P0 == null && this.g0);
        J.b(R.drawable.msg_retry, md6.M0(2131752854, null), new xhf(this, o, (byte) 5), false);
        J.l(R.drawable.msg_home, md6.M0(2131754383, null), new xw0(this, (byte) 11), this.P0 == null && b2 != null && b2.bot_has_main_app);
        J.l(R.drawable.menu_intro, md6.M0(2131752837, null), new xw0(this, (byte) 12), this.P0 == null && !o);
        J.l(R.drawable.msg_report, md6.M0(2131752853, null), new xw0(this, (byte) 13), this.P0 == null && !o);
        J.l(R.drawable.msg_delete, md6.M0(2131752858, null), new xw0(this, (byte) 14), this.P0 == null && efbVar != null && (efbVar.show_in_side_menu || efbVar.show_in_attach_menu));
        if (this.V != eve.v0(null, eve.X5, false)) {
            int i6 = pm.B(this.V) >= 0.721f ? i : -15198183;
            int i7 = pm.B(i6) >= 0.721f ? -16777216 : i;
            int q1 = eve.q1(0.85f, i7);
            int q12 = eve.q1(0.1f, i7);
            J.S(i6);
            for (int i8 = 0; i8 < J.A(); i8++) {
                View z = J.z(i8);
                if (z instanceof c8) {
                    c8 c8Var2 = (c8) z;
                    c8Var2.d(i7, q1);
                    c8Var2.setSelectorColor(q12);
                }
            }
        }
        J.Y(5);
        J.d0(-this.n.right, 0.0f);
        J.l0 = true;
        J.t = false;
        J.s = (short) 0;
        J.c0();
    }

    public final void x(e eVar, g8g g8gVar) {
        w8d b2;
        CharSequence charSequence;
        w8d w8dVar;
        t6 t6Var;
        ux0 ux0Var;
        efb efbVar;
        t6 t6Var2;
        r2c q1;
        r2c n1;
        boolean z;
        boolean z2;
        cgb cgbVar;
        this.A0 = g8gVar;
        int i = g8gVar.a;
        this.L = i;
        this.N = g8gVar.b;
        this.M = g8gVar.c;
        this.P = g8gVar.h;
        this.Q = g8gVar.i;
        String str = g8gVar.e;
        this.R = str;
        boolean z3 = g8gVar.g == 6;
        if (z3) {
            b2 = null;
            charSequence = str;
        } else {
            b2 = rd7.w1(i).b2(Long.valueOf(this.M));
            charSequence = hif.r(b2);
        }
        try {
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(pm.M(20.0f));
            charSequence = lw3.m(charSequence, textPaint.getFontMetricsInt(), false, null, 0);
        } catch (Exception unused) {
        }
        ux0 ux0Var2 = this.b0;
        ux0Var2.setTitle(charSequence);
        x8d c2 = z3 ? null : rd7.w1(this.L).c2(this.M);
        byte b = 2;
        ave aveVar = this.J;
        if ((b2 != null && b2.verified) || (c2 != null && (w8dVar = c2.user) != null && w8dVar.verified)) {
            this.Q0 = getContext().getResources().getDrawable(R.drawable.verified_profile).mutate();
            fwe.x(ux0Var2.getTitleTextView(), this.Q0, eve.xi, aveVar, PorterDuff.Mode.SRC_IN);
            this.Q0.setAlpha(jq7.d4);
            ux0Var2.getTitleTextView().setDrawablePadding(pm.M(2.0f));
            ux0Var2.getTitleTextView().i(new xh5(this, b));
        }
        jr0 jr0Var = this.r0;
        if (jr0Var != null) {
            String r = z3 ? g8gVar.e : hif.r(b2);
            boolean z4 = b2 != null && b2.verified;
            jr0Var.a0 = new tre(r, 13.0f, pm.o());
            if (z4) {
                jr0Var.b0 = jr0Var.getContext().getResources().getDrawable(R.drawable.verified_area).mutate();
                jr0Var.c0 = jr0Var.getContext().getResources().getDrawable(R.drawable.verified_check).mutate();
            } else {
                jr0Var.b0 = null;
                jr0Var.c0 = null;
            }
        }
        t6 y = ux0Var2.y();
        y.removeAllViews();
        ArrayList<efb> arrayList = ut6.e0(this.L).b.bots;
        int size = arrayList.size();
        int i2 = 0;
        ux0 ux0Var3 = ux0Var2;
        while (true) {
            if (i2 >= size) {
                t6Var = y;
                ux0Var = ux0Var3;
                efbVar = null;
                break;
            }
            efb efbVar2 = arrayList.get(i2);
            i2++;
            efbVar = efbVar2;
            t6Var = y;
            ux0Var = ux0Var3;
            if (efbVar.bot_id == this.M) {
                break;
            }
            y = t6Var;
            ux0Var3 = ux0Var;
        }
        if (!this.J0 && !z3) {
            if (c2 != null) {
                igb igbVar = c2.bot_info;
                if (igbVar == null || (cgbVar = igbVar.app_settings) == null) {
                    z = false;
                } else {
                    z = false;
                    h(cgbVar, false);
                }
                z2 = true;
            } else {
                z = false;
                z2 = true;
                rd7.w1(this.L).i3(b2, 0, true, new ax0(this, true ? 1 : 0));
            }
            if (g8gVar.p) {
                C(z2, z, this.j0);
            }
        }
        if (this.P0 == null) {
            t6Var2 = t6Var;
            t6Var2.a(R.id.menu_collapse_bot, R.drawable.arrow_more);
        } else {
            t6Var2 = t6Var;
        }
        ir0 ir0Var = new ir0(getContext());
        this.f0 = ir0Var;
        t7 c = t6Var2.c(0, ir0Var);
        this.e0 = c;
        c.setOnClickListener(new cx0(this, (byte) 1));
        ux0Var.setActionBarMenuOnItemClick(new ix0(this, (byte) 0));
        JSONObject u = u(aveVar, false);
        qx0 qx0Var = this.H;
        qx0Var.setBotUser(b2);
        if (!z3) {
            qx0Var.p(this.L, this.M);
            w8d w8dVar2 = g8gVar.m;
            if (efbVar != null && efbVar.show_in_side_menu) {
                ut6.e0(this.L);
                if (!ut6.C0(ut6.i2 ? 1 : 0, this.M)) {
                    if (w8dVar2 == null) {
                        w8dVar2 = rd7.w1(this.L).b2(Long.valueOf(this.M));
                    }
                    if (w8dVar2 != null && w8dVar2.photo != null) {
                        sc4.I(this.L);
                        if (!sc4.M(w8dVar2.photo.photo_small, null, true, true).exists()) {
                            ut6.e0(this.L).o1(vo5.l(this.L, 1, w8dVar2), 0);
                        }
                    }
                }
            }
        }
        if (g8gVar.q != null) {
            s();
            return;
        }
        int i3 = g8gVar.g;
        int i4 = jq7.B1;
        switch (i3) {
            case 0:
                mee meeVar = new mee();
                meeVar.peer = rd7.w1(this.L).n1(this.N);
                meeVar.bot = rd7.w1(this.L).s1(this.M);
                meeVar.platform = "android";
                meeVar.compact = g8gVar.o;
                meeVar.fullscreen = g8gVar.p;
                String str2 = g8gVar.f;
                if (str2 != null) {
                    meeVar.url = str2;
                }
                if (this.P != 0) {
                    u6a.B(this.L);
                    int i5 = this.P;
                    x3c x3cVar = new x3c();
                    x3cVar.reply_to_msg_id = i5;
                    meeVar.reply_to = x3cVar;
                    if (this.Q != 0) {
                        x3cVar.monoforum_peer_id = rd7.w1(this.L).n1(this.Q);
                    }
                } else if (this.Q != 0) {
                    d4c d4cVar = new d4c();
                    meeVar.reply_to = d4cVar;
                    d4cVar.monoforum_peer_id = rd7.w1(this.L).n1(this.Q);
                }
                if (u != null) {
                    vpb vpbVar = new vpb();
                    meeVar.theme_params = vpbVar;
                    vpbVar.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(meeVar, new uw0(this, (byte) 4));
                jq7.f(this.L).b(this, i4);
                break;
            case 1:
                kee keeVar = new kee();
                keeVar.from_switch_webview = (g8gVar.n & 1) != 0;
                keeVar.bot = rd7.w1(this.L).s1(this.M);
                keeVar.platform = "android";
                keeVar.from_side_menu = (g8gVar.n & 2) != 0;
                keeVar.compact = g8gVar.o;
                keeVar.fullscreen = g8gVar.p;
                if (u != null) {
                    vpb vpbVar2 = new vpb();
                    keeVar.theme_params = vpbVar2;
                    vpbVar2.data = u.toString();
                }
                if (!TextUtils.isEmpty(g8gVar.f)) {
                    keeVar.url = g8gVar.f;
                }
                if (!TextUtils.isEmpty(g8gVar.l)) {
                    keeVar.start_param = g8gVar.l;
                }
                ConnectionsManager.getInstance(this.L).sendRequest(keeVar, new uw0(this, (byte) 3));
                break;
            case 2:
                mee meeVar2 = new mee();
                meeVar2.bot = rd7.w1(this.L).s1(this.M);
                meeVar2.peer = rd7.w1(this.L).n1(this.M);
                meeVar2.platform = "android";
                meeVar2.compact = g8gVar.o;
                meeVar2.fullscreen = g8gVar.p;
                meeVar2.url = g8gVar.f;
                if (u != null) {
                    vpb vpbVar3 = new vpb();
                    meeVar2.theme_params = vpbVar3;
                    vpbVar3.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(meeVar2, new uw0(this, (byte) 2));
                jq7.f(this.L).b(this, i4);
                break;
            case 3:
                gee geeVar = new gee();
                xxb xxbVar = new xxb();
                bgb bgbVar = g8gVar.j;
                xxbVar.id = bgbVar.id;
                xxbVar.access_hash = bgbVar.access_hash;
                geeVar.app = xxbVar;
                geeVar.write_allowed = g8gVar.k;
                geeVar.platform = "android";
                if (eVar instanceof ku1) {
                    ku1 ku1Var = (ku1) eVar;
                    q1 = ku1Var.l() != null ? rd7.q1(ku1Var.l()) : rd7.o1(ku1Var.e);
                } else {
                    q1 = rd7.q1(g8gVar.m);
                }
                geeVar.peer = q1;
                geeVar.compact = g8gVar.o;
                geeVar.fullscreen = g8gVar.p;
                if (!TextUtils.isEmpty(g8gVar.l)) {
                    geeVar.start_param = g8gVar.l;
                }
                if (u != null) {
                    vpb vpbVar4 = new vpb();
                    geeVar.theme_params = vpbVar4;
                    vpbVar4.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(geeVar, new uw0(this, (byte) 5), 66);
                break;
            case 4:
                jee jeeVar = new jee();
                jeeVar.bot = rd7.w1(this.L).s1(g8gVar.c);
                jeeVar.platform = "android";
                if (eVar instanceof ku1) {
                    ku1 ku1Var2 = (ku1) eVar;
                    n1 = ku1Var2.l() != null ? rd7.q1(ku1Var2.l()) : rd7.o1(ku1Var2.e);
                } else {
                    n1 = rd7.w1(this.L).n1(g8gVar.b);
                }
                jeeVar.peer = n1;
                jeeVar.compact = g8gVar.o;
                jeeVar.fullscreen = g8gVar.p;
                if (!TextUtils.isEmpty(g8gVar.l)) {
                    jeeVar.start_param = g8gVar.l;
                }
                if (u != null) {
                    vpb vpbVar5 = new vpb();
                    jeeVar.theme_params = vpbVar5;
                    vpbVar5.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequest(jeeVar, new uw0(this, (byte) 0), 66);
                break;
            case 5:
                hee heeVar = new hee();
                heeVar.platform = "android";
                heeVar.query_id = g8gVar.d;
                if (u != null) {
                    vpb vpbVar6 = new vpb();
                    heeVar.theme_params = vpbVar6;
                    vpbVar6.data = u.toString();
                }
                ConnectionsManager.getInstance(this.L).sendRequestTyped(heeVar, new mc((byte) 0), new d(this, (byte) 19), 66);
                break;
            case 6:
                if (!this.J0) {
                    qx0Var.q(this.L, g8gVar.f, false);
                    break;
                }
                break;
        }
    }

    public final void y(final int i, boolean z, boolean z2) {
        final int i2 = this.V;
        eve.a(0.35f, -0.1f, i);
        final tw0 tw0Var = new tw0();
        int i3 = this.Z ? this.V : 0;
        SparseIntArray sparseIntArray = (SparseIntArray) tw0Var.b;
        ave aveVar = this.J;
        tw0Var.i(sparseIntArray, i3, aveVar);
        this.Z = z;
        this.X = im2.h(i) < 0.7210000157356262d;
        tw0Var.i((SparseIntArray) tw0Var.c, this.Z ? i : 0, aveVar);
        if (z2) {
            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
            duration.setInterpolator(q33.f);
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: dx0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    int f = im2.f(floatValue, i2, i);
                    xx0 xx0Var = xx0.this;
                    xx0Var.V = f;
                    xx0Var.i();
                    wx0 wx0Var = xx0Var.f;
                    wx0Var.invalidate();
                    ux0 ux0Var = xx0Var.b0;
                    ux0Var.setBackgroundColor(xx0Var.V);
                    tw0 tw0Var2 = tw0Var;
                    tw0Var2.h(ux0Var, floatValue);
                    xx0Var.a = tw0Var2.c(eve.rj);
                    wx0Var.invalidate();
                }
            });
            duration.addListener(new ox0(this, i2, i, tw0Var));
            duration.start();
        } else {
            this.V = i;
            i();
            wx0 wx0Var = this.f;
            wx0Var.invalidate();
            int i4 = this.V;
            ux0 ux0Var = this.b0;
            ux0Var.setBackgroundColor(i4);
            tw0Var.h(ux0Var, 1.0f);
            this.a = tw0Var.c(eve.rj);
            wx0Var.invalidate();
        }
        J();
    }

    public final void z(boolean z) {
        if (this.d1 == z) {
            return;
        }
        this.d1 = z;
        boolean z2 = this.H0;
        if (z) {
            if (z2) {
                g1++;
            }
        } else if (z2) {
            g1--;
        }
        if (g1 > 0) {
            pm.h2(n());
        } else {
            pm.P3(n());
        }
    }

    @Override // ez0
    public final void b(boolean z) {
    }
}
