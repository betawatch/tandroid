// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ws6 extends rsa {
    public final /* synthetic */ xs6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ws6(xs6 xs6Var, Context context, long j, jsa jsaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, xs6 xs6Var2, vs6 vs6Var, ayb aybVar, tm0 tm0Var) {
        super(context, j, jsaVar, 0, null, chatFull, userFull, i, 0, xs6Var2, vs6Var, 0, aybVar, tm0Var);
        this.C2 = xs6Var;
    }

    @Override // rsa
    public final boolean I() {
        xs6 xs6Var = this.C2;
        return xs6Var.e0() || xs6Var.a == 3;
    }

    @Override // rsa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        xs6 xs6Var = this.C2;
        xs6Var.w = sparseArray;
        o61 o61Var = xs6Var.O;
        if (o61Var != null) {
            o61Var.setEnabled(size > 0);
            xs6Var.O.c(size, true);
            if (xs6Var.S.getClosestTab() == 8) {
                xs6Var.O.i(ii6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // rsa
    public final void V0(boolean z) {
        int i;
        xs6 xs6Var = this.C2;
        Activity parentActivity = xs6Var.getParentActivity();
        i = ((e) xs6Var).classGuid;
        bm.B2(parentActivity, i);
    }

    @Override // rsa
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override // rsa
    public final void X0(float f) {
        xs6 xs6Var = this.C2;
        if (xs6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        bq6 bq6Var = xs6Var.K;
        if (bq6Var != null && xs6Var.M != i) {
            xs6Var.M = i;
            bq6Var.r(xs6Var.L[i], true);
        }
        xs6Var.h0(true);
    }

    @Override // rsa
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // rsa
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // rsa
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // rsa
    public final boolean k0() {
        xs6 xs6Var = this.C2;
        return xs6Var.a == 0 && xs6Var.e == xs6Var.getUserConfig().e() && xs6Var.f == 0;
    }

    @Override // rsa
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override // rsa
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // rsa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            xs6 xs6Var = this.C2;
            if (xs6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = xs6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override // rsa
    public final boolean s() {
        return !this.C2.e0();
    }

    @Override // rsa
    public final boolean w0() {
        return this.C2.e0();
    }
}
