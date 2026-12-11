// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class yv3 extends FrameLayout implements bwb {
    public boolean E;
    public boolean a;
    public final vv3 b;
    public final ewb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final em w;
    public int x;
    public final ho y;

    public yv3(Context context, bva bvaVar, String str, boolean z, int i, ewb ewbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        ho hoVar = new ho(false, true, true);
        this.y = hoVar;
        hoVar.n(0.2f, 160L, r63.h);
        hoVar.w(am.M(15.33f));
        hoVar.b = 5;
        this.d = i;
        vv3 vv3Var = new vv3(this, context, bvaVar, ewbVar, z);
        this.b = vv3Var;
        hw3 editText = vv3Var.getEditText();
        editText.setDelegate(new w27(this, editText, (byte) 22));
        vv3Var.setWillNotDraw(false);
        this.w = new em(vv3Var);
        hoVar.setCallback(vv3Var);
        editText.setTextSize(1, 17.0f);
        hxb.D(editText, jwb.H6, ewbVar);
        int i2 = jwb.G6;
        hxb.X(editText, i2, ewbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), am.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((jh6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        hxb.l(editText, 30, i2, ewbVar);
        this.c = ewbVar;
        editText.setCursorSize(am.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new wv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new xv3(this, b));
        addView(vv3Var, b1f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return pm.f();
    }

    public final void c() {
        int i;
        vv3 vv3Var = this.b;
        if (vv3Var == null || vv3Var.getEditText() == null) {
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
            canvas.drawLine(jh6.a0 ? 0.0f : am.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (jh6.a0 ? am.M(22.0f) : 0), getMeasuredHeight() - 1, jwb.j0);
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
        vv3 vv3Var = this.b;
        vv3Var.setText(charSequence);
        vv3Var.setSelection(vv3Var.getText().length());
        this.a = false;
    }

    @Override // bwb
    public final void updateColors() {
        vv3 vv3Var = this.b;
        if (vv3Var != null) {
            try {
                if (vv3Var.getEditText() != null) {
                    vv3Var.getEditText().setCursorColor(jwb.w0(jwb.G6, this.c));
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
