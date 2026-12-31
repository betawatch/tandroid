// default package

import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w6f extends hc9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ b7f c;

    public w6f(b7f b7fVar, int i, long j) {
        this.c = b7fVar;
        this.a = i;
        this.b = j;
    }

    @Override // hc9
    public final void a(RecyclerView recyclerView, int i) {
        EditText editText = this.c.w;
        if (i == 1 && editText.hasFocus()) {
            pm.x1(editText);
            editText.clearFocus();
        }
    }

    @Override // hc9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        b7f b7fVar = this.c;
        b7fVar.o();
        l86 l86Var = (l86) recyclerView.getLayoutManager();
        if (l86Var == null || l86Var.M0() < ((ArrayList) b7fVar.s.d).size() - 3) {
            return;
        }
        if (b7fVar.i()) {
            b7fVar.j();
            return;
        }
        boolean z = b7fVar.d;
        int i3 = this.a;
        if (z) {
            gg7.w1(i3).J1().g(false);
            return;
        }
        r5f r5fVar = gg7.w1(i3).m4;
        long j = -this.b;
        if (r5fVar.f(j)) {
            return;
        }
        r5fVar.p(j);
    }
}
