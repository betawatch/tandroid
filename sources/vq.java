// default package

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vq extends EditText implements ov7, h0f {
    public final jv4 a;
    public final ds b;
    public final vr c;
    public final aue d;
    public final yg2 e;
    public uq f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        f0f.a(context);
        bye.a(getContext(), this);
        jv4 jv4Var = new jv4(this);
        this.a = jv4Var;
        jv4Var.h(attributeSet, R.attr.editTextStyle);
        ds dsVar = new ds(this);
        this.b = dsVar;
        dsVar.f(attributeSet, R.attr.editTextStyle);
        dsVar.b();
        vr vrVar = new vr();
        vrVar.a = this;
        this.c = vrVar;
        this.d = new aue();
        yg2 yg2Var = new yg2(this);
        this.e = yg2Var;
        yg2Var.K(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener v = yg2Var.v(keyListener);
        if (v != keyListener) {
            super.setKeyListener(v);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private uq getSuperCaller() {
        uq uqVar = this.f;
        if (uqVar != null) {
            return uqVar;
        }
        uq uqVar2 = new uq(this);
        this.f = uqVar2;
        return uqVar2;
    }

    @Override // ov7
    public final mv2 a(mv2 mv2Var) {
        this.d.getClass();
        return aue.a(this, mv2Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.b();
        }
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return zdi.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            return jv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            return jv4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.b.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.b.e();
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : getEditableText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        vr vrVar;
        if (Build.VERSION.SDK_INT >= 28 || (vrVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = vrVar.b;
        return textClassifier == null ? ur.a(vrVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        ds.h(editorInfo, onCreateInputConnection, this);
        d0h.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = eqf.g(this)) != null) {
            nv3.b(editorInfo, g);
            onCreateInputConnection = b1i.a(onCreateInputConnection, editorInfo, new ix4((Object) this, (byte) 17));
        }
        return this.e.M(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && eqf.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                z = er.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        iv2 iv2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || eqf.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                iv2Var = new hv2(primaryClip, 1);
            } else {
                jv2 jv2Var = new jv2();
                jv2Var.b = primaryClip;
                jv2Var.c = (byte) 1;
                iv2Var = jv2Var;
            }
            iv2Var.d(i == 16908322 ? 0 : 1);
            eqf.j(this, iv2Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        ds dsVar = this.b;
        if (dsVar != null) {
            dsVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(zdi.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.e0(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.v(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.q(mode);
        }
    }

    @Override // h0f
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        ds dsVar = this.b;
        dsVar.l(colorStateList);
        dsVar.b();
    }

    @Override // h0f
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
    public void setTextClassifier(TextClassifier textClassifier) {
        vr vrVar;
        if (Build.VERSION.SDK_INT >= 28 || (vrVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            vrVar.b = textClassifier;
        }
    }
}
