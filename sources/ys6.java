// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ys6 extends tsa {
    public final /* synthetic */ zs6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys6(zs6 zs6Var, Context context, long j, lsa lsaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, zs6 zs6Var2, xs6 xs6Var, cyb cybVar, tm0 tm0Var) {
        super(context, j, lsaVar, 0, null, chatFull, userFull, i, 0, zs6Var2, xs6Var, 0, cybVar, tm0Var);
        this.C2 = zs6Var;
    }

    @Override // tsa
    public final boolean I() {
        zs6 zs6Var = this.C2;
        return zs6Var.e0() || zs6Var.a == 3;
    }

    @Override // tsa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        zs6 zs6Var = this.C2;
        zs6Var.w = sparseArray;
        o61 o61Var = zs6Var.O;
        if (o61Var != null) {
            o61Var.setEnabled(size > 0);
            zs6Var.O.c(size, true);
            if (zs6Var.S.getClosestTab() == 8) {
                zs6Var.O.i(ki6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // tsa
    public final void V0(boolean z) {
        int i;
        zs6 zs6Var = this.C2;
        Activity parentActivity = zs6Var.getParentActivity();
        i = ((e) zs6Var).classGuid;
        bm.B2(parentActivity, i);
    }

    @Override // tsa
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override // tsa
    public final void X0(float f) {
        zs6 zs6Var = this.C2;
        if (zs6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        dq6 dq6Var = zs6Var.K;
        if (dq6Var != null && zs6Var.M != i) {
            zs6Var.M = i;
            dq6Var.r(zs6Var.L[i], true);
        }
        zs6Var.h0(true);
    }

    @Override // tsa
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // tsa
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // tsa
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // tsa
    public final boolean k0() {
        zs6 zs6Var = this.C2;
        return zs6Var.a == 0 && zs6Var.e == zs6Var.getUserConfig().e() && zs6Var.f == 0;
    }

    @Override // tsa
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override // tsa
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // tsa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            zs6 zs6Var = this.C2;
            if (zs6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = zs6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override // tsa
    public final boolean s() {
        return !this.C2.e0();
    }

    @Override // tsa
    public final boolean w0() {
        return this.C2.e0();
    }
}
