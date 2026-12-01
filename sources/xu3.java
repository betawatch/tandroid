// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class xu3 extends FrameLayout implements vsb {
    public boolean E;
    public boolean a;
    public final uu3 b;
    public final ysb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final kl w;
    public int x;
    public final gn y;

    public xu3(Context context, vra vraVar, String str, boolean z, int i, ysb ysbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, q53.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.d = i;
        uu3 uu3Var = new uu3(this, context, vraVar, ysbVar, z);
        this.b = uu3Var;
        gv3 editText = uu3Var.getEditText();
        editText.setDelegate(new u07(this, editText, (byte) 23));
        uu3Var.setWillNotDraw(false);
        this.w = new kl(uu3Var);
        gnVar.setCallback(uu3Var);
        editText.setTextSize(1, 17.0f);
        aub.D(editText, ctb.H6, ysbVar);
        int i2 = ctb.G6;
        aub.X(editText, i2, ysbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), gl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ve6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        aub.l(editText, 30, i2, ysbVar);
        this.c = ysbVar;
        editText.setCursorSize(gl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new vu3(this, i, editText, z));
        editText.setOnFocusChangeListener(new wu3(this, b));
        addView(uu3Var, uxe.e(-1, -1, 48));
        c();
    }

    public int a() {
        return vl.f();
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
            canvas.drawLine(ve6.a0 ? 0.0f : gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ve6.a0 ? gl.M(22.0f) : 0), getMeasuredHeight() - 1, ctb.j0);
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

    @Override // vsb
    public final void updateColors() {
        uu3 uu3Var = this.b;
        if (uu3Var != null) {
            try {
                if (uu3Var.getEditText() != null) {
                    uu3Var.getEditText().setCursorColor(ctb.v0(ctb.G6, this.c));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
