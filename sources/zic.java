// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zic extends sn9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ fjc c;

    public zic(fjc fjcVar, int i, long j) {
        this.c = fjcVar;
        this.a = i;
        this.b = j;
    }

    @Override // sn9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            cm.w1(editText);
            editText.clearFocus();
        }
    }

    @Override // sn9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        fjc fjcVar = this.c;
        fjcVar.o();
        ug6 ug6Var = (ug6) recyclerView.getLayoutManager();
        if (ug6Var == null || ug6Var.M0() < fjcVar.s.c.size() - 3) {
            return;
        }
        if (fjcVar.i()) {
            fjcVar.j();
            return;
        }
        boolean z = fjcVar.d;
        int i3 = this.a;
        if (z) {
            ep7.s1(i3).F1().g(false);
            return;
        }
        khc khcVar = ep7.s1(i3).m4;
        long j = -this.b;
        if (khcVar.e(j)) {
            return;
        }
        khcVar.o(j);
    }
}
