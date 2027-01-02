// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ gt7 c;
    public final Object d;
    public final /* synthetic */ gt7 e;
    public final /* synthetic */ gt7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wj(Context context, pk pkVar, gt7 gt7Var, mo0 mo0Var, no0 no0Var) {
        super(context);
        this.c = gt7Var;
        this.e = mo0Var;
        this.f = no0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        s98.n(textPaint, pm.M(20.0f));
        textPaint.setColor(pkVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((mo0) this.e).getRight() - pm.M(12.0f), (getHeight() / 2.0f) - pm.M(11.0f), (TextPaint) this.d);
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
        gt7 gt7Var = this.c;
        gt7 gt7Var2 = this.e;
        gt7 gt7Var3 = this.f;
        switch (b) {
            case 0:
                gt7 gt7Var4 = (gt7) this.d;
                this.b = true;
                Point point = pm.q;
                i3 = point.x > point.y ? 3 : 5;
                gt7Var.setItemCount(i3);
                gt7Var4.setItemCount(i3);
                gt7Var2.setItemCount(i3);
                gt7Var3.setItemCount(i3);
                gt7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var4.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var2.getLayoutParams().height = pm.M(42.0f) * i3;
                gt7Var3.getLayoutParams().height = pm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                no0 no0Var = (no0) gt7Var3;
                mo0 mo0Var = (mo0) gt7Var2;
                this.b = true;
                Point point2 = pm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                gt7Var.setItemCount(i3);
                mo0Var.setItemCount(i3);
                no0Var.setItemCount(i3);
                gt7Var.getLayoutParams().height = pm.M(42.0f) * i3;
                mo0Var.getLayoutParams().height = pm.M(42.0f) * i3;
                no0Var.getLayoutParams().height = pm.M(42.0f) * i3;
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
    public wj(Context context, gt7 gt7Var, gt7 gt7Var2, gt7 gt7Var3, gt7 gt7Var4) {
        super(context);
        this.c = gt7Var;
        this.d = gt7Var2;
        this.e = gt7Var3;
        this.f = gt7Var4;
        this.b = false;
    }
}
