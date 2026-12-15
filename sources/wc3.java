// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc3 implements re6, tf9, of9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(ok okVar, int i, wo8 wo8Var, wo8 wo8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        id9 id9Var;
        jd9 jd9Var = (jd9) this.b;
        if (this.a == 5 || (id9Var = jd9Var.h0) == null || !(view instanceof hd9)) {
            return false;
        }
        id9Var.m(jd9Var, ((hd9) view).e, true, false);
        return true;
    }

    @Override // re6
    public final void invoke(Object obj) {
        ok okVar = (ok) this.b;
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y(okVar, this.a);
    }

    @Override // of9
    public final int run() {
        lya lyaVar = (lya) this.b;
        return lyaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
