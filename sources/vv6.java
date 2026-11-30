// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vv6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw6 b;

    public /* synthetic */ vv6(fw6 fw6Var, byte b) {
        this.a = b;
        this.b = fw6Var;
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
                fw6 fw6Var = this.b;
                OverlayListView overlayListView = fw6Var.V;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jw7 jw7Var = (jw7) obj;
                    if (!jw7Var.j) {
                        jw7Var.i = overlayListView.getDrawingTime();
                        jw7Var.j = true;
                    }
                }
                fw6Var.V.postDelayed(fw6Var.F0, fw6Var.y0);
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
