// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yf8 implements vx5 {
    public final /* synthetic */ vg8 a;

    public yf8(vg8 vg8Var) {
        this.a = vg8Var;
    }

    @Override // vx5
    public final void G(xv6 xv6Var, fsc fscVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        vg8 vg8Var = this.a;
        TL_stories.StoryItem storyItem = vg8Var.p1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = vg8Var.c1;
        if (xv6Var.b) {
            accountInstance3 = vg8Var.getAccountInstance();
            String str = xv6Var.I;
            pia.a0(xv6Var.x, i, vg8Var.c1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, fscVar, xv6Var.a, str, null, xv6Var.n, null, storyItem, z, false, xv6Var.M);
        } else if (xv6Var.h != null) {
            accountInstance2 = vg8Var.getAccountInstance();
            pia.Y(accountInstance2, xv6Var.h, xv6Var.c, null, vg8Var.c1, null, null, null, xv6Var.n, xv6Var.r, null, xv6Var.x, null, fscVar, z, i, false, xv6Var.a, null, 0L, j, 0L, null);
        } else if (xv6Var.I != null) {
            accountInstance = vg8Var.getAccountInstance();
            pia.Y(accountInstance, xv6Var.I, xv6Var.c, null, vg8Var.c1, null, null, null, xv6Var.n, xv6Var.r, null, xv6Var.x, null, fscVar, z, i, false, xv6Var.a, null, 0L, j, 0L, null);
        }
        vg8Var.U(j <= 0);
    }

    @Override // vx5
    public final int getClassGuid() {
        return this.a.a2;
    }

    @Override // vx5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // vx5
    public final Activity getParentActivity() {
        return bm.X(this.a.getContext());
    }

    @Override // vx5
    public final boolean z() {
        return false;
    }
}
