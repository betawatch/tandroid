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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class wo extends AutoCompleteTextView implements xyb {
    public static final int[] d = {R.attr.popupBackground};
    public final ix4 a;
    public final br b;
    public final m17 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        vyb.a(context);
        ywb.a(getContext(), this);
        xs9 v = xs9.v(getContext(), attributeSet, d, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) v.c).hasValue(0)) {
            setDropDownBackgroundDrawable(v.o(0));
        }
        v.y();
        ix4 ix4Var = new ix4(this);
        this.a = ix4Var;
        ix4Var.h(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        br brVar = new br(this);
        this.b = brVar;
        brVar.f(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        brVar.b();
        m17 m17Var = new m17(this, (byte) 4);
        this.c = m17Var;
        m17Var.G(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener F = m17Var.F(keyListener);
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
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.b();
        }
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return x6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            return ix4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            return ix4Var.g();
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
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.b;
        if (brVar != null) {
            brVar.b();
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
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        ix4 ix4Var = this.a;
        if (ix4Var != null) {
            ix4Var.q(mode);
        }
    }

    @Override // xyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.b;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override // xyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.b;
        brVar.m(mode);
        brVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        br brVar = this.b;
        if (brVar != null) {
            brVar.g(context, i);
        }
    }
}
