// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ye9 implements af9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ e31 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ trb d;
    public final /* synthetic */ Runnable e;

    public ye9(Runnable runnable, e31 e31Var, Context context, trb trbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = e31Var;
        this.c = context;
        this.d = trbVar;
        this.e = runnable2;
    }

    @Override // af9
    public final void d() {
        hl.e3(new we9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // af9
    public final void f() {
        hl.e3(new c39(this.a, this.b, (byte) 17), 200L);
    }

    @Override // af9
    public final void i() {
        this.e.run();
    }
}
