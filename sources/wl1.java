// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class wl1 extends bh0 implements ss7, yn5 {
    public final vl1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public d5f Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final qca c0;
    public final q99 d0;
    public final a61 e;
    public boolean e0;
    public final boolean f;
    public ul1 f0;
    public z77 g0;
    public View h;
    public z77 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public tl1 o0;
    public final wue p0;
    public float q0;
    public boolean r;
    public final Paint r0;
    public boolean s;
    public boolean s0;
    public View.OnClickListener t0;
    public int u0;
    public SpannableStringBuilder v0;
    public final int w;
    public boolean w0;
    public final rca x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public wl1(wue wueVar, Context context, boolean z) {
        super(context);
        this.e = new a61(this);
        this.w = zhf.w0;
        this.x = new rca(this);
        this.P = true;
        qca qcaVar = new qca(null);
        this.c0 = qcaVar;
        this.d0 = new q99(this, qcaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new vl1(this);
        this.f = z;
        this.p0 = wueVar;
        qcaVar.b = wueVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return K(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static wl1 y(Context context, na2 na2Var, boolean z, wue wueVar) {
        switch (na2Var.ordinal()) {
            case 13:
                return new ha2(wueVar, context, z);
            case 14:
                return new hd2(wueVar, context, z);
            case 15:
                return new qc2(wueVar, context, z);
            case 16:
                return new hf2(wueVar, context, z);
            case 17:
                kg2 kg2Var = new kg2(wueVar, context, z);
                kg2Var.I0 = -1;
                return kg2Var;
            case 18:
                return new r82(wueVar, context, z);
            case 19:
                return new id2(wueVar, context, z);
            case 20:
                return new jd2(wueVar, context, z);
            default:
                return new wl1(wueVar, context, z);
        }
    }

    public StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void B(Canvas canvas, boolean z) {
        Paint N;
        RectF L;
        if (this.f) {
            if (U() && !z) {
                return;
            }
            if (!U() && z) {
                return;
            }
        }
        int width = getWidth();
        int measuredWidth = getMeasuredWidth() / 2;
        rca rcaVar = this.x;
        if (rcaVar.a(width, measuredWidth) && (L = L(pm.M(4.0f))) != null) {
            rcaVar.c(L, pm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof pr1;
        wue wueVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || ave.h1(wueVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = ave.u0(i, wueVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(of4.e(f, Color.alpha(u0)));
            N = this.m0;
        } else {
            N = N(f, 1);
        }
        z77 z77Var = this.g0;
        if (z77Var == null || !z77Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            rcaVar.b(canvas, N, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        D(canvas, N, z);
    }

    public void F(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        rca rcaVar = this.x;
        rcaVar.getClass();
        canvas.save();
        canvas.translate(rcaVar.g, rcaVar.f);
        pn.drawAnimatedEmojis(canvas, rcaVar.b, rcaVar.k, 0.0f, rcaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        E(canvas);
        canvas.restore();
        if (this.Q != null) {
            this.c0.c(getMeasuredWidth(), this.T, this.S, this.R);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void H(Canvas canvas, boolean z) {
        if (this.f) {
            if (U() && !z) {
                return;
            }
            if (!U() && z) {
                return;
            }
        }
        J(canvas, z, false, null);
    }

    public final void J(Canvas canvas, boolean z, boolean z2, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            d0(0.0f, 0.0f);
            z77 z77Var = this.g0;
            if (z77Var == null || !z77Var.e6()) {
                return;
            }
            q99 q99Var = this.d0;
            q99Var.getClass();
            q99Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            vl1 vl1Var = this.A0;
            float f = vl1Var.b ? vl1Var.c : 1.0f;
            if (z2) {
                q99Var.e(canvas2, f);
            } else {
                q99Var.d(canvas2, f, num);
            }
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter K(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF L(int i) {
        return null;
    }

    public CharSequence M(z77 z77Var) {
        return null;
    }

    public final Paint N(float f, int i) {
        Paint paint;
        ul1 ul1Var = this.f0;
        if (ul1Var != null) {
            c27 c27Var = (c27) ul1Var;
            if (i == 1) {
                y28 y28Var = ((i77) c27Var.d).h;
                y28Var.A0 = true;
                rn0 rn0Var = (rn0) c27Var.c;
                boolean z = y28Var.G0;
                if (rn0Var.r != z) {
                    rn0Var.r = z;
                    if (rn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        pm.p2(colorMatrix, rn0Var.r ? 0.97f : 0.92f);
                        pm.h(colorMatrix, rn0Var.r ? 0.12f : -0.06f);
                        rn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        rn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = rn0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint P(String str) {
        ul1 ul1Var = this.f0;
        if (ul1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((c27) ul1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        wue wueVar = this.p0;
        Paint c = wueVar != null ? wueVar.c(str) : null;
        return c != null ? c : ave.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean U() {
        if (this.l0 >= 0) {
            return false;
        }
        wue wueVar = this.p0;
        return wueVar != null ? wueVar.g() : ave.X.e();
    }

    public final void V() {
        View view = this.h;
        if (view != null) {
            view.invalidate();
        }
        if (!this.w0 || getParent() == null) {
            return;
        }
        View view2 = (View) getParent();
        if (view2.getParent() != null) {
            view2.invalidate();
            ((View) view2.getParent()).invalidate();
        }
    }

    public final void W() {
        tl1 tl1Var = this.o0;
        if (tl1Var != null && tl1Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int X() {
        return -1;
    }

    public boolean Y(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void Z(CharacterStyle characterStyle) {
        if (this.o0 == null || !(characterStyle instanceof URLSpan)) {
            return;
        }
        String url = ((URLSpan) characterStyle).getURL();
        if (url.startsWith("task")) {
            this.o0.n(this, this.g0.S1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.n;
            if (uRLSpan instanceof eff) {
                TLObject tLObject = ((eff) uRLSpan).c;
                if (tLObject instanceof fyb) {
                    xq4.m(this.o0.I(), -this.o0.a(), (fyb) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof eff) {
                TLObject tLObject2 = ((eff) uRLSpan2).c;
                if (tLObject2 instanceof kxb) {
                    this.o0.h0((kxb) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.o0.Q(this, this.g0.S1());
        } else if (url.startsWith("http")) {
            j4h.u(getContext(), url);
        } else {
            this.o0.g0(Long.parseLong(url));
        }
    }

    @Override // yn5
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? rf6.M0(2131748098, "MessageScheduledUntilOnline") : rf6.a0("MessageScheduledOn", null, 2131748134, rf6.u(i, false)) : rf6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            h0(z2);
        }
    }

    public void c0(z77 z77Var, boolean z) {
        ygc ygcVar;
        wl1 wl1Var;
        StaticLayout staticLayout;
        if (z77Var != null) {
            if (this.g0 != z77Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), z77Var.v)) || (!(this.b0 || z77Var.C == null) || z || z77Var.M1))) {
                boolean z2 = n21.a;
                this.v0 = null;
                z77 z77Var2 = this.g0;
                byte b = 0;
                boolean z3 = z77Var2 == null || z77Var2.m1 != z77Var.m1;
                if (!z3) {
                    z77Var.o1 = z77Var2.o1;
                }
                this.g0 = z77Var;
                z77Var.M1 = false;
                this.b0 = z77Var.C != null;
                this.y = 0;
                if (z3 || z77Var.H) {
                    z77Var.H = false;
                    fac facVar = z77Var.k;
                    boolean z4 = (facVar == null || (ygcVar = facVar.reactions) == null || !ygcVar.reactions_as_tags) ? false : true;
                    boolean e6 = z77Var.e6();
                    wue wueVar = this.p0;
                    q99 q99Var = this.d0;
                    if (e6) {
                        q99Var.r(z77Var, z4, wueVar);
                    } else {
                        q99Var.r(null, false, wueVar);
                    }
                }
                if (z77Var.J0 != -1) {
                    u8i.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(pm.M(250.0f), wj5.a(z77Var.v, (TextPaint) P("paintChatActionText")));
                    hx8 X0 = vg1.X0(z77Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                na2 na2Var = z77Var.U;
                na2 na2Var2 = na2.b;
                if (na2Var == na2Var2) {
                    na2Var2 = na2.a(z77Var);
                }
                boolean z5 = na2Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != z77Var && this.o0 != null) {
                    this.h0 = z77Var;
                    post(new xi1(this, z77Var, (byte) 4));
                }
                t(z77Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = pm.M(33.0f);
                    d5f d5fVar = this.Q;
                    if (d5fVar == null) {
                        wl1Var = this;
                        d5f d5fVar2 = new d5f(this.w, wl1Var, this.p0, this.c0, true);
                        wl1Var.Q = d5fVar2;
                        d5fVar2.t = new sl1(wl1Var, b);
                        d5fVar = d5fVar2;
                    } else {
                        wl1Var = this;
                    }
                    if (!d5fVar.e(wl1Var.g0)) {
                        wl1Var.Q.b();
                        wl1Var.Q = null;
                        wl1Var.O = 0;
                    } else if (wl1Var.s0) {
                        wl1Var.Q.a();
                    }
                } else {
                    wl1Var = this;
                    d5f d5fVar3 = wl1Var.Q;
                    if (d5fVar3 != null) {
                        d5fVar3.b();
                        wl1Var.Q = null;
                    }
                    wl1Var.O = 0;
                }
                int paddingTop = wl1Var.getPaddingTop();
                int i = wl1Var.O;
                if (paddingTop != i) {
                    wl1Var.setPadding(0, i, 0, 0);
                }
                xq4.b(z77Var);
                wl1Var.requestLayout();
            }
        }
    }

    public final void d0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ws7.r4) {
            invalidate();
        } else if (i == ws7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    @Override // yn5
    public final boolean e() {
        return false;
    }

    public final void e0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(en2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public final void f0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public boolean g0() {
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // bh0
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override // bh0
    public int getBoundsRight() {
        return (this.M / 2) + this.x.o;
    }

    public int getCardExtraHeight() {
        return 0;
    }

    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public r77 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public tl1 getDelegate() {
        return this.o0;
    }

    @Override // yn5
    public float getDeltaBottom() {
        return 0.0f;
    }

    public float getDeltaLeft() {
        return 0.0f;
    }

    public float getDeltaRight() {
        return 0.0f;
    }

    public float getDeltaTop() {
        return 0.0f;
    }

    public na2 getItemType() {
        return na2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // yn5
    public z77 getMessageObject() {
        return this.g0;
    }

    public ImageReceiver getPhotoImage() {
        return null;
    }

    public int getPillLeft() {
        return this.x.n;
    }

    public int getPillRight() {
        return this.x.o;
    }

    public q99 getReactionsLayout() {
        return this.d0;
    }

    public wue getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        rca rcaVar = this.x;
        return rcaVar.f + rcaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        z77 z77Var = this.g0;
        return (z77Var == null || !z77Var.t2) ? (TextPaint) P("paintChatActionText") : (TextPaint) P("paintChatActionText2");
    }

    public int getTextTopOffset() {
        return 0;
    }

    public int getTextWidth() {
        return this.x.c;
    }

    public int getTextY() {
        return this.x.f;
    }

    public vl1 getTransitionParams() {
        return this.A0;
    }

    public final void h0(boolean z) {
        if (getMeasuredWidth() != 0) {
            z(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (this.a0) {
            v();
        } else if (z) {
            pm.h3(new sl1(this, (byte) 1));
        } else {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        V();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // yn5
    public final boolean j() {
        return false;
    }

    @Override // yn5
    public final boolean k() {
        return false;
    }

    @Override // yn5
    public final void l(rqc rqcVar, boolean z, float f, float f2) {
        tl1 tl1Var = this.o0;
        if (tl1Var != null) {
            tl1Var.y(this, rqcVar, z, f, f2);
        }
    }

    @Override // bh0
    public final boolean o() {
        tl1 tl1Var = this.o0;
        if (tl1Var == null) {
            return false;
        }
        if (tl1Var.T0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        tl1 tl1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (tl1Var = this.o0) == null || tl1Var.i()) ? false : true;
        rca rcaVar = this.x;
        rcaVar.k = pn.update(0, rcaVar.a, z, rcaVar.k, rcaVar.b);
        ws7.e().b(this, ws7.r4);
        q99 q99Var = this.d0;
        ArrayList arrayList = q99Var.s;
        q99Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((n99) arrayList.get(i)).a();
        }
        d5f d5fVar = this.Q;
        if (d5fVar != null) {
            d5fVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        rca rcaVar = this.x;
        pn.release(rcaVar.a, rcaVar.k);
        ws7.e().n(this, ws7.r4);
        this.A0.a = false;
        this.d0.p();
        d5f d5fVar = this.Q;
        if (d5fVar != null) {
            d5fVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        B(canvas, false);
        C(canvas);
        rca rcaVar = this.x;
        StaticLayout staticLayout = rcaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        tl1 tl1Var = this.o0;
        boolean z = tl1Var == null || tl1Var.i();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = rcaVar.h;
        if (rcaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(rcaVar.g, rcaVar.f);
            canvas.save();
            ssa.d(canvas, arrayList);
            rcaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                pn.drawAnimatedEmojis(canvas2, rcaVar.b, rcaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ssa ssaVar = (ssa) obj;
                ssaVar.h(rcaVar.b.getPaint().getColor());
                ssaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        H(canvas2, false);
        vl1 vl1Var = this.A0;
        vl1Var.a = true;
        vl1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        z77 z77Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && z77Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : z77Var.v);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new q1((Object) this, (Object) characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.v0 = spannableStringBuilder;
        }
        if (Build.VERSION.SDK_INT < 24) {
            accessibilityNodeInfo.setContentDescription(spannableStringBuilder.toString());
        } else {
            accessibilityNodeInfo.setText(spannableStringBuilder);
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        z77 z77Var = this.g0;
        rca rcaVar = this.x;
        if (z77Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), pm.M(14.0f) + this.O + rcaVar.d);
            return;
        }
        a0();
        int max = Math.max(pm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        int cardExtraHeight = z77Var != null ? getCardExtraHeight() : 0;
        int X = X();
        q99 q99Var = this.d0;
        if (X >= 0 && !q99Var.p) {
            int M = pm.M(8.0f) + q99Var.m;
            q99Var.n = M;
            X += M;
        }
        if (this.g0 != null && !q99Var.p) {
            int M2 = pm.M(8.0f) + q99Var.m;
            q99Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (X >= 0) {
            setMeasuredDimension(max, i3 + X);
        } else {
            setMeasuredDimension(max, pm.M(14.0f) + i3 + rcaVar.d + cardExtraHeight);
        }
        q99Var.c = (getMeasuredHeight() - getPaddingTop()) - q99Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        fac facVar;
        boolean z;
        fac facVar2;
        z77 z77Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        rca rcaVar = this.x;
        boolean z2 = true;
        if (z77Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= rcaVar.n && f <= rcaVar.o) {
                        this.s = true;
                        return true;
                    }
                } else if (this.s) {
                    if (motionEvent.getAction() == 1) {
                        this.t0.onClick(this);
                        this.s = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.s = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        d5f d5fVar = this.Q;
        if ((d5fVar != null && d5fVar.d(motionEvent, false)) || Y(motionEvent, false) || this.d0.c(motionEvent) || Y(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (facVar2 = z77Var.k) != null && d0f.g(facVar2.action, udc.class, vdc.class, wdc.class)) {
                this.r = true;
                s();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                n();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < rcaVar.n || f > rcaVar.o) {
                        this.s = false;
                    }
                } else if (motionEvent.getAction() == 1) {
                    View.OnClickListener onClickListener = this.t0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.s = false;
                } else if (motionEvent.getAction() == 3) {
                    this.s = false;
                }
            } else if (this.r) {
                int action = motionEvent.getAction();
                a61 a61Var = this.e;
                if (action == 1) {
                    this.r = false;
                    a61Var.c(false);
                    if (this.o0 != null && z77Var.C != null && (facVar = z77Var.k) != null && d0f.g(facVar.action, xdc.class, ydc.class, udc.class, vdc.class, wdc.class)) {
                        this.o0.Q(this, this.g0.S1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    a61Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = rcaVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= rcaVar.e) {
                    float f2 = rcaVar.f;
                    if (y >= f2 && f <= r9 + rcaVar.c && y <= r10 + rcaVar.d) {
                        float f3 = f - rcaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = rcaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= rcaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = rcaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = z77Var.v;
                if (charSequence instanceof Spannable) {
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(i, i, URLSpan.class);
                    if (uRLSpanArr.length == 0) {
                        this.n = null;
                    } else {
                        if (motionEvent.getAction() == 0) {
                            this.n = uRLSpanArr[0];
                        } else {
                            URLSpan uRLSpan = uRLSpanArr[0];
                            URLSpan uRLSpan2 = this.n;
                            if (uRLSpan == uRLSpan2) {
                                Z(uRLSpan2);
                            }
                        }
                        z = z2;
                    }
                    z2 = z;
                    z = z2;
                }
            }
            this.n = null;
        }
        return !z ? super.onTouchEvent(motionEvent) : z;
    }

    public void setAlwaysVisibleToUser(boolean z) {
        this.e0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.k0 = charSequence;
        if (charSequence != null) {
            h0(false);
        }
    }

    public void setDelegate(tl1 tl1Var) {
        this.o0 = tl1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.x0 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.h = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.w0 = z;
    }

    public void setMessageObject(z77 z77Var) {
        c0(z77Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.t0 = onClickListener;
    }

    public void setOverrideBackgroundColor(int i) {
        this.l0 = i;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.u0 = i;
    }

    public void setPaintsOverride(ul1 ul1Var) {
        this.f0 = ul1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            W();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        rca rcaVar = this.x;
        rcaVar.j = z;
        ArrayList arrayList = rcaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ssa) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        fac facVar;
        gac gacVar;
        int i;
        mfc mfcVar;
        iqb O0;
        s8d s8dVar;
        z77 z77Var = this.g0;
        if (z77Var != null) {
            charSequence = M(z77Var);
            if (charSequence == null) {
                boolean u3 = z77Var.u3();
                int i2 = this.w;
                if (u3) {
                    charSequence = z77Var.k.media.user_id != zhf.h(i2).e() ? h9b.e(new Object[0], 2131750796, true) : h9b.e(new Object[]{gg7.w1(i2).b2(Long.valueOf(z77.E0(z77Var.k))).first_name}, 2131750795, true);
                } else {
                    tl1 tl1Var = this.o0;
                    if (tl1Var != null && tl1Var.b() == 0 && z77.R4(z77Var)) {
                        fyb g = gg7.w1(i2).m4.g(-z77.E0(z77Var.k), z77.j2(i2, z77Var.k, true, false));
                        int i3 = xq4.a;
                        if (g != null) {
                            gac gacVar2 = z77Var.k.action;
                            if (gacVar2 instanceof zdc) {
                                charSequence = pm.L2(rf6.M0(2131743414, null), xq4.j(g, null, null), "%s");
                            } else if (gacVar2 instanceof aec) {
                                aec aecVar = (aec) gacVar2;
                                long d1 = z77Var.d1();
                                boolean D = nth.D(d1);
                                int i4 = z77Var.K1;
                                if (D) {
                                    s8dVar = gg7.w1(i4).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = gg7.w1(i4).O0(Long.valueOf(-d1));
                                    s8dVar = null;
                                }
                                String m = s8dVar != null ? uv2.m(0, s8dVar.first_name, s8dVar.last_name) : O0 != null ? O0.title : null;
                                int i5 = aecVar.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = pm.L2(rf6.M0(aecVar.hidden ? 2131743432 : 2131743418, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = pm.L2(pm.L2(rf6.M0(aecVar.closed ? 2131743415 : 2131743410, null), xq4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            gyb gybVar = new gyb();
                                            gybVar.icon_emoji_id = aecVar.icon_emoji_id;
                                            gybVar.title = aecVar.title;
                                            charSequence = pm.L2(pm.L2(rf6.M0(2131743411, null), xq4.j(gybVar, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = pm.L2(pm.L2(rf6.M0(2131743412, null), aecVar.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        gyb gybVar2 = new gyb();
                                        gybVar2.icon_emoji_id = aecVar.icon_emoji_id;
                                        gybVar2.title = "";
                                        charSequence = pm.L2(pm.L2(rf6.M0(2131743413, null), xq4.j(gybVar2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                fac facVar2 = z77Var.k;
                if (facVar2 == null || (mfcVar = facVar2.media) == null || mfcVar.ttl_seconds == 0) {
                    charSequence = pn.cloneSpans(z77Var.v);
                } else if (mfcVar.photo != null) {
                    charSequence = rf6.M0(2131753900, null);
                } else {
                    TLRPC.Document document = mfcVar.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((mfcVar instanceof rfc) && document == null)) ? mfcVar.voice ? rf6.M0(2131753882, null) : mfcVar.round ? rf6.M0(2131753893, null) : rf6.M0(2131753885, null) : pn.cloneSpans(z77Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        z77 z77Var2 = this.g0;
        CharSequence charSequence2 = (z77Var2 == null || !z77Var2.k2) ? charSequence : "";
        if (z77Var2 != null && (facVar = z77Var2.k) != null && (gacVar = facVar.action) != null) {
            if (gacVar instanceof xdc) {
                i = R.drawable.mini_checklist_add;
            } else if (gacVar instanceof ydc) {
                ydc ydcVar = (ydc) gacVar;
                i = ydcVar.incompleted.size() > ydcVar.completed.size() ? R.drawable.mini_checklist_undone : R.drawable.mini_checklist_done;
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                spannableStringBuilder.insert(0, (CharSequence) "i ");
                spannableStringBuilder.setSpan(new fn2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        z(this.y, charSequence2);
        if (w()) {
            rca rcaVar = this.x;
            rcaVar.b = null;
            rcaVar.c = 0;
            rcaVar.d = 0;
            rcaVar.f = 0;
            rcaVar.m = true;
            Stack stack = rcaVar.i;
            ArrayList arrayList = rcaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            pn.release(rcaVar.a, rcaVar.k);
            rcaVar.k = null;
        }
        if (z77Var != null) {
            u(charSequence2);
        }
        int M = pm.M(12.0f);
        q99 q99Var = this.d0;
        q99Var.b = M;
        q99Var.o(this.y - pm.M(24.0f), 1);
    }

    public boolean w() {
        return false;
    }

    public final boolean x(float f, int i) {
        q99 q99Var = this.d0;
        if (!q99Var.H) {
            return false;
        }
        float y = getY() + q99Var.c;
        return y > f && (y + ((float) q99Var.m)) - ((float) pm.M(16.0f)) < ((float) i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0108 A[LOOP:0: B:31:0x0106->B:32:0x0108, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(int i, CharSequence charSequence) {
        int i2;
        float min;
        int size;
        int i3;
        tl1 tl1Var;
        int M = i - pm.M(30.0f);
        if (this.L) {
            M -= pm.M(64.0f);
        }
        int O = O(M);
        if (O >= 0) {
            int i4 = this.u0;
            if (i4 > 0) {
                O = Math.min(i4, O);
            }
            TextPaint textLayoutPaint = getTextLayoutPaint();
            textLayoutPaint.linkColor = textLayoutPaint.getColor();
            z77 z77Var = this.g0;
            boolean z = z77Var == null || !z77Var.k2;
            StaticLayout A = A(O, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + pm.M(7.0f);
            boolean z2 = (!this.f || (tl1Var = this.o0) == null || tl1Var.i()) ? false : true;
            rca rcaVar = this.x;
            Stack stack = rcaVar.i;
            wl1 wl1Var = rcaVar.a;
            ArrayList arrayList = rcaVar.h;
            rcaVar.b = A;
            rcaVar.m = true;
            rcaVar.k = pn.update(0, wl1Var, z2, rcaVar.k, A);
            rcaVar.c = 0;
            rcaVar.d = 0;
            if (z) {
                try {
                    int lineCount = A.getLineCount();
                    int i5 = 0;
                    while (i5 < lineCount) {
                        try {
                            min = Math.min(A.getLineWidth(i5), O);
                            i2 = textTopOffset;
                        } catch (Exception e) {
                            e = e;
                            i2 = textTopOffset;
                        }
                        try {
                            rcaVar.d = (int) Math.max(rcaVar.d, Math.ceil(A.getLineBottom(i5)));
                            try {
                                rcaVar.c = (int) Math.max(rcaVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                qe4.g(e, true);
                                rcaVar.e = (i - rcaVar.c) / 2;
                                rcaVar.f = i2;
                                rcaVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : rcaVar.e;
                                stack.addAll(arrayList);
                                arrayList.clear();
                                if (charSequence instanceof Spannable) {
                                }
                                size = arrayList.size();
                                i3 = 0;
                                while (i3 < size) {
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            qe4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            rcaVar.e = (i - rcaVar.c) / 2;
            rcaVar.f = i2;
            rcaVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : rcaVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = rcaVar.e;
                ssa.a(wl1Var, A, i6, rcaVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((ssa) obj).invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        V();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        V();
    }

    public void a0() {
    }

    public void C(Canvas canvas) {
    }

    public void E(Canvas canvas) {
    }

    public int O(int i) {
        return i;
    }

    public void u(CharSequence charSequence) {
    }

    @Override // yn5
    public final void b(boolean z, boolean z2) {
    }

    public wl1(Context context) {
        this(null, context, false);
    }

    public void D(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(z77 z77Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
