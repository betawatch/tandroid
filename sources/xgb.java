// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class xgb extends FrameLayout {
    public hf8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ imb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgb(imb imbVar, Context context) {
        super(context);
        this.e = imbVar;
    }

    public final void a(boolean z) {
        if (this.d != z) {
            this.d = z;
            invalidate();
            this.a.setIsVisible(z);
            this.e.A();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            super.dispatchDraw(canvas);
        }
    }
}
