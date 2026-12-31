// default package

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class woa extends t7 {
    public final voa F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public woa(Context context, voa voaVar, int i, int i2, boolean z, wue wueVar) {
        super(context, null, i, i2, z, wueVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = voaVar;
        setDelegate(new toa(voaVar));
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
        poa poaVar = this.F0.a;
        if (!poaVar.Q) {
            return poaVar.V(z, true);
        }
        poaVar.y(z);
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
        voa voaVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                voaVar.f = true;
                voaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !voaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !voaVar.a.N()) {
            voaVar.f = true;
        }
        voaVar.requestLayout();
    }

    public voa getParentMenu() {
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
    public yoa getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override // t7
    public y57 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override // t7
    public final boolean j() {
        voa voaVar = this.F0;
        return !voaVar.b || voaVar.a.M();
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
        voa voaVar = this.F0;
        if (voaVar == null || i == 4) {
            super.setVisibility(i);
            return;
        }
        boolean z = false;
        boolean z2 = i == 0;
        poa poaVar = voaVar.a;
        if (voaVar.isLaidOut() && poaVar.N() && (!voaVar.b || (poaVar.M() && poaVar.getActionModeFactor() > 0.0f))) {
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
