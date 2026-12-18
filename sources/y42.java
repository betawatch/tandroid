// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y42 extends vg6 {
    public final /* synthetic */ z42 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y42(z42 z42Var, Context context) {
        super(context);
        this.r = z42Var;
    }

    @Override // vg6
    public final int k(int i, View view) {
        return le9.g(7.0f, ((b52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override // vg6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
