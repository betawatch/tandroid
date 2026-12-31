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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zp extends Button implements c0f {
    public final dx4 a;
    public final ds b;
    public wq c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyle);
        a0f.a(context);
        xxe.a(getContext(), this);
        dx4 dx4Var = new dx4(this);
        this.a = dx4Var;
        dx4Var.h(attributeSet, R.attr.buttonStyle);
        ds dsVar = new ds(this);
        this.b = dsVar;
        dsVar.f(attributeSet, R.attr.buttonStyle);
        dsVar.b();
        getEmojiTextViewHelper().a(attributeSet, R.attr.buttonStyle);
    }

    private wq getEmojiTextViewHelper() {
        wq wqVar = this.c;
        if (wqVar != null) {
            return wqVar;
        }
        wq wqVar2 = new wq(this);
        this.c = wqVar2;
        return wqVar2;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.b();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (esf.b) {
            return super.getAutoSizeMaxTextSize();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (esf.b) {
            return super.getAutoSizeMinTextSize();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (esf.b) {
            return super.getAutoSizeStepGranularity();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return Math.round(dsVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (esf.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        ds dsVar = this.b;
        return dsVar != null ? dsVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (esf.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            return dsVar.i.a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return sci.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            return dx4Var.g();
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
        ds dsVar = this.b;
        if (dsVar == null || esf.b) {
            return;
        }
        dsVar.i.a();
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        ds dsVar = this.b;
        if (dsVar != null) {
            ns nsVar = dsVar.i;
            if (esf.b || !nsVar.f()) {
                return;
            }
            nsVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (esf.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (esf.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (esf.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.k(i);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(sci.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((xvh) getEmojiTextViewHelper().b.b).a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z) {
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.a.setAllCaps(z);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        dx4 dx4Var = this.a;
        if (dx4Var != null) {
            dx4Var.q(mode);
        }
    }

    @Override // c0f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.b;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override // c0f
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        ds dsVar = this.b;
        dsVar.m(mode);
        dsVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = esf.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            ns nsVar = dsVar.i;
            if (z || nsVar.f()) {
                return;
            }
            nsVar.g(f, i);
        }
    }
}
