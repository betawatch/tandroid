// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xh9 implements zh9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ c41 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ hvb d;
    public final /* synthetic */ Runnable e;

    public xh9(Runnable runnable, c41 c41Var, Context context, hvb hvbVar, Runnable runnable2) {
        this.a = runnable;
        this.b = c41Var;
        this.c = context;
        this.d = hvbVar;
        this.e = runnable2;
    }

    @Override // zh9
    public final void d() {
        pl.f3(new vh9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // zh9
    public final void f() {
        pl.f3(new qy8(this.a, this.b, (byte) 28), 200L);
    }

    @Override // zh9
    public final void n() {
        this.e.run();
    }
}
