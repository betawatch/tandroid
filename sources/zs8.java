// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_stats_getPollStats;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zs8 extends sz0 {
    public jmc O1;
    public final bdb P1;
    public boolean Q1;
    public int R1;

    public zs8(Activity activity, k0c k0cVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, k0cVar);
        p0(p0c.u0(p0c.U6, k0cVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = bm.M(12.0f);
        this.P1 = pdb.g0(tL_statsPollStats.votes_graph, wi6.M0(2131746711, null), 2, false);
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, bm.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        s6 w = this.k1.w();
        w.a(-1, R.drawable.ic_close_white);
        w.setTranslationX(-bm.M(5.0f));
        this.O1.O(false);
    }

    public static int U0(int i, long j, int i2, y0 y0Var) {
        TLMethod_stats_getPollStats tLMethod_stats_getPollStats = new TLMethod_stats_getPollStats();
        tLMethod_stats_getPollStats.peer = pk7.u1(i).l1(j);
        tLMethod_stats_getPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_stats_getPollStats, new tc((byte) 0), new ys8(y0Var, (byte) 1));
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ys8(this, (byte) 0), this.H0);
        this.O1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return wi6.M0(2131746712, null);
    }

    @Override // ry0
    public final void l0() {
        super.l0();
        try {
            int u0 = p0c.u0(p0c.U6, this.H0);
            if (this.Q1 && u0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = u0;
            p0(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
