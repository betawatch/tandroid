// default package

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ys6 extends uqa {
    public final /* synthetic */ zs6 n2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys6(zs6 zs6Var, Context context, long j, nqa nqaVar, vub vubVar, rzc rzcVar, int i, zs6 zs6Var2, xs6 xs6Var, wie wieVar, kn0 kn0Var) {
        super(context, j, nqaVar, 0, null, vubVar, rzcVar, i, 0, zs6Var2, xs6Var, 0, wieVar, kn0Var);
        this.n2 = zs6Var;
    }

    @Override // uqa
    public final boolean I() {
        zs6 zs6Var = this.n2;
        return zs6Var.l0() || zs6Var.a == 3;
    }

    @Override // uqa
    public final void Q0(SparseArray sparseArray) {
        int size = sparseArray.size();
        zs6 zs6Var = this.n2;
        zs6Var.w = sparseArray;
        v61 v61Var = zs6Var.R;
        if (v61Var != null) {
            v61Var.setEnabled(size > 0);
            zs6Var.R.c(size, true);
            if (zs6Var.V.getClosestTab() == 8) {
                zs6Var.R.i(ki6.G(size, "ArchiveStories", new Object[0]), true, true);
            }
        }
    }

    @Override // uqa
    public final void Y0(boolean z) {
        int i;
        zs6 zs6Var = this.n2;
        Activity parentActivity = zs6Var.getParentActivity();
        i = ((e) zs6Var).classGuid;
        nm.C2(parentActivity, i);
    }

    @Override // uqa
    public final void Z0() {
        super.Z0();
        this.n2.n0();
    }

    @Override // uqa
    public final void a1(float f) {
        zs6 zs6Var = this.n2;
        if (zs6Var.a != 1) {
            return;
        }
        int i = Math.round(f - 8.0f) > 0 ? 1 : 0;
        fq6 fq6Var = zs6Var.N;
        if (fq6Var != null && zs6Var.P != i) {
            zs6Var.P = i;
            fq6Var.r(zs6Var.O[i], true);
        }
        zs6Var.o0(true);
    }

    @Override // uqa
    public final int getInitialTab() {
        return this.n2.W;
    }

    @Override // uqa
    public final String getStoriesHashtag() {
        return this.n2.h;
    }

    @Override // uqa
    public final String getStoriesHashtagUsername() {
        return this.n2.n;
    }

    @Override // uqa
    public final boolean l0() {
        zs6 zs6Var = this.n2;
        return zs6Var.a == 0 && zs6Var.e == zs6Var.getUserConfig().e() && zs6Var.f == 0;
    }

    @Override // uqa
    public final boolean m0() {
        return this.n2.l0();
    }

    @Override // uqa
    public final boolean o0() {
        return this.n2.a == 2;
    }

    @Override // uqa
    public final boolean q() {
        return !this.n2.l0();
    }

    @Override // uqa
    public final void s1(boolean z) {
        if (this.r1 != z) {
            super.s1(z);
            zs6 zs6Var = this.n2;
            if (zs6Var.l0()) {
                if (z) {
                    y1(null);
                }
                this.C1 = z;
            }
            fo0 fo0Var = zs6Var.S;
            if (fo0Var != null) {
                fo0Var.a(z, true);
            }
        }
    }

    @Override // uqa
    public final boolean z0() {
        return this.n2.l0();
    }
}
