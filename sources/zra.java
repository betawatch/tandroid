// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zra extends yd2 {
    public final /* synthetic */ byte je = 1;

    public /* synthetic */ zra(Context context, int i) {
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

    public /* synthetic */ zra(Context context, int i, boolean z, w37 w37Var, ayb aybVar) {
        super(context, i, z, w37Var, aybVar);
    }
}
