// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc3 implements ue6, wf9, rf9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(ok okVar, int i, zo8 zo8Var, zo8 zo8Var2) {
        this.b = okVar;
        this.a = i;
    }

    @Override // wf9
    public final boolean c(int i, View view) {
        ld9 ld9Var;
        md9 md9Var = (md9) this.b;
        if (this.a == 5 || (ld9Var = md9Var.h0) == null || !(view instanceof kd9)) {
            return false;
        }
        ld9Var.m(md9Var, ((kd9) view).e, true, false);
        return true;
    }

    @Override // ue6
    public final void invoke(Object obj) {
        ok okVar = (ok) this.b;
        pk pkVar = (pk) obj;
        pkVar.getClass();
        pkVar.y(okVar, this.a);
    }

    @Override // rf9
    public final int run() {
        oya oyaVar = (oya) this.b;
        return oyaVar.a.H1(this.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wc3(Object obj, int i) {
        this.b = obj;
        this.a = i;
    }
}
