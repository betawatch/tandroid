// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z79 extends oc9 {
    public final /* synthetic */ b86 a;
    public final /* synthetic */ f89 b;

    public z79(f89 f89Var, b86 b86Var) {
        this.b = f89Var;
        this.a = b86Var;
    }

    @Override // oc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        f89 f89Var = this.b;
        if (f89Var.x && f89Var.y && !f89Var.w) {
            int M0 = this.a.M0();
            int b = f89Var.f.b() - 1;
            loadCount = f89Var.getLoadCount();
            if (M0 >= b - loadCount) {
                f89Var.c();
            }
        }
    }
}
