// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class x07 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g17 b;

    public /* synthetic */ x07(g17 g17Var, byte b) {
        this.a = b;
        this.b = g17Var;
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
                g17 g17Var = this.b;
                OverlayListView overlayListView = g17Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    h38 h38Var = (h38) obj;
                    if (!h38Var.j) {
                        h38Var.i = overlayListView.getDrawingTime();
                        h38Var.j = true;
                    }
                }
                g17Var.Y.postDelayed(g17Var.I0, g17Var.B0);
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
