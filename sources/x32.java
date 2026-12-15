// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x32 extends ob6 {
    public final /* synthetic */ js0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(js0 js0Var, Context context) {
        super(context);
        this.r = js0Var;
    }

    @Override // ob6
    public final int k(int i, View view) {
        return ps9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // ob6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
