// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w59 extends u99 {
    public final /* synthetic */ e69 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w59(e69 e69Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.f3 = e69Var;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        e69 e69Var = this.f3;
        o57 o57Var = e69Var.K;
        if (o57Var != null) {
            o57Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        e69Var.f();
    }
}
