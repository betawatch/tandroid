// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zm8 extends fn8 {
    public final /* synthetic */ an8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm8(an8 an8Var, Context context, int i, ov7 ov7Var) {
        super(context, i, ov7Var, null);
        this.G = an8Var;
    }

    @Override // fn8
    public final boolean f() {
        cn8 cn8Var = this.G.d;
        mub mubVar = cn8Var.c;
        View G = mubVar.G(this);
        pd9 U = G == null ? null : mubVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = cn8Var.E;
            if (i == cn8Var.n && b == (cn8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // fn8
    public final boolean g(fn8 fn8Var) {
        int b;
        cn8 cn8Var = this.G.d;
        mub mubVar = cn8Var.c;
        View G = mubVar.G(fn8Var);
        pd9 U = G == null ? null : mubVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return cn8Var.x[b - cn8Var.o0];
    }

    @Override // fn8
    public final void h(pz pzVar, ActionMode actionMode) {
        if (pzVar.isFocused() && pzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                cw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // fn8
    public final void i(fn8 fn8Var, boolean z) {
        int b;
        cn8 cn8Var = this.G.d;
        cn8Var.c.getChildCount();
        if (z && cn8Var.M) {
            Arrays.fill(cn8Var.x, false);
            for (int i = cn8Var.o0; i < cn8Var.o0 + cn8Var.E; i++) {
                pd9 L = cn8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof fn8) {
                        ((fn8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(fn8Var, z);
        mub mubVar = cn8Var.c;
        View G = mubVar.G(fn8Var);
        pd9 U = G == null ? null : mubVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            cn8Var.x[b - cn8Var.o0] = z;
        }
        cn8Var.k0();
    }

    @Override // fn8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // fn8
    public final void k(fn8 fn8Var) {
        this.G.d.p0(fn8Var);
    }

    @Override // fn8
    public final boolean m(ArrayList arrayList) {
        cn8 cn8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            cn8Var.c.getClass();
            int S = RecyclerView.S(this) - cn8Var.o0;
            if (S >= 0) {
                pz pzVar = this.d;
                pzVar.getText().replace(pzVar.getSelectionStart(), pzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < cn8Var.n) {
                    for (int length = cn8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = cn8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    cn8Var.w[i] = (CharSequence) arrayList.remove(0);
                    cn8Var.E++;
                    i++;
                }
                cn8Var.v0();
                cn8Var.h0 = (cn8Var.o0 + i) - 1;
                cn8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // fn8
    public final boolean p() {
        return this.G.d.M;
    }
}
