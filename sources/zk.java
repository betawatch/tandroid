// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zk extends FrameLayout {
    public final /* synthetic */ hl2[] a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(Context context, hl2[] hl2VarArr) {
        super(context);
        this.a = hl2VarArr;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hl2[] hl2VarArr = this.a;
        if (hl2VarArr[0] != null) {
            setMeasuredDimension(getMeasuredWidth(), cn.M(7.0f) + hl2VarArr[0].getMeasuredHeight() + getMeasuredHeight());
        }
    }
}
