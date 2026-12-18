// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class vu0 extends h3d {
    public final wu0[] a = new wu0[3];
    public final /* synthetic */ Context b;
    public final /* synthetic */ en9 c;
    public final /* synthetic */ xu0 d;

    public vu0(xu0 xu0Var, Context context, en9 en9Var) {
        this.d = xu0Var;
        this.b = context;
        this.c = en9Var;
    }

    @Override // h3d
    public final void b(View view, int i, int i2) {
        this.c.L(view);
    }

    @Override // h3d
    public final View d(int i) {
        wu0[] wu0VarArr = this.a;
        if (wu0VarArr[i] == null) {
            wu0VarArr[i] = new wu0(this.d, this.b, i);
        }
        return wu0VarArr[i];
    }

    @Override // h3d
    public final int e() {
        return this.a.length;
    }

    @Override // h3d
    public final CharSequence g(int i) {
        return on6.M0(i == 1 ? 2131744443 : i == 2 ? 2131744442 : 2131744444, null);
    }

    @Override // h3d
    public final int h(int i) {
        return i;
    }
}
