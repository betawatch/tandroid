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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wod extends FrameLayout {
    public byte H;
    public boolean I;
    public int J;
    public Paint K;
    public boolean L;
    public final bqd a;
    public final TextView b;
    public final ip c;
    public final ti9 d;
    public vg0 e;
    public final ImageView f;
    public boolean h;
    public boolean n;
    public boolean r;
    public final byte s;
    public boolean w;
    public float x;
    public float y;

    public wod(int i, bqd bqdVar, Context context) {
        super(context);
        boolean z = z31.a;
        this.L = false;
        this.a = bqdVar;
        this.s = (byte) 21;
        TextView textView = new TextView(context);
        this.b = textView;
        g09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity((oo6.a0 ? 5 : 3) | 16);
        hrd.X(textView, fqd.A6, bqdVar);
        addView(textView, hyg.d(-1, -1.0f, (oo6.a0 ? 5 : 3) | 48, 21.0f, 0.0f, 21.0f, 0.0f));
        ip ipVar = new ip(context, true, true, !oo6.a0);
        this.c = ipVar;
        ipVar.b(0.55f, 320L, c93.h);
        ipVar.setTextSize(an.M(16.0f));
        ipVar.setGravity((oo6.a0 ? 3 : 5) | 16);
        hrd.U(ipVar, fqd.C6, bqdVar);
        addView(ipVar, hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 48, 17.0f, 0.0f, 17.0f, 0.0f));
        ti9 ti9Var = new ti9(context);
        this.d = ti9Var;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        ti9Var.setScaleType(scaleType);
        int i2 = fqd.g6;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hrd.s(ti9Var, i2, bqdVar, mode);
        ti9Var.setVisibility(8);
        addView(ti9Var, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setScaleType(scaleType);
        imageView.setVisibility(4);
        hrd.s(imageView, i2, bqdVar, mode);
        addView(imageView, hyg.d(-2, -2.0f, (oo6.a0 ? 3 : 5) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
    }

    public final void a(ArrayList arrayList, boolean z) {
        setEnabled(z);
        ImageView imageView = this.f;
        ip ipVar = this.c;
        TextView textView = this.b;
        if (arrayList != null) {
            arrayList.add(ObjectAnimator.ofFloat(textView, "alpha", z ? 1.0f : 0.5f));
            if (ipVar.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(ipVar, "alpha", z ? 1.0f : 0.5f));
            }
            if (imageView.getVisibility() == 0) {
                arrayList.add(ObjectAnimator.ofFloat(imageView, "alpha", z ? 1.0f : 0.5f));
                return;
            }
            return;
        }
        textView.setAlpha(z ? 1.0f : 0.5f);
        if (ipVar.getVisibility() == 0) {
            ipVar.setAlpha(z ? 1.0f : 0.5f);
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
        ip ipVar = this.c;
        if (charSequence2 != null) {
            ipVar.c(charSequence2, z, true);
            ipVar.setVisibility(0);
        } else {
            ipVar.setVisibility(4);
        }
        this.h = z2;
        setWillNotDraw(!z2);
        requestLayout();
    }

    public final void d() {
        int i = oo6.a0 ? 5 : 3;
        TextView textView = this.b;
        textView.setGravity(i | 16);
        removeView(textView);
        int i2 = (oo6.a0 ? 5 : 3) | 48;
        float f = this.s;
        addView(textView, hyg.d(-1, -1.0f, i2, f, 0.0f, f, 0.0f));
        int i3 = oo6.a0 ? 3 : 5;
        ip ipVar = this.c;
        ipVar.setGravity(i3 | 16);
        removeView(ipVar);
        addView(ipVar, hyg.d(-2, -1.0f, (oo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f));
        View view = this.d;
        removeView(view);
        addView(view, hyg.d(-2, -2.0f, (oo6.a0 ? 5 : 3) | 16, 21.0f, 0.0f, 21.0f, 0.0f));
        View view2 = this.f;
        removeView(view2);
        addView(view2, hyg.d(-2, -2.0f, (oo6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        if (this.r || this.y != 0.0f) {
            if (this.K == null) {
                Paint paint = new Paint(1);
                this.K = paint;
                paint.setColor(fqd.u0(fqd.I5, this.a));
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
            RectF rectF = an.P;
            int measuredWidth = getMeasuredWidth();
            float f6 = this.s;
            rectF.set((measuredWidth - an.M(f6)) - an.M(this.H), measuredHeight - an.M(3.0f), getMeasuredWidth() - an.M(f6), an.M(3.0f) + measuredHeight);
            if (oo6.a0) {
                rectF.left = getMeasuredWidth() - rectF.left;
                rectF.right = getMeasuredWidth() - rectF.right;
            }
            canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), this.K);
            invalidate();
        }
        this.c.setAlpha(1.0f - this.y);
        super.dispatchDraw(canvas);
        if (this.h) {
            canvas.drawLine(oo6.a0 ? 0.0f : an.M(this.d.getVisibility() == 0 ? 58.0f : 20.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (oo6.a0 ? r0 : 0), getMeasuredHeight() - 1, fqd.h0);
        }
    }

    public TextView getTextView() {
        return this.b;
    }

    public vg0 getValueBackupImageView() {
        if (this.e == null) {
            vg0 vg0Var = new vg0(getContext());
            this.e = vg0Var;
            float f = this.s - 4;
            addView(vg0Var, hyg.d(24, 24.0f, (oo6.a0 ? 3 : 5) | 16, f, 0.0f, f, 0.0f));
        }
        return this.e;
    }

    public ImageView getValueImageView() {
        return this.f;
    }

    public ip getValueTextView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        vg0 vg0Var = this.e;
        if (vg0Var == null || vg0Var.getImageReceiver() == null || !(this.e.getImageReceiver().s() instanceof pn)) {
            return;
        }
        ((pn) this.e.getImageReceiver().s()).o(this);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.getText());
        ip ipVar = this.c;
        if (ipVar == null || ipVar.getVisibility() != 0) {
            str = "";
        } else {
            str = "\n" + ((Object) ipVar.getText());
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f) + (this.h ? 1 : 0));
        int measuredWidth = ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) - an.M(34.0f);
        int i3 = this.L ? measuredWidth : measuredWidth / 2;
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0) {
            imageView.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
        }
        ti9 ti9Var = this.d;
        if (ti9Var.getVisibility() == 0) {
            ti9Var.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_31));
            if (this.L) {
                i3 = g09.C(8.0f, ti9Var.getMeasuredWidth(), i3);
            }
        }
        vg0 vg0Var = this.e;
        if (vg0Var != null) {
            vg0Var.measure(View.MeasureSpec.makeMeasureSpec(vg0Var.getLayoutParams().height, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(this.e.getLayoutParams().width, TLObject.FLAG_30));
            if (this.L) {
                i3 = g09.C(8.0f, this.e.getMeasuredWidth(), i3);
            }
        }
        ip ipVar = this.c;
        if (ipVar.getVisibility() == 0) {
            ipVar.measure(View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), TLObject.FLAG_30));
            measuredWidth = this.L ? g09.C(8.0f, ipVar.getMeasuredWidth(), i3) : (measuredWidth - ipVar.getMeasuredWidth()) - an.M(8.0f);
            if (imageView.getVisibility() == 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                boolean z = oo6.a0;
                int i4 = this.s + 4;
                if (z) {
                    marginLayoutParams.leftMargin = ipVar.getMeasuredWidth() + an.M(i4);
                } else {
                    marginLayoutParams.rightMargin = ipVar.getMeasuredWidth() + an.M(i4);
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
        ip ipVar = this.c;
        if (ipVar.getVisibility() == 0) {
            ipVar.setAlpha((z || !this.n) ? 1.0f : 0.5f);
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
        ti9 ti9Var = this.d;
        if (i == 0) {
            ti9Var.setVisibility(8);
            boolean z = oo6.a0;
            float f = this.s;
            if (z) {
                marginLayoutParams.rightMargin = an.M(f);
                return;
            } else {
                marginLayoutParams.leftMargin = an.M(f);
                return;
            }
        }
        ti9Var.setImageResource(i);
        hrd.s(ti9Var, fqd.g6, this.a, PorterDuff.Mode.MULTIPLY);
        ti9Var.setBackground(null);
        ti9Var.setVisibility(0);
        if (oo6.a0) {
            marginLayoutParams.rightMargin = an.M(58.0f);
        } else {
            marginLayoutParams.leftMargin = an.M(58.0f);
        }
    }

    public void setTextColor(int i) {
        TextView textView = this.b;
        hrd.q(textView);
        textView.setTextColor(i);
    }

    public void setTextValueColor(int i) {
        ip ipVar = this.c;
        hrd.q(ipVar);
        ipVar.setTextColor(i);
    }

    public wod(Context context) {
        this(0, null, context);
    }

    public wod(Context context, bqd bqdVar) {
        this(0, bqdVar, context);
    }
}
