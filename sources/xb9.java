// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xb9 extends ag9 {
    public final /* synthetic */ tb6 a;
    public final /* synthetic */ dc9 b;

    public xb9(dc9 dc9Var, tb6 tb6Var) {
        this.b = dc9Var;
        this.a = tb6Var;
    }

    @Override // ag9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        dc9 dc9Var = this.b;
        if (dc9Var.x && dc9Var.y && !dc9Var.w) {
            int M0 = this.a.M0();
            int b = dc9Var.f.b() - 1;
            loadCount = dc9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                dc9Var.c();
            }
        }
    }
}
