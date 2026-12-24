// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yj extends FrameLayout {
    public final /* synthetic */ dj2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yj(Context context, dj2[] dj2VarArr) {
        super(context);
        this.a = dj2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        dj2[] dj2VarArr = this.a;
        if (dj2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), bm.M(7.0f) + dj2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
