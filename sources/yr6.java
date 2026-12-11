// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yr6 extends era {
    public final /* synthetic */ zr6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr6(zr6 zr6Var, Context context, long j, wqa wqaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, zr6 zr6Var2, xr6 xr6Var, ewb ewbVar, tm0 tm0Var) {
        super(context, j, wqaVar, 0, null, chatFull, userFull, i, 0, zr6Var2, xr6Var, 0, ewbVar, tm0Var);
        this.C2 = zr6Var;
    }

    @Override // era
    public final boolean I() {
        zr6 zr6Var = this.C2;
        return zr6Var.e0() || zr6Var.a == 3;
    }

    @Override // era
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        zr6 zr6Var = this.C2;
        zr6Var.w = sparseArray;
        l61 l61Var = zr6Var.O;
        if (l61Var != null) {
            l61Var.setEnabled(size > 0);
            zr6Var.O.c(size, true);
            if (zr6Var.S.getClosestTab() == 8) {
                zr6Var.O.i(jh6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // era
    public final void V0(boolean z) {
        int i;
        zr6 zr6Var = this.C2;
        Activity parentActivity = zr6Var.getParentActivity();
        i = ((e) zr6Var).classGuid;
        am.B2(parentActivity, i);
    }

    @Override // era
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override // era
    public final void X0(float f) {
        zr6 zr6Var = this.C2;
        if (zr6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        ep6 ep6Var = zr6Var.K;
        if (ep6Var != null && zr6Var.M != i) {
            zr6Var.M = i;
            ep6Var.r(zr6Var.L[i], true);
        }
        zr6Var.h0(true);
    }

    @Override // era
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // era
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // era
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // era
    public final boolean k0() {
        zr6 zr6Var = this.C2;
        return zr6Var.a == 0 && zr6Var.e == zr6Var.getUserConfig().e() && zr6Var.f == 0;
    }

    @Override // era
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override // era
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // era
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            zr6 zr6Var = this.C2;
            if (zr6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = zr6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override // era
    public final boolean r() {
        return !this.C2.e0();
    }

    @Override // era
    public final boolean w0() {
        return this.C2.e0();
    }
}
