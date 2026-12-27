// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yk extends FrameLayout {
    public final /* synthetic */ al2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk(Context context, al2[] al2VarArr) {
        super(context);
        this.a = al2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        al2[] al2VarArr = this.a;
        if (al2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), an.M(7.0f) + al2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
