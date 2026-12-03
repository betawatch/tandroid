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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class w12 implements tv0 {
    public ValueAnimator a;
    public final /* synthetic */ s32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ x22 e;

    public w12(x22 x22Var, s32 s32Var, String str, long j) {
        this.e = x22Var;
        this.b = s32Var;
        this.c = str;
        this.d = j;
    }

    @Override // tv0
    public final vs0 A() {
        return null;
    }

    @Override // tv0
    public final void b() {
        z();
    }

    @Override // tv0
    public final String g(boolean z, boolean z2) {
        return "UNSUPPORTED";
    }

    @Override // tv0
    public final boolean h() {
        int i = this.e.N2;
        iw6 d0 = iw6.d0(i);
        long j = this.d;
        return d0.l(j) || ah7.s1(i).V3.contains(Long.valueOf(j));
    }

    @Override // tv0
    public final void i(boolean z) {
        ImageView backButton = this.e.g2.getBackButton();
        int i = R.drawable.ic_close_white;
        pl.N3(backButton, z ? R.drawable.ic_ab_back : R.drawable.ic_close_white);
        if (z) {
            i = 0;
        }
        this.b.setHeaderBackIcon(i);
    }

    @Override // tv0
    public final void j() {
        z();
    }

    @Override // tv0
    public final void k(boolean z) {
        this.b.setNeedCloseConfirmation(z);
    }

    @Override // tv0
    public final void m(int i) {
        this.b.setCustomBackground(i);
    }

    @Override // tv0
    public final void n(TLRPC.InputInvoice inputInvoice, String str, TLObject tLObject) {
        x22 x22Var = this.e;
        int i = x22Var.N2;
        e eVar = x22Var.k1;
        boolean z = tLObject instanceof TLRPC.TL_payments_paymentFormStars;
        s32 s32Var = this.b;
        p pVar = null;
        if (z) {
            qd qdVar = new qd(3, null, x22Var.getContext());
            qdVar.q(150L);
            c3b.v(i, false).X(null, inputInvoice, (TLRPC.TL_payments_paymentFormStars) tLObject, new cd(qdVar, (byte) 4), new uy1(s32Var, str, (byte) 3));
            pl.v1(s32Var);
            return;
        }
        if (tLObject instanceof TLRPC.PaymentForm) {
            TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject;
            ah7.s1(i).k4(paymentForm.users, false);
            pVar = new p(paymentForm, null, str, eVar);
        } else if (tLObject instanceof TLRPC.PaymentReceipt) {
            pVar = new p((TLRPC.PaymentReceipt) tLObject);
        }
        if (pVar != null) {
            s32Var.V();
            pl.v1(s32Var);
            jz7 jz7Var = new jz7(eVar.getParentActivity());
            jz7Var.show();
            pVar.a1 = new qe((Object) jz7Var, (Object) s32Var, (Object) str, (byte) 21);
            pVar.Z0 = x22Var.a;
            jz7Var.c(pVar);
        }
    }

    @Override // tv0
    public final void q(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4) {
        float f;
        float f2;
        x22 x22Var = this.e;
        RadialProgressView radialProgressView = x22Var.G2;
        vn vnVar = x22Var.I2;
        l22 l22Var = x22Var.H1;
        s32 s32Var = this.b;
        if (l22Var == s32Var) {
            if (s32Var.c0 || this.c != null) {
                vnVar.setClickable(z2);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                byte b = 1;
                byte b2 = 0;
                if (j != 0) {
                    spannableStringBuilder.append((CharSequence) "* ");
                    spannableStringBuilder.append((CharSequence) str);
                    spannableStringBuilder.setSpan(new pm(j, 1.4f, vnVar.getPaint().getFontMetricsInt()), 0, 1, 33);
                    vnVar.setText(spannableStringBuilder);
                } else {
                    vnVar.setText(str);
                }
                vnVar.setTextColor(i2);
                vnVar.setEmojiColor(i2);
                boolean z5 = pw0.R0;
                vnVar.setBackground(wtb.g0(i, mo2.h(i) >= 0.30000001192092896d ? 301989888 : 385875967));
                if (x22Var.H2 != z) {
                    x22Var.H2 = z;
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
                    duration.addUpdateListener(new ht1(this, (byte) 2));
                    this.a.addListener(new m12(this, z, b2));
                    this.a.start();
                }
                radialProgressView.setProgressColor(i2);
                if (x22Var.F2 != z3) {
                    radialProgressView.animate().cancel();
                    if (z3) {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setVisibility(0);
                    }
                    radialProgressView.animate().alpha(z3 ? 1.0f : 0.0f).scaleX(z3 ? 1.0f : 0.1f).scaleY(z3 ? 1.0f : 0.1f).setDuration(250L).setListener(new m12(this, z3, b)).start();
                }
            }
        }
    }

    @Override // tv0
    public final void s() {
        l22 l22Var = this.e.H1;
        s32 s32Var = this.b;
        if (l22Var != s32Var || s32Var.U.c) {
            return;
        }
        s32Var.V();
    }

    @Override // tv0
    public final void t(boolean z) {
        a8 a8Var = this.b.W;
        if (a8Var != null) {
            a8Var.setVisibility(z ? 0 : 8);
        }
    }

    @Override // tv0
    public final void u(int i, int i2, boolean z) {
        x22 x22Var = this.e;
        stb stbVar = x22Var.a;
        if (z) {
            i = -1;
        }
        s32 s32Var = this.b;
        s32Var.setCustomActionBarColorKey(i);
        if (x22Var.H1 != s32Var && x22Var.I1 != s32Var) {
            s32Var.setCustomActionBarBackground(i2);
            s32Var.setCustomActionBarColorsOverride(z);
            return;
        }
        int i3 = x22Var.J4.b;
        qw0 qw0Var = new qw0();
        qw0Var.c(qw0Var.a, x22Var.b1 ? i3 : 0, stbVar);
        x22Var.b1 = z;
        qw0Var.c(qw0Var.b, z ? i2 : 0, stbVar);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(200L);
        duration.setInterpolator(k63.f);
        duration.addUpdateListener(new l12(this, i3, i2, s32Var, z, qw0Var));
        duration.start();
    }

    @Override // tv0
    public final void v(TLRPC.User user, String str, ArrayList arrayList) {
        boolean isEmpty = arrayList.isEmpty();
        x22 x22Var = this.e;
        if (isEmpty) {
            e eVar = x22Var.k1;
            if (eVar instanceof cw1) {
                ((cw1) eVar).a0.setFieldText("@" + mhc.p(user) + " " + str);
            }
            x22Var.W(true);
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
        sl3 sl3Var = new sl3(bundle);
        jz7 jz7Var = new jz7(x22Var.getContext());
        sl3Var.E2 = new bu((Object) this, (Object) user, (Object) jz7Var, str, (byte) 5);
        jz7Var.show();
        jz7Var.c(sl3Var);
    }

    @Override // tv0
    public final void y(boolean z) {
        this.b.setAllowSwipes(z);
    }

    @Override // tv0
    public final void z() {
        x22 x22Var = this.e;
        if (x22Var.H1 != this.b) {
            return;
        }
        x22Var.u(false, false);
        x22Var.dismiss();
        pl.f3(new sc((byte) 10), 150L);
    }

    @Override // tv0
    public final void a() {
    }

    @Override // tv0
    public final void c() {
    }

    @Override // tv0
    public final void d(TLRPC.Document document) {
    }

    @Override // tv0
    public final void e(String str) {
    }

    @Override // tv0
    public final void f(ArrayList arrayList) {
    }

    @Override // tv0
    public final void p(boolean z) {
    }

    @Override // tv0
    public final void r(int i) {
    }

    @Override // tv0
    public final void w(boolean z) {
    }

    @Override // tv0
    public final void x(int i) {
    }

    @Override // tv0
    public final void o(int i, boolean z) {
    }

    @Override // tv0
    public final void l(boolean z, boolean z2, String str, long j, int i, int i2, boolean z3, boolean z4, String str2) {
    }
}
