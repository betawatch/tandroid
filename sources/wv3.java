// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class wv3 extends FrameLayout implements kvb {
    public boolean E;
    public boolean a;
    public final tv3 b;
    public final nvb c;
    public final int d;
    public boolean e;
    public int f;
    public boolean h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final yl w;
    public int x;
    public final zn y;

    public wv3(Context context, kua kuaVar, String str, boolean z, int i, nvb nvbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        byte b = 0;
        zn znVar = new zn(false, true, true);
        this.y = znVar;
        znVar.n(0.2f, 160L, n63.h);
        znVar.w(ul.M(15.33f));
        znVar.b = 5;
        this.d = i;
        tv3 tv3Var = new tv3(this, context, kuaVar, nvbVar, z);
        this.b = tv3Var;
        fw3 editText = tv3Var.getEditText();
        editText.setDelegate(new e27(this, editText, (byte) 22));
        tv3Var.setWillNotDraw(false);
        this.w = new yl(tv3Var);
        znVar.setCallback(tv3Var);
        editText.setTextSize(1, 17.0f);
        qwb.D(editText, svb.H6, nvbVar);
        int i2 = svb.G6;
        qwb.X(editText, i2, nvbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), ul.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((fg6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        qwb.l(editText, 30, i2, nvbVar);
        this.c = nvbVar;
        editText.setCursorSize(ul.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new uv3(this, i, editText, z));
        editText.setOnFocusChangeListener(new vv3(this, b));
        addView(tv3Var, n0f.e(-1, -1, 48));
        c();
    }

    public int a() {
        return jm.f();
    }

    public final void c() {
        int i;
        tv3 tv3Var = this.b;
        if (tv3Var == null || tv3Var.getEditText() == null) {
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
            canvas.drawLine(fg6.a0 ? 0.0f : ul.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fg6.a0 ? ul.M(22.0f) : 0), getMeasuredHeight() - 1, svb.j0);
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
        tv3 tv3Var = this.b;
        tv3Var.setText(charSequence);
        tv3Var.setSelection(tv3Var.getText().length());
        this.a = false;
    }

    @Override // kvb
    public final void updateColors() {
        tv3 tv3Var = this.b;
        if (tv3Var != null) {
            try {
                if (tv3Var.getEditText() != null) {
                    tv3Var.getEditText().setCursorColor(svb.w0(svb.G6, this.c));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
