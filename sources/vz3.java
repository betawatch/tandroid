// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class vz3 extends lff {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ v04 c;

    public vz3(v04 v04Var, boolean z, Context context) {
        this.c = v04Var;
        this.a = z;
        this.b = context;
    }

    @Override // lff
    public final void b(View view, int i, int i2) {
        f04 f04Var = (f04) view;
        if (this.a) {
            i = 1;
        }
        f04Var.a(i);
    }

    @Override // lff
    public final View d(int i) {
        Context context = this.b;
        v04 v04Var = this.c;
        return i == 1 ? new e04(v04Var, context) : new k04(v04Var, context);
    }

    @Override // lff
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // lff
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
