// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                v11.u(sk1Var.getContext(), jh6.M0(i, null));
                break;
            case 1:
                xj1 xj1Var = sk1Var.f1;
                gu0 gu0Var = sk1Var.O0;
                e41.e();
                if (sk1Var.D0.amount < li7.s1(i).n4.A2.f()) {
                    sk1Var.M0 = true;
                    f = sk1Var.D0.amount;
                    sk1Var.N0 = f;
                } else {
                    sk1Var.M0 = false;
                    f = li7.s1(i).n4.A2.f();
                    sk1Var.N0 = f;
                }
                sk1Var.L0 = true;
                gu0Var.setText(Long.toString(f));
                gu0Var.setSelection(gu0Var.getText().length());
                sk1Var.L0 = false;
                am.r(xj1Var);
                xj1Var.run();
                break;
            default:
                xj1 xj1Var2 = sk1Var.f1;
                int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
                hk1 hk1Var = sk1Var.G0;
                hk1Var.setEnabled(sk1Var.N0 > 0 || sk1Var.B0 > currentTime);
                if (currentTime >= sk1Var.B0) {
                    hk1Var.g(null, true);
                    hk1Var.i(t7b.a1(false, sk1Var.M0 ? jh6.M0(2131748095, null) : jh6.H(' ', "MonetizationStarsWithdraw", (int) sk1Var.N0), sk1Var.H0), true, true);
                    break;
                } else {
                    hk1Var.i(jh6.M0(2131748094, null), true, true);
                    if (sk1Var.e1 == null) {
                        sk1Var.e1 = new SpannableStringBuilder("l");
                        wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                        wo2Var.n = 1;
                        sk1Var.e1.setSpan(wo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) sk1Var.e1).append((CharSequence) ju0.y0(sk1Var.B0 - currentTime));
                    hk1Var.g(spannableStringBuilder, true);
                    e41 e41Var = sk1Var.P0;
                    if (e41Var != null) {
                        i31 i31Var = e41Var.e;
                        if ((i31Var instanceof l31) && i31Var.isAttachedToWindow()) {
                            gp9.r(null, null, 2131752927, new Object[]{ju0.y0(sk1Var.B0 - currentTime)}, ((l31) sk1Var.P0.e).b);
                        }
                    }
                    am.r(xj1Var2);
                    am.g3(xj1Var2, 1000L);
                    break;
                }
                break;
        }
    }
}
