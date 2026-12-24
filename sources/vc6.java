// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vc6 extends u1 {
    public final /* synthetic */ byte b = 1;

    public /* synthetic */ vc6(Context context) {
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

    public vc6(bd6 bd6Var, Context context) {
        super(context, (byte) 9);
    }
}
