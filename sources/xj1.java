// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xj1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sk1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xj1(sk1 sk1Var, int i, byte b) {
        this.a = b;
        this.b = sk1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long f;
        byte b = this.a;
        int i = this.c;
        sk1 sk1Var = this.b;
        switch (b) {
            case 0:
                s11.u(sk1Var.getContext(), wi6.M0(i, null));
                break;
            case 1:
                xj1 xj1Var = sk1Var.f1;
                cu0 cu0Var = sk1Var.O0;
                b41.e();
                if (sk1Var.D0.amount < pk7.u1(i).n4.F2.f()) {
                    sk1Var.M0 = true;
                    f = sk1Var.D0.amount;
                    sk1Var.N0 = f;
                } else {
                    sk1Var.M0 = false;
                    f = pk7.u1(i).n4.F2.f();
                    sk1Var.N0 = f;
                }
                sk1Var.L0 = true;
                cu0Var.setText(Long.toString(f));
                cu0Var.setSelection(cu0Var.getText().length());
                sk1Var.L0 = false;
                bm.r(xj1Var);
                xj1Var.run();
                break;
            default:
                xj1 xj1Var2 = sk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                hk1 hk1Var = sk1Var.G0;
                hk1Var.setEnabled(sk1Var.N0 > 0 || sk1Var.B0 > currentTime);
                if (currentTime >= sk1Var.B0) {
                    hk1Var.g(null, true);
                    hk1Var.i(fbb.a1(false, sk1Var.M0 ? wi6.M0(2131748030, null) : wi6.H(' ', "MonetizationStarsWithdraw", (int) sk1Var.N0), sk1Var.H0), true, true);
                    break;
                } else {
                    hk1Var.i(wi6.M0(2131748029, null), true, true);
                    if (sk1Var.e1 == null) {
                        sk1Var.e1 = new SpannableStringBuilder("l");
                        gp2 gp2Var = new gp2(R.drawable.mini_switch_lock, 0);
                        gp2Var.n = 1;
                        sk1Var.e1.setSpan(gp2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) sk1Var.e1).append((CharSequence) fu0.y0(sk1Var.B0 - currentTime));
                    hk1Var.g(spannableStringBuilder, true);
                    b41 b41Var = sk1Var.P0;
                    if (b41Var != null) {
                        f31 f31Var = b41Var.e;
                        if ((f31Var instanceof i31) && f31Var.isAttachedToWindow()) {
                            nu9.r(null, null, 2131752927, new Object[]{fu0.y0(sk1Var.B0 - currentTime)}, ((i31) sk1Var.P0.e).b);
                        }
                    }
                    bm.r(xj1Var2);
                    bm.h3(xj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
