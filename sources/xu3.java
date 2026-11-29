// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class xu3 extends FrameLayout implements tqb {
    public boolean E;
    public boolean a;
    public final uu3 b;
    public final wqb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final lm w;
    public int x;
    public final io y;

    /* JADX WARN: Multi-variable type inference failed */
    public xu3(Context context, rpa rpaVar, String str, boolean z, int i, wqb wqbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        Object[] objArr = 0;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, r53.h);
        ioVar.w(hm.L(15.33f));
        ioVar.b = 5;
        this.d = i;
        uu3 uu3Var = new uu3(this, context, rpaVar, wqbVar, z);
        this.b = uu3Var;
        gv3 editText = uu3Var.getEditText();
        editText.setDelegate(new nz6(this, editText, false, (byte) 23));
        uu3Var.setWillNotDraw(false);
        this.w = new lm(uu3Var);
        ioVar.setCallback(uu3Var);
        editText.setTextSize(1, 17.0f);
        asb.D(editText, brb.H6, wqbVar);
        int i2 = brb.G6;
        asb.X(editText, i2, wqbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), hm.L(0.0f), editText.getPaddingBottom());
        editText.setGravity((nd6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        asb.l(editText, 30, i2, wqbVar);
        this.c = wqbVar;
        editText.setCursorSize(hm.L(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new vu3(this, i, editText, z));
        editText.setOnFocusChangeListener(new wu3(this, objArr == true ? 1 : 0));
        addView(uu3Var, dve.e(-1, -1, 48));
        c();
    }

    public int a() {
        return wm.f();
    }

    public final void c() {
        int i;
        uu3 uu3Var = this.b;
        if (uu3Var == null || uu3Var.getEditText() == null) {
            return;
        }
        this.x = this.d - getText().length();
        this.y.t(((!TextUtils.isEmpty(getText()) || this.e) && (!this.h || this.n) && ((i = this.f) == -1 || this.x <= i)) ? String.valueOf(this.x) : "", true, true);
    }

    public CharSequence getText() {
        return this.b.getText();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(nd6.a0 ? 0.0f : hm.L(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (nd6.a0 ? hm.L(22.0f) : 0), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z);
    }

    public void setEmojiViewCacheType(int i) {
        this.b.setEmojiViewCacheType(i);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.h = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.e = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.f = i;
        c();
    }

    public void setText(CharSequence charSequence) {
        this.a = true;
        uu3 uu3Var = this.b;
        uu3Var.setText(charSequence);
        uu3Var.setSelection(uu3Var.getText().length());
        this.a = false;
    }

    @Override // tqb
    public final void updateColors() {
        uu3 uu3Var = this.b;
        if (uu3Var != null) {
            try {
                if (uu3Var.getEditText() != null) {
                    uu3Var.getEditText().setCursorColor(brb.v0(brb.G6, this.c));
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
