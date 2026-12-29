// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vr8 extends ds8 {
    public final /* synthetic */ yr8 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr8(yr8 yr8Var, Context context, int i) {
        super(context, i, null, null);
        this.J = yr8Var;
    }

    @Override // ds8
    public final void j(boolean z) {
        this.J.d.w0(this, z);
    }

    @Override // ds8
    public final void k(ds8 ds8Var) {
        this.J.d.x0(ds8Var);
    }

    @Override // ds8
    public final boolean m(ArrayList arrayList) {
        as8 as8Var = this.J.d;
        if (arrayList.isEmpty()) {
            return false;
        }
        p00 p00Var = this.d;
        p00Var.getText().replace(p00Var.getSelectionStart(), p00Var.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
        while (!arrayList.isEmpty() && i < as8Var.n) {
            for (int length = as8Var.w.length - 1; length > i; length--) {
                CharSequence[] charSequenceArr = as8Var.w;
                charSequenceArr[length] = charSequenceArr[length - 1];
            }
            as8Var.w[i] = (CharSequence) arrayList.remove(0);
            as8Var.H++;
            i++;
        }
        as8Var.D0();
        as8Var.k0 = (as8Var.r0 + i) - 1;
        as8Var.b.f();
        return true;
    }

    @Override // ds8
    public final void h(p00 p00Var, ActionMode actionMode) {
    }
}
