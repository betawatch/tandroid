// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import org.telegram.ui.Components.FragmentContextView;
import org.telegram.ui.SessionsActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zz0 extends TextView {
    public final /* synthetic */ byte a;
    public Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 5:
                super(context);
                this.b = new j03(this, (byte) 2);
                break;
            default:
                break;
        }
    }

    public final /* synthetic */ void a(Canvas canvas) {
        super.onDraw(canvas);
    }

    public final void b(int i) {
        FragmentContextView fragmentContextView = (FragmentContextView) this.b;
        if (fragmentContextView.Q != i) {
            oy4 oy4Var = fragmentContextView.d;
            oy4Var.setPadding(oy4Var.getPaddingLeft(), fragmentContextView.d.getPaddingTop(), (fragmentContextView.d.getPaddingRight() - fragmentContextView.Q) + i, fragmentContextView.d.getPaddingBottom());
            fragmentContextView.Q = i;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 3:
                super.draw(canvas);
                int M = cn.M(1.0f);
                RectF rectF = cn.P;
                float f = M;
                rectF.set(f, f, getWidth() - M, getHeight() - M);
                ((FragmentContextView) this.b).R.a(cn.M(16.0f), canvas, rectF, this);
                break;
            case 6:
                super.draw(canvas);
                vsa vsaVar = (vsa) this.b;
                hh1 hh1Var = vsaVar.c;
                if (hh1Var.g <= 1.0f) {
                    SessionsActivity sessionsActivity = vsaVar.f;
                    if (sessionsActivity.Z && sessionsActivity.a0) {
                        RectF rectF2 = cn.P;
                        rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                        hh1Var.f = getMeasuredWidth();
                        hh1Var.a(cn.M(8.0f), canvas, rectF2, null);
                        invalidate();
                        break;
                    }
                }
                break;
            default:
                super.draw(canvas);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        switch (this.a) {
            case 5:
                super.onAttachedToWindow();
                v28.e().b((j03) this.b, v28.r4);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        switch (this.a) {
            case 5:
                super.onDetachedFromWindow();
                v28.e().n((j03) this.b, v28.r4);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                hh1 hh1Var = (hh1) this.b;
                if (hh1Var == null) {
                    hh1Var = new hh1();
                    this.b = hh1Var;
                    hh1Var.k = false;
                    hh1Var.m = 2.0f;
                }
                hh1Var.f = getMeasuredWidth();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                ((hh1) this.b).a(cn.M(22.0f), canvas, rectF, null);
                invalidate();
                break;
            case 7:
                super.onDraw(canvas);
                Paint paint = (Paint) this.b;
                paint.setColor(getCurrentTextColor());
                RectF rectF2 = cn.P;
                rectF2.set(cn.M(1.0f), cn.M(1.0f), getMeasuredWidth() - cn.M(1.0f), getMeasuredHeight() - cn.M(1.0f));
                canvas.drawRoundRect(rectF2, cn.M(4.0f), cn.M(4.0f), paint);
                break;
            case 10:
                kdd kddVar = (kdd) this.b;
                float f = kddVar.l0.f(false, kddVar.j0);
                TextPaint paint2 = getPaint();
                Objects.requireNonNull(paint2);
                kddVar.c(f, new gf1(paint2, (byte) 3), new l9d(this, canvas, (byte) 12));
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 9:
                super.onLayout(z, i, i2, i3, i4);
                if (z) {
                    ((h6d) this.b).y();
                    break;
                }
                break;
            default:
                super.onLayout(z, i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                h01 h01Var = (h01) this.b;
                if (h01Var.T) {
                    int measuredHeight = getMeasuredHeight();
                    ViewGroup viewGroup = h01Var.Q;
                    if (viewGroup != null) {
                        ((ViewGroup.MarginLayoutParams) viewGroup.getLayoutParams()).topMargin = measuredHeight;
                        break;
                    } else if (h01Var.b != null) {
                        for (int i3 = 1; i3 < h01Var.b.getChildCount(); i3++) {
                            View childAt = h01Var.b.getChildAt(i3);
                            if (childAt instanceof b01) {
                                ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).topMargin = measuredHeight;
                                measuredHeight = cn.M(48.0f) + measuredHeight;
                            }
                        }
                        break;
                    }
                }
                break;
            case 3:
                super.onMeasure(i, i2);
                b(getMeasuredWidth());
                break;
            case 8:
                super.onMeasure(i, i2);
                if (uo6.a0) {
                    ((lnc) this.b).b.setPivotX(getMeasuredWidth());
                    break;
                }
                break;
            case 11:
                super.onMeasure(i, i2);
                setMeasuredDimension(getMeasuredWidth(), Math.round(getMeasuredHeight() * ((kgd) this.b).b0));
                break;
            case 12:
                super.onMeasure(i, i2);
                ((zjd) this.b).c.setPivotY(getMeasuredHeight() / 2.0f);
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 3:
                super.onSizeChanged(i, i2, i3, i4);
                ((FragmentContextView) this.b).R.f = getWidth();
                break;
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        switch (this.a) {
            case 4:
                if (Math.abs(((um5) this.b).R.getAlpha() - 1.0f) <= 0.001f) {
                    break;
                }
                break;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        switch (this.a) {
            case 2:
                super.setText(charSequence, bufferType);
                ((y42) this.b).E(true);
                break;
            default:
                super.setText(charSequence, bufferType);
                break;
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        switch (this.a) {
            case 3:
                super.setVisibility(i);
                if (i != 0) {
                    b(0);
                    ((FragmentContextView) this.b).Q = 0;
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz0(Activity activity, Paint paint) {
        super(activity);
        this.a = (byte) 7;
        this.b = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zz0(byte b, Context context, Object obj) {
        super(context);
        this.a = b;
        this.b = obj;
    }
}
