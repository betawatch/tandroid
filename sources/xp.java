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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xp extends Button implements gre {
    public final tz4 a;
    public final bs b;
    public uq c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        ere.a(context);
        bpe.a(getContext(), this);
        tz4 tz4Var = new tz4(this);
        this.a = tz4Var;
        tz4Var.h(attributeSet, R.attr.buttonStyle);
        bs bsVar = new bs(this);
        this.b = bsVar;
        bsVar.f(attributeSet, R.attr.buttonStyle);
        bsVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private uq getEmojiTextViewHelper() {
        uq uqVar = this.c;
        if (uqVar != null) {
            return uqVar;
        }
        uq uqVar2 = new uq(this);
        this.c = uqVar2;
        return uqVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.b();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (akf.b) {
            return super.getAutoSizeMaxTextSize();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return Math.round(bsVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (akf.b) {
            return super.getAutoSizeMinTextSize();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return Math.round(bsVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (akf.b) {
            return super.getAutoSizeStepGranularity();
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return Math.round(bsVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (akf.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        bs bsVar = this.b;
        return bsVar != null ? bsVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (akf.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            return bsVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w3i.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            return tz4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            return tz4Var.g();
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
        bs bsVar = this.b;
        if (bsVar == null || akf.b) {
            return;
        }
        bsVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        bs bsVar = this.b;
        if (bsVar != null) {
            ls lsVar = bsVar.i;
            if (akf.b || !lsVar.f()) {
                return;
            }
            lsVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (akf.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (akf.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (akf.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w3i.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((rmh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        tz4 tz4Var = this.a;
        if (tz4Var != null) {
            tz4Var.q(mode);
        }
    }

    @Override // gre
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        bs bsVar = this.b;
        bsVar.l(colorStateList);
        bsVar.b();
    }

    @Override // gre
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        bs bsVar = this.b;
        bsVar.m(mode);
        bsVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = akf.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        bs bsVar = this.b;
        if (bsVar != null) {
            ls lsVar = bsVar.i;
            if (z || lsVar.f()) {
                return;
            }
            lsVar.g(f, i);
        }
    }
}
