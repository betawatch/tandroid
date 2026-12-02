// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
