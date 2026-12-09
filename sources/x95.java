// default package

import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x95 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x95(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ii4) obj).run();
                break;
            case 1:
                ((h36) obj).d();
                break;
            case 2:
                String str = LaunchActivity.C1;
                int measuredHeight = ((View) obj).getMeasuredHeight();
                StringBuilder m = op9.m(measuredHeight, "height = ", " displayHeight = ");
                Point point = bm.q;
                k10.q(point.y, m);
                int i = (measuredHeight - bm.n) - bm.m;
                if (i > bm.M(100.0f) && i < point.y && bm.M(100.0f) + i > point.y) {
                    point.y = i;
                    if (o21.a) {
                        k10.q(point.y, new StringBuilder("fix display size y to "));
                        break;
                    }
                }
                break;
            case 3:
                dzb dzbVar = (dzb) obj;
                dzbVar.R = SystemClock.elapsedRealtime() + 1500;
                dzbVar.m0.invalidate();
                break;
            default:
                d4d d4dVar = (d4d) obj;
                PopupWindow popupWindow = d4dVar.s;
                if (popupWindow != null && popupWindow.isShowing()) {
                    d4dVar.c();
                    break;
                }
                break;
        }
    }
}
