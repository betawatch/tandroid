// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z7a extends yr8 {
    public final /* synthetic */ a8a N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7a(a8a a8aVar, Context context) {
        super(2, null, context);
        this.N = a8aVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        a8a a8aVar = this.N;
        if (a8aVar.getParent() instanceof View) {
            ((View) a8aVar.getParent()).invalidate();
        }
    }
}
