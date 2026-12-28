// default package

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class wh2 extends z92 {
    public gmf H0;
    public int I0;
    public float J0;

    @Override // z92, om1
    public final void E(Canvas canvas) {
        if (m0()) {
            l0();
            gmf gmfVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            gmfVar.p = f;
            gmfVar.q = paddingTop;
        }
        super.E(canvas);
    }

    @Override // om1
    public final CharSequence P(xa7 xa7Var) {
        if (!m0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((ucc) xa7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return ki6.V(null, null, 2131742334, nn.cloneSpans(xa7Var.v), s);
    }

    @Override // z92, om1
    public final int Y() {
        return -1;
    }

    @Override // z92, om1
    public final boolean Z(MotionEvent motionEvent, boolean z) {
        if (!super.Z(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        m();
        return true;
    }

    @Override // z92, om1, uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yv7.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (m0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // om1
    public final void e0(xa7 xa7Var, boolean z) {
        if (xa7Var == null) {
            return;
        }
        xa7 messageObject = getMessageObject();
        if (messageObject != xa7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = xa7Var.k;
        boolean z2 = (message == null || !(message.action instanceof ucc) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != xa7Var && messageObject.m1 == xa7Var.m1 && m0()) {
            xa7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.e0(xa7Var, z || z2);
    }

    @Override // z92, om1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // om1
    public int getCardExtraHeight() {
        if (m0()) {
            return nm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // z92, om1, cr5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // z92, om1
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override // om1
    public ub2 getItemType() {
        return ub2.L;
    }

    @Override // z92, om1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // z92, om1, cr5
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public float getWalletSlidingOffset() {
        return this.J0;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x020d A[LOOP:0: B:64:0x020b->B:65:0x020d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0304  */
    @Override // z92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o8 k0(xa7 xa7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int indexOf;
        SpannableStringBuilder spannableStringBuilder;
        int spanStart;
        int spanEnd;
        byte b = 0;
        if (this.H0 == null) {
            gmf gmfVar = new gmf(this, getResourcesProvider());
            this.H0 = gmfVar;
            gmfVar.s0 = new vh2(this, b);
            gmfVar.u(this.x.j);
        }
        gj7 w1 = gj7.w1(getCurrentAccount());
        long n = fj3.n(xa7Var.k.peer_id);
        String M0 = n6f.C(n) ? ki6.M0(2131742331, null) : xa7Var.k.peer_id == null ? null : fj3.l(w1.f2(n));
        gmf gmfVar2 = this.H0;
        boolean b4 = xa7Var.b4();
        TLRPC.Message message = xa7Var.k;
        ucc uccVar = (ucc) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = gmfVar2.d;
        wh2 wh2Var = gmfVar2.a;
        sn snVar = gmfVar2.K;
        fm fmVar = gmfVar2.u0;
        ArrayList arrayList = gmfVar2.c;
        if (z) {
            gmfVar2.o();
            gmfVar2.M = false;
            gmfVar2.N = 0L;
            gmfVar2.h0 = false;
            gmfVar2.s();
            xxa xxaVar = gmfVar2.Z;
            if (xxaVar != null) {
                xxaVar.d();
                gmfVar2.Z = null;
            }
            gmfVar2.a0 = 1.0f;
            wh2Var.invalidate();
            if (wh2Var.getParent() instanceof View) {
                ((View) wh2Var.getParent()).invalidate();
            }
            gmfVar2.t();
            gmfVar2.R = 0.0f;
            gmfVar2.S = 0L;
            gmfVar2.l.stop();
            gmfVar2.H = false;
        }
        gmfVar2.g0 = b4;
        gmfVar2.l0 = uccVar;
        boolean z6 = (b4 || z5) ? false : true;
        gmfVar2.i0 = z6;
        if (z6) {
            snVar.f(true, 0.0f);
            gmfVar2.M = false;
            gmfVar2.N = 0L;
        } else if (z) {
            snVar.f(true, 1.0f);
            z2 = false;
            gmfVar2.M = false;
            gmfVar2.N = 0L;
            gmfVar2.m0 = z2;
            boolean z7 = !b4 && i2 == 2;
            z3 = !b4 && i2 == 1;
            if (gmfVar2.h0 && b4 && i2 == 0) {
                gmfVar2.l();
                gmfVar2.p();
                gmfVar2.t = 18.0f;
                gmfVar2.u.f();
                wh2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    snVar.f(true, 1.0f);
                    gmfVar2.M = false;
                    gmfVar2.N = 0L;
                }
            } else {
                if (!gmfVar2.h0) {
                    gmfVar2.P = SystemClock.elapsedRealtime();
                }
                snVar.f(true, 0.0f);
                gmfVar2.M = false;
                z4 = z7;
                gmfVar2.N = 0L;
            }
            gmfVar2.w();
            gmfVar2.h0 = z3;
            gmfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                emf emfVar = gmfVar2.d0;
                if (emfVar != null && gmfVar2.e0 == 0 && !emfVar.d() && !gmfVar2.d0.c()) {
                    gmfVar2.d0.a();
                    wh2Var.invalidate();
                }
            } else {
                gmfVar2.n();
                emf emfVar2 = gmfVar2.d0;
                emfVar2.v = 0L;
                if (emfVar2.d() || gmfVar2.d0.c()) {
                    emf emfVar3 = gmfVar2.d0;
                    emfVar3.b = -1L;
                    emfVar3.c = -1L;
                }
                wh2Var.invalidate();
            }
            int u0 = !z4 ? aje.u0(aje.k7, gmfVar2.b) : b4 ? -15352320 : -11814402;
            boolean z8 = z4;
            gmfVar2.y0 = z8;
            i = gmfVar2.U;
            if (i != 0) {
                gmfVar2.V = u0;
                gmfVar2.U = u0;
                gmfVar2.T = u0;
            } else if (u0 != i) {
                gmfVar2.T = gmfVar2.V;
                gmfVar2.U = u0;
                gmfVar2.J.f(true, 0.0f);
                wh2Var.invalidate();
            }
            String M02 = !z8 ? ki6.M0(2131742339, null) : b4 ? ki6.M0(2131742337, null) : ki6.M0(2131742338, null);
            dmf dmfVar = gmfVar2.I;
            if (z3) {
                dmfVar.i(10, M02);
            } else {
                dmfVar.h(10, M02, true);
            }
            SpannableStringBuilder w = c.w(c.u(Math.abs(uccVar.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) w.getSpans(0, w.length(), RelativeSizeSpan.class)) {
                w.removeSpan(relativeSizeSpan);
            }
            w.insert(0, (CharSequence) (!b4 ? "–" : "+"));
            indexOf = w.toString().indexOf(46);
            if (indexOf >= 0) {
                w.setSpan(new RelativeSizeSpan(0.75f), indexOf, w.length(), 33);
            }
            Object obj = new Object();
            w.setSpan(obj, 0, w.length(), 33);
            spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w, 2131749149));
            spanStart = spannableStringBuilder.getSpanStart(obj);
            spanEnd = spannableStringBuilder.getSpanEnd(obj);
            spannableStringBuilder.removeSpan(obj);
            if (spanStart > 0) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(fmVar), 0, spanStart, 33);
            }
            if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
                spannableStringBuilder.setSpan(CharacterStyle.wrap(fmVar), spanEnd, spannableStringBuilder.length(), 33);
            }
            gmfVar2.n0 = new qfe(spannableStringBuilder, 16.0f, nm.o());
            String str = uccVar.peer_address;
            Locale locale = Locale.US;
            String f = oof.f(oof.d(str.toUpperCase(locale)));
            qfe qfeVar = new qfe("", 9.3f, nm.r1("fonts/rmono.ttf"));
            qfeVar.l(2);
            gmfVar2.o0 = qfeVar;
            qfeVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                qfe qfeVar2 = new qfe("", 10.0f, Typeface.create(nm.r1("fonts/rmono.ttf"), 1));
                gmfVar2.p0 = qfeVar2;
                qfeVar2.p(TextUtils.ellipsize(nm.O2(M0.toUpperCase(locale)), gmfVar2.p0.a, ((int) gmfVar2.getWidth()) - nm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                gmfVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(uccVar.comment)) {
                qfe qfeVar3 = new qfe("", 12.0f, null);
                qfeVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                qfeVar3.a();
                qfeVar3.o(nm.M(184.0f));
                gmfVar2.q0 = qfeVar3;
                if ((uccVar.comment_encrypted || uccVar.comment_encrypted_preparing) && !gmfVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    she sheVar = new she();
                    sheVar.a |= 256;
                    spannableStringBuilder2.setSpan(new the(sheVar, 0), 0, spannableStringBuilder2.length(), 33);
                    gmfVar2.q0.p(spannableStringBuilder2);
                    pxa.c(wh2Var, gmfVar2.q0.b, stack, arrayList);
                    gmfVar2.u(gmfVar2.e);
                } else {
                    qfeVar3.p(nz3.m(uccVar.comment, qfeVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                gmfVar2.q0 = null;
            }
            this.I0 = xa7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        gmfVar2.m0 = z2;
        if (b4) {
        }
        if (b4) {
        }
        if (gmfVar2.h0) {
            gmfVar2.l();
            gmfVar2.p();
            gmfVar2.t = 18.0f;
            gmfVar2.u.f();
            wh2Var.invalidate();
        }
        if (z3) {
        }
        gmfVar2.w();
        gmfVar2.h0 = z3;
        gmfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        gmfVar2.y0 = z82;
        i = gmfVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        dmf dmfVar2 = gmfVar2.I;
        if (z3) {
        }
        SpannableStringBuilder w2 = c.w(c.u(Math.abs(uccVar.amount), false), 0.75f);
        while (r15 < r12) {
        }
        w2.insert(0, (CharSequence) (!b4 ? "–" : "+"));
        indexOf = w2.toString().indexOf(46);
        if (indexOf >= 0) {
        }
        Object obj2 = new Object();
        w2.setSpan(obj2, 0, w2.length(), 33);
        spannableStringBuilder = new SpannableStringBuilder(c.r("Grams", w2, 2131749149));
        spanStart = spannableStringBuilder.getSpanStart(obj2);
        spanEnd = spannableStringBuilder.getSpanEnd(obj2);
        spannableStringBuilder.removeSpan(obj2);
        if (spanStart > 0) {
        }
        if (spanEnd >= 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(fmVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        gmfVar2.n0 = new qfe(spannableStringBuilder, 16.0f, nm.o());
        String str2 = uccVar.peer_address;
        Locale locale2 = Locale.US;
        String f2 = oof.f(oof.d(str2.toUpperCase(locale2)));
        qfe qfeVar4 = new qfe("", 9.3f, nm.r1("fonts/rmono.ttf"));
        qfeVar4.l(2);
        gmfVar2.o0 = qfeVar4;
        qfeVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(uccVar.comment)) {
        }
        this.I0 = xa7Var.k.send_state;
        return this.H0;
    }

    public final boolean m0() {
        o8 o8Var = this.B0;
        return o8Var != null && o8Var == this.H0;
    }

    public final boolean n0(float f, float f2, qo1 qo1Var) {
        xa7 messageObject = getMessageObject();
        if (m0() && !messageObject.b4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + nm.M(140.0f) <= f2) {
                gmf gmfVar = this.H0;
                pa9 pa9Var = gmfVar.l;
                if (gmfVar.i0 && gmfVar.j0 == null) {
                    gmfVar.i0 = false;
                    gmfVar.k0 = qo1Var;
                    gmfVar.K.f(true, 0.0f);
                    gmfVar.M = false;
                    gmfVar.N = 0L;
                    gmfVar.l();
                    gmfVar.p();
                    gmfVar.t = 18.0f;
                    gmfVar.u.f();
                    pa9Var.P(true, 0.0f);
                    pa9Var.start();
                    gmfVar.H = true;
                    float f4 = gmfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    gmfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    gmfVar.j0.setInterpolator(h63.h);
                    gmfVar.j0.addUpdateListener(new ao1(gmfVar, f4, (byte) 9));
                    gmfVar.j0.addListener(new igf(gmfVar, (byte) 8));
                    gmfVar.j0.start();
                    gmfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    xl7.b0(getCurrentAccount()).d2(xa7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // z92, om1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(getCurrentAccount()).b(this, yv7.i4);
    }

    @Override // z92, om1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(getCurrentAccount()).n(this, yv7.i4);
    }

    @Override // om1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        gmf gmfVar = this.H0;
        fmf fmfVar = gmfVar == null ? null : gmfVar.m;
        if (fmfVar != null) {
            fmfVar.layout(0, 0, nm.M(42.0f), nm.M(42.0f));
        }
    }

    @Override // om1, android.view.View
    public final void onMeasure(int i, int i2) {
        gmf gmfVar = this.H0;
        fmf fmfVar = gmfVar == null ? null : gmfVar.m;
        if (fmfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30);
            fmfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // om1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        gmf gmfVar = this.H0;
        if (gmfVar != null) {
            gmfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // z92, om1
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.u(xa7Var, z, z2);
        gmf gmfVar = this.H0;
        if (gmfVar != null) {
            wh2 wh2Var = gmfVar.a;
            gmfVar.n = z;
            boolean z3 = true;
            if (z && gmfVar.m == null && !gmfVar.o && vs8.B(wh2Var) && fna.o() != 0 && (activityManager = (ActivityManager) wh2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                fmf fmfVar = new fmf(gmfVar, wh2Var.getContext(), new cmf(gmfVar, (byte) 1));
                gmfVar.m = fmfVar;
                wh2Var.addView(fmfVar, new ViewGroup.LayoutParams(nm.M(42.0f), nm.M(42.0f)));
            }
            fmf fmfVar2 = gmfVar.m;
            if (fmfVar2 != null) {
                fmfVar2.setVisibility((!z || gmfVar.o) ? 8 : 0);
                fmf fmfVar3 = gmfVar.m;
                if (z && !gmfVar.o) {
                    z3 = false;
                }
                fmfVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            gmfVar.o();
            gmfVar.s();
        }
    }
}
