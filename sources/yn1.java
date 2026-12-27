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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class yn1 extends ai0 implements m28, pw5 {
    public final xn1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public s0e Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final hqa c0;
    public final ll9 d0;
    public final o71 e;
    public boolean e0;
    public final boolean f;
    public wn1 f0;
    public hh7 g0;
    public View h;
    public hh7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public vn1 o0;
    public final bqd p0;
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
    public final iqa x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public yn1(bqd bqdVar, Context context, boolean z) {
        super(context);
        this.e = new o71(this);
        this.w = aee.w0;
        this.x = new iqa(this);
        this.P = true;
        hqa hqaVar = new hqa(null);
        this.c0 = hqaVar;
        this.d0 = new ll9(this, hqaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new xn1(this);
        this.f = z;
        this.p0 = bqdVar;
        hqaVar.b = bqdVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return J(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static yn1 x(Context context, wd2 wd2Var, boolean z, bqd bqdVar) {
        switch (wd2Var.ordinal()) {
            case 13:
                return new qd2(bqdVar, context, z);
            case 14:
                return new yg2(bqdVar, context, z);
            case 15:
                return new gg2(bqdVar, context, z);
            case 16:
                return new fj2(bqdVar, context, z);
            case 17:
                ik2 ik2Var = new ik2(bqdVar, context, z);
                ik2Var.I0 = -1;
                return ik2Var;
            case 18:
                return new yb2(bqdVar, context, z);
            case 19:
                return new zg2(bqdVar, context, z);
            case 20:
                return new ah2(bqdVar, context, z);
            default:
                return new yn1(bqdVar, context, z);
        }
    }

    public StaticLayout A(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void B(Canvas canvas, boolean z) {
        Paint M;
        RectF K;
        if (this.f) {
            if (T() && !z) {
                return;
            }
            if (!T() && z) {
                return;
            }
        }
        int width = getWidth();
        int measuredWidth = getMeasuredWidth() / 2;
        iqa iqaVar = this.x;
        if (iqaVar.a(width, measuredWidth) && (K = K(an.M(4.0f))) != null) {
            iqaVar.c(K, an.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof ut1;
        bqd bqdVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || fqd.h1(bqdVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = fqd.u0(i, bqdVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(jl4.f(f, Color.alpha(u0)));
            M = this.m0;
        } else {
            M = M(f, 1);
        }
        hh7 hh7Var = this.g0;
        if (hh7Var == null || !hh7Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            iqaVar.b(canvas, M, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        D(canvas, M, z);
    }

    public void G(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        iqa iqaVar = this.x;
        iqaVar.getClass();
        canvas.save();
        canvas.translate(iqaVar.g, iqaVar.f);
        ao.drawAnimatedEmojis(canvas, iqaVar.b, iqaVar.k, 0.0f, iqaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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
            if (T() && !z) {
                return;
            }
            if (!T() && z) {
                return;
            }
        }
        I(canvas, z, false, null);
    }

    public final void I(Canvas canvas, boolean z, boolean z2, Integer num) {
        Canvas canvas2;
        float alpha = z ? getAlpha() : 1.0f;
        if (alpha > 0.0f) {
            d0(0.0f, 0.0f);
            hh7 hh7Var = this.g0;
            if (hh7Var == null || !hh7Var.c6()) {
                return;
            }
            ll9 ll9Var = this.d0;
            ll9Var.getClass();
            ll9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            xn1 xn1Var = this.A0;
            float f = xn1Var.b ? xn1Var.c : 1.0f;
            if (z2) {
                ll9Var.e(canvas2, f);
            } else {
                ll9Var.d(canvas2, f, num);
            }
            if (alpha < 1.0f) {
                canvas2.restore();
            }
        }
    }

    public final ColorFilter J(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF K(int i) {
        return null;
    }

    public CharSequence L(hh7 hh7Var) {
        return null;
    }

    public final Paint M(float f, int i) {
        Paint paint;
        wn1 wn1Var = this.f0;
        if (wn1Var != null) {
            s63 s63Var = (s63) wn1Var;
            if (i == 1) {
                kc8 kc8Var = ((ng7) s63Var.d).h;
                kc8Var.A0 = true;
                to0 to0Var = (to0) s63Var.c;
                boolean z = kc8Var.G0;
                if (to0Var.r != z) {
                    to0Var.r = z;
                    if (to0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        an.p2(colorMatrix, to0Var.r ? 0.97f : 0.92f);
                        an.h(colorMatrix, to0Var.r ? 0.12f : -0.06f);
                        to0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        to0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = to0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint Q(String str) {
        wn1 wn1Var = this.f0;
        if (wn1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((s63) wn1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        bqd bqdVar = this.p0;
        Paint c = bqdVar != null ? bqdVar.c(str) : null;
        return c != null ? c : fqd.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 >= 0) {
            return false;
        }
        bqd bqdVar = this.p0;
        return bqdVar != null ? bqdVar.g() : fqd.X.e();
    }

    public final void U() {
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

    public final void V() {
        vn1 vn1Var = this.o0;
        if (vn1Var != null && vn1Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int W() {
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
            this.o0.o(this, this.g0.R1(), Integer.parseInt(url.substring(5)));
            return;
        }
        if (url.startsWith("topic")) {
            URLSpan uRLSpan = this.n;
            if (uRLSpan instanceof dbe) {
                TLObject tLObject = ((dbe) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    ix4.m(this.o0.y(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof dbe) {
                TLObject tLObject2 = ((dbe) uRLSpan2).c;
                if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                    this.o0.z((TLRPC.TL_chatInviteExported) tLObject2);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("game")) {
            this.o0.G(this, this.g0.R1());
        } else if (url.startsWith("http")) {
            f31.u(getContext(), url);
        } else {
            this.o0.b0(Long.parseLong(url));
        }
    }

    @Override // pw5
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? oo6.M0(2131748131, "MessageScheduledUntilOnline") : oo6.a0("MessageScheduledOn", null, 2131748167, oo6.u(i, false)) : oo6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            i0(z2);
        }
    }

    @Override // pw5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        vn1 vn1Var = this.o0;
        if (vn1Var != null) {
            vn1Var.D(this, reactionCount, z, f, f2);
        }
    }

    public void c0(hh7 hh7Var, boolean z) {
        TLRPC.TL_messageReactions tL_messageReactions;
        yn1 yn1Var;
        StaticLayout staticLayout;
        if (hh7Var != null) {
            if (this.g0 != hh7Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), hh7Var.v)) || (!(this.b0 || hh7Var.C == null) || z || hh7Var.M1))) {
                boolean z2 = z31.a;
                this.v0 = null;
                hh7 hh7Var2 = this.g0;
                byte b = 0;
                boolean z3 = hh7Var2 == null || hh7Var2.m1 != hh7Var.m1;
                if (!z3) {
                    hh7Var.o1 = hh7Var2.o1;
                }
                this.g0 = hh7Var;
                hh7Var.M1 = false;
                this.b0 = hh7Var.C != null;
                this.y = 0;
                if (z3 || hh7Var.H) {
                    hh7Var.H = false;
                    TLRPC.Message message = hh7Var.k;
                    boolean z4 = (message == null || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                    boolean c6 = hh7Var.c6();
                    bqd bqdVar = this.p0;
                    ll9 ll9Var = this.d0;
                    if (c6) {
                        ll9Var.r(hh7Var, z4, bqdVar);
                    } else {
                        ll9Var.r(null, false, bqdVar);
                    }
                }
                if (hh7Var.J0 != -1) {
                    y4h.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(an.M(250.0f), ls5.a(hh7Var.v, (TextPaint) Q("paintChatActionText")));
                    o89 X0 = ti1.X0(hh7Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                wd2 wd2Var = hh7Var.U;
                wd2 wd2Var2 = wd2.b;
                if (wd2Var == wd2Var2) {
                    wd2Var2 = wd2.a(hh7Var);
                }
                boolean z5 = wd2Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != hh7Var && this.o0 != null) {
                    this.h0 = hh7Var;
                    post(new wk1(this, hh7Var, (byte) 4));
                }
                r(hh7Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = an.M(33.0f);
                    s0e s0eVar = this.Q;
                    if (s0eVar == null) {
                        yn1Var = this;
                        s0e s0eVar2 = new s0e(this.w, yn1Var, this.p0, this.c0, true);
                        yn1Var.Q = s0eVar2;
                        s0eVar2.t = new un1(yn1Var, b);
                        s0eVar = s0eVar2;
                    } else {
                        yn1Var = this;
                    }
                    if (!s0eVar.e(yn1Var.g0)) {
                        yn1Var.Q.b();
                        yn1Var.Q = null;
                        yn1Var.O = 0;
                    } else if (yn1Var.s0) {
                        yn1Var.Q.a();
                    }
                } else {
                    yn1Var = this;
                    s0e s0eVar3 = yn1Var.Q;
                    if (s0eVar3 != null) {
                        s0eVar3.b();
                        yn1Var.Q = null;
                    }
                    yn1Var.O = 0;
                }
                int paddingTop = yn1Var.getPaddingTop();
                int i = yn1Var.O;
                if (paddingTop != i) {
                    yn1Var.setPadding(0, i, 0, 0);
                }
                ix4.b(hh7Var);
                yn1Var.requestLayout();
            }
        }
    }

    public final void d0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.o1) {
            setSpoilersSuppressed(false);
        } else if (i == q28.r4) {
            invalidate();
        } else if (i == q28.n1) {
            setSpoilersSuppressed(true);
        }
    }

    @Override // pw5
    public final boolean f() {
        return false;
    }

    public final void f0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(fr2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public final void g0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // ai0
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override // ai0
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

    public zg7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public vn1 getDelegate() {
        return this.o0;
    }

    @Override // pw5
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

    public wd2 getItemType() {
        return wd2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // pw5
    public hh7 getMessageObject() {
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

    public ll9 getReactionsLayout() {
        return this.d0;
    }

    public bqd getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        iqa iqaVar = this.x;
        return iqaVar.f + iqaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        hh7 hh7Var = this.g0;
        return (hh7Var == null || !hh7Var.t2) ? (TextPaint) Q("paintChatActionText") : (TextPaint) Q("paintChatActionText2");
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

    public xn1 getTransitionParams() {
        return this.A0;
    }

    @Override // pw5
    public final boolean h() {
        return false;
    }

    public boolean h0() {
        return false;
    }

    public final void i0(boolean z) {
        if (getMeasuredWidth() != 0) {
            z(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (this.a0) {
            t();
        } else if (z) {
            an.h3(new un1(this, (byte) 1));
        } else {
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        U();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // pw5
    public final boolean j() {
        return false;
    }

    @Override // ai0
    public final boolean l() {
        vn1 vn1Var = this.o0;
        if (vn1Var == null) {
            return false;
        }
        if (vn1Var.X0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        vn1 vn1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (vn1Var = this.o0) == null || vn1Var.i()) ? false : true;
        iqa iqaVar = this.x;
        iqaVar.k = ao.update(0, iqaVar.a, z, iqaVar.k, iqaVar.b);
        q28.e().b(this, q28.r4);
        ll9 ll9Var = this.d0;
        ArrayList arrayList = ll9Var.s;
        ll9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((il9) arrayList.get(i)).a();
        }
        s0e s0eVar = this.Q;
        if (s0eVar != null) {
            s0eVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        iqa iqaVar = this.x;
        ao.release(iqaVar.a, iqaVar.k);
        q28.e().n(this, q28.r4);
        this.A0.a = false;
        this.d0.p();
        s0e s0eVar = this.Q;
        if (s0eVar != null) {
            s0eVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        B(canvas, false);
        C(canvas);
        iqa iqaVar = this.x;
        StaticLayout staticLayout = iqaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            t();
        }
        vn1 vn1Var = this.o0;
        boolean z = vn1Var == null || vn1Var.i();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = iqaVar.h;
        if (iqaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(iqaVar.g, iqaVar.f);
            canvas.save();
            s7b.d(canvas, arrayList);
            iqaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                ao.drawAnimatedEmojis(canvas2, iqaVar.b, iqaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                s7b s7bVar = (s7b) obj;
                s7bVar.h(iqaVar.b.getPaint().getColor());
                s7bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        H(canvas2, false);
        xn1 xn1Var = this.A0;
        xn1Var.a = true;
        xn1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        hh7 hh7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && hh7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : hh7Var.v);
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
        hh7 hh7Var = this.g0;
        iqa iqaVar = this.x;
        if (hh7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(14.0f) + this.O + iqaVar.d);
            return;
        }
        a0();
        int max = Math.max(an.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            t();
        }
        int cardExtraHeight = hh7Var != null ? getCardExtraHeight() : 0;
        int W = W();
        ll9 ll9Var = this.d0;
        if (W >= 0 && !ll9Var.p) {
            int M = an.M(8.0f) + ll9Var.m;
            ll9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !ll9Var.p) {
            int M2 = an.M(8.0f) + ll9Var.m;
            ll9Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i3 + W);
        } else {
            setMeasuredDimension(max, an.M(14.0f) + i3 + iqaVar.d + cardExtraHeight);
        }
        ll9Var.c = (getMeasuredHeight() - getPaddingTop()) - ll9Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        TLRPC.Message message2;
        hh7 hh7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        iqa iqaVar = this.x;
        boolean z2 = true;
        if (hh7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= iqaVar.n && f <= iqaVar.o) {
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
        s0e s0eVar = this.Q;
        if ((s0eVar != null && s0eVar.d(motionEvent, false)) || Y(motionEvent, false) || this.d0.c(motionEvent) || Y(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = hh7Var.k) != null && svd.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                q();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                k();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < iqaVar.n || f > iqaVar.o) {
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
                o71 o71Var = this.e;
                if (action == 1) {
                    this.r = false;
                    o71Var.c(false);
                    if (this.o0 != null && hh7Var.C != null && (message = hh7Var.k) != null && svd.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.G(this, this.g0.R1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    o71Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = iqaVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= iqaVar.e) {
                    float f2 = iqaVar.f;
                    if (y >= f2 && f <= r9 + iqaVar.c && y <= r10 + iqaVar.d) {
                        float f3 = f - iqaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = iqaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= iqaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = iqaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = hh7Var.v;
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
            i0(false);
        }
    }

    public void setDelegate(vn1 vn1Var) {
        this.o0 = vn1Var;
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

    public void setMessageObject(hh7 hh7Var) {
        c0(hh7Var, false);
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

    public void setPaintsOverride(wn1 wn1Var) {
        this.f0 = wn1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        iqa iqaVar = this.x;
        iqaVar.j = z;
        ArrayList arrayList = iqaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((s7b) obj).invalidateSelf();
        }
    }

    public final void t() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat O0;
        TLRPC.User user;
        hh7 hh7Var = this.g0;
        if (hh7Var != null) {
            charSequence = L(hh7Var);
            if (charSequence == null) {
                boolean s3 = hh7Var.s3();
                int i2 = this.w;
                if (s3) {
                    charSequence = hh7Var.k.media.user_id != aee.h(i2).e() ? epb.e(new Object[0], 2131750796, true) : epb.e(new Object[]{wp7.w1(i2).b2(Long.valueOf(hh7.E0(hh7Var.k))).first_name}, 2131750795, true);
                } else {
                    vn1 vn1Var = this.o0;
                    if (vn1Var != null && vn1Var.c() == 0 && hh7.P4(hh7Var)) {
                        TLRPC.TL_forumTopic g = wp7.w1(i2).m4.g(-hh7.E0(hh7Var.k), hh7.i2(i2, hh7Var.k, true, false));
                        int i3 = ix4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = hh7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = an.L2(oo6.M0(2131743450, null), ix4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = hh7Var.d1();
                                boolean D = cm3.D(d1);
                                int i4 = hh7Var.K1;
                                if (D) {
                                    user = wp7.w1(i4).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = wp7.w1(i4).O0(Long.valueOf(-d1));
                                    user = null;
                                }
                                String m = user != null ? a03.m(0, user.first_name, user.last_name) : O0 != null ? O0.title : null;
                                int i5 = tL_messageActionTopicEdit.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = an.L2(oo6.M0(tL_messageActionTopicEdit.hidden ? 2131743468 : 2131743454, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = an.L2(an.L2(oo6.M0(tL_messageActionTopicEdit.closed ? 2131743451 : 2131743446, null), ix4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = an.L2(an.L2(oo6.M0(2131743447, null), ix4.j(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = an.L2(an.L2(oo6.M0(2131743448, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = an.L2(an.L2(oo6.M0(2131743449, null), ix4.j(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = hh7Var.k;
                if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                    charSequence = ao.cloneSpans(hh7Var.v);
                } else if (messageMedia.photo != null) {
                    charSequence = oo6.M0(2131753900, null);
                } else {
                    TLRPC.Document document = messageMedia.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? oo6.M0(2131753882, null) : messageMedia.round ? oo6.M0(2131753893, null) : oo6.M0(2131753885, null) : ao.cloneSpans(hh7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        hh7 hh7Var2 = this.g0;
        CharSequence charSequence2 = (hh7Var2 == null || !hh7Var2.k2) ? charSequence : "";
        if (hh7Var2 != null && (message = hh7Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i = R.drawable.mini_checklist_add;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                i = tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size() ? R.drawable.mini_checklist_undone : R.drawable.mini_checklist_done;
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence2);
                spannableStringBuilder.insert(0, (CharSequence) "i ");
                spannableStringBuilder.setSpan(new gr2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        z(this.y, charSequence2);
        if (u()) {
            iqa iqaVar = this.x;
            iqaVar.b = null;
            iqaVar.c = 0;
            iqaVar.d = 0;
            iqaVar.f = 0;
            iqaVar.m = true;
            Stack stack = iqaVar.i;
            ArrayList arrayList = iqaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            ao.release(iqaVar.a, iqaVar.k);
            iqaVar.k = null;
        }
        if (hh7Var != null) {
            s(charSequence2);
        }
        int M = an.M(12.0f);
        ll9 ll9Var = this.d0;
        ll9Var.b = M;
        ll9Var.o(this.y - an.M(24.0f), 1);
    }

    public boolean u() {
        return false;
    }

    public final boolean w(float f, int i) {
        ll9 ll9Var = this.d0;
        if (!ll9Var.H) {
            return false;
        }
        float y = getY() + ll9Var.c;
        return y > f && (y + ((float) ll9Var.m)) - ((float) an.M(16.0f)) < ((float) i);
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
        vn1 vn1Var;
        int M = i - an.M(30.0f);
        if (this.L) {
            M -= an.M(64.0f);
        }
        int O = O(M);
        if (O >= 0) {
            int i4 = this.u0;
            if (i4 > 0) {
                O = Math.min(i4, O);
            }
            TextPaint textLayoutPaint = getTextLayoutPaint();
            textLayoutPaint.linkColor = textLayoutPaint.getColor();
            hh7 hh7Var = this.g0;
            boolean z = hh7Var == null || !hh7Var.k2;
            StaticLayout A = A(O, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + an.M(7.0f);
            boolean z2 = (!this.f || (vn1Var = this.o0) == null || vn1Var.i()) ? false : true;
            iqa iqaVar = this.x;
            Stack stack = iqaVar.i;
            yn1 yn1Var = iqaVar.a;
            ArrayList arrayList = iqaVar.h;
            iqaVar.b = A;
            iqaVar.m = true;
            iqaVar.k = ao.update(0, yn1Var, z2, iqaVar.k, A);
            iqaVar.c = 0;
            iqaVar.d = 0;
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
                            iqaVar.d = (int) Math.max(iqaVar.d, Math.ceil(A.getLineBottom(i5)));
                            try {
                                iqaVar.c = (int) Math.max(iqaVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                lk4.g(e, true);
                                iqaVar.e = (i - iqaVar.c) / 2;
                                iqaVar.f = i2;
                                iqaVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : iqaVar.e;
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
                            lk4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            iqaVar.e = (i - iqaVar.c) / 2;
            iqaVar.f = i2;
            iqaVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : iqaVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = iqaVar.e;
                s7b.a(yn1Var, A, i6, iqaVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((s7b) obj).invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        U();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        U();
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

    public void s(CharSequence charSequence) {
    }

    @Override // pw5
    public final void b(boolean z, boolean z2) {
    }

    public yn1(Context context) {
        this(null, context, false);
    }

    public void D(Canvas canvas, Paint paint, boolean z) {
    }

    public void r(hh7 hh7Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
