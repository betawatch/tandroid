// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y78 implements ts5 {
    public final /* synthetic */ x88 a;

    public y78(x88 x88Var) {
        this.a = x88Var;
    }

    @Override // ts5
    public final void G(lq6 lq6Var, qhc qhcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        x88 x88Var = this.a;
        TL_stories.StoryItem storyItem = x88Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = x88Var.r1;
        if (lq6Var.b) {
            accountInstance3 = x88Var.getAccountInstance();
            String str = lq6Var.I;
            jaa.a0(lq6Var.x, i, x88Var.r1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, qhcVar, lq6Var.a, str, null, lq6Var.n, null, storyItem, z, false, lq6Var.M);
        } else if (lq6Var.h != null) {
            accountInstance2 = x88Var.getAccountInstance();
            jaa.Y(accountInstance2, lq6Var.h, lq6Var.c, null, x88Var.r1, null, null, null, lq6Var.n, lq6Var.r, null, lq6Var.x, null, qhcVar, z, i, false, lq6Var.a, null, 0L, j, 0L, null);
        } else if (lq6Var.I != null) {
            accountInstance = x88Var.getAccountInstance();
            jaa.Y(accountInstance, lq6Var.I, lq6Var.c, null, x88Var.r1, null, null, null, lq6Var.n, lq6Var.r, null, lq6Var.x, null, qhcVar, z, i, false, lq6Var.a, null, 0L, j, 0L, null);
        }
        x88Var.a0(j <= 0);
    }

    @Override // ts5
    public final int getClassGuid() {
        return this.a.p2;
    }

    @Override // ts5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // ts5
    public final Activity getParentActivity() {
        return hm.W(this.a.getContext());
    }

    @Override // ts5
    public final boolean x() {
        return false;
    }
}
