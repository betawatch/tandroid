// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yxb extends FrameLayout {
    public final /* synthetic */ byte a;
    public final RectF b;
    public final /* synthetic */ zyb c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yxb(zyb zybVar, Context context, byte b) {
        super(context);
        this.a = b;
        switch (b) {
            case 1:
                this.c = zybVar;
                super(context);
                this.b = new RectF();
                break;
            default:
                this.c = zybVar;
                this.b = new RectF();
                break;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        zyb zybVar = this.c;
        RectF rectF = this.b;
        switch (b) {
            case 0:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yxb yxbVar = zybVar.F0;
                pyb pybVar = zybVar.z0;
                ayb aybVar = zybVar.a;
                jwb.s(yxbVar, pybVar, aybVar);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar.e("paintChatActionBackground"));
                if (jwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
            default:
                rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
                yxb yxbVar2 = zybVar.G0;
                pyb pybVar2 = zybVar.z0;
                ayb aybVar2 = zybVar.a;
                jwb.s(yxbVar2, pybVar2, aybVar2);
                canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar2.e("paintChatActionBackground"));
                if (jwb.d1()) {
                    canvas.drawRoundRect(rectF, getMeasuredHeight() / 2, getMeasuredHeight() / 2, aybVar2.e("paintChatActionBackgroundDarken"));
                    break;
                }
                break;
        }
    }
}
