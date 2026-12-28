// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vd9 extends t4f {
    public final /* synthetic */ int q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd9(e eVar, ud9 ud9Var, int i) {
        super(eVar, ud9Var, null, null);
        this.q3 = i;
    }

    @Override // kf9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(nm.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(trh.b(this.q3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
