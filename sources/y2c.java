// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y2c extends da9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ e3c c;

    public y2c(e3c e3cVar, int i, long j) {
        this.c = e3cVar;
        this.a = i;
        this.b = j;
    }

    @Override // da9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            gl.u1(editText);
            editText.clearFocus();
        }
    }

    @Override // da9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        e3c e3cVar = this.c;
        e3cVar.o();
        a66 a66Var = (a66) recyclerView.getLayoutManager();
        if (a66Var == null || a66Var.M0() < e3cVar.s.c.size() - 3) {
            return;
        }
        if (e3cVar.i()) {
            e3cVar.j();
            return;
        }
        boolean z = e3cVar.d;
        int i3 = this.a;
        if (z) {
            ce7.s1(i3).F1().g(false);
            return;
        }
        h1c h1cVar = ce7.s1(i3).h4;
        long j = -this.b;
        if (h1cVar.e(j)) {
            return;
        }
        h1cVar.o(j);
    }
}
