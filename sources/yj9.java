// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yj9 extends go9 {
    public final /* synthetic */ vh6 a;
    public final /* synthetic */ ek9 b;

    public yj9(ek9 ek9Var, vh6 vh6Var) {
        this.b = ek9Var;
        this.a = vh6Var;
    }

    @Override // go9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int loadCount;
        ek9 ek9Var = this.b;
        if (ek9Var.x && ek9Var.y && !ek9Var.w) {
            int M0 = this.a.M0();
            int b = ek9Var.f.b() - 1;
            loadCount = ek9Var.getLoadCount();
            if (M0 >= b - loadCount) {
                ek9Var.c();
            }
        }
    }
}
