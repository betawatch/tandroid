// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yab extends k76 {
    public final /* synthetic */ abb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yab(abb abbVar, Context context, float f) {
        super(context, f);
        this.u0 = abbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
