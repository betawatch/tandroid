// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zm9 extends cee {
    public final /* synthetic */ int q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm9(e eVar, ym9 ym9Var, int i) {
        super(eVar, ym9Var, null, null);
        this.q3 = i;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(an.M(220.0f), View.MeasureSpec.getSize(i));
        View.MeasureSpec.getSize(i2);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(x0h.b(this.q3, 1, 5) * 48), TLObject.FLAG_30));
    }
}
