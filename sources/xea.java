// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class xea extends dea {
    public final /* synthetic */ qob O;
    public final /* synthetic */ dfa P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xea(dfa dfaVar, qob qobVar, Context context) {
        super(context);
        this.P = dfaVar;
        this.O = qobVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new bea(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, fp2.p(-16777216, xw7.p2)});
    }

    @Override // dea
    public final void b(int i) {
        mob mobVar;
        dfa dfaVar = this.P;
        yea yeaVar = dfaVar.F;
        if (dfaVar.x) {
            return;
        }
        if (yeaVar.getCurrentItem() != i) {
            try {
                yeaVar.x(i, false);
            } catch (Throwable th) {
                zf4.g(th, true);
                yeaVar.getAdapter().g();
                yeaVar.x(i, false);
            }
        }
        qob qobVar = this.O;
        if (qobVar.O0 == null || (mobVar = qobVar.u0) == null) {
            return;
        }
        if (i < 10) {
            mobVar.h(false);
        } else if (i >= this.F.size() - 10) {
            qobVar.u0.h(true);
        }
    }
}
