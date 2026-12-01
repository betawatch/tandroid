// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class xbb extends FrameLayout {
    public xa8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ dhb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xbb(dhb dhbVar, Context context) {
        super(context);
        this.e = dhbVar;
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
