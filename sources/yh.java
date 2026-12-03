// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yh extends FrameLayout {
    public final /* synthetic */ ji2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh(Activity activity, ji2[] ji2VarArr) {
        super(activity);
        this.a = ji2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ji2[] ji2VarArr = this.a;
        if (ji2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), pl.M(7.0f) + ji2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
