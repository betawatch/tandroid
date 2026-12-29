// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yq2 extends u6f {
    static {
        u6f.h(new yq2());
    }

    public static v6f i(rj7 rj7Var, ui3 ui3Var) {
        k2d k2dVar = rj7Var.c;
        if (k2dVar != null) {
            v6f M = v6f.M(yq2.class);
            long j = k2dVar.id;
            M.C = j;
            M.d = (int) (j ^ (j >>> 32));
            M.H = k2dVar;
            M.I = ui3Var;
            return M;
        }
        bxb bxbVar = rj7Var.b;
        v6f M2 = v6f.M(yq2.class);
        long j2 = bxbVar != null ? -bxbVar.id : 0L;
        M2.C = j2;
        M2.d = (int) (j2 ^ (j2 >>> 32));
        M2.H = bxbVar;
        M2.I = ui3Var;
        return M2;
    }

    @Override // u6f
    public final void b(View view, v6f v6fVar, boolean z, f8f f8fVar, l8f l8fVar) {
        yi3 yi3Var = (yi3) view;
        yi3Var.setDialogCellDelegate((ui3) v6fVar.I);
        Object obj = v6fVar.H;
        if (obj instanceof bxb) {
            bxb bxbVar = (bxb) obj;
            yi3Var.T0 = qe2.e0(t9f.w0, bxbVar);
            g0c U0 = mk7.w1(t9f.w0).U0(-bxbVar.id);
            yi3Var.S0 = U0 == null;
            if (U0 != null) {
                yi3Var.setCustomMessageWithoutRebuild(null);
                yi3Var.e0(U0, 0, 0);
                return;
            } else {
                yi3Var.setCustomMessageWithoutRebuild(fj6.G(bxbVar.participants_count, "Members", new Object[0]));
                yi3Var.d0(-bxbVar.id, null, 0, false, false);
                return;
            }
        }
        if (obj instanceof k2d) {
            k2d k2dVar = (k2d) obj;
            yi3Var.T0 = qe2.f0(t9f.w0, k2dVar);
            g0c U02 = mk7.w1(t9f.w0).U0(k2dVar.id);
            yi3Var.S0 = U02 == null;
            if (U02 != null) {
                yi3Var.setCustomMessageWithoutRebuild(null);
                yi3Var.e0(U02, 0, 0);
            } else {
                yi3Var.setCustomMessageWithoutRebuild(fj6.M0(2131753111, null));
                yi3Var.d0(k2dVar.id, null, 0, false, false);
            }
        }
    }

    @Override // u6f
    public final boolean c(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }

    @Override // u6f
    public final View d(Context context, ch9 ch9Var, int i, ule uleVar) {
        yi3 yi3Var = new yi3(null, context, false, i, uleVar);
        yi3Var.R0 = true;
        return yi3Var;
    }

    @Override // u6f
    public final boolean e(v6f v6fVar, v6f v6fVar2) {
        return v6fVar.d == v6fVar2.d;
    }
}
