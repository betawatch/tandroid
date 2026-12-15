// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yw8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw8(quc qucVar, Context context) {
        super(context);
        this.d = qucVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[qucVar.e.length];
        xn7 xn7Var = qucVar.S;
        xn7Var.setBounds(0, 0, 80, 80);
        xn7 xn7Var2 = qucVar.T;
        xn7Var2.setBounds(0, 0, 80, 80);
        eq eqVar = qucVar.Q;
        eqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        eq eqVar2 = qucVar.R;
        eqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        xn7Var.x = rv7.d4;
        xn7Var2.x = rv7.d4;
        Canvas canvas = (Canvas) eqVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) eqVar2.b).drawColor(0, mode);
        xn7Var.draw((Canvas) eqVar.b);
        xn7Var2.draw((Canvas) eqVar2.b);
        paint.setColor(-1);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        byte b = this.a;
        Object obj = this.c;
        FrameLayout frameLayout = this.d;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                Paint paint = (Paint) obj2;
                quc qucVar = (quc) frameLayout;
                yw8 yw8Var = qucVar.c;
                qucVar.Q.j(-getX(), -getY(), qucVar.getWidth() - getX(), qucVar.getHeight() - getY());
                qucVar.R.j(-getX(), -getY(), qucVar.getWidth() - getX(), qucVar.getHeight() - getY());
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[qucVar.w].setAlpha(rv7.d4);
                float M = bm.M(8.0f) + ((int) ((1.0f - qucVar.E) * (bm.M(26.0f) - bm.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[qucVar.w]);
                float f = qucVar.s;
                if (f > 0.0f && (i = qucVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[qucVar.w + 1]);
                }
                float f2 = qucVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (qucVar.P) {
                    canvas.drawText(hi6.M0(2131742794, null), getWidth() / 2, (int) ((getHeight() / 2) - ((yw8Var.getPaint().ascent() + yw8Var.getPaint().descent()) / 2.0f)), yw8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                nwc nwcVar = (nwc) frameLayout;
                stc stcVar = (stc) obj;
                stcVar.d(((View) nwcVar.getParent()).getX() + nwcVar.getX() + ((View) getParent()).getX() + getX(), ((View) nwcVar.getParent()).getY() + nwcVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), stcVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                quc qucVar = (quc) this.d;
                eq eqVar = qucVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) eqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) qucVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) eqVar.a;
                        }
                        i5++;
                    }
                }
            default:
                super.onSizeChanged(i, i2, i3, i4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yw8(nwc nwcVar, Activity activity, stc stcVar) {
        super(activity);
        this.d = nwcVar;
        this.c = stcVar;
        this.b = new RectF();
        stcVar.a(this);
    }
}
