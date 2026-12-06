// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pk1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vj1(pk1 pk1Var, int i, byte b) {
        this.a = b;
        this.b = pk1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        pk1 pk1Var = this.b;
        switch (b) {
            case 0:
                q11.u(pk1Var.getContext(), fg6.M0(i, null));
                break;
            case 1:
                vj1 vj1Var = pk1Var.f1;
                bu0 bu0Var = pk1Var.O0;
                z31.e();
                if (pk1Var.D0.amount < qh7.s1(i).n4.B2.f()) {
                    pk1Var.M0 = true;
                    f = pk1Var.D0.amount;
                    pk1Var.N0 = f;
                } else {
                    pk1Var.M0 = false;
                    f = qh7.s1(i).n4.B2.f();
                    pk1Var.N0 = f;
                }
                pk1Var.L0 = true;
                bu0Var.setText(Long.toString(f));
                bu0Var.setSelection(bu0Var.getText().length());
                pk1Var.L0 = false;
                ul.r(vj1Var);
                vj1Var.run();
                break;
            default:
                vj1 vj1Var2 = pk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                ek1 ek1Var = pk1Var.G0;
                ek1Var.setEnabled(pk1Var.N0 > 0 || pk1Var.B0 > currentTime);
                if (currentTime >= pk1Var.B0) {
                    ek1Var.g(null, true);
                    ek1Var.i(c7b.Z0(false, pk1Var.M0 ? fg6.M0(2131748112, null) : fg6.H(' ', "MonetizationStarsWithdraw", (int) pk1Var.N0), pk1Var.H0), true, true);
                    break;
                } else {
                    ek1Var.i(fg6.M0(2131748111, null), true, true);
                    if (pk1Var.e1 == null) {
                        pk1Var.e1 = new SpannableStringBuilder("l");
                        ro2 ro2Var = new ro2(R.drawable.mini_switch_lock, 0);
                        ro2Var.n = 1;
                        pk1Var.e1.setSpan(ro2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) pk1Var.e1).append((CharSequence) eu0.x0(pk1Var.B0 - currentTime));
                    ek1Var.g(spannableStringBuilder, true);
                    z31 z31Var = pk1Var.P0;
                    if (z31Var != null) {
                        d31 d31Var = z31Var.e;
                        if ((d31Var instanceof g31) && d31Var.isAttachedToWindow()) {
                            to9.r(null, null, 2131752926, new Object[]{eu0.x0(pk1Var.B0 - currentTime)}, ((g31) pk1Var.P0.e).b);
                        }
                    }
                    ul.r(vj1Var2);
                    ul.f3(vj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
