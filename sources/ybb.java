// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class ybb extends FrameLayout {
    public ya8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ ehb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ybb(ehb ehbVar, Context context) {
        super(context);
        this.e = ehbVar;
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
