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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class wp extends AutoCompleteTextView implements gre {
    public static final int[] d = {R.attr.popupBackground};
    public final tz4 a;
    public final bs b;
    public final gj2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        ere.a(context);
        bpe.a(getContext(), this);
        cc7 L = cc7.L(getContext(), attributeSet, d, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) L.c).hasValue(0)) {
            setDropDownBackgroundDrawable(L.z(0));
        }
        L.Q();
        tz4 tz4Var = new tz4(this);
        this.a = tz4Var;
        tz4Var.h(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        bs bsVar = new bs(this);
        this.b = bsVar;
        bsVar.f(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        bsVar.b();
        gj2 gj2Var = new gj2(this);
        this.c = gj2Var;
        gj2Var.S(attributeSet, org.telegram.messenger.beta.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = super.isFocusable();
        boolean isClickable = super.isClickable();
        boolean isLongClickable = super.isLongClickable();
        int inputType = super.getInputType();
        KeyListener O = gj2Var.O(keyListener);
        if (O != keyListener) {
            super.setKeyListener(O);
            super.setRawInputType(inputType);
            super.setFocusable(isFocusable);
            super.setClickable(isClickable);
            super.setLongClickable(isLongClickable);
        }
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        vsg.a(editorInfo, onCreateInputConnection, this);
        return this.c.W(onCreateInputConnection, editorInfo);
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
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        bs bsVar = this.b;
        if (bsVar != null) {
            bsVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w3i.e(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(wsg.a(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.c.j0(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.c.O(keyListener));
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
}
