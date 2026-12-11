// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                wb wbVar = ju0Var.b0;
                if (currentTime >= i) {
                    wbVar.g(null, true);
                    ju0Var.b0.i(t7b.a1(false, ju0Var.Y ? jh6.M0(2131752944, null) : jh6.H(' ', "BotStarsButtonWithdrawShort", (int) ju0Var.Z), ju0Var.d0), true, true);
                    break;
                } else {
                    wbVar.i(jh6.M0(2131752943, null), true, true);
                    if (ju0Var.s0 == null) {
                        ju0Var.s0 = new SpannableStringBuilder("l");
                        wo2 wo2Var = new wo2(R.drawable.mini_switch_lock, 0);
                        wo2Var.n = 1;
                        ju0Var.s0.setSpan(wo2Var, 0, 1, 33);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) ju0Var.s0).append((CharSequence) ju0.y0(ju0Var.Q - currentTime));
                    ju0Var.b0.g(spannableStringBuilder, true);
                    e41 e41Var = ju0Var.k0;
                    if (e41Var != null) {
                        i31 i31Var = e41Var.e;
                        if ((i31Var instanceof l31) && i31Var.isAttachedToWindow()) {
                            gp9.r(null, null, 2131752927, new Object[]{ju0.y0(ju0Var.Q - currentTime)}, ((l31) ju0Var.k0.e).b);
                        }
                    }
                    am.r(vt0Var);
                    am.g3(vt0Var, 1000L);
                    break;
                }
                break;
            case 1:
                ju0Var.v0();
                break;
            case 2:
                v11.u(ju0Var.getParentActivity(), jh6.M0(2131752931, null));
                break;
            case 3:
                ju0Var.t0();
                break;
            case 4:
                v11.u(ju0Var.getParentActivity(), jh6.M0(2131753007, null));
                break;
            case 5:
                v11.u(ju0Var.getParentActivity(), jh6.M0(2131753027, null));
                break;
            default:
                ju0Var.c0.setLoading(false);
                break;
        }
    }
}
