// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ys0 extends elc {
    public final zs0[] a = new zs0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ p99 c;
    public final /* synthetic */ at0 d;

    public ys0(at0 at0Var, Context context, p99 p99Var) {
        this.d = at0Var;
        this.b = context;
        this.c = p99Var;
    }

    @Override // elc
    public final void b(View view, int i, int i2) {
        this.c.M(view);
    }

    @Override // elc
    public final View d(int i) {
        zs0[] zs0VarArr = this.a;
        if (zs0VarArr[i] == null) {
            zs0VarArr[i] = new zs0(this.d, this.b, i);
        }
        return zs0VarArr[i];
    }

    @Override // elc
    public final int e() {
        return this.a.length;
    }

    @Override // elc
    public final CharSequence g(int i) {
        return sc6.M0(i == 1 ? 2131744568 : i == 2 ? 2131744567 : 2131744569, null);
    }

    @Override // elc
    public final int h(int i) {
        return i;
    }
}
