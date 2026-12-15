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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class yo9 extends xw3 implements vxb {
    public int A2;
    public final vo9 B2;
    public int C2;
    public boolean D2;
    public boolean E2;
    public boolean F2;
    public int G2;
    public final vo9 H2;
    public float I2;
    public float J2;
    public long K2;
    public int L2;
    public xr9 M2;
    public boolean N2;
    public final so9 O2;
    public xo9 f2;
    public wo9 g2;
    public final yxb h2;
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
    public vc6 s2;
    public Paint t2;
    public Layout u2;
    public int v2;
    public boolean w2;
    public final l52 x2;
    public TL_iv.PageBlock y2;
    public long z2;

    public yo9(Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.i2 = dlc.t0;
        this.v2 = -1;
        this.w2 = true;
        this.x2 = new l52(this, (byte) 1);
        this.A2 = -1;
        this.B2 = new vo9(this, (byte) 0);
        this.C2 = cyb.A6;
        this.H2 = new vo9(this, (byte) 1);
        this.O2 = new so9(this, (byte) 0);
        this.h2 = yxbVar;
        this.d2 = true;
        setBackground(null);
        setCursorWidth(1.5f);
        setGravity(8388659);
        setInputType(getInputType() | 147456);
        setImeOptions(5);
        f78 f78Var = new f78((byte) 3);
        ym2 ym2Var = new ym2(this, (byte) 1);
        setCustomSelectionActionModeCallback(f78Var);
        setCustomInsertionActionModeCallback(ym2Var);
        setOnLongClickListener(new yt(this, (byte) 12));
        setLongClickable(length() == 0);
        setOnEditorActionListener(new t6(this, (byte) 22));
        addTextChangedListener(new uo9(this));
        this.D2 = false;
        this.E2 = true;
        updateColors();
    }

    @Override // xw3
    public final mic C(String str) {
        return hv9.k(str);
    }

    public final void K() {
        Editable text = getText();
        if (text != null) {
            xr9[] xr9VarArr = (xr9[]) text.getSpans(0, text.length(), xr9.class);
            for (xr9 xr9Var : xr9VarArr) {
                xr9Var.d(text);
            }
            for (xr9 xr9Var2 : xr9VarArr) {
                xr9Var2.a(this.i2, this.h2, this);
            }
        }
    }

    public final void L() {
        zo4 zo4Var = this.Z0;
        if (zo4Var != null) {
            try {
                zo4Var.finish();
            } catch (Exception unused) {
            }
        }
    }

    public final xr9 M(float f, float f2) {
        int totalPaddingTop;
        Layout layout = getLayout();
        Editable text = getText();
        if (layout != null && text != null && text.length() != 0 && (totalPaddingTop = (int) ((f2 - getTotalPaddingTop()) + getScrollY())) >= 0 && totalPaddingTop <= layout.getHeight()) {
            int lineForVertical = layout.getLineForVertical(totalPaddingTop);
            float totalPaddingLeft = (f - getTotalPaddingLeft()) + getScrollX();
            for (xr9 xr9Var : (xr9[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), xr9.class)) {
                int spanStart = text.getSpanStart(xr9Var);
                int spanEnd = text.getSpanEnd(xr9Var);
                if (spanStart >= 0 && spanEnd > spanStart) {
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
                    if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - bm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + bm.M(2.0f)) {
                        return xr9Var;
                    }
                }
            }
        }
        return null;
    }

    public final void N() {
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

    public final void O() {
        if (this.p2) {
            this.q2 = true;
            int M = bm.M(2.0f);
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

    public final void P() {
        xo9 xo9Var = this.f2;
        if (xo9Var != null) {
            xo9Var.d(this);
        }
        requestFocus();
        bm.H3(this);
    }

    public final void Q() {
        L();
        if (isFocused()) {
            clearFocus();
        }
        P();
        L();
        post(new so9(this, (byte) 1));
    }

    @Override // xw3, hq4
    public final void a(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        hv9.o(text, i2, min, i, true, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        vw3 vw3Var = this.U1;
        if (vw3Var != null) {
            vw3Var.e();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // xw3, hq4
    public final void b(int i, int i2, int i3) {
        int min;
        Editable text = getText();
        if (text == null || i2 < 0 || i3 < 0 || i2 >= i3 || i2 >= (min = Math.min(i3, text.length()))) {
            return;
        }
        if ((i & 1) != 0) {
            this.r2 = false;
        }
        hv9.o(text, i2, min, i, false, this.y2);
        if ((i & 256) != 0) {
            h();
        }
        vw3 vw3Var = this.U1;
        if (vw3Var != null) {
            vw3Var.e();
        }
        this.w2 = true;
        invalidate();
    }

    @Override // xw3, hq4
    public final int c(int i, int i2) {
        int max;
        int min;
        Editable text = getText();
        if (text != null && (max = Math.max(0, i)) < (min = Math.min(i2, text.length()))) {
            return hv9.q(max, min, text);
        }
        return 0;
    }

    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        xo9 xo9Var;
        if (keyEvent.getKeyCode() != 61) {
            int keyCode = keyEvent.getKeyCode();
            if ((keyCode != 66 && keyCode != 160) || this.f2 == null || this.o2) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0) {
                boolean z = (keyEvent.getFlags() & 2) != 0;
                if (this.l2 && (z || keyEvent.isShiftPressed())) {
                    N();
                    return true;
                }
                this.f2.F1(this);
            }
        } else if (keyEvent.getAction() == 0 && (xo9Var = this.f2) != null) {
            xo9Var.O1(keyEvent.isShiftPressed());
            return true;
        }
        return true;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public yxb getResourcesProvider() {
        return this.h2;
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        K();
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, bx3, android.view.View
    public final void onDetachedFromWindow() {
        bm.r(this.O2);
        this.M2 = null;
        this.N2 = false;
        Editable text = getText();
        if (text != null) {
            for (xr9 xr9Var : (xr9[]) text.getSpans(0, text.length(), xr9.class)) {
                bt9 bt9Var = xr9Var.b;
                if (bt9Var != null && xr9Var.c == this) {
                    bt9Var.h = null;
                    bt9Var.a.a.h(this);
                    xr9Var.c = null;
                }
            }
        }
        super.onDetachedFromWindow();
    }

    @Override // xw3, org.telegram.ui.Components.EditTextBoldCursor, bx3, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        Layout layout = getLayout();
        vc6 vc6Var = null;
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
                    wwb[] wwbVarArr = (wwb[]) spanned.getSpans(0, spanned.length(), wwb.class);
                    int length = wwbVarArr.length;
                    int i2 = 0;
                    while (i2 < length) {
                        wwb wwbVar = wwbVarArr[i2];
                        int i3 = wwbVar.b.a;
                        if ((65536 & i3) != 0) {
                            int spanStart = spanned.getSpanStart(wwbVar);
                            int spanEnd = spanned.getSpanEnd(wwbVar);
                            vc6Var = vc6Var;
                            if (spanStart >= 0 && spanEnd > spanStart) {
                                if (vc6Var == null) {
                                    vc6 vc6Var2 = new vc6(true);
                                    vc6Var2.n = false;
                                    vc6Var = vc6Var2;
                                }
                                vc6Var.d(layout, spanStart, 0.0f);
                                int M = (32768 & i3) != 0 ? -bm.M(6.0f) : (i3 & TLObject.FLAG_14) != 0 ? bm.M(2.0f) : 0;
                                if (M != 0) {
                                    i = bm.M(M > 0 ? 5.0f : -2.0f) + M;
                                } else {
                                    i = 0;
                                }
                                vc6Var.o = i;
                                layout.getSelectionPath(spanStart, spanEnd, vc6Var);
                            }
                        }
                        i2++;
                        vc6Var = vc6Var;
                    }
                    if (vc6Var != null) {
                        vc6Var.n = true;
                    }
                    this.s2 = vc6Var;
                }
            }
        }
        if (this.s2 != null) {
            if (this.t2 == null) {
                Paint paint = new Paint(1);
                this.t2 = paint;
                paint.setPathEffect(vc6.c());
            }
            this.t2.setColor(cyb.u0(cyb.E6, this.h2) & 872415231);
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
                this.f2.v0();
                return true;
            }
            if (getSelectionStart() == 0 && getSelectionEnd() == 0 && this.f2.s0(this)) {
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // bx3, android.widget.TextView
    public final void onSelectionChanged(int i, int i2) {
        super.onSelectionChanged(i, i2);
        xo9 xo9Var = this.f2;
        if (xo9Var != null) {
            xo9Var.I(this, i, i2);
        }
    }

    @Override // bx3, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        O();
    }

    @Override // xw3, android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        xo9 xo9Var;
        xo9 xo9Var2;
        if (i == 16908319 && (xo9Var2 = this.f2) != null && xo9Var2.l()) {
            return true;
        }
        if (i == 16908322 && (xo9Var = this.f2) != null && xo9Var.U(this)) {
            return true;
        }
        return super.onTextContextMenuItem(i);
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && this.f2 != null && isEnabled() && isFocusable()) {
            this.f2.d(this);
        }
        if (!this.n2) {
            int action = motionEvent.getAction();
            fs6 fs6Var = null;
            so9 so9Var = this.O2;
            byte b = 0;
            if (action == 0) {
                this.I2 = motionEvent.getX();
                this.J2 = motionEvent.getY();
                this.K2 = motionEvent.getEventTime();
                xr9 M = M(motionEvent.getX(), motionEvent.getY());
                this.M2 = M;
                if (M != null && this.g2 != null) {
                    this.N2 = false;
                    M.b().a.n(true);
                    bm.r(so9Var);
                    bm.g3(so9Var, ViewConfiguration.getLongPressTimeout());
                    return true;
                }
                this.M2 = null;
            } else {
                xr9 xr9Var = this.M2;
                if (xr9Var != null) {
                    boolean z = motionEvent.getAction() == 1 || motionEvent.getAction() == 3;
                    boolean z2 = motionEvent.getAction() != 3 && M(motionEvent.getX(), motionEvent.getY()) == xr9Var;
                    if (!z2 || z) {
                        xr9Var.b().a.n(false);
                        bm.r(so9Var);
                    }
                    if (z) {
                        this.M2 = null;
                        if (!this.N2 && z2 && motionEvent.getAction() == 1) {
                            ((kq9) this.g2).a(this, xr9Var, false);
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
                    int i = this.L2;
                    if (f <= i * i && motionEvent.getEventTime() - this.K2 < ViewConfiguration.getLongPressTimeout()) {
                        float x2 = motionEvent.getX();
                        float y2 = motionEvent.getY();
                        Layout layout = getLayout();
                        Editable text = getText();
                        if (layout != null && text != null && text.length() != 0) {
                            int lineForVertical = layout.getLineForVertical((int) ((y2 - getTotalPaddingTop()) + getScrollY()));
                            float totalPaddingLeft = (x2 - getTotalPaddingLeft()) + getScrollX();
                            if (totalPaddingLeft >= layout.getLineLeft(lineForVertical) - bm.M(2.0f) && totalPaddingLeft <= layout.getLineRight(lineForVertical) + bm.M(2.0f)) {
                                int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, totalPaddingLeft);
                                fs6[] fs6VarArr = (fs6[]) text.getSpans(Math.max(0, offsetForHorizontal - 1), Math.min(text.length(), offsetForHorizontal + 1), fs6.class);
                                int length = fs6VarArr.length;
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= length) {
                                        break;
                                    }
                                    fs6 fs6Var2 = fs6VarArr[i2];
                                    int spanStart = text.getSpanStart(fs6Var2);
                                    int spanEnd = text.getSpanEnd(fs6Var2);
                                    if (spanStart >= 0 && spanEnd >= 0) {
                                        float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                                        float primaryHorizontal2 = spanEnd <= text.length() ? layout.getPrimaryHorizontal(spanEnd) : primaryHorizontal;
                                        if (totalPaddingLeft >= Math.min(primaryHorizontal, primaryHorizontal2) - bm.M(2.0f) && totalPaddingLeft <= Math.max(primaryHorizontal, primaryHorizontal2) + bm.M(2.0f)) {
                                            fs6Var = fs6Var2;
                                            break;
                                        }
                                    }
                                    i2++;
                                }
                            }
                        }
                        if (fs6Var != null) {
                            q92.p0(getContext(), fs6Var.a, new to9(this, fs6Var, b), this.h2);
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
            O();
        } else {
            int M = bm.M(2.0f);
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

    public void setInlineButtonClickListener(wo9 wo9Var) {
        this.g2 = wo9Var;
    }

    public void setInlineButtonContext(int i) {
        this.i2 = i;
        K();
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

    public void setListener(xo9 xo9Var) {
        this.f2 = xo9Var;
    }

    public void setLocked(boolean z) {
        l52 l52Var;
        boolean z2;
        if (this.n2 == z) {
            return;
        }
        this.n2 = z;
        InputFilter[] filters = getFilters();
        int length = filters.length;
        int i = 0;
        while (true) {
            l52Var = this.x2;
            if (i >= length) {
                z2 = false;
                break;
            } else {
                if (filters[i] == l52Var) {
                    z2 = true;
                    break;
                }
                i++;
            }
        }
        if (z && !z2) {
            InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
            System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
            inputFilterArr[filters.length] = l52Var;
            setFilters(inputFilterArr);
        }
        boolean z3 = !z;
        setAllowDrawCursor(z3);
        setCursorVisible(z3);
    }

    public void setSoftEnterNewline(boolean z) {
        this.l2 = z;
    }

    @Override // bx3, android.widget.TextView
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
        K();
        setSelection(length());
        this.j2 = false;
    }

    @Override // vxb
    public final void updateColors() {
        int u0;
        this.F2 = true;
        try {
            boolean z = this.D2;
            yxb yxbVar = this.h2;
            if (!z && getCurrentTextColor() != (u0 = cyb.u0(this.C2, yxbVar))) {
                setTextColor(u0);
            }
            if (this.E2 || getCurrentHintTextColor() == this.G2) {
                this.E2 = false;
                this.G2 = this.m2 ? cyb.p1(0.5f, cyb.u0(cyb.xi, yxbVar)) : cyb.u0(cyb.B6, yxbVar);
                int currentHintTextColor = getCurrentHintTextColor();
                int i = this.G2;
                if (currentHintTextColor != i) {
                    setHintTextColor(i);
                }
            }
            this.F2 = false;
            int u02 = cyb.u0(cyb.Rc, yxbVar);
            if (getLinkTextColors() == null || getLinkTextColors().getDefaultColor() != u02) {
                setLinkTextColor(u02);
            }
            setCursorColor(cyb.u0(cyb.A6, yxbVar));
            setHandlesColor(cyb.u0(cyb.f6, yxbVar));
            boolean f1 = cyb.f1();
            vo9 vo9Var = this.H2;
            if (f1) {
                removeCallbacks(vo9Var);
                postDelayed(vo9Var, 100L);
            } else {
                removeCallbacks(vo9Var);
                K();
            }
        } catch (Throwable th) {
            this.F2 = false;
            throw th;
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // org.telegram.ui.Components.EditTextBoldCursor
    public final void o(ActionMode actionMode, Menu menu) {
    }
}
