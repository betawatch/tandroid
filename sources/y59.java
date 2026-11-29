// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y59 extends na9 {
    public final /* synthetic */ v66 a;
    public final /* synthetic */ e69 b;

    public y59(e69 e69Var, v66 v66Var) {
        this.b = e69Var;
        this.a = v66Var;
    }

    @Override // na9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        e69 e69Var = this.b;
        if (e69Var.x && e69Var.y && !e69Var.w) {
            int M0 = this.a.M0();
            int b = e69Var.f.b() - 1;
            loadCount = e69Var.getLoadCount();
            if (M0 >= b - loadCount) {
                e69Var.c();
            }
        }
    }
}
