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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class zn1 extends ai0 implements a38, rw5 {
    public final yn1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public f2e Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final gra c0;
    public final km9 d0;
    public final p71 e;
    public boolean e0;
    public final boolean f;
    public xn1 f0;
    public vh7 g0;
    public View h;
    public vh7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public wn1 o0;
    public final krd p0;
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
    public final hra x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public zn1(krd krdVar, Context context, boolean z) {
        super(context);
        this.e = new p71(this);
        this.w = mfe.w0;
        this.x = new hra(this);
        this.P = true;
        gra graVar = new gra(null);
        this.c0 = graVar;
        this.d0 = new km9(this, graVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new yn1(this);
        this.f = z;
        this.p0 = krdVar;
        graVar.b = krdVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return J(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static zn1 x(Context context, xd2 xd2Var, boolean z, krd krdVar) {
        switch (xd2Var.ordinal()) {
            case 13:
                return new rd2(krdVar, context, z);
            case 14:
                return new zg2(krdVar, context, z);
            case 15:
                return new hg2(krdVar, context, z);
            case 16:
                return new gj2(krdVar, context, z);
            case 17:
                jk2 jk2Var = new jk2(krdVar, context, z);
                jk2Var.I0 = -1;
                return jk2Var;
            case 18:
                return new zb2(krdVar, context, z);
            case 19:
                return new ah2(krdVar, context, z);
            case 20:
                return new bh2(krdVar, context, z);
            default:
                return new zn1(krdVar, context, z);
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
        hra hraVar = this.x;
        if (hraVar.a(width, measuredWidth) && (K = K(an.M(4.0f))) != null) {
            hraVar.c(K, an.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof vt1;
        krd krdVar = this.p0;
        float f = 1.0f;
        float f2 = (!z2 || ord.h1(krdVar)) ? 1.0f : 0.75f;
        if (z && (getAlpha() != 1.0f || z2)) {
            f = getAlpha() * f2;
        } else if (z2) {
            f = f2;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = ord.u0(i, krdVar);
            Paint paint = this.m0;
            if (paint == null) {
                paint = new Paint(1);
                this.m0 = paint;
            }
            paint.setColor(u0);
            this.m0.setAlpha(kl4.f(f, Color.alpha(u0)));
            M = this.m0;
        } else {
            M = M(f, 1);
        }
        vh7 vh7Var = this.g0;
        if (vh7Var == null || !vh7Var.k2) {
            Paint paint2 = this.r0;
            int alpha = paint2.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint2.setAlpha((int) (getAlpha() * alpha));
            }
            hraVar.b(canvas, M, this.q0 > 0.0f ? paint2 : null);
            paint2.setAlpha(alpha);
        }
        D(canvas, M, z);
    }

    public void G(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        hra hraVar = this.x;
        hraVar.getClass();
        canvas.save();
        canvas.translate(hraVar.g, hraVar.f);
        ao.drawAnimatedEmojis(canvas, hraVar.b, hraVar.k, 0.0f, hraVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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
            vh7 vh7Var = this.g0;
            if (vh7Var == null || !vh7Var.c6()) {
                return;
            }
            km9 km9Var = this.d0;
            km9Var.getClass();
            km9Var.a = 1.0f;
            if (alpha < 1.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (alpha * 255.0f), 31);
            } else {
                canvas2 = canvas;
            }
            yn1 yn1Var = this.A0;
            float f = yn1Var.b ? yn1Var.c : 1.0f;
            if (z2) {
                km9Var.e(canvas2, f);
            } else {
                km9Var.d(canvas2, f, num);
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

    public CharSequence L(vh7 vh7Var) {
        return null;
    }

    public final Paint M(float f, int i) {
        Paint paint;
        xn1 xn1Var = this.f0;
        if (xn1Var != null) {
            t63 t63Var = (t63) xn1Var;
            if (i == 1) {
                kd8 kd8Var = ((bh7) t63Var.d).h;
                kd8Var.A0 = true;
                to0 to0Var = (to0) t63Var.c;
                boolean z = kd8Var.G0;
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
        xn1 xn1Var = this.f0;
        if (xn1Var != null) {
            TextPaint textPaint = ("paintChatActionText".equals(str) || "paintChatActionText2".equals(str)) ? (TextPaint) ((t63) xn1Var).b : null;
            if (textPaint != null) {
                return textPaint;
            }
        }
        krd krdVar = this.p0;
        Paint c = krdVar != null ? krdVar.c(str) : null;
        return c != null ? c : ord.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 >= 0) {
            return false;
        }
        krd krdVar = this.p0;
        return krdVar != null ? krdVar.g() : ord.X.e();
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
        wn1 wn1Var = this.o0;
        if (wn1Var != null && wn1Var.i()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int W() {
        return -1;
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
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
            if (uRLSpan instanceof pce) {
                TLObject tLObject = ((pce) uRLSpan).c;
                if (tLObject instanceof TLRPC.TL_forumTopic) {
                    jx4.m(this.o0.y(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                    return;
                }
                return;
            }
        }
        if (url.startsWith("invite")) {
            URLSpan uRLSpan2 = this.n;
            if (uRLSpan2 instanceof pce) {
                TLObject tLObject2 = ((pce) uRLSpan2).c;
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
            g31.u(getContext(), url);
        } else {
            this.o0.c0(Long.parseLong(url));
        }
    }

    @Override // rw5
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        int i2 = this.j0;
        if (i2 == i || i2 / 3600 == i / 3600) {
            return;
        }
        String M0 = z ? i == 2147483646 ? qo6.M0(2131748131, "MessageScheduledUntilOnline") : qo6.a0("MessageScheduledOn", null, 2131748167, qo6.u(i, false)) : qo6.u(i, false);
        this.j0 = i;
        CharSequence charSequence = this.k0;
        if (charSequence == null || !TextUtils.equals(M0, charSequence)) {
            this.k0 = M0;
            this.v0 = null;
            i0(z2);
        }
    }

    @Override // rw5
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        wn1 wn1Var = this.o0;
        if (wn1Var != null) {
            wn1Var.D(this, reactionCount, z, f, f2);
        }
    }

    public void c0(vh7 vh7Var, boolean z) {
        TLRPC.TL_messageReactions tL_messageReactions;
        zn1 zn1Var;
        StaticLayout staticLayout;
        if (vh7Var != null) {
            if (this.g0 != vh7Var || (!((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), vh7Var.v)) || (!(this.b0 || vh7Var.C == null) || z || vh7Var.M1))) {
                boolean z2 = a41.a;
                this.v0 = null;
                vh7 vh7Var2 = this.g0;
                byte b = 0;
                boolean z3 = vh7Var2 == null || vh7Var2.m1 != vh7Var.m1;
                if (!z3) {
                    vh7Var.o1 = vh7Var2.o1;
                }
                this.g0 = vh7Var;
                vh7Var.M1 = false;
                this.b0 = vh7Var.C != null;
                this.y = 0;
                if (z3 || vh7Var.H) {
                    vh7Var.H = false;
                    TLRPC.Message message = vh7Var.k;
                    boolean z4 = (message == null || (tL_messageReactions = message.reactions) == null || !tL_messageReactions.reactions_as_tags) ? false : true;
                    boolean c6 = vh7Var.c6();
                    krd krdVar = this.p0;
                    km9 km9Var = this.d0;
                    if (c6) {
                        km9Var.r(vh7Var, z4, krdVar);
                    } else {
                        km9Var.r(null, false, krdVar);
                    }
                }
                if (vh7Var.J0 != -1) {
                    m6h.b(this, 0.02f, 1.2f);
                    this.u0 = Math.max(an.M(250.0f), ns5.a(vh7Var.v, (TextPaint) Q("paintChatActionText")));
                    n99 X0 = ui1.X0(vh7Var.v);
                    if (X0 != null) {
                        X0.g = this;
                    }
                } else {
                    setStateListAnimator(null);
                    this.u0 = 0;
                }
                xd2 xd2Var = vh7Var.U;
                xd2 xd2Var2 = xd2.b;
                if (xd2Var == xd2Var2) {
                    xd2Var2 = xd2.a(vh7Var);
                }
                boolean z5 = xd2Var2 == getItemType();
                this.i0 = z5;
                if (z5) {
                    this.h0 = null;
                } else if (this.h0 != vh7Var && this.o0 != null) {
                    this.h0 = vh7Var;
                    post(new xk1(this, vh7Var, (byte) 4));
                }
                r(vh7Var, this.i0, z3);
                if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                    this.O = an.M(33.0f);
                    f2e f2eVar = this.Q;
                    if (f2eVar == null) {
                        zn1Var = this;
                        f2e f2eVar2 = new f2e(this.w, zn1Var, this.p0, this.c0, true);
                        zn1Var.Q = f2eVar2;
                        f2eVar2.t = new vn1(zn1Var, b);
                        f2eVar = f2eVar2;
                    } else {
                        zn1Var = this;
                    }
                    if (!f2eVar.e(zn1Var.g0)) {
                        zn1Var.Q.b();
                        zn1Var.Q = null;
                        zn1Var.O = 0;
                    } else if (zn1Var.s0) {
                        zn1Var.Q.a();
                    }
                } else {
                    zn1Var = this;
                    f2e f2eVar3 = zn1Var.Q;
                    if (f2eVar3 != null) {
                        f2eVar3.b();
                        zn1Var.Q = null;
                    }
                    zn1Var.O = 0;
                }
                int paddingTop = zn1Var.getPaddingTop();
                int i = zn1Var.O;
                if (paddingTop != i) {
                    zn1Var.setPadding(0, i, 0, 0);
                }
                jx4.b(vh7Var);
                zn1Var.requestLayout();
            }
        }
    }

    public final void d0(float f, float f2) {
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + this.S + f, this.R + getPaddingTop() + f2);
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.o1) {
            setSpoilersSuppressed(false);
        } else if (i == e38.r4) {
            invalidate();
        } else if (i == e38.n1) {
            setSpoilersSuppressed(true);
        }
    }

    @Override // rw5
    public final boolean f() {
        return false;
    }

    public final void f0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(gr2.p(-16777216, (int) (f3 * 255.0f)));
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

    public nh7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public wn1 getDelegate() {
        return this.o0;
    }

    @Override // rw5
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

    public xd2 getItemType() {
        return xd2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override // rw5
    public vh7 getMessageObject() {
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

    public km9 getReactionsLayout() {
        return this.d0;
    }

    public krd getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        hra hraVar = this.x;
        return hraVar.f + hraVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        vh7 vh7Var = this.g0;
        return (vh7Var == null || !vh7Var.t2) ? (TextPaint) Q("paintChatActionText") : (TextPaint) Q("paintChatActionText2");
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

    public yn1 getTransitionParams() {
        return this.A0;
    }

    @Override // rw5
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
            an.h3(new vn1(this, (byte) 1));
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

    @Override // rw5
    public final boolean j() {
        return false;
    }

    @Override // ai0
    public final boolean l() {
        wn1 wn1Var = this.o0;
        if (wn1Var == null) {
            return false;
        }
        if (wn1Var.Y0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        wn1 wn1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        boolean z = (!this.f || (wn1Var = this.o0) == null || wn1Var.i()) ? false : true;
        hra hraVar = this.x;
        hraVar.k = ao.update(0, hraVar.a, z, hraVar.k, hraVar.b);
        e38.e().b(this, e38.r4);
        km9 km9Var = this.d0;
        ArrayList arrayList = km9Var.s;
        km9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((hm9) arrayList.get(i)).a();
        }
        f2e f2eVar = this.Q;
        if (f2eVar != null) {
            f2eVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        hra hraVar = this.x;
        ao.release(hraVar.a, hraVar.k);
        e38.e().n(this, e38.r4);
        this.A0.a = false;
        this.d0.p();
        f2e f2eVar = this.Q;
        if (f2eVar != null) {
            f2eVar.b();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        B(canvas, false);
        C(canvas);
        hra hraVar = this.x;
        StaticLayout staticLayout = hraVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            t();
        }
        wn1 wn1Var = this.o0;
        boolean z = wn1Var == null || wn1Var.i();
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = hraVar.h;
        if (hraVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(hraVar.g, hraVar.f);
            canvas.save();
            r8b.d(canvas, arrayList);
            hraVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                ao.drawAnimatedEmojis(canvas2, hraVar.b, hraVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                r8b r8bVar = (r8b) obj;
                r8bVar.h(hraVar.b.getPaint().getColor());
                r8bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        H(canvas2, false);
        yn1 yn1Var = this.A0;
        yn1Var.a = true;
        yn1Var.d.d0.q();
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        vh7 vh7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && vh7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder(!TextUtils.isEmpty(this.k0) ? this.k0 : vh7Var.v);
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
        vh7 vh7Var = this.g0;
        hra hraVar = this.x;
        if (vh7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(14.0f) + this.O + hraVar.d);
            return;
        }
        a0();
        int max = Math.max(an.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            t();
        }
        int cardExtraHeight = vh7Var != null ? getCardExtraHeight() : 0;
        int W = W();
        km9 km9Var = this.d0;
        if (W >= 0 && !km9Var.p) {
            int M = an.M(8.0f) + km9Var.m;
            km9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !km9Var.p) {
            int M2 = an.M(8.0f) + km9Var.m;
            km9Var.n = M2;
            cardExtraHeight += M2;
        }
        int i3 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i3 + W);
        } else {
            setMeasuredDimension(max, an.M(14.0f) + i3 + hraVar.d + cardExtraHeight);
        }
        km9Var.c = (getMeasuredHeight() - getPaddingTop()) - km9Var.n;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        TLRPC.Message message2;
        vh7 vh7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        hra hraVar = this.x;
        boolean z2 = true;
        if (vh7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= hraVar.n && f <= hraVar.o) {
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
        f2e f2eVar = this.Q;
        if ((f2eVar != null && f2eVar.d(motionEvent, false)) || X(motionEvent, false) || this.d0.c(motionEvent) || X(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = vh7Var.k) != null && fxd.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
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
                    if (f < hraVar.n || f > hraVar.o) {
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
                p71 p71Var = this.e;
                if (action == 1) {
                    this.r = false;
                    p71Var.c(false);
                    if (this.o0 != null && vh7Var.C != null && (message = vh7Var.k) != null && fxd.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.G(this, this.g0.R1());
                    }
                } else if (action == 2) {
                    this.r = false;
                    z = true;
                } else if (action == 3) {
                    this.r = false;
                    p71Var.c(false);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = hraVar.b;
            int i = -1;
            if (staticLayout != null) {
                if (f >= hraVar.e) {
                    float f2 = hraVar.f;
                    if (y >= f2 && f <= r9 + hraVar.c && y <= r10 + hraVar.d) {
                        float f3 = f - hraVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = hraVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= hraVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i = hraVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i >= 0) {
                CharSequence charSequence = vh7Var.v;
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

    public void setDelegate(wn1 wn1Var) {
        this.o0 = wn1Var;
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

    public void setMessageObject(vh7 vh7Var) {
        c0(vh7Var, false);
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

    public void setPaintsOverride(xn1 xn1Var) {
        this.f0 = xn1Var;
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
        hra hraVar = this.x;
        hraVar.j = z;
        ArrayList arrayList = hraVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((r8b) obj).invalidateSelf();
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
        vh7 vh7Var = this.g0;
        if (vh7Var != null) {
            charSequence = L(vh7Var);
            if (charSequence == null) {
                boolean s3 = vh7Var.s3();
                int i2 = this.w;
                if (s3) {
                    charSequence = vh7Var.k.media.user_id != mfe.h(i2).e() ? dqb.e(new Object[0], 2131750796, true) : dqb.e(new Object[]{kq7.w1(i2).b2(Long.valueOf(vh7.E0(vh7Var.k))).first_name}, 2131750795, true);
                } else {
                    wn1 wn1Var = this.o0;
                    if (wn1Var != null && wn1Var.c() == 0 && vh7.P4(vh7Var)) {
                        TLRPC.TL_forumTopic g = kq7.w1(i2).m4.g(-vh7.E0(vh7Var.k), vh7.i2(i2, vh7Var.k, true, false));
                        int i3 = jx4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = vh7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = an.L2(qo6.M0(2131743450, null), jx4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = vh7Var.d1();
                                boolean D = dm3.D(d1);
                                int i4 = vh7Var.K1;
                                if (D) {
                                    user = kq7.w1(i4).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = kq7.w1(i4).O0(Long.valueOf(-d1));
                                    user = null;
                                }
                                String m = user != null ? b03.m(0, user.first_name, user.last_name) : O0 != null ? O0.title : null;
                                int i5 = tL_messageActionTopicEdit.flags;
                                if ((i5 & 8) != 0) {
                                    charSequence = an.L2(qo6.M0(tL_messageActionTopicEdit.hidden ? 2131743468 : 2131743454, null), m, "%s");
                                } else if ((i5 & 4) != 0) {
                                    charSequence = an.L2(an.L2(qo6.M0(tL_messageActionTopicEdit.closed ? 2131743451 : 2131743446, null), jx4.j(g, null, null), "%2$s"), m, "%1$s");
                                } else {
                                    int i6 = i5 & 1;
                                    int i7 = i5 & 2;
                                    if (i6 != 0) {
                                        if (i7 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = an.L2(an.L2(qo6.M0(2131743447, null), jx4.j(tL_forumTopic, null, null), "%2$s"), m, "%1$s");
                                        } else {
                                            charSequence = an.L2(an.L2(qo6.M0(2131743448, null), tL_messageActionTopicEdit.title, "%2$s"), m, "%1$s");
                                        }
                                    } else if (i7 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = an.L2(an.L2(qo6.M0(2131743449, null), jx4.j(tL_forumTopic2, null, null), "%2$s"), m, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = vh7Var.k;
                if (message2 == null || (messageMedia = message2.media) == null || messageMedia.ttl_seconds == 0) {
                    charSequence = ao.cloneSpans(vh7Var.v);
                } else if (messageMedia.photo != null) {
                    charSequence = qo6.M0(2131753900, null);
                } else {
                    TLRPC.Document document = messageMedia.document;
                    charSequence = ((document instanceof TLRPC.TL_documentEmpty) || ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && document == null)) ? messageMedia.voice ? qo6.M0(2131753882, null) : messageMedia.round ? qo6.M0(2131753893, null) : qo6.M0(2131753885, null) : ao.cloneSpans(vh7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        vh7 vh7Var2 = this.g0;
        CharSequence charSequence2 = (vh7Var2 == null || !vh7Var2.k2) ? charSequence : "";
        if (vh7Var2 != null && (message = vh7Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder.setSpan(new hr2(i, 0), 0, 1, 33);
                charSequence2 = spannableStringBuilder;
            }
        }
        z(this.y, charSequence2);
        if (u()) {
            hra hraVar = this.x;
            hraVar.b = null;
            hraVar.c = 0;
            hraVar.d = 0;
            hraVar.f = 0;
            hraVar.m = true;
            Stack stack = hraVar.i;
            ArrayList arrayList = hraVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            ao.release(hraVar.a, hraVar.k);
            hraVar.k = null;
        }
        if (vh7Var != null) {
            s(charSequence2);
        }
        int M = an.M(12.0f);
        km9 km9Var = this.d0;
        km9Var.b = M;
        km9Var.o(this.y - an.M(24.0f), 1);
    }

    public boolean u() {
        return false;
    }

    public final boolean w(float f, int i) {
        km9 km9Var = this.d0;
        if (!km9Var.H) {
            return false;
        }
        float y = getY() + km9Var.c;
        return y > f && (y + ((float) km9Var.m)) - ((float) an.M(16.0f)) < ((float) i);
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
        wn1 wn1Var;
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
            vh7 vh7Var = this.g0;
            boolean z = vh7Var == null || !vh7Var.k2;
            StaticLayout A = A(O, textLayoutPaint, charSequence);
            int textTopOffset = getTextTopOffset() + an.M(7.0f);
            boolean z2 = (!this.f || (wn1Var = this.o0) == null || wn1Var.i()) ? false : true;
            hra hraVar = this.x;
            Stack stack = hraVar.i;
            zn1 zn1Var = hraVar.a;
            ArrayList arrayList = hraVar.h;
            hraVar.b = A;
            hraVar.m = true;
            hraVar.k = ao.update(0, zn1Var, z2, hraVar.k, A);
            hraVar.c = 0;
            hraVar.d = 0;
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
                            hraVar.d = (int) Math.max(hraVar.d, Math.ceil(A.getLineBottom(i5)));
                            try {
                                hraVar.c = (int) Math.max(hraVar.c, Math.ceil(min));
                                i5++;
                                textTopOffset = i2;
                            } catch (Exception e2) {
                                e = e2;
                                mk4.g(e, true);
                                hraVar.e = (i - hraVar.c) / 2;
                                hraVar.f = i2;
                                hraVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : hraVar.e;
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
                            mk4.g(e, true);
                            return;
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    i2 = textTopOffset;
                }
            }
            i2 = textTopOffset;
            hraVar.e = (i - hraVar.c) / 2;
            hraVar.f = i2;
            hraVar.g = A.getAlignment() != Layout.Alignment.ALIGN_CENTER ? (i - A.getWidth()) / 2 : hraVar.e;
            stack.addAll(arrayList);
            arrayList.clear();
            if (charSequence instanceof Spannable) {
                int i6 = hraVar.e;
                r8b.a(zn1Var, A, i6, hraVar.c + i6, (Spannable) charSequence, stack, arrayList, null);
            }
            size = arrayList.size();
            i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((r8b) obj).invalidateSelf();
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

    @Override // rw5
    public final void b(boolean z, boolean z2) {
    }

    public zn1(Context context) {
        this(null, context, false);
    }

    public void D(Canvas canvas, Paint paint, boolean z) {
    }

    public void r(vh7 vh7Var, boolean z, boolean z2) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
