// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yo extends Button implements xyb {
    public final kx4 a;
    public final cr b;
    public vp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        vyb.a(context);
        ywb.a(getContext(), this);
        kx4 kx4Var = new kx4(this);
        this.a = kx4Var;
        kx4Var.h(attributeSet, R.attr.buttonStyle);
        cr crVar = new cr(this);
        this.b = crVar;
        crVar.f(attributeSet, R.attr.buttonStyle);
        crVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private vp getEmojiTextViewHelper() {
        vp vpVar = this.c;
        if (vpVar != null) {
            return vpVar;
        }
        vp vpVar2 = new vp(this);
        this.c = vpVar2;
        return vpVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.b();
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (hpc.b) {
            return super.getAutoSizeMaxTextSize();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return Math.round(crVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (hpc.b) {
            return super.getAutoSizeMinTextSize();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return Math.round(crVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (hpc.b) {
            return super.getAutoSizeStepGranularity();
        }
        cr crVar = this.b;
        if (crVar != null) {
            return Math.round(crVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (hpc.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        cr crVar = this.b;
        return crVar != null ? crVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (hpc.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        cr crVar = this.b;
        if (crVar != null) {
            return crVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return x6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            return kx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            return kx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        cr crVar = this.b;
        if (crVar == null || hpc.b) {
            return;
        }
        crVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        cr crVar = this.b;
        if (crVar != null) {
            mr mrVar = crVar.i;
            if (hpc.b || !mrVar.f()) {
                return;
            }
            mrVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (hpc.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (hpc.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (hpc.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            crVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(x6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((wqe) getEmojiTextViewHelper().b.a).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        cr crVar = this.b;
        if (crVar != null) {
            crVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        kx4 kx4Var = this.a;
        if (kx4Var != null) {
            kx4Var.q(mode);
        }
    }

    @Override // xyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        cr crVar = this.b;
        crVar.l(colorStateList);
        crVar.b();
    }

    @Override // xyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        cr crVar = this.b;
        crVar.m(mode);
        crVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = hpc.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        cr crVar = this.b;
        if (crVar != null) {
            mr mrVar = crVar.i;
            if (z || mrVar.f()) {
                return;
            }
            mrVar.g(f, i);
        }
    }
}
