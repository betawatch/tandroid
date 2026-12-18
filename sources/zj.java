// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zj extends FrameLayout {
    public final /* synthetic */ gk2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj(Context context, gk2[] gk2VarArr) {
        super(context);
        this.a = gk2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gk2[] gk2VarArr = this.a;
        if (gk2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), cm.M(7.0f) + gk2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
