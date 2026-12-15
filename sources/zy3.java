// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class zy3 extends vsc {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ a04 c;

    public zy3(a04 a04Var, boolean z, Context context) {
        this.c = a04Var;
        this.a = z;
        this.b = context;
    }

    @Override // vsc
    public final void b(View view, int i, int i2) {
        kz3 kz3Var = (kz3) view;
        if (this.a) {
            i = 1;
        }
        kz3Var.a(i);
    }

    @Override // vsc
    public final View d(int i) {
        Context context = this.b;
        a04 a04Var = this.c;
        return i == 1 ? new jz3(a04Var, context) : new pz3(a04Var, context);
    }

    @Override // vsc
    public final int e() {
        return this.a ? 1 : 3;
    }

    @Override // vsc
    public final int h(int i) {
        return (i == 0 || i == 1) ? 0 : 1;
    }
}
