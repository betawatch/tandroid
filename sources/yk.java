// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yk extends FrameLayout {
    public final /* synthetic */ zk2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(Context context, zk2[] zk2VarArr) {
        super(context);
        this.a = zk2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zk2[] zk2VarArr = this.a;
        if (zk2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + zk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
