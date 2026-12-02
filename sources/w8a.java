// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class w8a extends d8a {
    public final /* synthetic */ ohb O;
    public final /* synthetic */ c9a P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8a(c9a c9aVar, ohb ohbVar, Context context) {
        super(context);
        this.P = c9aVar;
        this.O = ohbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new b8a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, yn2.o(-16777216, or7.p2)});
    }

    @Override // d8a
    public final void b(int i) {
        khb khbVar;
        c9a c9aVar = this.P;
        x8a x8aVar = c9aVar.F;
        if (c9aVar.x) {
            return;
        }
        if (x8aVar.getCurrentItem() != i) {
            try {
                x8aVar.x(i, false);
            } catch (Throwable th) {
                zd4.g(th, true);
                x8aVar.getAdapter().g();
                x8aVar.x(i, false);
            }
        }
        ohb ohbVar = this.O;
        if (ohbVar.O0 == null || (khbVar = ohbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            khbVar.j(false);
        } else if (i >= this.F.size() - 10) {
            ohbVar.u0.j(true);
        }
    }
}
