// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vm8 extends Scroller {
    public final /* synthetic */ wm8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm8(wm8 wm8Var, Context context) {
        super(context);
        this.a = wm8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
