// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc3 implements pe6, qf9, lf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(ok okVar, int i, to8 to8Var, to8 to8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override // qf9
    public final boolean c(int i, View view) {
        fd9 fd9Var;
        gd9 gd9Var = (gd9) this.b;
        if (this.a == 5 || (fd9Var = gd9Var.h0) == null || !(view instanceof ed9)) {
            return false;
        }
        fd9Var.m(gd9Var, ((ed9) view).e, true, false);
        return true;
    }

    @Override // pe6
    public final void invoke(Object obj) {
        ok okVar = (ok) this.b;
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y(okVar, this.a);
    }

    @Override // lf9
    public final int run() {
        iya iyaVar = (iya) this.b;
        return iyaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
