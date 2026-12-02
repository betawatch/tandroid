// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class v5b extends ub9 {
    public int f3;
    public final /* synthetic */ w6b g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5b(w6b w6bVar, Context context) {
        super(context, null);
        this.g3 = w6bVar;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        b6b b6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (b6bVar = this.g3.X) != null) {
            b6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
