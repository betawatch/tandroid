// default package

import android.app.Activity;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zh extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii2[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zh(Activity activity, ii2[] ii2VarArr, byte b) {
        super(activity);
        this.a = b;
        this.b = ii2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ii2[] ii2VarArr = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, i2);
                if (ii2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ol.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
            default:
                super.onMeasure(i, i2);
                if (ii2VarArr[0] != null) {
                    setMeasuredDimension(getMeasuredWidth(), ol.M(7.0f) + ii2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
                    break;
                }
                break;
        }
    }
}
