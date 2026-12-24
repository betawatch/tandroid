// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v52 extends ei6 {
    public final /* synthetic */ w52 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v52(w52 w52Var, Context context) {
        super(context);
        this.r = w52Var;
    }

    @Override // ei6
    public final int k(int i, View view) {
        return dg9.f(7.0f, ((y52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // ei6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
