// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zr6 extends kra {
    public final /* synthetic */ as6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zr6(as6 as6Var, Context context, long j, cra craVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, as6 as6Var2, yr6 yr6Var, iwb iwbVar, sm0 sm0Var) {
        super(context, j, craVar, 0, null, chatFull, userFull, i, 0, as6Var2, yr6Var, 0, iwbVar, sm0Var);
        this.C2 = as6Var;
    }

    @Override // kra
    public final boolean I() {
        as6 as6Var = this.C2;
        return as6Var.d0() || as6Var.a == 3;
    }

    @Override // kra
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        as6 as6Var = this.C2;
        as6Var.w = sparseArray;
        l61 l61Var = as6Var.O;
        if (l61Var != null) {
            l61Var.setEnabled(size > 0);
            as6Var.O.c(size, true);
            if (as6Var.S.getClosestTab() == 8) {
                as6Var.O.i(kh6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // kra
    public final void V0(boolean z) {
        int i;
        as6 as6Var = this.C2;
        Activity parentActivity = as6Var.getParentActivity();
        i = ((e) as6Var).classGuid;
        bm.B2(parentActivity, i);
    }

    @Override // kra
    public final void W0() {
        super.W0();
        this.C2.f0();
    }

    @Override // kra
    public final void X0(float f) {
        as6 as6Var = this.C2;
        if (as6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        fp6 fp6Var = as6Var.K;
        if (fp6Var != null && as6Var.M != i) {
            as6Var.M = i;
            fp6Var.r(as6Var.L[i], true);
        }
        as6Var.g0(true);
    }

    @Override // kra
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // kra
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // kra
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // kra
    public final boolean k0() {
        as6 as6Var = this.C2;
        return as6Var.a == 0 && as6Var.e == as6Var.getUserConfig().e() && as6Var.f == 0;
    }

    @Override // kra
    public final boolean l0() {
        return this.C2.d0();
    }

    @Override // kra
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // kra
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            as6 as6Var = this.C2;
            if (as6Var.d0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            nn0 nn0Var = as6Var.P;
            if (nn0Var != null) {
                nn0Var.a(z, true);
            }
        }
    }

    @Override // kra
    public final boolean s() {
        return !this.C2.d0();
    }

    @Override // kra
    public final boolean w0() {
        return this.C2.d0();
    }
}
