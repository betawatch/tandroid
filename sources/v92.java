// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v92 extends nx8 {
    public final /* synthetic */ w92 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v92(w92 w92Var, Context context, int i, r92 r92Var, f6c f6cVar) {
        super(context, i, r92Var, f6cVar);
        this.J = w92Var;
        ((y92) w92Var.e).O.getChildCount();
    }

    @Override // nx8
    public final boolean f() {
        y92 y92Var = (y92) this.J.e;
        a7c a7cVar = y92Var.O;
        View I = a7cVar.I(this);
        co9 W = I == null ? null : a7cVar.W(I);
        if (W != null) {
            int b = W.b();
            int i = y92Var.e0;
            if (i == y92Var.b0 && b == (y92Var.I0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // nx8
    public final boolean g(nx8 nx8Var) {
        int b;
        y92 y92Var = (y92) this.J.e;
        a7c a7cVar = y92Var.O;
        View I = a7cVar.I(nx8Var);
        co9 W = I == null ? null : a7cVar.W(I);
        if (W == null || (b = W.b()) == -1) {
            return false;
        }
        return y92Var.d0[b - y92Var.I0];
    }

    @Override // nx8
    public final void h(g00 g00Var, ActionMode actionMode) {
        y92 y92Var = (y92) this.J.e;
        if (y92Var.M && g00Var.isFocused() && g00Var.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                zw1.K6(menu, ((zw1) y92Var.d.n1).h, false, true, true, true);
            }
        }
    }

    @Override // nx8
    public final void i(nx8 nx8Var, boolean z) {
        int b;
        y92 y92Var = (y92) this.J.e;
        if (z && y92Var.r0 && !y92Var.q0) {
            Arrays.fill(y92Var.d0, false);
            for (int i = y92Var.I0; i < y92Var.I0 + y92Var.e0; i++) {
                co9 N = y92Var.O.N(i);
                if (N != null) {
                    View view = N.a;
                    if (view instanceof nx8) {
                        ((nx8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(nx8Var, z);
        a7c a7cVar = y92Var.O;
        View I = a7cVar.I(nx8Var);
        co9 W = I == null ? null : a7cVar.W(I);
        if (W != null && (b = W.b()) != -1) {
            y92Var.d0[b - y92Var.I0] = z;
        }
        y92Var.h0();
    }

    @Override // nx8
    public final void j(boolean z) {
        y92 y92Var = (y92) this.J.e;
        i83 i83Var = y92.H1;
        y92Var.p0(this, z);
    }

    @Override // nx8
    public final void k(nx8 nx8Var) {
        y92 y92Var = (y92) this.J.e;
        i83 i83Var = y92.H1;
        y92Var.q0(nx8Var);
    }

    @Override // nx8
    public final void l(g00 g00Var) {
        ((y92) this.J.e).d.A0(g00Var, true);
    }

    @Override // nx8
    public final boolean m(ArrayList arrayList) {
        y92 y92Var = (y92) this.J.e;
        if (!arrayList.isEmpty()) {
            y92Var.O.getClass();
            int U = RecyclerView.U(this) - y92Var.I0;
            if (U >= 0) {
                g00 g00Var = this.d;
                g00Var.getText().replace(g00Var.getSelectionStart(), g00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = U + 1;
                while (!arrayList.isEmpty() && i < y92Var.b0) {
                    for (int length = y92Var.c0.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = y92Var.c0;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    y92Var.c0[i] = (CharSequence) arrayList.remove(0);
                    y92Var.e0++;
                    i++;
                }
                y92Var.C0();
                y92Var.z0 = (y92Var.I0 + i) - 1;
                y92Var.O.setItemAnimator(y92Var.P);
                y92Var.N.f();
                return true;
            }
        }
        return false;
    }

    @Override // nx8
    public final boolean p() {
        return ((y92) this.J.e).r0;
    }
}
