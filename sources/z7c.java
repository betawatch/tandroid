// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z7c extends ue9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ f8c c;

    public z7c(f8c f8cVar, int i, long j) {
        this.c = f8cVar;
        this.a = i;
        this.b = j;
    }

    @Override // ue9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            ul.v1(editText);
            editText.clearFocus();
        }
    }

    @Override // ue9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        f8c f8cVar = this.c;
        f8cVar.o();
        l96 l96Var = (l96) recyclerView.getLayoutManager();
        if (l96Var == null || l96Var.M0() < f8cVar.s.c.size() - 3) {
            return;
        }
        if (f8cVar.i()) {
            f8cVar.j();
            return;
        }
        boolean z = f8cVar.d;
        int i3 = this.a;
        if (z) {
            qh7.s1(i3).F1().g(false);
            return;
        }
        l6c l6cVar = qh7.s1(i3).j4;
        long j = -this.b;
        if (l6cVar.e(j)) {
            return;
        }
        l6cVar.o(j);
    }
}
