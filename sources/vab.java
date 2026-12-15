// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vab extends gg9 {
    public int g3;
    public final /* synthetic */ vbb h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vab(vbb vbbVar, Context context) {
        super(context, null);
        this.h3 = vbbVar;
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        abb abbVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (abbVar = this.h3.X) != null) {
            abbVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
