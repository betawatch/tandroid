// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Region;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Stack;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class y7b extends TextView implements pod {
    public static Field V;
    public static Class W;
    public static Method a0;
    public final bqd H;
    public CharacterStyle I;
    public mj6 J;
    public mj6 K;
    public oj6 L;
    public PorterDuffColorFilter M;
    public final boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Layout R;
    public int S;
    public boolean T;
    public Object U;
    public final kn0 a;
    public final ArrayList b;
    public final Stack c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int h;
    private Path n;
    public boolean r;
    public byte s;
    public wn w;
    public boolean x;
    public final kj6 y;

    public y7b(bqd bqdVar, Context context, boolean z) {
        super(context);
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        this.c = new Stack();
        this.n = new Path();
        this.r = true;
        this.s = (byte) 0;
        this.x = true;
        this.N = true;
        this.R = null;
        this.y = new kj6(this);
        this.H = bqdVar;
        this.a = new kn0(this, arrayList, new m71((byte) 14, this, z));
    }

    public ClickableSpan a(int i, int i2) {
        Layout layout = getLayout();
        if (layout == null) {
            return null;
        }
        int paddingLeft = i - getPaddingLeft();
        int paddingTop = i2 - getPaddingTop();
        int lineForVertical = layout.getLineForVertical(paddingTop);
        float f = paddingLeft;
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, f);
        float lineLeft = layout.getLineLeft(lineForVertical);
        if (lineLeft <= f && layout.getLineWidth(lineForVertical) + lineLeft >= f && paddingTop >= 0 && paddingTop <= layout.getHeight()) {
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) new SpannableString(layout.getText()).getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0 && !an.E1()) {
                return clickableSpanArr[0];
            }
        }
        return null;
    }

    public final void b() {
        y7b y7bVar;
        ArrayList arrayList = this.b;
        if (arrayList == null) {
            return;
        }
        Stack stack = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (this.d) {
            invalidate();
            return;
        }
        if (getLayout() == null || !(getText() instanceof Spanned)) {
            y7bVar = this;
        } else {
            short s = s7b.A;
            int measuredWidth = getMeasuredWidth();
            Layout layout = getLayout();
            if (measuredWidth <= 0) {
                measuredWidth = -2;
            }
            int i = measuredWidth;
            y7bVar = this;
            s7b.a(y7bVar, layout, 0, i, (Spanned) getText(), stack, arrayList, null);
        }
        y7bVar.invalidate();
    }

    public final void c(float f, float f2) {
        this.e = false;
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            this.d = true;
            b();
            return;
        }
        this.f = true;
        int i = this.h + 1;
        this.h = i;
        ((s7b) arrayList.get(0)).q = new x7b(this, i, (byte) 0);
        float hypot = (float) Math.hypot(getWidth(), getHeight());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((s7b) obj).j(f, f2, hypot, false);
        }
    }

    public final void d(boolean z) {
        int length = (getLayout() == null || getLayout().getText() == null) ? 0 : getLayout().getText().length();
        if (!z && this.R == getLayout() && this.S == length) {
            return;
        }
        this.w = ao.update(this.s, this, this.w, getLayout());
        this.R = getLayout();
        this.S = length;
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        CharacterStyle characterStyle;
        kj6 kj6Var = this.y;
        if (kj6Var != null) {
            Layout layout = getLayout();
            ClickableSpan a = a((int) motionEvent.getX(), (int) motionEvent.getY());
            if (a != null && motionEvent.getAction() == 0) {
                oj6 oj6Var = new oj6(a, this.H, motionEvent.getX(), motionEvent.getY(), 0);
                oj6Var.d(fqd.u0(fqd.we, this.H));
                this.L = oj6Var;
                kj6Var.a(oj6Var, null);
                SpannableString spannableString = new SpannableString(layout.getText());
                int spanStart = spannableString.getSpanStart(this.L.i);
                int spanEnd = spannableString.getSpanEnd(this.L.i);
                dj6 b = this.L.b();
                b.d(layout, spanStart, this.N ? 0.0f : getPaddingTop());
                layout.getSelectionPath(spanStart, spanEnd, b);
                an.i3(new hxa((Object) this, (Object) oj6Var, (Object) a, (byte) 9), ViewConfiguration.getLongPressTimeout());
                return true;
            }
            if (motionEvent.getAction() == 1) {
                kj6Var.e(true);
                oj6 oj6Var2 = this.L;
                if (oj6Var2 != null && (characterStyle = oj6Var2.i) == a) {
                    mj6 mj6Var = this.J;
                    if (mj6Var != null) {
                        mj6Var.a((ClickableSpan) characterStyle);
                    } else if (characterStyle != null) {
                        ((ClickableSpan) characterStyle).onClick(this);
                    }
                    this.L = null;
                    return true;
                }
                this.L = null;
            }
            if (motionEvent.getAction() == 3) {
                kj6Var.e(true);
                this.L = null;
            }
        }
        if (this.L != null || (this.r && ((GestureDetector) ((gk3) this.a.d).b).onTouchEvent(motionEvent))) {
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // pod
    public Layout getStaticTextLayout() {
        return getLayout();
    }

    @Override // android.view.View, ood
    public final void invalidate() {
        if (!this.T) {
            this.T = true;
            try {
                if (W == null) {
                    Field declaredField = TextView.class.getDeclaredField("mEditor");
                    V = declaredField;
                    declaredField.setAccessible(true);
                    Class<?> cls = Class.forName("android.widget.Editor");
                    W = cls;
                    try {
                        Method declaredMethod = cls.getDeclaredMethod("invalidateTextDisplayList", null);
                        a0 = declaredMethod;
                        declaredMethod.setAccessible(true);
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                lk4.g(th, true);
            }
        }
        super.invalidate();
        if (isHardwareAccelerated()) {
            try {
                if (a0 != null) {
                    Object obj = this.U;
                    if (obj == null) {
                        obj = V.get(this);
                        this.U = obj;
                    }
                    if (obj != null) {
                        a0.invoke(obj, null);
                    }
                }
            } catch (Exception unused2) {
            }
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d(true);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        ArrayList arrayList;
        Canvas canvas2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        canvas.save();
        if (!this.O) {
            canvas.translate(this.P ? 0.0f : paddingLeft, this.Q ? 0.0f : paddingTop);
        }
        kj6 kj6Var = this.y;
        if (kj6Var != null && kj6Var.g(canvas)) {
            invalidate();
        }
        canvas.restore();
        ArrayList arrayList2 = this.b;
        if (arrayList2.isEmpty()) {
            super.onDraw(canvas);
        } else {
            canvas.save();
            this.n.rewind();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Rect bounds = ((s7b) obj).getBounds();
                this.n.addRect(bounds.left + paddingLeft, bounds.top + paddingTop, bounds.right + paddingLeft, bounds.bottom + paddingTop, Path.Direction.CW);
            }
            canvas.clipPath(this.n, Region.Op.DIFFERENCE);
            o24.n = this.x;
            super.onDraw(canvas);
            o24.n = true;
            canvas.restore();
            if (((s7b) arrayList2.get(0)).f()) {
                canvas.save();
                canvas.clipPath(this.n);
                this.n.rewind();
                ((s7b) arrayList2.get(0)).e(this.n);
                canvas.clipPath(this.n);
                super.onDraw(canvas);
                canvas.restore();
            }
        }
        d(false);
        if (this.w != null) {
            canvas.save();
            canvas.translate(paddingLeft, paddingTop);
            ao.drawAnimatedEmojis(canvas, getLayout(), this.w, 0.0f, arrayList2, 0.0f, getHeight(), 0.0f, 1.0f, this.M);
            arrayList = arrayList2;
            canvas.restore();
        } else {
            arrayList = arrayList2;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z = ((s7b) arrayList.get(0)).n != -1.0f;
        if (z) {
            canvas2 = canvas;
            canvas2.saveLayer(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), null, 31);
        } else {
            canvas2 = canvas;
            canvas2.save();
        }
        canvas2.translate(paddingLeft, an.M(2.0f) + paddingTop);
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            s7b s7bVar = (s7b) obj2;
            s7bVar.h(getPaint().getColor());
            s7bVar.draw(canvas2);
        }
        if (z) {
            this.n.rewind();
            ((s7b) arrayList.get(0)).e(this.n);
            canvas2.drawPath(this.n, fqd.ym);
        }
        canvas2.restore();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        b();
        if (this.e) {
            c((getWidth() / 2.0f) - getPaddingLeft(), ((getHeight() / 2.0f) - getPaddingTop()) + getScrollY());
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        b();
        d(true);
    }

    public void setDisablePaddingsOffset(boolean z) {
        this.O = z;
    }

    public void setDisablePaddingsOffsetX(boolean z) {
        this.P = z;
    }

    public void setDisablePaddingsOffsetY(boolean z) {
        this.Q = z;
    }

    public void setLoading(CharacterStyle characterStyle) {
        if (this.I != characterStyle) {
            kj6 kj6Var = this.y;
            kj6Var.f();
            this.I = characterStyle;
            un6 j = kj6.j(getLayout(), characterStyle, getPaddingTop());
            if (j != null) {
                int u0 = fqd.u0(fqd.we, this.H);
                j.h(fqd.q1(0.8f, u0), fqd.q1(1.3f, u0), fqd.q1(1.0f, u0), fqd.q1(4.0f, u0));
                j.x.setStrokeWidth(an.O(1.25f));
                kj6Var.b(j, null);
            }
        }
    }

    public void setOnLinkLongPressListener(mj6 mj6Var) {
        this.K = mj6Var;
    }

    public void setOnLinkPressListener(mj6 mj6Var) {
        this.J = mj6Var;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        this.h++;
        this.e = false;
        this.f = false;
        this.d = false;
        super.setText(charSequence, bufferType);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.M = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
    }

    public void setUseAlphaForEmoji(boolean z) {
        this.x = z;
    }

    public void setClearLinkOnLongPress(boolean z) {
    }

    public y7b(Context context) {
        this(null, context, true);
    }
}
