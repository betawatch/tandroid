// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class zw3 extends FrameLayout implements vxb {
    public boolean E;
    public final yxb a;
    public int b;
    public boolean c;
    public final yw3 d;
    public final int e;
    public boolean f;
    public int h;
    public boolean n;
    public boolean r;
    public boolean s;
    public final fm w;
    public int x;
    public final io y;

    public zw3(Context context, String str, boolean z, boolean z2, int i, yxb yxbVar) {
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
        yw3 yw3Var = new yw3(this, context, yxbVar, i, yxbVar, z2);
        this.d = yw3Var;
        ioVar.setCallback(yw3Var);
        yw3Var.setTextSize(1, 17.0f);
        ezb.D(yw3Var, cyb.B6, yxbVar);
        int i2 = cyb.A6;
        ezb.X(yw3Var, i2, yxbVar);
        yw3Var.setBackground(null);
        if (z) {
            yw3Var.setMaxLines(5);
            yw3Var.setSingleLine(false);
        } else {
            yw3Var.setMaxLines(1);
            yw3Var.setSingleLine(true);
        }
        yw3Var.setPadding(bm.M(21.0f), bm.M(15.0f), bm.M((i > 0 ? 42 : 0) + 21), bm.M(15.0f));
        yw3Var.setGravity((hi6.a0 ? 5 : 3) | 48);
        yw3Var.setInputType((z ? 131072 : 0) | 573441);
        yw3Var.setRawInputType((z ? 131072 : 0) | 573441);
        yw3Var.setHint(str);
        this.a = yxbVar;
        int u0 = cyb.u0(i2, yxbVar);
        this.b = u0;
        yw3Var.setCursorColor(u0);
        yw3Var.setCursorSize(bm.M(19.0f));
        yw3Var.setCursorWidth(1.5f);
        yw3Var.addTextChangedListener(new aj(this, i, z));
        yw3Var.setOnFocusChangeListener(new nw3(this, b));
        addView(yw3Var, h3f.e(-1, -1, 48));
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
        yw3 yw3Var = this.d;
        yw3Var.setImeOptions(6);
        yw3Var.setOnEditorActionListener(new cz1(runnable, (byte) 2));
    }

    public CharSequence getText() {
        return this.d.getText();
    }

    public TLRPC.TL_textWithEntities getTextWithEntities() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence[] charSequenceArr = {getText()};
        tL_textWithEntities.entities = py6.d0(dlc.t0).Y(charSequenceArr, true, true);
        tL_textWithEntities.text = charSequenceArr[0].toString();
        return tL_textWithEntities;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.E) {
            canvas.drawLine(hi6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (hi6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight() - 1, cyb.h0);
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
        CharSequence h0 = ab7.h0(tL_textWithEntities, false);
        yw3 yw3Var = this.d;
        yw3Var.setText(h0);
        yw3Var.setSelection(yw3Var.getText().length());
        this.c = false;
    }

    @Override // vxb
    public final void updateColors() {
        yw3 yw3Var = this.d;
        if (yw3Var != null) {
            try {
                int u0 = cyb.u0(cyb.A6, this.a);
                if (u0 != this.b) {
                    this.b = u0;
                    yw3Var.setCursorColor(u0);
                }
            } catch (Exception e) {
                bg4.g(e, true);
            }
        }
    }

    public void a(boolean z) {
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(Editable editable) {
    }

    public void setText(CharSequence charSequence) {
        this.c = true;
        yw3 yw3Var = this.d;
        yw3Var.setText(charSequence);
        yw3Var.setSelection(yw3Var.getText().length());
        this.c = false;
    }
}
