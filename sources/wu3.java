// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public abstract class wu3 extends FrameLayout implements xsb {
    public boolean E;
    public boolean a;
    public final tu3 b;
    public final atb c;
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

    public wu3(Context context, wra wraVar, String str, boolean z, int i, atb atbVar) {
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
        tu3 tu3Var = new tu3(this, context, wraVar, atbVar, z);
        this.b = tu3Var;
        fv3 editText = tu3Var.getEditText();
        editText.setDelegate(new t07(this, editText, (byte) 23));
        tu3Var.setWillNotDraw(false);
        this.w = new kl(tu3Var);
        gnVar.setCallback(tu3Var);
        editText.setTextSize(1, 17.0f);
        cub.D(editText, etb.H6, atbVar);
        int i2 = etb.G6;
        cub.X(editText, i2, atbVar);
        editText.setBackground(null);
        if (z) {
            editText.setMaxLines(5);
            editText.setSingleLine(false);
        } else {
            editText.setMaxLines(1);
            editText.setSingleLine(true);
        }
        editText.setPadding(editText.getPaddingLeft(), editText.getPaddingTop(), gl.M(0.0f), editText.getPaddingBottom());
        editText.setGravity((ue6.a0 ? 5 : 3) | 48);
        editText.setInputType((z ? 131072 : 0) | 573441);
        editText.setRawInputType(573441);
        editText.setHint(str);
        cub.l(editText, 30, i2, atbVar);
        this.c = atbVar;
        editText.setCursorSize(gl.M(19.0f));
        editText.setCursorWidth(1.5f);
        editText.addTextChangedListener(new uu3(this, i, editText, z));
        editText.setOnFocusChangeListener(new vu3(this, b));
        addView(tu3Var, vxe.e(-1, -1, 48));
        c();
    }

    public int a() {
        return vl.f();
    }

    public final void c() {
        int i;
        tu3 tu3Var = this.b;
        if (tu3Var == null || tu3Var.getEditText() == null) {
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
            canvas.drawLine(ue6.a0 ? 0.0f : gl.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ue6.a0 ? gl.M(22.0f) : 0), getMeasuredHeight() - 1, etb.j0);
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
        tu3 tu3Var = this.b;
        tu3Var.setText(charSequence);
        tu3Var.setSelection(tu3Var.getText().length());
        this.a = false;
    }

    @Override // xsb
    public final void updateColors() {
        tu3 tu3Var = this.b;
        if (tu3Var != null) {
            try {
                if (tu3Var.getEditText() != null) {
                    tu3Var.getEditText().setCursorColor(etb.v0(etb.G6, this.c));
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }
}
