// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
