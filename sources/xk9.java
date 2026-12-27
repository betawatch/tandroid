// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xk9 extends fp9 {
    public final /* synthetic */ xh6 a;
    public final /* synthetic */ dl9 b;

    public xk9(dl9 dl9Var, xh6 xh6Var) {
        this.b = dl9Var;
        this.a = xh6Var;
    }

    @Override // fp9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        dl9 dl9Var = this.b;
        if (dl9Var.x && dl9Var.y && !dl9Var.w) {
            int M0 = this.a.M0();
            int b = dl9Var.f.b() - 1;
            loadCount = dl9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                dl9Var.c();
            }
        }
    }
}
