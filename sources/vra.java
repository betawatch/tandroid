// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vra extends yd2 {
    public final /* synthetic */ byte je = 1;

    public /* synthetic */ vra(Context context, int i) {
        super(context, i);
    }

    @Override // yd2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.je) {
            case 1:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = bm.M(24.0f);
                } else {
                    i = bm.q.x;
                    M = bm.M(24.0f);
                }
                return i - M;
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        byte b = this.je;
        return false;
    }

    public /* synthetic */ vra(Context context, int i, boolean z, s37 s37Var, rxb rxbVar) {
        super(context, i, z, s37Var, rxbVar);
    }
}
