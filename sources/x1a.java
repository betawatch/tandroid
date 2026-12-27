// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class x1a implements iw9 {
    public final /* synthetic */ g2a a;
    public final /* synthetic */ d2a b;

    public x1a(d2a d2aVar, g2a g2aVar) {
        this.b = d2aVar;
        this.a = g2aVar;
    }

    @Override // iw9
    public final void G(final jw9 jw9Var, final int i, final int i2) {
        cy9 cy9Var;
        final hod textSelectionHelper;
        final int l;
        d2a d2aVar = this.b;
        if (d2aVar.K || i == i2 || (cy9Var = d2aVar.I) == null || (textSelectionHelper = cy9Var.a.getTextSelectionHelper()) == null) {
            return;
        }
        if (!(textSelectionHelper.w() && textSelectionHelper.W == d2aVar) && (l = d2aVar.l(this.a.b)) >= 0) {
            d2aVar.post(new Runnable() { // from class: w1a
                @Override // java.lang.Runnable
                public final void run() {
                    d2a d2aVar2 = x1a.this.b;
                    jw9 jw9Var2 = jw9Var;
                    int length = jw9Var2.length();
                    int i3 = i2;
                    if (length < i3 || jw9Var2.getSelectionStart() == jw9Var2.getSelectionEnd() || !textSelectionHelper.i0(d2aVar2, l, i, i3)) {
                        return;
                    }
                    d2aVar2.K = true;
                    jw9Var2.setSelection(i3);
                    d2aVar2.K = false;
                }
            });
        }
    }

    @Override // iw9
    public final boolean M(jw9 jw9Var) {
        return false;
    }

    @Override // iw9
    public final boolean Q1(boolean z) {
        return this.b.u(this.a, z);
    }

    @Override // iw9
    public final void Z0(CharSequence charSequence) {
        cy9 cy9Var = this.b.I;
        if (cy9Var == null || charSequence == null || charSequence.length() <= 0) {
            return;
        }
        cy9Var.a.D4(charSequence.toString());
    }

    @Override // iw9
    public final void e(jw9 jw9Var) {
        cy9 cy9Var = this.b.I;
        if (cy9Var != null) {
            uy9 uy9Var = cy9Var.a;
            uy9Var.r4(jw9Var);
            uy9Var.s3.Y(jw9Var, true);
        }
    }

    @Override // iw9
    public final boolean p() {
        d2a d2aVar = this.b;
        cy9 cy9Var = d2aVar.I;
        if (cy9Var == null || d2aVar.a == null) {
            return false;
        }
        return cy9Var.a.e5();
    }

    @Override // iw9
    public final void v(int i, int i2) {
        jx9 jx9Var;
        d2a d2aVar = this.b;
        cy9 cy9Var = d2aVar.I;
        if (cy9Var == null || d2aVar.a == null || (jx9Var = cy9Var.a.U3) == null) {
            return;
        }
        jx9Var.f(i, i2);
    }

    @Override // iw9
    public final boolean v0(jw9 jw9Var) {
        return false;
    }

    @Override // iw9
    public final void y1(Editable editable) {
        TL_iv.pageTableCell pagetablecell = this.a.b;
        if (pagetablecell != null) {
            hld.d(pagetablecell, editable);
        }
        d2a d2aVar = this.b;
        d2aVar.w.requestLayout();
        cy9 cy9Var = d2aVar.I;
        if (cy9Var == null || d2aVar.a == null) {
            return;
        }
        cy9Var.a();
    }

    @Override // iw9
    public final void w0() {
    }

    @Override // iw9
    public final void H1(jw9 jw9Var) {
    }
}
