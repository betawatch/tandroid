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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wv8 extends TextView {
    public final /* synthetic */ byte a = 1;
    public final Object b;
    public final Object c;
    public final /* synthetic */ FrameLayout d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv8(psc pscVar, Context context) {
        super(context);
        this.d = pscVar;
        Paint paint = new Paint();
        this.b = paint;
        this.c = new Paint[pscVar.e.length];
        xm7 xm7Var = pscVar.S;
        xm7Var.setBounds(0, 0, 80, 80);
        xm7 xm7Var2 = pscVar.T;
        xm7Var2.setBounds(0, 0, 80, 80);
        dq dqVar = pscVar.Q;
        dqVar.j(0.0f, 0.0f, 80.0f, 80.0f);
        dq dqVar2 = pscVar.R;
        dqVar2.j(0.0f, 0.0f, 80.0f, 80.0f);
        xm7Var.x = ru7.d4;
        xm7Var2.x = ru7.d4;
        Canvas canvas = (Canvas) dqVar.b;
        PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
        canvas.drawColor(0, mode);
        ((Canvas) dqVar2.b).drawColor(0, mode);
        xm7Var.draw((Canvas) dqVar.b);
        xm7Var2.draw((Canvas) dqVar2.b);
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
                psc pscVar = (psc) frameLayout;
                wv8 wv8Var = pscVar.c;
                pscVar.Q.j(-getX(), -getY(), pscVar.getWidth() - getX(), pscVar.getHeight() - getY());
                pscVar.R.j(-getX(), -getY(), pscVar.getWidth() - getX(), pscVar.getHeight() - getY());
                RectF rectF = am.P;
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                Paint[] paintArr = (Paint[]) obj;
                paintArr[pscVar.w].setAlpha(ru7.d4);
                float M = am.M(8.0f) + ((int) ((1.0f - pscVar.E) * (am.M(26.0f) - am.M(8.0f))));
                canvas.drawRoundRect(rectF, M, M, paintArr[pscVar.w]);
                float f = pscVar.s;
                if (f > 0.0f && (i = pscVar.w + 1) < paintArr.length) {
                    paintArr[i].setAlpha((int) (f * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paintArr[pscVar.w + 1]);
                }
                float f2 = pscVar.E;
                if (f2 < 1.0f) {
                    paint.setAlpha((int) ((1.0f - f2) * 255.0f));
                    canvas.drawRoundRect(rectF, M, M, paint);
                }
                super.onDraw(canvas);
                if (pscVar.P) {
                    canvas.drawText(jh6.M0(2131742811, null), getWidth() / 2, (int) ((getHeight() / 2) - ((wv8Var.getPaint().ascent() + wv8Var.getPaint().descent()) / 2.0f)), wv8Var.getPaint());
                    break;
                }
                break;
            default:
                RectF rectF2 = (RectF) obj2;
                rectF2.set(0.0f, 0.0f, getWidth(), getHeight());
                muc mucVar = (muc) frameLayout;
                rrc rrcVar = (rrc) obj;
                rrcVar.d(((View) mucVar.getParent()).getX() + mucVar.getX() + ((View) getParent()).getX() + getX(), ((View) mucVar.getParent()).getY() + mucVar.getY() + ((View) getParent()).getY() + getY());
                canvas.drawRoundRect(rectF2, am.M(16.0f), am.M(16.0f), rrcVar.b());
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        switch (this.a) {
            case 0:
                psc pscVar = (psc) this.d;
                dq dqVar = pscVar.Q;
                super.onSizeChanged(i, i2, i3, i4);
                int i5 = 0;
                while (true) {
                    Paint[] paintArr = (Paint[]) this.c;
                    if (i5 >= paintArr.length) {
                        break;
                    } else {
                        if (i5 == 0) {
                            paintArr[i5] = (Paint) dqVar.a;
                        } else if (i5 == 1) {
                            paintArr[i5] = (Paint) pscVar.R.a;
                        } else {
                            paintArr[i5] = (Paint) dqVar.a;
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
    public wv8(muc mucVar, Activity activity, rrc rrcVar) {
        super(activity);
        this.d = mucVar;
        this.c = rrcVar;
        this.b = new RectF();
        rrcVar.a(this);
    }
}
