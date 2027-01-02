// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zk4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dl4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zk4(dl4 dl4Var, Activity activity, byte b) {
        super(activity);
        this.a = b;
        this.b = dl4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        dl4 dl4Var = this.b;
        switch (b) {
            case 0:
                dl4Var.q.reset();
                dl4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = dl4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + pm.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                dl4Var.b(canvas, false);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                this.b.g();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }
}
