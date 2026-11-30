// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ys0 extends mmc {
    public final zs0[] a = new zs0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ va9 c;
    public final /* synthetic */ at0 d;

    public ys0(at0 at0Var, Context context, va9 va9Var) {
        this.d = at0Var;
        this.b = context;
        this.c = va9Var;
    }

    @Override // mmc
    public final void b(View view, int i, int i2) {
        this.c.M(view);
    }

    @Override // mmc
    public final View d(int i) {
        zs0[] zs0VarArr = this.a;
        if (zs0VarArr[i] == null) {
            zs0VarArr[i] = new zs0(this.d, this.b, i);
        }
        return zs0VarArr[i];
    }

    @Override // mmc
    public final int e() {
        return this.a.length;
    }

    @Override // mmc
    public final CharSequence g(int i) {
        return xd6.M0(i == 1 ? 2131744568 : i == 2 ? 2131744567 : 2131744569, null);
    }

    @Override // mmc
    public final int h(int i) {
        return i;
    }
}
