// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wi6 extends t1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ wi6(Context context) {
        super(context, (byte) 9);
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

    public wi6(cj6 cj6Var, Context context) {
        super(context, (byte) 9);
    }
}
