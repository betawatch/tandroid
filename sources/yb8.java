// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yb8 implements cv5 {
    public final /* synthetic */ wc8 a;

    public yb8(wc8 wc8Var) {
        this.a = wc8Var;
    }

    @Override // cv5
    public final void H(ws6 ws6Var, emc emcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        wc8 wc8Var = this.a;
        TL_stories.StoryItem storyItem = wc8Var.I1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = wc8Var.v1;
        if (ws6Var.b) {
            accountInstance3 = wc8Var.getAccountInstance();
            String str = ws6Var.I;
            kea.a0(ws6Var.x, i, wc8Var.v1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, emcVar, ws6Var.a, str, null, ws6Var.n, null, storyItem, z, false, ws6Var.M);
        } else if (ws6Var.h != null) {
            accountInstance2 = wc8Var.getAccountInstance();
            kea.Y(accountInstance2, ws6Var.h, ws6Var.c, null, wc8Var.v1, null, null, null, ws6Var.n, ws6Var.r, null, ws6Var.x, null, emcVar, z, i, false, ws6Var.a, null, 0L, j, 0L, null);
        } else if (ws6Var.I != null) {
            accountInstance = wc8Var.getAccountInstance();
            kea.Y(accountInstance, ws6Var.I, ws6Var.c, null, wc8Var.v1, null, null, null, ws6Var.n, ws6Var.r, null, ws6Var.x, null, emcVar, z, i, false, ws6Var.a, null, 0L, j, 0L, null);
        }
        wc8Var.c0(j <= 0);
    }

    @Override // cv5
    public final int getClassGuid() {
        return this.a.t2;
    }

    @Override // cv5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // cv5
    public final Activity getParentActivity() {
        return pl.X(this.a.getContext());
    }

    @Override // cv5
    public final boolean y() {
        return false;
    }
}
