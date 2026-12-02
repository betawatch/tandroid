// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zz3 extends ne0 {
    public final /* synthetic */ c04 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz3(c04 c04Var, Context context) {
        super(context);
        this.H = c04Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (rl5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
