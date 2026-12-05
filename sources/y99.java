// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y99 extends td9 {
    public final /* synthetic */ ga9 f3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y99(ga9 ga9Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.f3 = ga9Var;
    }

    @Override // td9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        ga9 ga9Var = this.f3;
        z77 z77Var = ga9Var.K;
        if (z77Var != null) {
            z77Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        ga9Var.f();
    }
}
