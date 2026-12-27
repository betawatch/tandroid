// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wz6 extends s1b {
    public final /* synthetic */ xz6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz6(xz6 xz6Var, Context context, long j, k1b k1bVar, TLRPC.ChatFull chatFull, TLRPC.UserFull userFull, int i, xz6 xz6Var2, vz6 vz6Var, krd krdVar, go0 go0Var) {
        super(context, j, k1bVar, 0, null, chatFull, userFull, i, 0, xz6Var2, vz6Var, 0, krdVar, go0Var);
        this.n2 = xz6Var;
    }

    @Override // s1b
    public final boolean I() {
        xz6 xz6Var = this.n2;
        return xz6Var.l0() || xz6Var.a == 3;
    }

    @Override // s1b
    public final void P0(SparseArray sparseArray) {
        int size = sparseArray.size();
        xz6 xz6Var = this.n2;
        xz6Var.w = sparseArray;
        z71 z71Var = xz6Var.R;
        if (z71Var != null) {
            z71Var.setEnabled(size > 0);
            xz6Var.R.c(size, true);
            if (xz6Var.V.getClosestTab() == 8) {
                xz6Var.R.i(qo6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // s1b
    public final void X0(boolean z) {
        int i;
        xz6 xz6Var = this.n2;
        Activity parentActivity = xz6Var.getParentActivity();
        i = ((e) xz6Var).classGuid;
        an.C2(parentActivity, i);
    }

    @Override // s1b
    public final void Y0() {
        super.Y0();
        this.n2.n0();
    }

    @Override // s1b
    public final void Z0(float f) {
        xz6 xz6Var = this.n2;
        if (xz6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        nw6 nw6Var = xz6Var.N;
        if (nw6Var != null && xz6Var.P != i) {
            xz6Var.P = i;
            nw6Var.r(xz6Var.O[i], true);
        }
        xz6Var.o0(true);
    }

    @Override // s1b
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // s1b
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // s1b
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // s1b
    public final boolean k0() {
        xz6 xz6Var = this.n2;
        return xz6Var.a == 0 && xz6Var.e == xz6Var.getUserConfig().e() && xz6Var.f == 0;
    }

    @Override // s1b
    public final boolean l0() {
        return this.n2.l0();
    }

    @Override // s1b
    public final boolean n0() {
        return this.n2.a == 2;
    }

    @Override // s1b
    public final boolean q() {
        return !this.n2.l0();
    }

    @Override // s1b
    public final void r1(boolean z) {
        if (this.r1 != z) {
            super.r1(z);
            xz6 xz6Var = this.n2;
            if (xz6Var.l0()) {
                if (z) {
                    x1(null);
                }
                this.C1 = z;
            }
            bp0 bp0Var = xz6Var.S;
            if (bp0Var != null) {
                bp0Var.a(z, true);
            }
        }
    }

    @Override // s1b
    public final boolean y0() {
        return this.n2.l0();
    }
}
