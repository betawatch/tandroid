// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.GestureDetector;
import android.view.animation.OvershootInterpolator;
import android.widget.Scroller;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class yba extends fba {
    public final /* synthetic */ zkb O;
    public final /* synthetic */ eca P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yba(eca ecaVar, zkb zkbVar, Context context) {
        super(context);
        this.P = ecaVar;
        this.O = zkbVar;
        this.x = -1;
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.J = new GestureDetector(new dba(this));
        this.d = new Scroller(context, new OvershootInterpolator());
        this.I = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, vo2.o(-16777216, dv7.p2)});
    }

    @Override // fba
    public final void b(int i) {
        vkb vkbVar;
        eca ecaVar = this.P;
        zba zbaVar = ecaVar.F;
        if (ecaVar.x) {
            return;
        }
        if (zbaVar.getCurrentItem() != i) {
            try {
                zbaVar.x(i, false);
            } catch (Throwable th) {
                mf4.g(th, true);
                zbaVar.getAdapter().g();
                zbaVar.x(i, false);
            }
        }
        zkb zkbVar = this.O;
        if (zkbVar.O0 == null || (vkbVar = zkbVar.u0) == null) {
            return;
        }
        if (i < 10) {
            vkbVar.h(false);
        } else if (i >= this.F.size() - 10) {
            zkbVar.u0.h(true);
        }
    }
}
