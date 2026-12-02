// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class yk9 implements ml9 {
    public final /* synthetic */ bl9 a;

    public yk9(bl9 bl9Var) {
        this.a = bl9Var;
    }

    @Override // ml9
    public final boolean F(nl9 nl9Var) {
        bl9 bl9Var = this.a;
        if (bl9Var.h == null || bl9Var.f == null || nl9Var.length() != 0) {
            return false;
        }
        bl9Var.h.a(bl9Var.f);
        return true;
    }

    @Override // ml9
    public final void G() {
        jl0 jl0Var;
        bl9 bl9Var = this.a;
        hn9 hn9Var = bl9Var.h;
        if (hn9Var == null || (jl0Var = bl9Var.f) == null) {
            return;
        }
        hn9Var.a(jl0Var);
    }

    @Override // ml9
    public final void M(CharSequence charSequence) {
        hn9 hn9Var = this.a.h;
        if (hn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        hn9Var.a.B4(charSequence.toString());
    }

    @Override // ml9
    public final void O(Editable editable) {
        bl9 bl9Var = this.a;
        jl0 jl0Var = bl9Var.f;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = bl9Var.d.r2;
        }
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = wr9.f(editable);
            }
        }
        hn9 hn9Var = bl9Var.h;
        if (hn9Var == null || bl9Var.f == null) {
            return;
        }
        yn9 yn9Var = hn9Var.a;
        lm9 lm9Var = yn9Var.R3;
        if (lm9Var != null) {
            lm9Var.g();
        }
        yn9Var.p3.onContentChanged();
    }

    @Override // ml9
    public final void P(nl9 nl9Var) {
        jl0 jl0Var;
        yn9 yn9Var;
        ArrayList arrayList;
        int indexOf;
        bl9 bl9Var = this.a;
        hn9 hn9Var = bl9Var.h;
        if (hn9Var == null || (jl0Var = bl9Var.f) == null || (indexOf = (arrayList = (yn9Var = hn9Var.a).t3).indexOf(jl0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jl0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            yn9Var.g3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((jl0) arrayList.get(i)).i || yn9.A3((jl0) arrayList.get(i))) {
            return;
        }
        yn9Var.post(new sm9(yn9Var, (jl0) arrayList.get(i), (byte) 25));
    }

    @Override // ml9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // ml9
    public final void e(nl9 nl9Var) {
        hn9 hn9Var = this.a.h;
        if (hn9Var != null) {
            yn9 yn9Var = hn9Var.a;
            yn9Var.p4(nl9Var);
            yn9Var.p3.g(nl9Var, true);
        }
    }

    @Override // ml9
    public final boolean h() {
        bl9 bl9Var = this.a;
        hn9 hn9Var = bl9Var.h;
        if (hn9Var == null || bl9Var.f == null) {
            return false;
        }
        return hn9Var.a.c5();
    }

    @Override // ml9
    public final void s(nl9 nl9Var, int i, int i2) {
        hn9 hn9Var;
        zrb textSelectionHelper;
        bl9 bl9Var = this.a;
        if (bl9Var.n || i == i2 || (hn9Var = bl9Var.h) == null || (textSelectionHelper = hn9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == bl9Var) {
            return;
        }
        bl9Var.post(new f01((Object) this, (Object) nl9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // ml9
    public final boolean z(nl9 nl9Var) {
        return false;
    }

    @Override // ml9
    public final void p(int i, int i2) {
    }
}
