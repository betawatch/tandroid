// default package

import android.content.Context;
import android.graphics.Canvas;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class web extends FrameLayout {
    public bf8 a;
    public long b;
    public ArrayList c;
    public boolean d;
    public final /* synthetic */ gkb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public web(gkb gkbVar, Context context) {
        super(context);
        this.e = gkbVar;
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
