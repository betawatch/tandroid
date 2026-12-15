// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x32 extends rb6 {
    public final /* synthetic */ js0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(js0 js0Var, Context context) {
        super(context);
        this.r = js0Var;
    }

    @Override // rb6
    public final int k(int i, View view) {
        return ss9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // rb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
