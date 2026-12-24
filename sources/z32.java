// default package

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z32 implements px0 {
    public ValueAnimator a;
    public final /* synthetic */ u52 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ a52 e;

    public z32(a52 a52Var, u52 u52Var, String str, long j) {
        this.e = a52Var;
        this.b = u52Var;
        this.c = str;
        this.d = j;
    }

    @Override // px0
    public final tu0 A() {
        return null;
    }

    @Override // px0
    public final void b() {
        z();
    }

    @Override // px0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // px0
    public final boolean h() {
        int i = this.e.Q2;
        x57 e0 = x57.e0(i);
        long j = this.d;
        return e0.m(j) || pq7.v1(i).Y3.contains(Long.valueOf(j));
    }

    @Override // px0
    public final void i(boolean z) {
        ImageView backButton = this.e.j2.getBackButton();
        int i = R.drawable.ic_close_white;
        cn.P3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // px0
    public final void j() {
        z();
    }

    @Override // px0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // px0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // px0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        a52 a52Var = this.e;
        int i = a52Var.Q2;
        e eVar = a52Var.n1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        u52 u52Var = this.b;
        p pVar = null;
        if (z) {
            ef efVar = new ef(3, null, a52Var.getContext());
            efVar.r(150L);
            ygb.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new ge(efVar, (byte) 5), new ww1(u52Var, str, (byte) 5));
            cn.x1(u52Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            pq7.v1(i).o4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            u52Var.V();
            cn.x1(u52Var);
            bb8 bb8Var = new bb8(eVar.getParentActivity());
            bb8Var.show();
            pVar.d1 = new eg((Object) bb8Var, (Object) u52Var, (Object) str, (byte) 21);
            pVar.c1 = a52Var.a;
            bb8Var.c(pVar);
        }
    }

    @Override // px0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        a52 a52Var = this.e;
        RadialProgressView radialProgressView = a52Var.J2;
        kp kpVar = a52Var.L2;
        o42 o42Var = a52Var.K1;
        u52 u52Var = this.b;
        if (o42Var == u52Var) {
            if (u52Var.f0 || this.c != null) {
                kpVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new co(j, 1.4f, kpVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    kpVar.setText(spannableStringBuilder);
                } else {
                    kpVar.setText(str);
                }
                kpVar.setTextColor(i2);
                kpVar.setEmojiColor(i2);
                boolean z5 = my0.U0;
                kpVar.setBackground(l8c.e0(i, or2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (a52Var.K2 != z) {
                    a52Var.K2 = z;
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
                    duration.addUpdateListener(new cv1(this, (byte) 3));
                    this.a.addListener(new p32(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (a52Var.I2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new p32(this, z3, b)).start();
                }
            }
        }
    }

    @Override // px0
    public final void s() {
        o42 o42Var = this.e.K1;
        u52 u52Var = this.b;
        if (o42Var != u52Var || u52Var.a0.c) {
            return;
        }
        u52Var.V();
    }

    @Override // px0
    public final void t(boolean z) {
        c8 c8Var = this.b.c0;
        if (c8Var != null) {
            c8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // px0
    public final void u(int i, int i2, boolean z) {
        a52 a52Var = this.e;
        h8c h8cVar = a52Var.a;
        if (z) {
            i = -1;
        }
        u52 u52Var = this.b;
        u52Var.setCustomActionBarColorKey(i);
        if (a52Var.K1 != u52Var && a52Var.L1 != u52Var) {
            u52Var.setCustomActionBarBackground(i2);
            u52Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = a52Var.M4.b;
        ny0 ny0Var = new ny0();
        ny0Var.c(ny0Var.a, a52Var.e1 ? i3 : 0, h8cVar);
        a52Var.e1 = z;
        ny0Var.c(ny0Var.b, z ? i2 : 0, h8cVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(m93.f);
        duration.addUpdateListener(new o32(this, i3, i2, u52Var, z, ny0Var));
        duration.start();
    }

    @Override // px0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        a52 a52Var = this.e;
        if (isEmpty) {
            e eVar = a52Var.n1;
            if (eVar instanceof yx1) {
                ((yx1) eVar).e0.setFieldText("@" + uwc.p(user) + " " + str);
            }
            a52Var.V(true);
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
        gq3 gq3Var = new gq3(bundle);
        bb8 bb8Var = new bb8(a52Var.getContext());
        gq3Var.H2 = new ov((Object) this, (Object) user, (Object) bb8Var, str, (byte) 5);
        bb8Var.show();
        bb8Var.c(gq3Var);
    }

    @Override // px0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // px0
    public final void z() {
        a52 a52Var = this.e;
        if (a52Var.K1 != this.b) {
            return;
        }
        a52Var.u(false, false);
        a52Var.dismiss();
        cn.h3(new wd((byte) 10), 150L);
    }

    @Override // px0
    public final void a() {
    }

    @Override // px0
    public final void c() {
    }

    @Override // px0
    public final void d(TLRPC.Document document) {
    }

    @Override // px0
    public final void e(String str) {
    }

    @Override // px0
    public final void f(ArrayList arrayList) {
    }

    @Override // px0
    public final void p(boolean z) {
    }

    @Override // px0
    public final void r(int i) {
    }

    @Override // px0
    public final void w(boolean z) {
    }

    @Override // px0
    public final void x(int i) {
    }

    @Override // px0
    public final void o(int i, boolean z) {
    }

    @Override // px0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
