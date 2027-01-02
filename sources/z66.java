// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z66 extends t1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ z66(Context context) {
        super(context, (byte) 13);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.b) {
            case 0:
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                invalidate();
                break;
        }
    }

    public z66(f76 f76Var, Context context) {
        super(context, (byte) 13);
    }
}
