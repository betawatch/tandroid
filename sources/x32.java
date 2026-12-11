// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x32 extends qa6 {
    public final /* synthetic */ js0 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x32(js0 js0Var, Context context) {
        super(context);
        this.r = js0Var;
    }

    @Override // qa6
    public final int k(int i, View view) {
        return gp9.f(7.0f, ((z32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override // qa6
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
