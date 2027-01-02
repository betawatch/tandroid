// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zz7 extends FrameLayout {
    public float a;
    public float b;
    private Path c;
    public final /* synthetic */ r98 d;
    public final /* synthetic */ j8b e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz7(j8b j8bVar, Context context, r98 r98Var) {
        super(context);
        this.e = j8bVar;
        this.d = r98Var;
        this.c = new Path();
        setWillNotDraw(false);
        Paint paint = j8bVar.d1;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pm.M(2.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ViewGroup barView;
        Canvas canvas2;
        super.onDraw(canvas);
        j8b j8bVar = this.e;
        ceb cebVar = j8bVar.g1;
        Paint paint = j8bVar.e1;
        Paint paint2 = j8bVar.d1;
        Paint paint3 = j8bVar.f1;
        barView = j8bVar.getBarView();
        RectF rectF = pm.P;
        int left = barView.getLeft();
        b08 b08Var = j8bVar.c1;
        rectF.set(pm.Y1(j8bVar.j1, left, b08Var.getLeft()), pm.Y1(j8bVar.j1, barView.getTop(), b08Var.getTop()), pm.Y1(j8bVar.j1, barView.getRight(), b08Var.getRight()), pm.Y1(j8bVar.j1, barView.getBottom(), b08Var.getBottom()));
        float Y1 = pm.Y1(j8bVar.j1, pm.M(32.0f), pm.M(24.0f));
        canvas.drawRoundRect(rectF, Y1, Y1, j8bVar.k1);
        if (barView.getChildCount() < 1 || j8bVar.j1 == 1.0f) {
            return;
        }
        canvas.save();
        canvas.translate(barView.getLeft(), barView.getTop());
        View childAt = barView.getChildAt(0);
        if (barView instanceof zy7) {
            childAt = ((zy7) barView).getColorClickableView();
        }
        if (childAt.getAlpha() != 0.0f) {
            canvas.scale(childAt.getScaleX(), childAt.getScaleY(), childAt.getPivotX(), childAt.getPivotY());
            paint2.setAlpha((int) (childAt.getAlpha() * (1.0f - j8bVar.j1) * 255.0f));
            int width = (childAt.getWidth() - childAt.getPaddingLeft()) - childAt.getPaddingRight();
            int height = (childAt.getHeight() - childAt.getPaddingTop()) - childAt.getPaddingBottom();
            float x = (width / 2.0f) + childAt.getX() + childAt.getPaddingLeft();
            float y = (height / 2.0f) + childAt.getY() + childAt.getPaddingTop();
            int i = cebVar.a;
            int i2 = j8bVar.D0;
            View view = childAt;
            if (i2 != -1) {
                ViewGroup viewGroup = i2 == 0 ? j8bVar.O0 : i2 == 2 ? j8bVar.P0 : null;
                View childAt2 = (viewGroup == null ? barView : viewGroup).getChildAt(0);
                if (viewGroup instanceof zy7) {
                    childAt2 = ((zy7) viewGroup).getColorClickableView();
                }
                x = pm.V1(x, (((childAt2.getWidth() - childAt2.getPaddingLeft()) - childAt2.getPaddingRight()) / 2.0f) + childAt2.getX() + childAt2.getPaddingLeft(), j8bVar.E0);
                y = pm.V1(y, (((childAt2.getHeight() - childAt2.getPaddingTop()) - childAt2.getPaddingBottom()) / 2.0f) + childAt2.getY() + childAt2.getPaddingTop(), j8bVar.E0);
            }
            if (b08Var != null && b08Var.getChildCount() > 0) {
                View childAt3 = b08Var.getChildAt(0);
                x = pm.V1(x, (childAt3.getWidth() / 2.0f) + childAt3.getX() + (b08Var.getX() - barView.getLeft()), j8bVar.j1);
                y = pm.V1(y, (childAt3.getHeight() / 2.0f) + childAt3.getY() + (b08Var.getY() - barView.getTop()), j8bVar.j1);
                i = im2.f(j8bVar.j1, cebVar.a, this.d.b(0));
            }
            if (x != this.a || y != this.b) {
                this.a = x;
                this.b = y;
                paint2.setShader(new SweepGradient(x, y, new int[]{-1356981, -1146130, -10452764, -16711681, -7352832, -256, -23296, -1356981}, (float[]) null));
            }
            float min = (Math.min(width, height) / 2.0f) - pm.M(0.5f);
            if (b08Var != null && b08Var.getChildCount() > 0) {
                View childAt4 = b08Var.getChildAt(0);
                min = pm.V1(min, (Math.min((childAt4.getWidth() - childAt4.getPaddingLeft()) - childAt4.getPaddingRight(), (childAt4.getHeight() - childAt4.getPaddingTop()) - childAt4.getPaddingBottom()) / 2.0f) - pm.M(2.0f), j8bVar.j1);
            }
            float f = min;
            rectF.set(x - f, y - f, x + f, y + f);
            canvas2 = canvas;
            canvas2.drawArc(rectF, 0.0f, 360.0f, false, paint2);
            paint.setColor(i);
            paint.setAlpha((int) (view.getAlpha() * paint.getAlpha()));
            paint3.setColor(i);
            paint3.setAlpha((int) (view.getAlpha() * 255.0f));
            float M = f - pm.M(3.0f);
            if (b08Var != null && b08Var.getSelectedColorIndex() != 0) {
                M = pm.V1(f - pm.M(3.0f), pm.M(2.0f) + f, j8bVar.j1);
            }
            sy7.J1(x, y, M, paint.getColor(), canvas2);
            if (b08Var != null && b08Var.getSelectedColorIndex() == 0) {
                paint3.setAlpha((int) (view.getAlpha() * paint3.getAlpha() * j8bVar.j1));
                canvas2.drawCircle(x, y, s98.t(1.0f, j8bVar.j1, paint3.getStrokeWidth() + pm.M(3.0f), f), paint3);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        a08 a08Var = this.e.y0;
        if (a08Var != null) {
            a08Var.invalidate();
        }
    }
}
