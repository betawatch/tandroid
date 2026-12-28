// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xq2 extends c3f {
    static {
        c3f.h(new xq2());
    }

    public static d3f i(mi7 mi7Var, ti3 ti3Var) {
        qzc qzcVar = mi7Var.c;
        if (qzcVar != null) {
            d3f M = d3f.M(xq2.class);
            long j = qzcVar.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = qzcVar;
            M.I = ti3Var;
            return M;
        }
        tub tubVar = mi7Var.b;
        d3f M2 = d3f.M(xq2.class);
        long j2 = tubVar != null ? -tubVar.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = tubVar;
        M2.I = ti3Var;
        return M2;
    }

    @Override // c3f
    public final void b(View view, d3f d3fVar, boolean z, o4f o4fVar, t4f t4fVar) {
        xi3 xi3Var = (xi3) view;
        xi3Var.setDialogCellDelegate((ti3) d3fVar.I);
        Object obj = d3fVar.H;
        if (obj instanceof tub) {
            tub tubVar = (tub) obj;
            xi3Var.T0 = pe2.e0(b6f.w0, tubVar);
            yxb U0 = gj7.w1(b6f.w0).U0(-tubVar.id);
            xi3Var.S0 = U0 == null;
            if (U0 != null) {
                xi3Var.setCustomMessageWithoutRebuild(null);
                xi3Var.e0(U0, 0, 0);
                return;
            } else {
                xi3Var.setCustomMessageWithoutRebuild(ki6.G(tubVar.participants_count, "Members", new Object[0]));
                xi3Var.d0(-tubVar.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof qzc) {
            qzc qzcVar = (qzc) obj;
            xi3Var.T0 = pe2.f0(b6f.w0, qzcVar);
            yxb U02 = gj7.w1(b6f.w0).U0(qzcVar.id);
            xi3Var.S0 = U02 == null;
            if (U02 != null) {
                xi3Var.setCustomMessageWithoutRebuild(null);
                xi3Var.e0(U02, 0, 0);
            } else {
                xi3Var.setCustomMessageWithoutRebuild(ki6.M0(2131753111, null));
                xi3Var.d0(qzcVar.id, null, 0, false, false);
            }
        }
    }

    @Override // c3f
    public final boolean c(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }

    @Override // c3f
    public final View d(Context context, kf9 kf9Var, int i, wie wieVar) {
        xi3 xi3Var = new xi3(null, context, false, i, wieVar);
        xi3Var.R0 = true;
        return xi3Var;
    }

    @Override // c3f
    public final boolean e(d3f d3fVar, d3f d3fVar2) {
        return d3fVar.d == d3fVar2.d;
    }
}
