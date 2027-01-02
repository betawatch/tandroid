// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y6f extends p89 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ d7f c;

    public y6f(d7f d7fVar, int i, long j) {
        this.c = d7fVar;
        this.a = i;
        this.b = j;
    }

    @Override // p89
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            pm.x1(editText);
            editText.clearFocus();
        }
    }

    @Override // p89
    public final void b(RecyclerView recyclerView, int i, int i2) {
        d7f d7fVar = this.c;
        d7fVar.o();
        h66 h66Var = (h66) recyclerView.getLayoutManager();
        if (h66Var == null || h66Var.M0() < ((ArrayList) d7fVar.s.d).size() - 3) {
            return;
        }
        if (d7fVar.i()) {
            d7fVar.j();
            return;
        }
        boolean z = d7fVar.d;
        int i3 = this.a;
        if (z) {
            rd7.w1(i3).J1().g(false);
            return;
        }
        t5f t5fVar = rd7.w1(i3).m4;
        long j = -this.b;
        if (t5fVar.f(j)) {
            return;
        }
        t5fVar.p(j);
    }
}
