// default package

import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class v82 extends gb {
    public final /* synthetic */ st x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v82(st stVar, st stVar2) {
        super(stVar2);
        this.x = stVar;
    }

    @Override // gb
    public final boolean b() {
        boolean z;
        boolean z2;
        z82 z82Var = (z82) this.x.c;
        vl5 parentLayout = z82Var.getParentLayout();
        z = ((e) z82Var).inPreviewMode;
        if (z || gl.P1()) {
            return false;
        }
        z2 = ((e) z82Var).inBubbleMode;
        return (z2 || gl.E || parentLayout == null) ? false : true;
    }

    @Override // gb
    public final void e(float f, float f2, boolean z) {
        z82 z82Var = (z82) this.x.c;
        if (z82Var.getParentLayout() != null) {
            boolean z2 = ((ActionBarLayout) z82Var.getParentLayout()).n;
        }
    }

    @Override // gb
    public final void g(int i, boolean z) {
        z82 z82Var = (z82) this.x.c;
        z82Var.w.setVisibility(0);
        z82Var.w.animate().alpha(!z ? 1.0f : 0.0f).withEndAction(new odc((byte) 10, this, z)).start();
    }
}
