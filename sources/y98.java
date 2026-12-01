// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class y98 implements zt5 {
    public final /* synthetic */ xa8 a;

    public y98(xa8 xa8Var) {
        this.a = xa8Var;
    }

    @Override // zt5
    public final void G(sr6 sr6Var, sjc sjcVar, boolean z, int i, boolean z2, long j) {
        k5 accountInstance;
        k5 accountInstance2;
        k5 accountInstance3;
        xa8 xa8Var = this.a;
        TL_stories.StoryItem storyItem = xa8Var.E1.a;
        if (storyItem == null || (storyItem instanceof TL_stories.TL_storyItemSkipped)) {
            return;
        }
        storyItem.dialogId = xa8Var.r1;
        if (sr6Var.b) {
            accountInstance3 = xa8Var.getAccountInstance();
            String str = sr6Var.I;
            nca.a0(sr6Var.x, i, xa8Var.r1, 0L, j, 0L, accountInstance3, null, null, null, null, null, null, sjcVar, sr6Var.a, str, null, sr6Var.n, null, storyItem, z, false, sr6Var.M);
        } else if (sr6Var.h != null) {
            accountInstance2 = xa8Var.getAccountInstance();
            nca.Y(accountInstance2, sr6Var.h, sr6Var.c, null, xa8Var.r1, null, null, null, sr6Var.n, sr6Var.r, null, sr6Var.x, null, sjcVar, z, i, false, sr6Var.a, null, 0L, j, 0L, null);
        } else if (sr6Var.I != null) {
            accountInstance = xa8Var.getAccountInstance();
            nca.Y(accountInstance, sr6Var.I, sr6Var.c, null, xa8Var.r1, null, null, null, sr6Var.n, sr6Var.r, null, sr6Var.x, null, sjcVar, z, i, false, sr6Var.a, null, 0L, j, 0L, null);
        }
        xa8Var.a0(j <= 0);
    }

    @Override // zt5
    public final int getClassGuid() {
        return this.a.p2;
    }

    @Override // zt5
    public final View getFragmentView() {
        return this.a;
    }

    @Override // zt5
    public final Activity getParentActivity() {
        return gl.X(this.a.getContext());
    }

    @Override // zt5
    public final boolean y() {
        return false;
    }
}
