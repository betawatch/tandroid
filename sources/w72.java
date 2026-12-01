// default package

import android.R;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class w72 extends pm8 {
    public final /* synthetic */ int G;
    public final /* synthetic */ c30 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w72(c30 c30Var, Context context, int i, atb atbVar, int i2) {
        super(context, i, null, atbVar);
        this.H = c30Var;
        this.G = i2;
    }

    @Override // pm8
    public final void h(bz bzVar, ActionMode actionMode) {
        b82 b82Var = (b82) this.H.e;
        if (!b82Var.J && this.G == 11 && bzVar.isFocused() && bzVar.hasSelection()) {
            Menu menu = actionMode.getMenu();
            if (menu.findItem(R.id.copy) != null) {
                ov1.E6(menu, ((ov1) b82Var.d.k1).h, false, true, true, true);
            }
        }
    }

    @Override // pm8
    public final void j(boolean z) {
        b82 b82Var = (b82) this.H.e;
        q53 q53Var = b82.E1;
        b82Var.p0(this, z);
    }

    @Override // pm8
    public final void k(pm8 pm8Var) {
        b82 b82Var = (b82) this.H.e;
        q53 q53Var = b82.E1;
        b82Var.q0(pm8Var);
    }

    @Override // pm8
    public final void l(bz bzVar) {
        ((b82) this.H.e).d.A0(bzVar, true);
    }

    @Override // pm8
    public final boolean m(ArrayList arrayList) {
        b82 b82Var = (b82) this.H.e;
        if (arrayList.isEmpty()) {
            return false;
        }
        bz bzVar = this.d;
        bzVar.getText().replace(bzVar.getSelectionStart(), bzVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < b82Var.V) {
            for (int length = b82Var.W.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = b82Var.W;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            b82Var.W[i] = (CharSequence) arrayList.remove(0);
            b82Var.b0++;
            i++;
        }
        q53 q53Var = b82.E1;
        b82Var.B0();
        b82Var.w0 = (b82Var.F0 + i) - 1;
        b82Var.L.setItemAnimator(b82Var.M);
        b82Var.K.f();
        return true;
    }
}
