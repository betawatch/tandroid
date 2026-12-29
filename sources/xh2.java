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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class xh2 extends aa2 {
    public aqf H0;
    public int I0;
    public float J0;

    @Override // aa2, pm1
    public final void E(Canvas canvas) {
        if (m0()) {
            l0();
            aqf aqfVar = this.H0;
            float f = (this.M / 2.0f) + this.C0;
            float paddingTop = this.D0 + getPaddingTop();
            aqfVar.p = f;
            aqfVar.q = paddingTop;
        }
        super.E(canvas);
    }

    @Override // pm1
    public final CharSequence P(dc7 dc7Var) {
        if (!m0()) {
            return null;
        }
        CharSequence s = c.F(getCurrentAccount()).s(((mfc) dc7Var.k.action).amount, false);
        if (TextUtils.isEmpty(s)) {
            return null;
        }
        return fj6.V(null, null, 2131742299, nn.cloneSpans(dc7Var.v), s);
    }

    @Override // aa2, pm1
    public final int Z() {
        return -1;
    }

    @Override // aa2, pm1
    public final boolean a0(MotionEvent motionEvent, boolean z) {
        if (!super.a0(motionEvent, z)) {
            return false;
        }
        if (this.H0.x == -1) {
            return true;
        }
        m();
        return true;
    }

    @Override // aa2, pm1, ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.i4) {
            super.didReceivedNotification(i, i2, objArr);
        } else if (m0()) {
            this.v0 = null;
            this.y = 0;
            requestLayout();
            invalidate();
        }
    }

    @Override // pm1
    public final void e0(dc7 dc7Var, boolean z) {
        if (dc7Var == null) {
            return;
        }
        dc7 messageObject = getMessageObject();
        if (messageObject != dc7Var && this.J0 != 0.0f) {
            setWalletSlidingOffset(0.0f);
        }
        TLRPC.Message message = dc7Var.k;
        boolean z2 = (message == null || !(message.action instanceof mfc) || this.I0 == message.send_state) ? false : true;
        if (messageObject != null && messageObject != dc7Var && messageObject.m1 == dc7Var.m1 && m0()) {
            dc7Var.k.premiumEffectWasPlayed |= messageObject.k.premiumEffectWasPlayed;
        }
        super.e0(dc7Var, z || z2);
    }

    @Override // aa2, pm1
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override // pm1
    public int getCardExtraHeight() {
        if (m0()) {
            return nm.M(8.0f) + ((int) this.H0.getHeight());
        }
        return 0;
    }

    @Override // aa2, pm1, er5
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override // aa2, pm1
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override // pm1
    public vb2 getItemType() {
        return vb2.L;
    }

    @Override // aa2, pm1
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override // aa2, pm1, er5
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
    @Override // aa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o8 k0(dc7 dc7Var, boolean z) {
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
            aqf aqfVar = new aqf(this, getResourcesProvider());
            this.H0 = aqfVar;
            aqfVar.s0 = new wh2(this, b);
            aqfVar.u(this.x.j);
        }
        mk7 w1 = mk7.w1(getCurrentAccount());
        long n = gj3.n(dc7Var.k.peer_id);
        String M0 = faf.C(n) ? fj6.M0(2131742296, null) : dc7Var.k.peer_id == null ? null : gj3.l(w1.f2(n));
        aqf aqfVar2 = this.H0;
        boolean c4 = dc7Var.c4();
        TLRPC.Message message = dc7Var.k;
        mfc mfcVar = (mfc) message.action;
        int i2 = message.send_state;
        boolean z5 = message.premiumEffectWasPlayed;
        Stack stack = aqfVar2.d;
        xh2 xh2Var = aqfVar2.a;
        sn snVar = aqfVar2.K;
        fm fmVar = aqfVar2.u0;
        ArrayList arrayList = aqfVar2.c;
        if (z) {
            aqfVar2.o();
            aqfVar2.M = false;
            aqfVar2.N = 0L;
            aqfVar2.h0 = false;
            aqfVar2.s();
            sza szaVar = aqfVar2.Z;
            if (szaVar != null) {
                szaVar.d();
                aqfVar2.Z = null;
            }
            aqfVar2.a0 = 1.0f;
            xh2Var.invalidate();
            if (xh2Var.getParent() instanceof View) {
                ((View) xh2Var.getParent()).invalidate();
            }
            aqfVar2.t();
            aqfVar2.R = 0.0f;
            aqfVar2.S = 0L;
            aqfVar2.l.stop();
            aqfVar2.H = false;
        }
        aqfVar2.g0 = c4;
        aqfVar2.l0 = mfcVar;
        boolean z6 = (c4 || z5) ? false : true;
        aqfVar2.i0 = z6;
        if (z6) {
            snVar.f(true, 0.0f);
            aqfVar2.M = false;
            aqfVar2.N = 0L;
        } else if (z) {
            snVar.f(true, 1.0f);
            z2 = false;
            aqfVar2.M = false;
            aqfVar2.N = 0L;
            aqfVar2.m0 = z2;
            boolean z7 = !c4 && i2 == 2;
            z3 = !c4 && i2 == 1;
            if (aqfVar2.h0 && c4 && i2 == 0) {
                aqfVar2.l();
                aqfVar2.p();
                aqfVar2.t = 18.0f;
                aqfVar2.u.f();
                xh2Var.invalidate();
            }
            if (z3) {
                z4 = z7;
                if (z4) {
                    snVar.f(true, 1.0f);
                    aqfVar2.M = false;
                    aqfVar2.N = 0L;
                }
            } else {
                if (!aqfVar2.h0) {
                    aqfVar2.P = SystemClock.elapsedRealtime();
                }
                snVar.f(true, 0.0f);
                aqfVar2.M = false;
                z4 = z7;
                aqfVar2.N = 0L;
            }
            aqfVar2.w();
            aqfVar2.h0 = z3;
            aqfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
            if (z3) {
                ypf ypfVar = aqfVar2.d0;
                if (ypfVar != null && aqfVar2.e0 == 0 && !ypfVar.d() && !aqfVar2.d0.c()) {
                    aqfVar2.d0.a();
                    xh2Var.invalidate();
                }
            } else {
                aqfVar2.n();
                ypf ypfVar2 = aqfVar2.d0;
                ypfVar2.v = 0L;
                if (ypfVar2.d() || aqfVar2.d0.c()) {
                    ypf ypfVar3 = aqfVar2.d0;
                    ypfVar3.b = -1L;
                    ypfVar3.c = -1L;
                }
                xh2Var.invalidate();
            }
            int u0 = !z4 ? yle.u0(yle.k7, aqfVar2.b) : c4 ? -15352320 : -11814402;
            boolean z8 = z4;
            aqfVar2.y0 = z8;
            i = aqfVar2.U;
            if (i != 0) {
                aqfVar2.V = u0;
                aqfVar2.U = u0;
                aqfVar2.T = u0;
            } else if (u0 != i) {
                aqfVar2.T = aqfVar2.V;
                aqfVar2.U = u0;
                aqfVar2.J.f(true, 0.0f);
                xh2Var.invalidate();
            }
            String M02 = !z8 ? fj6.M0(2131742304, null) : c4 ? fj6.M0(2131742302, null) : fj6.M0(2131742303, null);
            xpf xpfVar = aqfVar2.I;
            if (z3) {
                xpfVar.i(10, M02);
            } else {
                xpfVar.h(10, M02, true);
            }
            SpannableStringBuilder w = c.w(c.u(Math.abs(mfcVar.amount), false), 0.75f);
            for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) w.getSpans(0, w.length(), RelativeSizeSpan.class)) {
                w.removeSpan(relativeSizeSpan);
            }
            w.insert(0, (CharSequence) (!c4 ? "–" : "+"));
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
            aqfVar2.n0 = new mie(spannableStringBuilder, 16.0f, nm.o());
            String str = mfcVar.peer_address;
            Locale locale = Locale.US;
            String f = isf.f(isf.d(str.toUpperCase(locale)));
            mie mieVar = new mie("", 9.3f, nm.r1("fonts/rmono.ttf"));
            mieVar.l(2);
            aqfVar2.o0 = mieVar;
            mieVar.p(f);
            if (TextUtils.isEmpty(M0)) {
                mie mieVar2 = new mie("", 10.0f, Typeface.create(nm.r1("fonts/rmono.ttf"), 1));
                aqfVar2.p0 = mieVar2;
                mieVar2.p(TextUtils.ellipsize(nm.O2(M0.toUpperCase(locale)), aqfVar2.p0.a, ((int) aqfVar2.getWidth()) - nm.M(24.0f), TextUtils.TruncateAt.END));
            } else {
                aqfVar2.p0 = null;
            }
            stack.addAll(arrayList);
            arrayList.clear();
            if (TextUtils.isEmpty(mfcVar.comment)) {
                mie mieVar3 = new mie("", 12.0f, null);
                mieVar3.l(ConnectionsManager.DEFAULT_DATACENTER_ID);
                Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
                mieVar3.a();
                mieVar3.o(nm.M(184.0f));
                aqfVar2.q0 = mieVar3;
                if ((mfcVar.comment_encrypted || mfcVar.comment_encrypted_preparing) && !aqfVar2.m0) {
                    StringBuilder sb = new StringBuilder(25);
                    for (int i3 = 0; i3 < 25; i3++) {
                        sb.append("a");
                    }
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
                    oke okeVar = new oke();
                    okeVar.a |= 256;
                    spannableStringBuilder2.setSpan(new pke(okeVar, 0), 0, spannableStringBuilder2.length(), 33);
                    aqfVar2.q0.p(spannableStringBuilder2);
                    kza.c(xh2Var, aqfVar2.q0.b, stack, arrayList);
                    aqfVar2.u(aqfVar2.e);
                } else {
                    mieVar3.p(oz3.m(mfcVar.comment, mieVar3.a.getFontMetricsInt(), false, null, 0));
                }
            } else {
                aqfVar2.q0 = null;
            }
            this.I0 = dc7Var.k.send_state;
            return this.H0;
        }
        z2 = false;
        aqfVar2.m0 = z2;
        if (c4) {
        }
        if (c4) {
        }
        if (aqfVar2.h0) {
            aqfVar2.l();
            aqfVar2.p();
            aqfVar2.t = 18.0f;
            aqfVar2.u.f();
            xh2Var.invalidate();
        }
        if (z3) {
        }
        aqfVar2.w();
        aqfVar2.h0 = z3;
        aqfVar2.S = !z3 ? SystemClock.elapsedRealtime() : 0L;
        if (z3) {
        }
        if (!z4) {
        }
        boolean z82 = z4;
        aqfVar2.y0 = z82;
        i = aqfVar2.U;
        if (i != 0) {
        }
        if (!z82) {
        }
        xpf xpfVar2 = aqfVar2.I;
        if (z3) {
        }
        SpannableStringBuilder w2 = c.w(c.u(Math.abs(mfcVar.amount), false), 0.75f);
        while (r15 < r12) {
        }
        w2.insert(0, (CharSequence) (!c4 ? "–" : "+"));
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
        aqfVar2.n0 = new mie(spannableStringBuilder, 16.0f, nm.o());
        String str2 = mfcVar.peer_address;
        Locale locale2 = Locale.US;
        String f2 = isf.f(isf.d(str2.toUpperCase(locale2)));
        mie mieVar4 = new mie("", 9.3f, nm.r1("fonts/rmono.ttf"));
        mieVar4.l(2);
        aqfVar2.o0 = mieVar4;
        mieVar4.p(f2);
        if (TextUtils.isEmpty(M0)) {
        }
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(mfcVar.comment)) {
        }
        this.I0 = dc7Var.k.send_state;
        return this.H0;
    }

    public final boolean m0() {
        o8 o8Var = this.B0;
        return o8Var != null && o8Var == this.H0;
    }

    public final boolean n0(float f, float f2, so1 so1Var) {
        dc7 messageObject = getMessageObject();
        if (m0() && !messageObject.c4() && !messageObject.k.premiumEffectWasPlayed) {
            float f3 = this.H0.f(getTextBottom()) + getY() + getPaddingTop();
            if (f3 >= f && f3 + nm.M(140.0f) <= f2) {
                aqf aqfVar = this.H0;
                ic9 ic9Var = aqfVar.l;
                if (aqfVar.i0 && aqfVar.j0 == null) {
                    aqfVar.i0 = false;
                    aqfVar.k0 = so1Var;
                    aqfVar.K.f(true, 0.0f);
                    aqfVar.M = false;
                    aqfVar.N = 0L;
                    aqfVar.l();
                    aqfVar.p();
                    aqfVar.t = 18.0f;
                    aqfVar.u.f();
                    ic9Var.P(true, 0.0f);
                    ic9Var.start();
                    aqfVar.H = true;
                    float f4 = aqfVar.R;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    aqfVar.j0 = ofFloat;
                    ofFloat.setDuration(2400L);
                    aqfVar.j0.setInterpolator(i63.h);
                    aqfVar.j0.addUpdateListener(new bo1(aqfVar, f4, (byte) 9));
                    aqfVar.j0.addListener(new fkf(aqfVar, (byte) 8));
                    aqfVar.j0.start();
                    aqfVar.a.invalidate();
                    messageObject.k.premiumEffectWasPlayed = true;
                    cn7.c0(getCurrentAccount()).e2(dc7.E0(messageObject.k), messageObject.k);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // aa2, pm1, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(getCurrentAccount()).b(this, ex7.i4);
    }

    @Override // aa2, pm1, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(getCurrentAccount()).n(this, ex7.i4);
    }

    @Override // pm1, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        aqf aqfVar = this.H0;
        zpf zpfVar = aqfVar == null ? null : aqfVar.m;
        if (zpfVar != null) {
            zpfVar.layout(0, 0, nm.M(42.0f), nm.M(42.0f));
        }
    }

    @Override // pm1, android.view.View
    public final void onMeasure(int i, int i2) {
        aqf aqfVar = this.H0;
        zpf zpfVar = aqfVar == null ? null : aqfVar.m;
        if (zpfVar != null) {
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(nm.M(42.0f), TLObject.FLAG_30);
            zpfVar.measure(makeMeasureSpec, makeMeasureSpec);
        }
        super.onMeasure(i, i2);
    }

    @Override // pm1
    public void setSpoilersSuppressed(boolean z) {
        super.setSpoilersSuppressed(z);
        aqf aqfVar = this.H0;
        if (aqfVar != null) {
            aqfVar.u(z);
        }
    }

    public void setWalletSlidingOffset(float f) {
        setTranslationX((getTranslationX() - this.J0) + f);
        this.J0 = f;
    }

    @Override // aa2, pm1
    public final void u(dc7 dc7Var, boolean z, boolean z2) {
        ActivityManager activityManager;
        super.u(dc7Var, z, z2);
        aqf aqfVar = this.H0;
        if (aqfVar != null) {
            xh2 xh2Var = aqfVar.a;
            aqfVar.n = z;
            boolean z3 = true;
            if (z && aqfVar.m == null && !aqfVar.o && nu8.B(xh2Var) && apa.o() != 0 && (activityManager = (ActivityManager) xh2Var.getContext().getSystemService("activity")) != null && activityManager.getDeviceConfigurationInfo().reqGlEsVersion >= 196608) {
                zpf zpfVar = new zpf(aqfVar, xh2Var.getContext(), new wpf(aqfVar, (byte) 1));
                aqfVar.m = zpfVar;
                xh2Var.addView(zpfVar, new ViewGroup.LayoutParams(nm.M(42.0f), nm.M(42.0f)));
            }
            zpf zpfVar2 = aqfVar.m;
            if (zpfVar2 != null) {
                zpfVar2.setVisibility((!z || aqfVar.o) ? 8 : 0);
                zpf zpfVar3 = aqfVar.m;
                if (z && !aqfVar.o) {
                    z3 = false;
                }
                zpfVar3.setPaused(z3);
            }
            if (z) {
                return;
            }
            aqfVar.o();
            aqfVar.s();
        }
    }
}
