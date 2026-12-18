// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z4c extends FrameLayout {
    public byte H;
    public boolean I;
    public int J;
    public Paint K;
    public boolean L;
    public final f6c a;
    public final TextView b;
    public final ko c;
    public final ei9 d;
    public xf0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public z4c(int i, f6c f6cVar, Context context) {
        super(context);
        boolean z = g31.a;
        this.L = false;
        this.a = f6cVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((on6.a0 ? 5 : 3) | 16);
        m7c.X(textView, j6c.A6, f6cVar);
        addView(textView, zdf.d(-1, -1.0f, (on6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        ko koVar = new ko(context, true, true, !on6.a0);
        this.c = koVar;
        koVar.b(0.55f, 320L, i83.h);
        koVar.setTextSize(cm.M(16.0f));
        koVar.setGravity((on6.a0 ? 3 : 5) | 16);
        m7c.U(koVar, j6c.C6, f6cVar);
        addView(koVar, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ei9 ei9Var = new ei9(context);
        this.d = ei9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ei9Var.setScaleType(scaleType);
        int i2 = j6c.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(ei9Var, i2, f6cVar, mode);
        ei9Var.setVisibility(8);
        addView(ei9Var, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        m7c.s(imageView, i2, f6cVar, mode);
        addView(imageView, zdf.d(-2, -2.0f, (on6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        ko koVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (koVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(koVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (koVar.getVisibility() == 0) {
            koVar.setAlpha(z ? 1.0f : 0.5f);
        }
        if (imageView.getVisibility() == 0) {
            imageView.setAlpha(z ? 1.0f : 0.5f);
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.setText(charSequence);
        this.c.setVisibility(4);
        this.f.setVisibility(4);
        this.h = z;
        setWillNotDraw(!z);
    }

    public final void c(CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2) {
        this.b.setText(charSequence);
        this.f.setVisibility(4);
        ko koVar = this.c;
        if (charSequence2 != null) {
            koVar.c(charSequence2, z, true);
            koVar.setVisibility(0);
        } else {
            koVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = on6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (on6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, zdf.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = on6.a0 ? 3 : 5;
        ko koVar = this.c;
        koVar.setGravity(i3 | 16);
        removeView(koVar);
        addView(koVar, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, zdf.d(-2, -2.0f, (on6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, zdf.d(-2, -2.0f, (on6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.K == null) {
                Paint paint = new Paint(1);
                this.K = paint;
                paint.setColor(j6c.u0(j6c.I5, this.a));
            }
            boolean z = this.w;
            float f2 = this.x;
            if (z) {
                f = f2 + 0.016f;
                this.x = f;
                if (f > 1.0f) {
                    this.x = 1.0f;
                    this.w = false;
                    f = 1.0f;
                }
            } else {
                f = f2 - 0.016f;
                this.x = f;
                if (f < 0.0f) {
                    this.x = 0.0f;
                    this.w = true;
                    f = 0.0f;
                }
            }
            int i = this.J;
            if (i > 0) {
                this.J = i - 15;
            } else {
                boolean z2 = this.r;
                float f3 = this.y;
                if (z2) {
                    if (f3 != 1.0f) {
                        float f4 = f3 + 0.10666667f;
                        this.y = f4;
                        if (f4 > 1.0f) {
                            this.y = 1.0f;
                        }
                    }
                } else if (f3 != 0.0f) {
                    float f5 = f3 - 0.10666667f;
                    this.y = f5;
                    if (f5 < 0.0f) {
                        this.y = 0.0f;
                    }
                }
            }
            this.K.setAlpha((int) (((f * 0.4f) + 0.6f) * this.y * 255.0f));
            int measuredHeight = getMeasuredHeight() >> 1;
            RectF rectF = cm.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - cm.M(f6)) - cm.M(this.H), measuredHeight - cm.M(3.0f), getMeasuredWidth() - cm.M(f6), cm.M(3.0f) + measuredHeight);
            if (on6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), this.K);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(on6.a0 ? 0.0f : cm.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (on6.a0 ? r0 : 0), getMeasuredHeight() - 1, j6c.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public xf0 getValueBackupImageView() {
        if (this.e == null) {
            xf0 xf0Var = new xf0(getContext());
            this.e = xf0Var;
            float f = this.s - 4;
            addView(xf0Var, zdf.d(24, 24.0f, (on6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public ko getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xf0 xf0Var = this.e;
        if (xf0Var == null || xf0Var.getImageReceiver() == null || !(this.e.getImageReceiver().s() instanceof rm)) {
            return;
        }
        ((rm) this.e.getImageReceiver().s()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        ko koVar = this.c;
        if (koVar == null || koVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) koVar.getText());
        }
        sb.append(str);
        accessibilityNodeInfo.setText(sb.toString());
        accessibilityNodeInfo.setEnabled(isEnabled());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!this.I || getParent() == null) {
            return;
        }
        this.J = (int) ((getTop() / ((View) getParent()).getMeasuredHeight()) * 150.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - cm.M(34.0f);
        int i3 = this.L ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        ei9 ei9Var = this.d;
        if (ei9Var.getVisibility() == 0) {
            ei9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.L) {
                i3 = wz8.C(8.0f, ei9Var.getMeasuredWidth(), i3);
            }
        }
        xf0 xf0Var = this.e;
        if (xf0Var != null) {
            xf0Var.measure(View.MeasureSpec.makeMeasureSpec(xf0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.L) {
                i3 = wz8.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        ko koVar = this.c;
        if (koVar.getVisibility() == 0) {
            koVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.L ? wz8.C(8.0f, koVar.getMeasuredWidth(), i3) : (measuredWidth - koVar.getMeasuredWidth()) - cm.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = on6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = koVar.getMeasuredWidth() + cm.M(i4);
                } else {
                    marginLayoutParams.rightMargin = koVar.getMeasuredWidth() + cm.M(i4);
                }
            }
        }
        this.b.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
    }

    public void setBetterLayout(boolean z) {
        this.L = z;
    }

    public void setCanDisable(boolean z) {
        this.n = z;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        float f = 1.0f;
        this.b.setAlpha((z || !this.n) ? 1.0f : 0.5f);
        ko koVar = this.c;
        if (koVar.getVisibility() == 0) {
            koVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            if (!z && this.n) {
                f = 0.5f;
            }
            imageView.setAlpha(f);
        }
    }

    public void setIcon(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.b.getLayoutParams();
        ei9 ei9Var = this.d;
        if (i == 0) {
            ei9Var.setVisibility(8);
            boolean z = on6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = cm.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = cm.M(f);
                return;
            }
        }
        ei9Var.setImageResource(i);
        m7c.s(ei9Var, j6c.g6, this.a, PorterDuff.Mode.MULTIPLY);
        ei9Var.setBackground(null);
        ei9Var.setVisibility(0);
        if (on6.a0) {
            marginLayoutParams.rightMargin = cm.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = cm.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        m7c.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        ko koVar = this.c;
        m7c.q(koVar);
        koVar.setTextColor(i);
    }

    public z4c(Context context) {
        this(0, null, context);
    }

    public z4c(Context context, f6c f6cVar) {
        this(0, f6cVar, context);
    }
}
