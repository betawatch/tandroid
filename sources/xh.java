// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xh extends FrameLayout {
    public final /* synthetic */ ii2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xh(Activity activity, ii2[] ii2VarArr) {
        super(activity);
        this.a = ii2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ii2[] ii2VarArr = this.a;
        if (ii2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), ol.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
