// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class yca extends fca {
    public final /* synthetic */ nmb O;
    public final /* synthetic */ eda P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yca(eda edaVar, nmb nmbVar, Context context) {
        super(context);
        this.P = edaVar;
        this.O = nmbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new dca(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, hp2.o(-16777216, rv7.p2)});
    }

    @Override // fca
    public final void b(int i) {
        jmb jmbVar;
        eda edaVar = this.P;
        zca zcaVar = edaVar.F;
        if (edaVar.x) {
            return;
        }
        if (zcaVar.getCurrentItem() != i) {
            try {
                zcaVar.x(i, false);
            } catch (Throwable th) {
                bg4.g(th, true);
                zcaVar.getAdapter().g();
                zcaVar.x(i, false);
            }
        }
        nmb nmbVar = this.O;
        if (nmbVar.O0 == null || (jmbVar = nmbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            jmbVar.i(false);
        } else if (i >= this.F.size() - 10) {
            nmbVar.u0.i(true);
        }
    }
}
