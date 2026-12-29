// default package

import android.content.Context;
import android.widget.Scroller;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yu8 extends Scroller {
    public final /* synthetic */ zu8 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yu8(zu8 zu8Var, Context context) {
        super(context);
        this.a = zu8Var;
    }

    @Override // android.widget.Scroller
    public final void startScroll(int i, int i2, int i3, int i4, int i5) {
        super.startScroll(i, i2, i3, i4, i5 * (this.a.B0 ? 3 : 1));
    }
}
