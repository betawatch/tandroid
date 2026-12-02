// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.inputmethod.InputMethodManager;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class xk9 extends fv3 implements xsb {
    public int A2;
    public final uk9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final uk9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public wn9 M2;
    public boolean N2;
    public final sk9 O2;
    public wk9 f2;
    public vk9 g2;
    public final atb h2;
    public int i2;
    public boolean j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public boolean n2;
    public boolean o2;
    public boolean p2;
    public boolean q2;
    public boolean r2;
    public j96 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final t42 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public xk9(Context context, atb atbVar) {
        super(context, atbVar);
        this.i2 = dgc.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new t42(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new uk9(this, (byte) 0);
        this.C2 = etb.G6;
        this.H2 = new uk9(this, (byte) 1);
        this.O2 = new sk9(this, (byte) 0);
        this.h2 = atbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        a38 a38Var = new a38((byte) 3);
        ql2 ql2Var = new ql2(this, (byte) 1);
        setCustomSelectionActionModeCallback(a38Var);
        setCustomInsertionActionModeCallback(ql2Var);
        setOnLongClickListener(new xs(this, (byte) 12));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new j(this, (byte) 21));
        addTextChangedListener(new tk9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override // fv3
    public final ndc B(String str) {
        return gr9.k(str);
    }

    public final void J() {
        Editable text = getText();
        if (text != null) {
            wn9[] wn9VarArr = (wn9[]) text.getSpans(0, text.length(), wn9.class);
            for (wn9 wn9Var : wn9VarArr) {
                wn9Var.d(text);
            }
            for (wn9 wn9Var2 : wn9VarArr) {
                wn9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void K() {
        an4 an4Var = this.Z0;
        if (an4Var != null) {
            try {
                an4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final wn9 L(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (wn9 wn9Var : (wn9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), wn9.class)) {
                int spanStart = text.getSpanStart(wn9Var);
                int spanEnd = text.getSpanEnd(wn9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - gl.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + gl.M(2.0f)) {
                        return wn9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void M() {
        int max = Math.max(0, getSelectionStart());
        int max2 = Math.max(0, getSelectionEnd());
        if (max > max2) {
            max2 = max;
            max = max2;
        }
        this.k2 = true;
        getText().replace(max, max2, "\n");
        this.k2 = false;
        setSelection(max + 1);
    }

    public final void N() {
        if (this.p2) {
            this.q2 = true;
            int M = gl.M(2.0f);
            CharSequence hint = getHint();
            if (length() != 0 || getWidth() <= 0 || TextUtils.isEmpty(hint)) {
                super.setGravity(17);
                setPadding(M, getPaddingTop(), M, getPaddingBottom());
            } else {
                int max = Math.max(0, Math.round(((getWidth() - (M << 1)) - getPaint().measureText(hint.toString())) / 2.0f));
                super.setGravity(51);
                setPadding(max + M, getPaddingTop(), M, getPaddingBottom());
            }
            this.q2 = false;
        }
    }

    public final void O() {
        wk9 wk9Var = this.f2;
        if (wk9Var != null) {
            wk9Var.e(this);
        }
        requestFocus();
        gl.F3(this);
    }

    public final void P() {
        K();
        if (isFocused()) {
            clearFocus();
        }
        O();
        K();
        post(new sk9(this, (byte) 1));
    }

    @Override // fv3, jo4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        gr9.o(text, i2, min, i, true, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        dv3 dv3Var = this.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // fv3, jo4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.r2 = false;
        }
        gr9.o(text, i2, min, i, false, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        dv3 dv3Var = this.U1;
        if (dv3Var != null) {
            dv3Var.p();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // fv3, jo4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return gr9.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        wk9 wk9Var;
        if (keyEvent.getKeyCode() != 61) {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode != 66 && keyCode != 160) || this.f2 == null || this.o2) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0) {
                boolean z = (keyEvent.getFlags() & 2) != 0;
                if (this.l2 && (z || keyEvent.isShiftPressed())) {
                    M();
                    return true;
                }
                this.f2.W(this);
            }
        } else if (keyEvent.getAction() == 0 && (wk9Var = this.f2) != null) {
            wk9Var.Y(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public atb getResourcesProvider() {
        return this.h2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        J();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, jv3, android.view.View
    public final void onDetachedFromWindow() {
        gl.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (wn9 wn9Var : (wn9[]) text.getSpans(0, text.length(), wn9.class)) {
                ap9 ap9Var = wn9Var.b;
                if (ap9Var != null && wn9Var.c == this) {
                    ap9Var.h = null;
                    ap9Var.a.a.h(this);
                    wn9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // fv3, org.telegram.ui.Components.EditTextBoldCursor, jv3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        j96 j96Var = null;
        if (layout == null) {
            this.s2 = null;
            this.u2 = null;
            this.v2 = -1;
        } else {
            CharSequence text = layout.getText();
            if (this.w2 || layout != this.u2 || text.length() != this.v2) {
                this.w2 = false;
                this.u2 = layout;
                this.v2 = text.length();
                this.s2 = null;
                if (text instanceof Spanned) {
                    Spanned spanned = (Spanned) text;
                    xrb[] xrbVarArr = (xrb[]) spanned.getSpans(0, spanned.length(), xrb.class);
                    int length = xrbVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        xrb xrbVar = xrbVarArr[i2];
                        int i3 = xrbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(xrbVar);
                            int spanEnd = spanned.getSpanEnd(xrbVar);
                            j96Var = j96Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (j96Var == null) {
                                    j96 j96Var2 = new j96(true);
                                    j96Var2.n = false;
                                    j96Var = j96Var2;
                                }
                                j96Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -gl.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? gl.M(2.0f) : 0;
                                if (M != 0) {
                                    i = gl.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                j96Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, j96Var);
                            }
                        }
                        i2++;
                        j96Var = j96Var;
                    }
                    if (j96Var != null) {
                        j96Var.n = true;
                    }
                    this.s2 = j96Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(j96.c());
            }
            this.t2.setColor(etb.v0(etb.K6, this.h2) & 872415231);
            canvas.save();
            canvas.translate(getPaddingLeft(), this.P);
            canvas.drawPath(this.s2, this.t2);
            canvas.restore();
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 67 && this.f2 != null) {
            this.z2 = SystemClock.uptimeMillis();
            if (length() == 0) {
                this.f2.I();
                return true;
            }
            if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.H(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // jv3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        wk9 wk9Var = this.f2;
        if (wk9Var != null) {
            wk9Var.u(this, i, i2);
        }
    }

    @Override // jv3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        N();
    }

    @Override // fv3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        wk9 wk9Var;
        wk9 wk9Var2;
        if (i == 16908319 && (wk9Var2 = this.f2) != null && wk9Var2.h()) {
            return true;
        }
        if (i == 16908322 && (wk9Var = this.f2) != null && wk9Var.z(this)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f2 != null && isEnabled() && isFocusable()) {
            this.f2.e(this);
        }
        if (!this.n2) {
            int action = motionEvent.getAction();
            so6 so6Var = null;
            sk9 sk9Var = this.O2;
            int i = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                wn9 L = L(motionEvent.getX(), motionEvent.getY());
                this.M2 = L;
                if (L != null && this.g2 != null) {
                    this.N2 = false;
                    L.b().a.n(true);
                    gl.r(sk9Var);
                    gl.e3(sk9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                wn9 wn9Var = this.M2;
                if (wn9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && L(motionEvent.getX(), motionEvent.getY()) == wn9Var;
                    if (!z2 || z) {
                        wn9Var.b().a.n(false);
                        gl.r(sk9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((hm9) this.g2).a(this, wn9Var, false);
                        }
                        this.N2 = false;
                    }
                    return true;
                }
                if (motionEvent.getAction() == 1) {
                    if (this.L2 == 0) {
                        this.L2 = ViewConfiguration.get(getContext()).getScaledTouchSlop();
                    }
                    float x = motionEvent.getX() - this.I2;
                    float y = motionEvent.getY() - this.J2;
                    float f = (y * y) + (x * x);
                    int i2 = this.L2;
                    if (f <= i2 * i2 && motionEvent.getEventTime() - this.K2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - gl.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + gl.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                so6[] so6VarArr = (so6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), so6.class);
                                int length = so6VarArr.length;
                                while (true) {
                                    if (i >= length) {
                                        break;
                                    }
                                    so6 so6Var2 = so6VarArr[i];
                                    int spanStart = text.getSpanStart(so6Var2);
                                    int spanEnd = text.getSpanEnd(so6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - gl.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + gl.M(2.0f)) {
                                            so6Var = so6Var2;
                                            break;
                                        }
                                    }
                                    i++;
                                }
                            }
                        }
                        if (so6Var != null) {
                            w82.o0(getContext(), so6Var.a, new z55(this, so6Var, (byte) 27), this.h2);
                            return true;
                        }
                    }
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setAccentHint(boolean z) {
        if (this.m2 == z) {
            return;
        }
        this.m2 = z;
        this.E2 = true;
        updateColors();
    }

    public void setAllowNewlines(boolean z) {
        this.o2 = z;
    }

    public void setAutoBold(boolean z) {
        this.r2 = z;
    }

    public void setBlock(TL_iv.PageBlock pageBlock) {
        this.y2 = pageBlock;
    }

    public void setCenterEmptyHint(boolean z) {
        if (this.p2 == z) {
            return;
        }
        this.p2 = z;
        if (z) {
            N();
        } else {
            int M = gl.M(2.0f);
            setPadding(M, getPaddingTop(), M, getPaddingBottom());
        }
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (!this.q2) {
            this.p2 = false;
        }
        super.setGravity(i);
    }

    public void setInlineButtonClickListener(vk9 vk9Var) {
        this.g2 = vk9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        J();
    }

    @Override // android.widget.TextView
    public void setInputType(int i) {
        InputMethodManager inputMethodManager;
        if (getInputType() == i) {
            this.A2 = -1;
            return;
        }
        if (isFocused() && SystemClock.uptimeMillis() - this.z2 < 500) {
            if (this.A2 < 0) {
                postDelayed(this.B2, 500L);
            }
            this.A2 = i;
        } else {
            this.A2 = -1;
            super.setInputType(i);
            if (!isFocused() || (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) == null) {
                return;
            }
            inputMethodManager.restartInput(this);
        }
    }

    public void setListener(wk9 wk9Var) {
        this.f2 = wk9Var;
    }

    public void setLocked(boolean z) {
        t42 t42Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            t42Var = this.x2;
            if (i >= length) {
                z2 = false;
                break;
            } else {
                if (filters[i] == t42Var) {
                    z2 = true;
                    break;
                }
                i++;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = t42Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.l2 = z;
    }

    @Override // jv3, android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        if (this.F2) {
            return;
        }
        this.D2 = true;
    }

    public void setTextColorKey(int i) {
        this.C2 = i;
        this.D2 = false;
        updateColors();
    }

    public void setTextSilently(CharSequence charSequence) {
        this.j2 = true;
        setText(charSequence);
        J();
        setSelection(length());
        this.j2 = false;
    }

    @Override // xsb
    public final void updateColors() {
        int v0;
        this.F2 = true;
        try {
            boolean z = this.D2;
            atb atbVar = this.h2;
            if (!z && getCurrentTextColor() != (v0 = etb.v0(this.C2, atbVar))) {
                setTextColor(v0);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                this.G2 = this.m2 ? etb.p1(0.5f, etb.v0(etb.Fi, atbVar)) : etb.v0(etb.H6, atbVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int v02 = etb.v0(etb.Xc, atbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != v02) {
                setLinkTextColor(v02);
            }
            setCursorColor(etb.v0(etb.G6, atbVar));
            setHandlesColor(etb.v0(etb.l6, atbVar));
            boolean f1 = etb.f1();
            uk9 uk9Var = this.H2;
            if (f1) {
                removeCallbacks(uk9Var);
                postDelayed(uk9Var, 100L);
            } else {
                removeCallbacks(uk9Var);
                J();
            }
        } catch (Throwable th) {
            this.F2 = false;
            throw th;
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
