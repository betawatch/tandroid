// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
