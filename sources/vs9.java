// default package

import android.text.Editable;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class vs9 implements sm9 {
    public final /* synthetic */ zs9 a;

    public vs9(zs9 zs9Var) {
        this.a = zs9Var;
    }

    @Override // sm9
    public final boolean F(tm9 tm9Var) {
        tm9 tm9Var2 = this.a.f;
        tm9Var2.P();
        tm9Var2.setSelection(tm9Var2.length());
        return true;
    }

    @Override // sm9
    public final void J(CharSequence charSequence) {
        ws9 ws9Var = this.a.E;
        if (ws9Var != null) {
            no9 no9Var = (no9) ws9Var;
            if (charSequence == null || charSequence.length() <= 0) {
                return;
            }
            no9Var.a.A4(charSequence.toString());
        }
    }

    @Override // sm9
    public final void M(Editable editable) {
        zs9 zs9Var = this.a;
        if (zs9Var.y != null) {
            zs9Var.v();
            ws9 ws9Var = zs9Var.E;
            if (ws9Var != null) {
                dp9 dp9Var = ((no9) ws9Var).a;
                rn9 rn9Var = dp9Var.R3;
                if (rn9Var != null) {
                    rn9Var.g();
                }
                dp9Var.p3.onContentChanged();
            }
            TL_iv.PageBlock pageBlock = zs9Var.y.b;
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                zs9Var.invalidate();
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                zs9Var.invalidate();
                int measuredWidth = zs9Var.getMeasuredWidth();
                if (measuredWidth > 0) {
                    if (zs9Var.e(measuredWidth, zs9Var.getPaddingBottom() + zs9Var.h.getMeasuredHeight() + zs9Var.b.getMeasuredHeight() + zs9Var.getPaddingTop()) == zs9Var.P) {
                        return;
                    }
                }
                zs9Var.requestLayout();
            }
        }
    }

    @Override // sm9
    public final void P(tm9 tm9Var) {
        kl0 kl0Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var == null || (kl0Var = zs9Var.y) == null) {
            return;
        }
        ((no9) ws9Var).a.Z3(kl0Var);
    }

    @Override // sm9
    public final boolean R(boolean z) {
        return false;
    }

    @Override // sm9
    public final void e(tm9 tm9Var) {
        ws9 ws9Var = this.a.E;
        if (ws9Var != null) {
            dp9 dp9Var = ((no9) ws9Var).a;
            dp9Var.o4(tm9Var);
            dp9Var.p3.g(tm9Var, true);
        }
    }

    @Override // sm9
    public final boolean j() {
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var == null || zs9Var.y == null) {
            return false;
        }
        return ((no9) ws9Var).a.b5();
    }

    @Override // sm9
    public final void p(int i, int i2) {
        rn9 rn9Var;
        zs9 zs9Var = this.a;
        ws9 ws9Var = zs9Var.E;
        if (ws9Var == null || zs9Var.y == null || (rn9Var = ((no9) ws9Var).a.R3) == null) {
            return;
        }
        rn9Var.f(i, i2);
    }

    @Override // sm9
    public final void s(tm9 tm9Var, int i, int i2) {
        ws9 ws9Var;
        mtb textSelectionHelper;
        zs9 zs9Var = this.a;
        if (zs9Var.n || i == i2 || (ws9Var = zs9Var.E) == null || (textSelectionHelper = ((no9) ws9Var).a.getTextSelectionHelper()) == null) {
            return;
        }
        tm9Var.post(new g01(this, tm9Var, i2, textSelectionHelper, i, (byte) 7));
    }

    @Override // sm9
    public final boolean w(tm9 tm9Var) {
        return false;
    }

    @Override // sm9
    public final void G() {
    }
}
