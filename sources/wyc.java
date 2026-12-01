// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class wyc extends FrameLayout {
    public boolean E;
    public boolean F;
    public final View a;
    public final EditTextBoldCursor b;
    public final View c;
    public final ysb d;
    public final nuc e;
    public final nuc f;
    public final Paint h;
    public final TextPaint n;
    public final RectF r;
    public ValueAnimator s;
    public float w;
    public float x;
    public ul0 y;

    public wyc(Context context, View view, ysb ysbVar, nuc nucVar, nuc nucVar2, nuc nucVar3) {
        super(context);
        this.h = new Paint(1);
        this.n = new TextPaint(1);
        this.r = new RectF();
        this.x = 1.0f;
        this.a = view;
        this.d = ysbVar;
        this.e = nucVar;
        this.f = nucVar3;
        setWillNotDraw(false);
        addView(view, uxe.e(-2, 40, 51));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.b = editTextBoldCursor;
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setTextSize(15.0f);
        int i = ctb.G6;
        aub.X(editTextBoldCursor, i, ysbVar);
        aub.D(editTextBoldCursor, ctb.H6, ysbVar);
        aub.l(editTextBoldCursor, 30, i, ysbVar);
        editTextBoldCursor.setHint(ve6.M0(2131742649, null));
        editTextBoldCursor.setBackground(null);
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setGravity(16);
        editTextBoldCursor.setImeOptions(3);
        editTextBoldCursor.setVisibility(4);
        editTextBoldCursor.setEnabled(false);
        editTextBoldCursor.setOnEditorActionListener(new j(this, (byte) 29));
        editTextBoldCursor.addTextChangedListener(new vk6(nucVar2, (byte) 25));
        addView(editTextBoldCursor, uxe.d(-1, 40.0f, 48, 40.0f, 0.0f, 44.0f, 0.0f));
        View view2 = new View(context);
        this.c = view2;
        view2.setContentDescription(ve6.M0(2131745556, null));
        int i2 = ctb.i6;
        Drawable f0 = ctb.f0(ctb.v0(i2, ysbVar), 1, -1);
        wtb M = aub.M(i2);
        view2.setBackground(f0);
        aub.j(view2, f0, null, M, ysbVar);
        view2.setOnClickListener(new mxa(this, (byte) 27));
        addView(view2, uxe.e(40, 40, 53));
    }

    public static float c(float f, float f2, float f3) {
        float max = Math.max(0.0f, Math.min(1.0f, (f3 - f) / (f2 - f)));
        return nsb.B(max, 2.0f, 3.0f, max * max);
    }

    public final void a() {
        if (this.E) {
            this.F = true;
            EditTextBoldCursor editTextBoldCursor = this.b;
            gl.u1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
        }
    }

    public final void b(boolean z) {
        if (this.E == z) {
            return;
        }
        this.E = z;
        this.F = false;
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setEnabled(z);
        editTextBoldCursor.setVisibility(0);
        this.c.setContentDescription(ve6.M0(z ? 2131751998 : 2131745556, null));
        if (!z) {
            gl.u1(editTextBoldCursor);
            editTextBoldCursor.clearFocus();
            editTextBoldCursor.setText("");
        }
        this.e.a(Boolean.valueOf(z));
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.w, z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.setDuration(z ? 380L : 300L);
        this.s.setInterpolator(q53.h);
        this.a.setVisibility(0);
        this.s.addUpdateListener(new y1c(this, (byte) 20));
        this.s.addListener(new hxc(this, (byte) 1));
        this.s.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.s;
        if (valueAnimator != null) {
            this.s = null;
            valueAnimator.cancel();
        }
        float f = this.E ? 1.0f : 0.0f;
        this.w = f;
        this.f.a(Float.valueOf(f));
        float f2 = this.E ? 0.0f : 1.0f;
        View view = this.a;
        view.setAlpha(f2);
        view.setScaleX(this.E ? 0.94f : 1.0f);
        view.setVisibility(this.E ? 4 : 0);
        float f3 = this.E ? 1.0f : 0.0f;
        EditTextBoldCursor editTextBoldCursor = this.b;
        editTextBoldCursor.setAlpha(f3);
        editTextBoldCursor.setTranslationX(0.0f);
        editTextBoldCursor.setVisibility(this.E ? 0 : 4);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float max = Math.max(this.x, this.w);
        if (max > 0.0f) {
            if (max < 1.0f) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(max * 255.0f));
                float f = (max * 0.2f) + 0.8f;
                float M = gl.M(40.0f) / 2.0f;
                canvas.scale(f, f, getWidth() - M, M);
            }
            float M2 = gl.M(40.0f);
            float f2 = M2 / 2.0f;
            float width = getWidth() - f2;
            float width2 = (1.0f - this.w) * (getWidth() - M2);
            float width3 = getWidth();
            RectF rectF = this.r;
            rectF.set(width2, 0.0f, width3, M2);
            ul0 ul0Var = this.y;
            ysb ysbVar = this.d;
            Paint paint = this.h;
            if (ul0Var != null) {
                ul0Var.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.y.draw(canvas);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(ctb.v0(ctb.d6, ysbVar));
                canvas.drawRoundRect(rectF, f2, f2, paint);
            }
            paint.setColor(ctb.v0(ctb.G6, ysbVar));
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(gl.M(1.9f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            float c = c(0.08f, 0.85f, this.w);
            float f3 = 1.0f - c;
            float M3 = gl.M(6.0f) * f3;
            if (M3 > 0.3f) {
                canvas.drawCircle(width - (gl.M(1.5f) * f3), f2 - (gl.M(1.5f) * f3), M3, paint);
            }
            float M4 = (gl.M(2.6f) * f3) - (gl.M(5.0f) * c);
            float M5 = (gl.M(5.0f) * c) + (gl.M(6.5f) * f3);
            canvas.drawLine(width + M4, M4 + f2, width + M5, M5 + f2, paint);
            float M6 = gl.M(5.0f) * c;
            if (M6 > 0.3f) {
                canvas.drawLine(width + M6, f2 - M6, width - M6, f2 + M6, paint);
            }
            paint.setAlpha(Math.round(c(0.3f, 0.9f, this.w) * 255.0f));
            float d = ((1.0f - this.w) * m00.d(80.0f, getWidth(), 0)) + gl.M(22.0f);
            canvas.drawCircle(d - gl.M(1.0f), f2 - gl.M(1.0f), gl.M(5.0f), paint);
            canvas.drawLine(gl.M(3.0f) + d, gl.M(3.0f) + f2, d + gl.M(7.0f), f2 + gl.M(7.0f), paint);
            paint.setAlpha(nr7.d4);
            if (max < 1.0f) {
                canvas.restore();
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        float M = gl.M(14.0f);
        TextPaint textPaint = this.n;
        textPaint.setTextSize(M);
        textPaint.setTypeface(gl.o());
        int M2 = gl.M(62.0f) + ((int) Math.ceil(textPaint.measureText(ve6.M0(2131742546, null)))) + ((int) Math.ceil(textPaint.measureText(ve6.M0(2131742813, null))));
        int size = View.MeasureSpec.getSize(i);
        int min = Math.min(M2, Math.max(0, size - gl.M(48.0f)));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.a.getLayoutParams();
        layoutParams.width = min;
        layoutParams.leftMargin = Math.max(0, Math.min((size - min) / 2, (size - gl.M(48.0f)) - min));
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || super.verifyDrawable(drawable);
    }
}
