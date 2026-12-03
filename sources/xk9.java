// default package

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class xk9 implements ll9 {
    public final /* synthetic */ al9 a;

    public xk9(al9 al9Var) {
        this.a = al9Var;
    }

    @Override // ll9
    public final boolean F(ml9 ml9Var) {
        al9 al9Var = this.a;
        if (al9Var.h == null || al9Var.f == null || ml9Var.length() != 0) {
            return false;
        }
        al9Var.h.a(al9Var.f);
        return true;
    }

    @Override // ll9
    public final void G() {
        jl0 jl0Var;
        al9 al9Var = this.a;
        gn9 gn9Var = al9Var.h;
        if (gn9Var == null || (jl0Var = al9Var.f) == null) {
            return;
        }
        gn9Var.a(jl0Var);
    }

    @Override // ll9
    public final void M(CharSequence charSequence) {
        gn9 gn9Var = this.a.h;
        if (gn9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        gn9Var.a.B4(charSequence.toString());
    }

    @Override // ll9
    public final void O(Editable editable) {
        al9 al9Var = this.a;
        jl0 jl0Var = al9Var.f;
        if (jl0Var != null) {
            jl0Var.s = true;
            jl0Var.r = al9Var.d.r2;
        }
        if (jl0Var != null) {
            TL_iv.PageBlock pageBlock = jl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockDetails) {
                ((TL_iv.pageBlockDetails) pageBlock).title = vr9.f(editable);
            }
        }
        gn9 gn9Var = al9Var.h;
        if (gn9Var == null || al9Var.f == null) {
            return;
        }
        xn9 xn9Var = gn9Var.a;
        km9 km9Var = xn9Var.R3;
        if (km9Var != null) {
            km9Var.g();
        }
        xn9Var.p3.onContentChanged();
    }

    @Override // ll9
    public final void P(ml9 ml9Var) {
        jl0 jl0Var;
        xn9 xn9Var;
        ArrayList arrayList;
        int indexOf;
        al9 al9Var = this.a;
        gn9 gn9Var = al9Var.h;
        if (gn9Var == null || (jl0Var = al9Var.f) == null || (indexOf = (arrayList = (xn9Var = gn9Var.a).t3).indexOf(jl0Var)) < 0) {
            return;
        }
        TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) jl0Var.b;
        if (!pageblockdetails.open) {
            pageblockdetails.open = true;
            xn9Var.g3.O(true);
        }
        int i = indexOf + 1;
        if (i >= arrayList.size() || ((jl0) arrayList.get(i)).i || xn9.A3((jl0) arrayList.get(i))) {
            return;
        }
        xn9Var.post(new rm9(xn9Var, (jl0) arrayList.get(i), (byte) 25));
    }

    @Override // ll9
    public final boolean S(boolean z) {
        return false;
    }

    @Override // ll9
    public final void e(ml9 ml9Var) {
        gn9 gn9Var = this.a.h;
        if (gn9Var != null) {
            xn9 xn9Var = gn9Var.a;
            xn9Var.p4(ml9Var);
            xn9Var.p3.g(ml9Var, true);
        }
    }

    @Override // ll9
    public final boolean h() {
        al9 al9Var = this.a;
        gn9 gn9Var = al9Var.h;
        if (gn9Var == null || al9Var.f == null) {
            return false;
        }
        return gn9Var.a.c5();
    }

    @Override // ll9
    public final void s(ml9 ml9Var, int i, int i2) {
        gn9 gn9Var;
        yrb textSelectionHelper;
        al9 al9Var = this.a;
        if (al9Var.n || i == i2 || (gn9Var = al9Var.h) == null || (textSelectionHelper = gn9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (textSelectionHelper.w() && textSelectionHelper.W == al9Var) {
            return;
        }
        al9Var.post(new f01((Object) this, (Object) ml9Var, i2, (Object) textSelectionHelper, i, (byte) 3));
    }

    @Override // ll9
    public final boolean z(ml9 ml9Var) {
        return false;
    }

    @Override // ll9
    public final void p(int i, int i2) {
    }
}
