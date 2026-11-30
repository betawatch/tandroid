// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w82 extends hb {
    public final /* synthetic */ st x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w82(st stVar, st stVar2) {
        super(stVar2);
        this.x = stVar;
    }

    @Override // hb
    public final boolean b() {
        boolean z;
        boolean z2;
        a92 a92Var = (a92) this.x.c;
        zm5 parentLayout = a92Var.getParentLayout();
        z = ((e) a92Var).inPreviewMode;
        if (z || hl.P1()) {
            return false;
        }
        z2 = ((e) a92Var).inBubbleMode;
        return (z2 || hl.E || parentLayout == null) ? false : true;
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        a92 a92Var = (a92) this.x.c;
        if (a92Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) a92Var.getParentLayout()).n;
        }
    }

    @Override // hb
    public final void g(int i, boolean z) {
        a92 a92Var = (a92) this.x.c;
        a92Var.w.setVisibility(0);
        a92Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new vec((byte) 10, this, z)).start();
    }
}
