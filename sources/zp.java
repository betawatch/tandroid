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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zp extends EditText implements ty7, t0c {
    public final yx4 a;
    public final hr b;
    public final zq c;
    public final nub d;
    public final e27 e;
    public yp f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.editTextStyle);
        r0c.a(context);
        wyb.a(getContext(), this);
        yx4 yx4Var = new yx4(this);
        this.a = yx4Var;
        yx4Var.h(attributeSet, R.attr.editTextStyle);
        hr hrVar = new hr(this);
        this.b = hrVar;
        hrVar.f(attributeSet, R.attr.editTextStyle);
        hrVar.b();
        zq zqVar = new zq();
        zqVar.a = this;
        this.c = zqVar;
        this.d = new nub();
        e27 e27Var = new e27(this, (byte) 4);
        this.e = e27Var;
        e27Var.E(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean isFocusable = isFocusable();
        boolean isClickable = isClickable();
        boolean isLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener B = e27Var.B(keyListener);
        if (B != keyListener) {
            super.setKeyListener(B);
            setRawInputType(inputType);
            setFocusable(isFocusable);
            setClickable(isClickable);
            setLongClickable(isLongClickable);
        }
    }

    private yp getSuperCaller() {
        yp ypVar = this.f;
        if (ypVar != null) {
            return ypVar;
        }
        yp ypVar2 = new yp(this);
        this.f = ypVar2;
        return ypVar2;
    }

    @Override // ty7
    public final dy2 a(dy2 dy2Var) {
        this.d.getClass();
        return nub.a(this, dy2Var);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.b();
        }
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return w8f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            return yx4Var.g();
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
        zq zqVar;
        if (Build.VERSION.SDK_INT >= 28 || (zqVar = this.c) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = zqVar.b;
        return textClassifier == null ? yq.a(zqVar.a) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.b.getClass();
        hr.h(editorInfo, onCreateInputConnection, this);
        ozd.a(editorInfo, onCreateInputConnection, this);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = gpc.g(this)) != null) {
            cx3.b(editorInfo, g);
            onCreateInputConnection = jye.a(onCreateInputConnection, editorInfo, new d45((Object) this, (byte) 12));
        }
        return this.e.F(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && gpc.g(this) != null) {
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
                z = iq.a(dragEvent, this, activity);
            }
        }
        if (z) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        zx2 zx2Var;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || gpc.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            if (i2 >= 31) {
                zx2Var = new yx2(primaryClip, 1);
            } else {
                ay2 ay2Var = new ay2();
                ay2Var.b = primaryClip;
                ay2Var.c = (byte) 1;
                zx2Var = ay2Var;
            }
            zx2Var.d(i == 16908322 ? 0 : 1);
            gpc.j(this, zx2Var.build());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.j(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(w8f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.e.Q(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.B(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        yx4 yx4Var = this.a;
        if (yx4Var != null) {
            yx4Var.q(mode);
        }
    }

    @Override // t0c
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        hr hrVar = this.b;
        hrVar.l(colorStateList);
        hrVar.b();
    }

    @Override // t0c
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        hr hrVar = this.b;
        hrVar.m(mode);
        hrVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        hr hrVar = this.b;
        if (hrVar != null) {
            hrVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        zq zqVar;
        if (Build.VERSION.SDK_INT >= 28 || (zqVar = this.c) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            zqVar.b = textClassifier;
        }
    }
}
