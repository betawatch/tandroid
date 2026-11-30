// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w69 extends kb9 {
    public final /* synthetic */ e76 a;
    public final /* synthetic */ c79 b;

    public w69(c79 c79Var, e76 e76Var) {
        this.b = c79Var;
        this.a = e76Var;
    }

    @Override // kb9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        c79 c79Var = this.b;
        if (c79Var.x && c79Var.y && !c79Var.w) {
            int M0 = this.a.M0();
            int b = c79Var.f.b() - 1;
            loadCount = c79Var.getLoadCount();
            if (M0 >= b - loadCount) {
                c79Var.c();
            }
        }
    }
}
