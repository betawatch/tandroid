// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class yz6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i07 b;

    public /* synthetic */ yz6(i07 i07Var, byte b) {
        this.a = b;
        this.b = i07Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        switch (this.a) {
            case 0:
                this.b.j(true);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        byte b = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        switch (this.a) {
            case 0:
                break;
            default:
                i07 i07Var = this.b;
                OverlayListView overlayListView = i07Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    t18 t18Var = (t18) obj;
                    if (!t18Var.j) {
                        t18Var.i = overlayListView.getDrawingTime();
                        t18Var.j = true;
                    }
                }
                i07Var.V.postDelayed(i07Var.F0, i07Var.y0);
                break;
        }
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
