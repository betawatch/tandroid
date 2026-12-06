// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v9a extends eaa {
    public final /* synthetic */ w9a L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9a(w9a w9aVar, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.L = w9aVar;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int M = ul.M(78.0f) + getMeasuredHeight();
        w9a w9aVar = this.L;
        w9aVar.g2 = M;
        w9aVar.f2.G();
    }
}
