// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xja extends gka {
    public final /* synthetic */ yja O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xja(yja yjaVar, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.O = yjaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = an.M(78.0f) + getMeasuredHeight();
        yja yjaVar = this.O;
        yjaVar.j2 = M;
        yjaVar.i2.G();
    }
}
