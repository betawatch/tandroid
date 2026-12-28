// default package

import android.app.Activity;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yq8 extends d01 {
    public o4f R1;
    public final m9b S1;
    public boolean T1;
    public int U1;

    public yq8(Activity activity, wie wieVar, ghd ghdVar) {
        super(activity, null, true, false, 2, wieVar);
        p0(aje.u0(aje.U6, wieVar));
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.S1 = z9b.o0(ghdVar.votes_graph, ki6.M0(2131746683, null), 2, false);
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, nm.n);
        this.m1.setClipToPadding(false);
        this.m1.setSections(true);
        r6 y = this.n1.y();
        y.a(-1, R.drawable.ic_close_white);
        y.setTranslationX(-nm.M(5.0f));
        this.R1.O(false);
    }

    public static int U0(int i, long j, int i2, x0 x0Var) {
        m9e m9eVar = new m9e();
        m9eVar.peer = gj7.w1(i).n1(j);
        m9eVar.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(m9eVar, new lc((byte) 0), new xq8(x0Var, (byte) 1));
    }

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new xq8(this, (byte) 0), this.K0);
        this.R1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return ki6.M0(2131746684, null);
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            int u0 = aje.u0(aje.U6, this.K0);
            if (this.T1 && u0 == this.U1) {
                return;
            }
            this.T1 = true;
            this.U1 = u0;
            p0(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
