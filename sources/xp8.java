// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xp8 extends Scroller {
    public final /* synthetic */ yp8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp8(yp8 yp8Var, Context context) {
        super(context);
        this.a = yp8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
