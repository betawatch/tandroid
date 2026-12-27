// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vk9 extends oo9 {
    public final /* synthetic */ dl9 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk9(dl9 dl9Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.i3 = dl9Var;
    }

    @Override // oo9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        dl9 dl9Var = this.i3;
        rg7 rg7Var = dl9Var.N;
        if (rg7Var != null) {
            rg7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        dl9Var.f();
    }
}
