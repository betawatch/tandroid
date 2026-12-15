// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vgb extends FrameLayout {
    public ff8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ gmb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgb(gmb gmbVar, Context context) {
        super(context);
        this.e = gmbVar;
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
