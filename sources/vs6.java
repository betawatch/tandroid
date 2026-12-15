// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vs6 extends qsa {
    public final /* synthetic */ ws6 C2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs6(ws6 ws6Var, Context context, long j, isa isaVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, ws6 ws6Var2, us6 us6Var, yxb yxbVar, tm0 tm0Var) {
        super(context, j, isaVar, 0, null, chatFull, userFull, i, 0, ws6Var2, us6Var, 0, yxbVar, tm0Var);
        this.C2 = ws6Var;
    }

    @Override // qsa
    public final boolean I() {
        ws6 ws6Var = this.C2;
        return ws6Var.e0() || ws6Var.a == 3;
    }

    @Override // qsa
    public final void N0(SparseArray sparseArray) {
        int size = sparseArray.size();
        ws6 ws6Var = this.C2;
        ws6Var.w = sparseArray;
        o61 o61Var = ws6Var.O;
        if (o61Var != null) {
            o61Var.setEnabled(size > 0);
            ws6Var.O.c(size, true);
            if (ws6Var.S.getClosestTab() == 8) {
                ws6Var.O.i(hi6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // qsa
    public final void V0(boolean z) {
        int i;
        ws6 ws6Var = this.C2;
        Activity parentActivity = ws6Var.getParentActivity();
        i = ((e) ws6Var).classGuid;
        bm.B2(parentActivity, i);
    }

    @Override // qsa
    public final void W0() {
        super.W0();
        this.C2.g0();
    }

    @Override // qsa
    public final void X0(float f) {
        ws6 ws6Var = this.C2;
        if (ws6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        aq6 aq6Var = ws6Var.K;
        if (aq6Var != null && ws6Var.M != i) {
            ws6Var.M = i;
            aq6Var.r(ws6Var.L[i], true);
        }
        ws6Var.h0(true);
    }

    @Override // qsa
    public final int getInitialTab() {
        return this.C2.T;
    }

    @Override // qsa
    public final String getStoriesHashtag() {
        return this.C2.h;
    }

    @Override // qsa
    public final String getStoriesHashtagUsername() {
        return this.C2.n;
    }

    @Override // qsa
    public final boolean k0() {
        ws6 ws6Var = this.C2;
        return ws6Var.a == 0 && ws6Var.e == ws6Var.getUserConfig().e() && ws6Var.f == 0;
    }

    @Override // qsa
    public final boolean l0() {
        return this.C2.e0();
    }

    @Override // qsa
    public final boolean n0() {
        return this.C2.a == 2;
    }

    @Override // qsa
    public final void p1(boolean z) {
        if (this.F1 != z) {
            super.p1(z);
            ws6 ws6Var = this.C2;
            if (ws6Var.e0()) {
                if (z) {
                    w1(null);
                }
                this.R1 = z;
            }
            on0 on0Var = ws6Var.P;
            if (on0Var != null) {
                on0Var.a(z, true);
            }
        }
    }

    @Override // qsa
    public final boolean s() {
        return !this.C2.e0();
    }

    @Override // qsa
    public final boolean w0() {
        return this.C2.e0();
    }
}
