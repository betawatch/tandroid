// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xk8 extends nz0 {
    public ncc S1;
    public final c4b T1;
    public boolean U1;
    public int V1;

    public xk8(Activity activity, wqb wqbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, wqbVar);
        t0(brb.v0(brb.a7, wqbVar));
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        this.T1 = q4b.g0(tL_statsPollStats.votes_graph, nd6.M0(2131746814, null), 2, false);
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, hm.n);
        this.n1.setClipToPadding(false);
        this.n1.setSections(true);
        r6 u = this.o1.u();
        u.a(-1, R.drawable.ic_close_white);
        u.setTranslationX(-hm.L(5.0f));
        this.S1.O(false);
    }

    public static int Z0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ye7.t1(i).k1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new lc((byte) 0), new iv4((Object) y0Var, (byte) 29));
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new iv4((Object) this, (byte) 28), this.J0);
        this.S1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return nd6.M0(2131746815, null);
    }

    @Override // my0
    public final void q0() {
        super.q0();
        try {
            int v0 = brb.v0(brb.a7, this.J0);
            if (this.U1 && v0 == this.V1) {
                return;
            }
            this.U1 = true;
            this.V1 = v0;
            t0(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
