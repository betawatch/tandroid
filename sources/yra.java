// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yra extends yd2 {
    public final /* synthetic */ byte je = 1;

    public /* synthetic */ yra(Context context, int i) {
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

    public /* synthetic */ yra(Context context, int i, boolean z, v37 v37Var, yxb yxbVar) {
        super(context, i, z, v37Var, yxbVar);
    }
}
