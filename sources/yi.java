// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class yi extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ ww7 c;
    public final Object d;
    public final /* synthetic */ ww7 e;
    public final /* synthetic */ ww7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(Context context, uj ujVar, ww7 ww7Var, zn0 zn0Var, ao0 ao0Var) {
        super(context);
        this.c = ww7Var;
        this.e = zn0Var;
        this.f = ao0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        to9.p(textPaint, ul.M(20.0f));
        textPaint.setColor(ujVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((zn0) this.e).getRight() - ul.M(12.0f), (getHeight() / 2.0f) - ul.M(11.0f), (TextPaint) this.d);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        ww7 ww7Var = this.c;
        ww7 ww7Var2 = this.e;
        ww7 ww7Var3 = this.f;
        switch (b) {
            case 0:
                ww7 ww7Var4 = (ww7) this.d;
                this.b = true;
                Point point = ul.q;
                i3 = point.x > point.y ? 3 : 5;
                ww7Var.setItemCount(i3);
                ww7Var4.setItemCount(i3);
                ww7Var2.setItemCount(i3);
                ww7Var3.setItemCount(i3);
                ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var4.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var2.getLayoutParams().height = ul.M(42.0f) * i3;
                ww7Var3.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                ao0 ao0Var = (ao0) ww7Var3;
                zn0 zn0Var = (zn0) ww7Var2;
                this.b = true;
                Point point2 = ul.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ww7Var.setItemCount(i3);
                zn0Var.setItemCount(i3);
                ao0Var.setItemCount(i3);
                ww7Var.getLayoutParams().height = ul.M(42.0f) * i3;
                zn0Var.getLayoutParams().height = ul.M(42.0f) * i3;
                ao0Var.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi(Context context, ww7 ww7Var, ww7 ww7Var2, ww7 ww7Var3, ww7 ww7Var4) {
        super(context);
        this.c = ww7Var;
        this.d = ww7Var2;
        this.e = ww7Var3;
        this.f = ww7Var4;
        this.b = false;
    }
}
