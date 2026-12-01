// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class v8a extends c8a {
    public final /* synthetic */ nhb O;
    public final /* synthetic */ b9a P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8a(b9a b9aVar, nhb nhbVar, Context context) {
        super(context);
        this.P = b9aVar;
        this.O = nhbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new a8a(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, yn2.o(-16777216, nr7.p2)});
    }

    @Override // c8a
    public final void b(int i) {
        jhb jhbVar;
        b9a b9aVar = this.P;
        w8a w8aVar = b9aVar.F;
        if (b9aVar.x) {
            return;
        }
        if (w8aVar.getCurrentItem() != i) {
            try {
                w8aVar.x(i, false);
            } catch (Throwable th) {
                ae4.g(th, true);
                w8aVar.getAdapter().g();
                w8aVar.x(i, false);
            }
        }
        nhb nhbVar = this.O;
        if (nhbVar.O0 == null || (jhbVar = nhbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            jhbVar.j(false);
        } else if (i >= this.F.size() - 10) {
            nhbVar.u0.j(true);
        }
    }
}
