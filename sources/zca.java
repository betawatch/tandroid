// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class zca extends gca {
    public final /* synthetic */ qmb O;
    public final /* synthetic */ fda P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zca(fda fdaVar, qmb qmbVar, Context context) {
        super(context);
        this.P = fdaVar;
        this.O = qmbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new eca(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, hp2.o(-16777216, sv7.p2)});
    }

    @Override // gca
    public final void b(int i) {
        mmb mmbVar;
        fda fdaVar = this.P;
        ada adaVar = fdaVar.F;
        if (fdaVar.x) {
            return;
        }
        if (adaVar.getCurrentItem() != i) {
            try {
                adaVar.x(i, false);
            } catch (Throwable th) {
                cg4.g(th, true);
                adaVar.getAdapter().g();
                adaVar.x(i, false);
            }
        }
        qmb qmbVar = this.O;
        if (qmbVar.O0 == null || (mmbVar = qmbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            mmbVar.i(false);
        } else if (i >= this.F.size() - 10) {
            qmbVar.u0.i(true);
        }
    }
}
