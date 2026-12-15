// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x32 extends pb6 {
    public final /* synthetic */ js0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(js0 js0Var, Context context) {
        super(context);
        this.r = js0Var;
    }

    @Override // pb6
    public final int k(int i, View view) {
        return qs9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // pb6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
