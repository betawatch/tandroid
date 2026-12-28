// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vaa extends eba {
    public final /* synthetic */ waa O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vaa(waa waaVar, Context context, wie wieVar) {
        super(context, wieVar);
        this.O = waaVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = nm.M(78.0f) + getMeasuredHeight();
        waa waaVar = this.O;
        waaVar.j2 = M;
        waaVar.i2.G();
    }
}
