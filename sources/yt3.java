// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class yt3 extends FrameLayout implements hqb {
    public boolean E;
    public boolean a;
    public final vt3 b;
    public final kqb c;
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

    /* JADX WARN: Multi-variable type inference failed */
    public yt3(Context context, jpa jpaVar, String str, boolean z, int i, kqb kqbVar) {
        super(context);
        this.f = -1;
        this.r = true;
        Object[] objArr = 0;
        gn gnVar = new gn(false, true, true);
        this.y = gnVar;
        gnVar.n(0.2f, 160L, t43.h);
        gnVar.w(gl.M(15.33f));
        gnVar.b = 5;
        this.d = i;
        vt3 vt3Var = new vt3(this, context, jpaVar, kqbVar, z);
        this.b = vt3Var;
        hu3 editText = vt3Var.getEditText();
        editText.setDelegate(new th2(this, editText, false, (byte) 24));
        vt3Var.setWillNotDraw(false);
        this.w = new kl(vt3Var);
        gnVar.setCallback(vt3Var);
        editText.setTextSize(1, 17.0f);
        nrb.D(editText, pqb.H6, kqbVar);
        int i2 = pqb.G6;
        nrb.X(editText, i2, kqbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), gl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((sc6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        nrb.l(editText, 30, i2, kqbVar);
        this.c = kqbVar;
        editText.setCursorSize(gl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new wt3(this, i, editText, z));
        editText.setOnFocusChangeListener(new xt3(this, objArr == true ? 1 : 0));
        addView(vt3Var, que.e(-1, -1, 48));
        c();
    }

    public int a() {
        return vl.f();
    }

    public final void c() {
        int i;
        vt3 vt3Var = this.b;
        if (vt3Var == null || vt3Var.getEditText() == null) {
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
            canvas.drawLine(sc6.a0 ? 0.0f : gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (sc6.a0 ? gl.M(22.0f) : 0), getMeasuredHeight() - 1, pqb.j0);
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
        vt3 vt3Var = this.b;
        vt3Var.setText(charSequence);
        vt3Var.setSelection(vt3Var.getText().length());
        this.a = false;
    }

    @Override // hqb
    public final void updateColors() {
        vt3 vt3Var = this.b;
        if (vt3Var != null) {
            try {
                if (vt3Var.getEditText() != null) {
                    vt3Var.getEditText().setCursorColor(pqb.v0(pqb.G6, this.c));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
