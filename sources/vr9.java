// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vr9 implements xr9 {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ w51 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ bqd d;
    public final /* synthetic */ Runnable e;

    public vr9(Runnable runnable, w51 w51Var, Context context, bqd bqdVar, Runnable runnable2) {
        this.a = runnable;
        this.b = w51Var;
        this.c = context;
        this.d = bqdVar;
        this.e = runnable2;
    }

    @Override // xr9
    public final void f() {
        an.i3(new tr9(this.a, this.b, this.c, this.d, (byte) 2), 200L);
    }

    @Override // xr9
    public final void j() {
        an.i3(new eg9(this.a, this.b, (byte) 16), 200L);
    }

    @Override // xr9
    public final void m() {
        this.e.run();
    }
}
