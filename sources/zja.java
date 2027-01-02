// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zja extends t7 {
    public final yja F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public zja(Context context, yja yjaVar, int i, int i2, boolean z, ave aveVar) {
        super(context, null, i, i2, z, aveVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = yjaVar;
        setDelegate(new wja(yjaVar));
    }

    @Override // t7
    public final void G() {
        p7 p7Var = this.H0;
        if (p7Var != null) {
            p7Var.k(getSearchField());
        }
    }

    @Override // t7
    public final void H(boolean z) {
        this.F0.a.V(z, true);
    }

    @Override // t7
    public final t7 L(p7 p7Var) {
        this.H0 = p7Var;
        return this;
    }

    @Override // t7
    public final t7 N() {
        O();
        return this;
    }

    @Override // t7
    public final t7 O() {
        this.G0 = true;
        this.F0.a.setSearchItem(this);
        return this;
    }

    @Override // t7
    public final void Q(CharSequence charSequence, boolean z) {
        this.F0.a.setSearchFieldText(charSequence);
    }

    @Override // t7
    public final boolean U(boolean z) {
        sja sjaVar = this.F0.a;
        if (!sjaVar.Q) {
            return sjaVar.V(z, true);
        }
        sjaVar.y(z);
        return false;
    }

    public final void Y() {
        if (this.I0) {
            return;
        }
        super.setVisibility(8);
    }

    public final void Z(boolean z, boolean z2) {
        boolean z3 = this.I0;
        yja yjaVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                yjaVar.f = true;
                yjaVar.requestLayout();
                return;
            } else {
                if (!z || getVisibility() == 0) {
                    return;
                }
                super.setVisibility(0);
                return;
            }
        }
        this.I0 = z;
        if (z) {
            setEnabled(this.J0);
            super.setVisibility(0);
        } else {
            this.J0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !yjaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !yjaVar.a.O()) {
            yjaVar.f = true;
        }
        yjaVar.requestLayout();
    }

    public yja getParentMenu() {
        return this.F0;
    }

    @Override // t7
    public EditTextBoldCursor getSearchField() {
        return this.F0.a.getSearchField();
    }

    public p7 getSearchListener() {
        return this.H0;
    }

    @Override // t7
    public bka getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override // t7
    public o37 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override // t7
    public final boolean j() {
        yja yjaVar = this.F0;
        return !yjaVar.b || yjaVar.a.N();
    }

    @Override // t7
    public final void o() {
        this.F0.a.setSearchFieldText("");
    }

    @Override // t7
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.F0.a.setSearchFieldCaption(charSequence);
    }

    @Override // t7
    public void setSearchFieldHint(CharSequence charSequence) {
        this.F0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        yja yjaVar = this.F0;
        if (yjaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        sja sjaVar = yjaVar.a;
        if (yjaVar.isLaidOut() && sjaVar.O() && (!yjaVar.b || (sjaVar.N() && sjaVar.getActionModeFactor() > 0.0f))) {
            z = true;
        }
        Z(z2, z);
    }

    @Override // t7
    public final boolean v() {
        return this.G0;
    }

    @Override // t7
    public final boolean w() {
        return this.F0.a.Q;
    }

    @Override // t7
    public final boolean x() {
        return this.F0.a.Q;
    }
}
