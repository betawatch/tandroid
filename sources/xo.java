// default package

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public class xo extends AutoCompleteTextView implements xyb {
    public static final int[] d = {R.attr.popupBackground};
    public final kx4 a;
    public final cr b;
    public final o17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        vyb.a(context);
        ywb.a(getContext(), this);
        ys9 v = ys9.v(getContext(), attributeSet, d, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) v.c).hasValue(0)) {
            setDropDownBackgroundDrawable(v.o(0));
        }
        v.y();
        kx4 kx4Var = new kx4(this);
        this.a = kx4Var;
        kx4Var.h(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        cr crVar = new cr(this);
        this.b = crVar;
        crVar.f(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        crVar.b();
        o17 o17Var = new o17(this, (byte) 4);
        this.c = o17Var;
        o17Var.G(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener F = o17Var.F(keyListener);
        if (F != keyListener) {
            super.setKeyListener(F);
            super.setRawInputType(inputType);
            super.setFocusable(isFocusable);
            super.setClickable(isClickable);
            super.setLongClickable(isLongClickable);
        }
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        uxd.a(editorInfo, onCreateInputConnection, this);
        return this.c.H(onCreateInputConnection, editorInfo);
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
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        cr crVar = this.b;
        if (crVar != null) {
            crVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(x6f.e(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(vxd.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.R(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.F(keyListener));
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
}
