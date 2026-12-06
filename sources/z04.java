// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z04 extends gf0 {
    public final /* synthetic */ c14 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(c14 c14Var, Context context) {
        super(context);
        this.H = c14Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (an5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (an5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
