// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wz3 extends df0 {
    public final /* synthetic */ zz3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz3(zz3 zz3Var, Context context) {
        super(context);
        this.H = zz3Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate();
        this.H.f();
    }

    @Override // android.view.View
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (lk5.b(this)) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
