// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zo extends CheckedTextView implements yyb {
    public final ap a;
    public final jx4 b;
    public final br c;
    public up d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0083 A[Catch: all -> 0x00a9, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0091 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:3:0x004c, B:5:0x0053, B:8:0x0059, B:9:0x007c, B:11:0x0083, B:12:0x008a, B:14:0x0091, B:21:0x0065, B:23:0x006b, B:25:0x0071), top: B:2:0x004c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        int resourceId;
        int resourceId2;
        wyb.a(context);
        zwb.a(getContext(), this);
        br brVar = new br(this);
        this.c = brVar;
        brVar.f(attributeSet, R.attr.checkedTextViewStyle);
        brVar.b();
        jx4 jx4Var = new jx4(this);
        this.b = jx4Var;
        jx4Var.h(attributeSet, R.attr.checkedTextViewStyle);
        this.a = new ap(this);
        Context context2 = getContext();
        int[] iArr = g79.l;
        ys9 v = ys9.v(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) v.c;
        knc.k(this, getContext(), iArr, attributeSet, (TypedArray) v.c, R.attr.checkedTextViewStyle);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(wxd.a(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
                if (typedArray.hasValue(2)) {
                    setCheckMarkTintList(v.n(2));
                }
                if (typedArray.hasValue(3)) {
                    setCheckMarkTintMode(dt3.b(typedArray.getInt(3, -1), null));
                }
                v.y();
                getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
            }
            if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(wxd.a(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
            }
            if (typedArray.hasValue(3)) {
            }
            v.y();
            getEmojiTextViewHelper().a(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            v.y();
            throw th;
        }
    }

    private up getEmojiTextViewHelper() {
        up upVar = this.d;
        if (upVar != null) {
            return upVar;
        }
        up upVar2 = new up(this);
        this.d = upVar2;
        return upVar2;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.b();
        }
        ap apVar = this.a;
        if (apVar != null) {
            apVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y6f.d(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            return jx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            return jx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        ap apVar = this.a;
        if (apVar != null) {
            return (ColorStateList) apVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        ap apVar = this.a;
        if (apVar != null) {
            return (PorterDuff.Mode) apVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        vxd.a(editorInfo, onCreateInputConnection, this);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.j(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        ap apVar = this.a;
        if (apVar != null) {
            if (apVar.e) {
                apVar.e = false;
            } else {
                apVar.e = true;
                apVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        br brVar = this.c;
        if (brVar != null) {
            brVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y6f.e(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jx4 jx4Var = this.b;
        if (jx4Var != null) {
            jx4Var.q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        ap apVar = this.a;
        if (apVar != null) {
            apVar.a = colorStateList;
            apVar.c = true;
            apVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        ap apVar = this.a;
        if (apVar != null) {
            apVar.b = mode;
            apVar.d = true;
            apVar.b();
        }
    }

    @Override // yyb
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        br brVar = this.c;
        brVar.l(colorStateList);
        brVar.b();
    }

    @Override // yyb
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        br brVar = this.c;
        brVar.m(mode);
        brVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        br brVar = this.c;
        if (brVar != null) {
            brVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(wxd.a(getContext(), i));
    }
}
