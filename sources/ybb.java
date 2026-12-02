// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
