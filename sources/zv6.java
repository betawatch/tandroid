// default package

import android.view.animation.Animation;
import androidx.mediarouter.app.OverlayListView;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zv6 implements Animation.AnimationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iw6 b;

    public /* synthetic */ zv6(iw6 iw6Var, byte b) {
        this.a = b;
        this.b = iw6Var;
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
                iw6 iw6Var = this.b;
                OverlayListView overlayListView = iw6Var.Y;
                ArrayList arrayList = overlayListView.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yx7 yx7Var = (yx7) obj;
                    if (!yx7Var.j) {
                        yx7Var.i = overlayListView.getDrawingTime();
                        yx7Var.j = true;
                    }
                }
                iw6Var.Y.postDelayed(iw6Var.I0, iw6Var.B0);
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
