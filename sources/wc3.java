// default package

import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc3 implements se6, uf9, pf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(ok okVar, int i, xo8 xo8Var, xo8 xo8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override // uf9
    public final boolean c(int i, View view) {
        jd9 jd9Var;
        kd9 kd9Var = (kd9) this.b;
        if (this.a == 5 || (jd9Var = kd9Var.h0) == null || !(view instanceof id9)) {
            return false;
        }
        jd9Var.m(kd9Var, ((id9) view).e, true, false);
        return true;
    }

    @Override // se6
    public final void invoke(Object obj) {
        ok okVar = (ok) this.b;
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y(okVar, this.a);
    }

    @Override // pf9
    public final int run() {
        mya myaVar = (mya) this.b;
        return myaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
