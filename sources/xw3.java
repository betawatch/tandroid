// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class xw3 extends FrameLayout implements oxb {
    public boolean E;
    public final rxb a;
    public int b;
    public boolean c;
    public final ww3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final io y;

    public xw3(Context context, String str, boolean z, boolean z2, int i, rxb rxbVar) {
        super(context);
        this.h = -1;
        this.w = new fm(this);
        byte b = 1;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        ioVar.n(0.2f, 160L, f73.h);
        ioVar.w(bm.M(15.33f));
        ioVar.b = 5;
        this.e = i;
        ww3 ww3Var = new ww3(this, context, rxbVar, i, rxbVar, z2);
        this.d = ww3Var;
        ioVar.setCallback(ww3Var);
        ww3Var.setTextSize(1, 17.0f);
        xyb.D(ww3Var, vxb.B6, rxbVar);
        int i2 = vxb.A6;
        xyb.X(ww3Var, i2, rxbVar);
        ww3Var.setBackground(null);
        if (z) {
            ww3Var.setMaxLines(5);
            ww3Var.setSingleLine(false);
        } else {
            ww3Var.setMaxLines(1);
            ww3Var.setSingleLine(true);
        }
        ww3Var.setPadding(bm.M(21.0f), bm.M(15.0f), bm.M((i > 0 ? 42 : 0) + 21), bm.M(15.0f));
        ww3Var.setGravity((fi6.a0 ? 5 : 3) | 48);
        ww3Var.setInputType((z ? 131072 : 0) | 573441);
        ww3Var.setRawInputType((z ? 131072 : 0) | 573441);
        ww3Var.setHint(str);
        this.a = rxbVar;
        int u0 = vxb.u0(i2, rxbVar);
        this.b = u0;
        ww3Var.setCursorColor(u0);
        ww3Var.setCursorSize(bm.M(19.0f));
        ww3Var.setCursorWidth(1.5f);
        ww3Var.addTextChangedListener(new aj(this, i, z));
        ww3Var.setOnFocusChangeListener(new lw3(this, b));
        addView(ww3Var, x2f.e(-1, -1, 48));
        c();
    }

    public final void c() {
        int i;
        if (this.d == null) {
            return;
        }
        this.x = this.e - getText().length();
        this.y.t(((!TextUtils.isEmpty(getText()) || this.f) && (!this.n || (this.s && !this.r)) && ((i = this.h) == -1 || this.x <= i)) ? String.valueOf(this.x) : "", true, true);
    }

    public final void d(Runnable runnable) {
        ww3 ww3Var = this.d;
        ww3Var.setImeOptions(6);
        ww3Var.setOnEditorActionListener(new cz1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = my6.d0(wkc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(fi6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fi6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, vxb.h0);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z);
    }

    public void setShowLimitOnFocus(boolean z) {
        this.n = z;
    }

    public void setShowLimitWhenEmpty(boolean z) {
        this.f = z;
        if (z) {
            c();
        }
    }

    public void setShowLimitWhenNear(int i) {
        this.h = i;
        c();
    }

    public void setText(TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.c = true;
        CharSequence h0 = xa7.h0(tL_textWithEntities, false);
        ww3 ww3Var = this.d;
        ww3Var.setText(h0);
        ww3Var.setSelection(ww3Var.getText().length());
        this.c = false;
    }

    @Override // oxb
    public final void updateColors() {
        ww3 ww3Var = this.d;
        if (ww3Var != null) {
            try {
                int u0 = vxb.u0(vxb.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    ww3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        ww3 ww3Var = this.d;
        ww3Var.setText(charSequence);
        ww3Var.setSelection(ww3Var.getText().length());
        this.c = false;
    }
}
