// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yp8 extends Scroller {
    public final /* synthetic */ zp8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp8(zp8 zp8Var, Context context) {
        super(context);
        this.a = zp8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.y0 ? 3 : 1));
    }
}
