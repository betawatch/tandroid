// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ym8 extends en8 {
    public final /* synthetic */ zm8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym8(zm8 zm8Var, Context context, int i, nv7 nv7Var) {
        super(context, i, nv7Var, null);
        this.G = zm8Var;
    }

    @Override // en8
    public final boolean f() {
        bn8 bn8Var = this.G.d;
        mub mubVar = bn8Var.c;
        View G = mubVar.G(this);
        od9 U = G == null ? null : mubVar.U(G);
        if (U != null) {
            int b = U.b();
            int i = bn8Var.E;
            if (i == bn8Var.n && b == (bn8Var.o0 + i) - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // en8
    public final boolean g(en8 en8Var) {
        int b;
        bn8 bn8Var = this.G.d;
        mub mubVar = bn8Var.c;
        View G = mubVar.G(en8Var);
        od9 U = G == null ? null : mubVar.U(G);
        if (U == null || (b = U.b()) == -1) {
            return false;
        }
        return bn8Var.x[b - bn8Var.o0];
    }

    @Override // en8
    public final void h(oz ozVar, ActionMode actionMode) {
        if (ozVar.isFocused() && ozVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                bw1.E6(menu, this.G.d.f.h, false, true, true, true);
            }
        }
    }

    @Override // en8
    public final void i(en8 en8Var, boolean z) {
        int b;
        bn8 bn8Var = this.G.d;
        bn8Var.c.getChildCount();
        if (z && bn8Var.M) {
            Arrays.fill(bn8Var.x, false);
            for (int i = bn8Var.o0; i < bn8Var.o0 + bn8Var.E; i++) {
                od9 L = bn8Var.c.L(i);
                if (L != null) {
                    View view = L.a;
                    if (view instanceof en8) {
                        ((en8) view).r.a(false, true);
                    }
                }
            }
        }
        super.i(en8Var, z);
        mub mubVar = bn8Var.c;
        View G = mubVar.G(en8Var);
        od9 U = G == null ? null : mubVar.U(G);
        if (U != null && (b = U.b()) != -1) {
            bn8Var.x[b - bn8Var.o0] = z;
        }
        bn8Var.k0();
    }

    @Override // en8
    public final void j(boolean z) {
        this.G.d.o0(this, z);
    }

    @Override // en8
    public final void k(en8 en8Var) {
        this.G.d.p0(en8Var);
    }

    @Override // en8
    public final boolean m(ArrayList arrayList) {
        bn8 bn8Var = this.G.d;
        if (!arrayList.isEmpty()) {
            bn8Var.c.getClass();
            int S = RecyclerView.S(this) - bn8Var.o0;
            if (S >= 0) {
                oz ozVar = this.d;
                ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
                int i = S + 1;
                while (!arrayList.isEmpty() && i < bn8Var.n) {
                    for (int length = bn8Var.w.length - 1; length > i; length--) {
                        CharSequence[] charSequenceArr = bn8Var.w;
                        charSequenceArr[length] = charSequenceArr[length - 1];
                    }
                    bn8Var.w[i] = (CharSequence) arrayList.remove(0);
                    bn8Var.E++;
                    i++;
                }
                bn8Var.v0();
                bn8Var.h0 = (bn8Var.o0 + i) - 1;
                bn8Var.b.f();
                return true;
            }
        }
        return false;
    }

    @Override // en8
    public final boolean p() {
        return this.G.d.M;
    }
}
