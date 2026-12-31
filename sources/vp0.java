// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vp0 extends View {
    public final /* synthetic */ byte a = 0;
    public final mi2 b;

    public vp0(Activity activity) {
        super(activity);
        this.b = new mi2(pm.M(30.0f), pm.M(3.0f), ave.v0(null, ave.g5, false));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        byte b = this.a;
        mi2 mi2Var = this.b;
        switch (b) {
            case 0:
                mi2Var.setBounds(0, 0, getWidth(), getHeight());
                mi2Var.b(ave.v0(null, ave.g5, false));
                mi2Var.setAlpha(ws7.d4);
                mi2Var.draw(canvas);
                invalidate();
                super.onDraw(canvas);
                break;
            default:
                int M = pm.M(1.0f);
                mi2Var.setBounds(M, M, (getWidth() - M) - M, (getHeight() - M) - M);
                mi2Var.draw(canvas);
                invalidate();
                break;
        }
    }

    public vp0(Context context) {
        super(context);
        this.b = new mi2(pm.M(36.0f), pm.M(2.0f), -13522392);
    }
}
