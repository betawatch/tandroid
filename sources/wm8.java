// default package

import android.content.Context;
import android.view.ActionMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wm8 extends en8 {
    public final /* synthetic */ zm8 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm8(zm8 zm8Var, Context context, int i) {
        super(context, i, null, null);
        this.G = zm8Var;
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
        if (arrayList.isEmpty()) {
            return false;
        }
        oz ozVar = this.d;
        ozVar.getText().replace(ozVar.getSelectionStart(), ozVar.getSelectionEnd(), (CharSequence) arrayList.remove(0));
        int i = 0;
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

    @Override // en8
    public final void h(oz ozVar, ActionMode actionMode) {
    }
}
