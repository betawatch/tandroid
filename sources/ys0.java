// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt0 b;

    public /* synthetic */ ys0(mt0 mt0Var, byte b) {
        this.a = b;
        this.b = mt0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt0 mt0Var = this.b;
        switch (b) {
            case 0:
                ys0 ys0Var = mt0Var.t0;
                int currentTime = mt0Var.getConnectionsManager().getCurrentTime();
                mt0Var.b0.setEnabled(mt0Var.Z > 0 || mt0Var.Q > currentTime);
                int i = mt0Var.Q;
                tb tbVar = mt0Var.b0;
                if (currentTime >= i) {
                    tbVar.g(null, true);
                    mt0Var.b0.i(l4b.Y0(false, mt0Var.Y ? ve6.M0(2131752942, null) : ve6.H(' ', "BotStarsButtonWithdrawShort", (int) mt0Var.Z), mt0Var.d0), true, true);
                    break;
                } else {
                    tbVar.i(ve6.M0(2131752941, null), true, true);
                    if (mt0Var.s0 == null) {
                        mt0Var.s0 = new SpannableStringBuilder("l");
                        zn2 zn2Var = new zn2(R.drawable.mini_switch_lock, 0);
                        zn2Var.n = 1;
                        mt0Var.s0.setSpan(zn2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) mt0Var.s0).append((CharSequence) mt0.w0(mt0Var.Q - currentTime));
                    mt0Var.b0.g(spannableStringBuilder, true);
                    h31 h31Var = mt0Var.k0;
                    if (h31Var != null) {
                        l21 l21Var = h31Var.e;
                        if ((l21Var instanceof o21) && l21Var.isAttachedToWindow()) {
                            mm9.q(null, null, 2131752925, new Object[]{mt0.w0(mt0Var.Q - currentTime)}, ((o21) mt0Var.k0.e).b);
                        }
                    }
                    gl.r(ys0Var);
                    gl.e3(ys0Var, 1000L);
                    break;
                }
                break;
            case 1:
                mt0Var.t0();
                break;
            case 2:
                y01.u(mt0Var.getParentActivity(), ve6.M0(2131752929, null));
                break;
            case 3:
                mt0Var.r0();
                break;
            case 4:
                y01.u(mt0Var.getParentActivity(), ve6.M0(2131753005, null));
                break;
            case 5:
                y01.u(mt0Var.getParentActivity(), ve6.M0(2131753025, null));
                break;
            default:
                mt0Var.c0.setLoading(false);
                break;
        }
    }
}
