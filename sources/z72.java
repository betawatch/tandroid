// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class z72 extends pm8 {
    public final /* synthetic */ c30 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z72(c30 c30Var, Context context, int i, v72 v72Var, atb atbVar) {
        super(context, i, v72Var, atbVar);
        this.G = c30Var;
        ((b82) c30Var.e).L.getChildCount();
    }

    @Override // pm8
    public final boolean f() {
        b82 b82Var = (b82) this.G.e;
        utb utbVar = b82Var.L;
        View G = utbVar.G(this);
        zc9 U = G == null ? null : utbVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = b82Var.b0;
            if (i == b82Var.V && b == (b82Var.F0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // pm8
    public final boolean g(pm8 pm8Var) {
        int b;
        b82 b82Var = (b82) this.G.e;
        utb utbVar = b82Var.L;
        View G = utbVar.G(pm8Var);
        zc9 U = G == null ? null : utbVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return b82Var.a0[b - b82Var.F0];
    }

    @Override // pm8
    public final void h(bz bzVar, ActionMode actionMode) {
        b82 b82Var = (b82) this.G.e;
        if (b82Var.J && bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ov1.E6(menu, ((ov1) b82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // pm8
    public final void i(pm8 pm8Var, boolean z) {
        int b;
        b82 b82Var = (b82) this.G.e;
        if (z && b82Var.o0 && !b82Var.n0) {
            Arrays.fill(b82Var.a0, false);
            for (int i = b82Var.F0; i < b82Var.F0 + b82Var.b0; i++) {
                zc9 L = b82Var.L.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof pm8) {
                        ((pm8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(pm8Var, z);
        utb utbVar = b82Var.L;
        View G = utbVar.G(pm8Var);
        zc9 U = G == null ? null : utbVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            b82Var.a0[b - b82Var.F0] = z;
        }
        b82Var.h0();
    }

    @Override // pm8
    public final void j(boolean z) {
        b82 b82Var = (b82) this.G.e;
        q53 q53Var = b82.E1;
        b82Var.p0(this, z);
    }

    @Override // pm8
    public final void k(pm8 pm8Var) {
        b82 b82Var = (b82) this.G.e;
        q53 q53Var = b82.E1;
        b82Var.q0(pm8Var);
    }

    @Override // pm8
    public final void l(bz bzVar) {
        ((b82) this.G.e).d.A0(bzVar, true);
    }

    @Override // pm8
    public final boolean m(ArrayList arrayList) {
        b82 b82Var = (b82) this.G.e;
        if (!arrayList.isEmpty()) {
            b82Var.L.getClass();
            int S = RecyclerView.S(this) - b82Var.F0;
            if (S >= 0) {
                bz bzVar = this.d;
                bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < b82Var.V) {
                    for (int length = b82Var.W.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = b82Var.W;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    b82Var.W[i] = (CharSequence) arrayList.remove(0);
                    b82Var.b0++;
                    i++;
                }
                b82Var.B0();
                b82Var.w0 = (b82Var.F0 + i) - 1;
                b82Var.L.setItemAnimator(b82Var.M);
                b82Var.K.f();
                return true;
            }
        }
        return false;
    }

    @Override // pm8
    public final boolean p() {
        return ((b82) this.G.e).o0;
    }
}
