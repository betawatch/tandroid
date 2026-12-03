// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wt0 extends noc {
    public final xt0[] a = new xt0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ pc9 c;
    public final /* synthetic */ yt0 d;

    public wt0(yt0 yt0Var, Context context, pc9 pc9Var) {
        this.d = yt0Var;
        this.b = context;
        this.c = pc9Var;
    }

    @Override // noc
    public final void b(View view, int i, int i2) {
        this.c.K(view);
    }

    @Override // noc
    public final View d(int i) {
        xt0[] xt0VarArr = this.a;
        if (xt0VarArr[i] == null) {
            xt0VarArr[i] = new xt0(this.d, this.b, i);
        }
        return xt0VarArr[i];
    }

    @Override // noc
    public final int e() {
        return this.a.length;
    }

    @Override // noc
    public final CharSequence g(int i) {
        return of6.M0(i == 1 ? 2131744562 : i == 2 ? 2131744561 : 2131744563, null);
    }

    @Override // noc
    public final int h(int i) {
        return i;
    }
}
