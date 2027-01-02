// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vk8 extends nz0 {
    public jgf R1;
    public final hza S1;
    public boolean T1;
    public int U1;

    public vk8(Activity activity, ave aveVar, zsd zsdVar) {
        super(activity, null, true, false, 2, aveVar);
        p0(eve.u0(eve.U6, aveVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.S1 = tza.m0(zsdVar.votes_graph, md6.M0(2131746650, null), 2, false);
        a89 a89Var = this.m1;
        int i = this.v0;
        a89Var.setPadding(i, 0, i, pm.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        t6 y = this.n1.y();
        y.a(-1, R.drawable.ic_close_white);
        y.setTranslationX(-pm.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        sle sleVar = new sle();
        sleVar.peer = rd7.w1(i).n1(j);
        sleVar.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(sleVar, new mc((byte) 0), new uk8(x0Var, (byte) 1));
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new uk8(this, (byte) 0), this.K0);
        this.R1 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(2131746651, null);
    }

    @Override // ny0
    public final void m0() {
        super.m0();
        try {
            int u0 = eve.u0(eve.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            p0(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}
