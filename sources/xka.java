// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xka extends gla {
    public final /* synthetic */ yka O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xka(yka ykaVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.O = ykaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = an.M(78.0f) + getMeasuredHeight();
        yka ykaVar = this.O;
        ykaVar.j2 = M;
        ykaVar.i2.G();
    }
}
