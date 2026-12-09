// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju0 b;

    public /* synthetic */ vt0(ju0 ju0Var, byte b) {
        this.a = b;
        this.b = ju0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ju0 ju0Var = this.b;
        switch (b) {
            case 0:
                vt0 vt0Var = ju0Var.t0;
                int currentTime = ju0Var.getConnectionsManager().getCurrentTime();
                ju0Var.b0.setEnabled(ju0Var.Z > 0 || ju0Var.Q > currentTime);
                int i = ju0Var.Q;
                xb xbVar = ju0Var.b0;
                if (currentTime >= i) {
                    xbVar.g(null, true);
                    ju0Var.b0.i(y7b.Z0(false, ju0Var.Y ? kh6.M0(2131752943, null) : kh6.H(' ', "BotStarsButtonWithdrawShort", (int) ju0Var.Z), ju0Var.d0), true, true);
                    break;
                } else {
                    xbVar.i(kh6.M0(2131752942, null), true, true);
                    if (ju0Var.s0 == null) {
                        ju0Var.s0 = new SpannableStringBuilder("l");
                        wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                        wo2Var.n = 1;
                        ju0Var.s0.setSpan(wo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ju0Var.s0).append((CharSequence) ju0.x0(ju0Var.Q - currentTime));
                    ju0Var.b0.g(spannableStringBuilder, true);
                    e41 e41Var = ju0Var.k0;
                    if (e41Var != null) {
                        i31 i31Var = e41Var.e;
                        if ((i31Var instanceof l31) && i31Var.isAttachedToWindow()) {
                            op9.r(null, null, 2131752926, new Object[]{ju0.x0(ju0Var.Q - currentTime)}, ((l31) ju0Var.k0.e).b);
                        }
                    }
                    bm.r(vt0Var);
                    bm.g3(vt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                ju0Var.u0();
                break;
            case 2:
                v11.u(ju0Var.getParentActivity(), kh6.M0(2131752930, null));
                break;
            case 3:
                ju0Var.s0();
                break;
            case 4:
                v11.u(ju0Var.getParentActivity(), kh6.M0(2131753006, null));
                break;
            case 5:
                v11.u(ju0Var.getParentActivity(), kh6.M0(2131753026, null));
                break;
            default:
                ju0Var.c0.setLoading(false);
                break;
        }
    }
}
