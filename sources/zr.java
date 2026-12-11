// default package

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zr extends ToggleButton implements i1c {
    public final ay4 a;
    public final or b;
    public hq c;

    public zr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        lzb.a(getContext(), this);
        ay4 ay4Var = new ay4(this);
        this.a = ay4Var;
        ay4Var.h(attributeSet, R.attr.buttonStyleToggle);
        or orVar = new or(this);
        this.b = orVar;
        orVar.f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyleToggle);
    }

    private hq getEmojiTextViewHelper() {
        hq hqVar = this.c;
        if (hqVar != null) {
            return hqVar;
        }
        hq hqVar2 = new hq(this);
        this.c = hqVar2;
        return hqVar2;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.b();
        }
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            return ay4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        or orVar = this.b;
        if (orVar != null) {
            orVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((cte) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ay4 ay4Var = this.a;
        if (ay4Var != null) {
            ay4Var.q(mode);
        }
    }

    @Override // i1c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        or orVar = this.b;
        orVar.l(colorStateList);
        orVar.b();
    }

    @Override // i1c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        or orVar = this.b;
        orVar.m(mode);
        orVar.b();
    }
}
