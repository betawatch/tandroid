// default package

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x02 implements uu0 {
    public ValueAnimator a;
    public final /* synthetic */ o22 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ s12 e;

    public x02(s12 s12Var, o22 o22Var, String str, long j) {
        this.e = s12Var;
        this.b = o22Var;
        this.c = str;
        this.d = j;
    }

    @Override // uu0
    public final wr0 A() {
        return null;
    }

    @Override // uu0
    public final void b() {
        z();
    }

    @Override // uu0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // uu0
    public final boolean h() {
        int i = this.e.G3;
        ot6 d0 = ot6.d0(i);
        long j = this.d;
        return d0.l(j) || ce7.s1(i).T3.contains(Long.valueOf(j));
    }

    @Override // uu0
    public final void i(boolean z) {
        gl.M3(this.e.U2.getBackButton(), z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
    }

    @Override // uu0
    public final void j() {
        z();
    }

    @Override // uu0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // uu0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // uu0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        s12 s12Var = this.e;
        int i = s12Var.G3;
        e eVar = s12Var.Z1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        o22 o22Var = this.b;
        p pVar = null;
        if (z) {
            hd hdVar = new hd(3, null, s12Var.getContext());
            hdVar.q(150L);
            wza.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new tc(hdVar, (byte) 4), new ux1(o22Var, str, (byte) 3));
            gl.u1(o22Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ce7.s1(i).j4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            o22Var.J();
            gl.u1(o22Var);
            iw7 iw7Var = new iw7(eVar.getParentActivity());
            iw7Var.show();
            pVar.a1 = new he((Object) iw7Var, (Object) o22Var, (Object) str, (byte) 21);
            pVar.Z0 = s12Var.J0;
            iw7Var.c(pVar);
        }
    }

    @Override // uu0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        s12 s12Var = this.e;
        RadialProgressView radialProgressView = s12Var.z3;
        hn hnVar = s12Var.B3;
        k12 k12Var = s12Var.v2;
        o22 o22Var = this.b;
        if (k12Var == o22Var) {
            if (o22Var.Q || this.c != null) {
                hnVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new gm(j, 1.4f, hnVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    hnVar.setText(spannableStringBuilder);
                } else {
                    hnVar.setText(str);
                }
                hnVar.setTextColor(i2);
                hnVar.setEmojiColor(i2);
                boolean z5 = rv0.R0;
                hnVar.setBackground(pqb.g0(i, en2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (s12Var.A3 != z) {
                    s12Var.A3 = z;
                    ValueAnimator valueAnimator = this.a;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    if (z) {
                        f2 = 0.0f;
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                        f2 = 1.0f;
                    }
                    ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
                    this.a = duration;
                    duration.addUpdateListener(new dz1(this, (byte) 1));
                    this.a.addListener(new o02(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (s12Var.y3 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new o02(this, z3, b)).start();
                }
            }
        }
    }

    @Override // uu0
    public final void s() {
        k12 k12Var = this.e.v2;
        o22 o22Var = this.b;
        if (k12Var != o22Var || o22Var.K.c) {
            return;
        }
        o22Var.J();
    }

    @Override // uu0
    public final void t(boolean z) {
        a8 a8Var = this.b.M;
        if (a8Var != null) {
            a8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // uu0
    public final void u(int i, final int i2, boolean z) {
        s12 s12Var = this.e;
        final int i3 = s12Var.D4.b;
        final sv0 sv0Var = new sv0();
        sv0Var.c(sv0Var.a, s12Var.U1 ? i3 : 0, s12Var.J0);
        s12Var.U1 = z;
        sv0Var.c(sv0Var.b, z ? i2 : 0, s12Var.J0);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(t43.f);
        final o22 o22Var = this.b;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: n02
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                int f = en2.f(floatValue, i3, i2);
                s12 s12Var2 = x02.this.e;
                s12Var2.k4 = f;
                s12Var2.j4 = true;
                x10 x10Var = s12Var2.U2;
                if (x10Var != null) {
                    x10Var.updateColors();
                    x10Var.invalidate();
                }
                s12Var2.D4.a(f);
                mz1 mz1Var = s12Var2.s3;
                if (mz1Var != null) {
                    mz1Var.invalidate();
                }
                o22Var.setCustomActionBarBackground(f);
                s12Var2.v2.invalidate();
                s12Var2.o3.invalidate();
                sv0Var.b(x10Var, floatValue);
            }
        });
        duration.start();
    }

    @Override // uu0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        s12 s12Var = this.e;
        if (isEmpty) {
            e eVar = s12Var.Z1;
            if (eVar instanceof cv1) {
                ((cv1) eVar).a0.setFieldText("@" + cec.p(user) + " " + str);
            }
            s12Var.a(true);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("dialogsType", 14);
        bundle.putBoolean("onlySelect", true);
        bundle.putBoolean("allowGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowLegacyGroups", arrayList.contains("groups"));
        bundle.putBoolean("allowMegagroups", arrayList.contains("groups"));
        bundle.putBoolean("allowUsers", arrayList.contains("users"));
        bundle.putBoolean("allowChannels", arrayList.contains("channels"));
        bundle.putBoolean("allowBots", arrayList.contains("bots"));
        dk3 dk3Var = new dk3(bundle);
        iw7 iw7Var = new iw7(s12Var.getContext());
        dk3Var.E2 = new ot((Object) this, (Object) user, (Object) iw7Var, str, (byte) 5);
        iw7Var.show();
        iw7Var.c(dk3Var);
    }

    @Override // uu0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // uu0
    public final void z() {
        s12 s12Var = this.e;
        if (s12Var.v2 != this.b) {
            return;
        }
        s12Var.w0(false);
        s12Var.getWindow().setSoftInputMode(48);
        s12Var.dismiss();
        gl.e3(new jc((byte) 10), 150L);
    }

    @Override // uu0
    public final void a() {
    }

    @Override // uu0
    public final void c() {
    }

    @Override // uu0
    public final void d(TLRPC.Document document) {
    }

    @Override // uu0
    public final void e(String str) {
    }

    @Override // uu0
    public final void f(ArrayList arrayList) {
    }

    @Override // uu0
    public final void p(boolean z) {
    }

    @Override // uu0
    public final void r(int i) {
    }

    @Override // uu0
    public final void w(boolean z) {
    }

    @Override // uu0
    public final void x(int i) {
    }

    @Override // uu0
    public final void o(int i, boolean z) {
    }

    @Override // uu0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
