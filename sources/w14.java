// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w14 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w14(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a34 a34Var = ((a24) obj).G;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        a34Var.f = false;
                        break;
                    }
                } else {
                    a34Var.f = true;
                    break;
                }
                break;
            case 1:
                a34 a34Var2 = ((o24) obj).H;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        a34Var2.f = false;
                        break;
                    }
                } else {
                    a34Var2.f = true;
                    break;
                }
                break;
            case 2:
                a34 a34Var3 = ((v24) obj).R;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        a34Var3.f = false;
                        break;
                    }
                } else {
                    a34Var3.f = true;
                    break;
                }
                break;
            default:
                y96 y96Var = (y96) obj;
                w96 w96Var = y96Var.H;
                Handler handler = y96Var.L;
                np npVar = y96Var.P;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && npVar != null && npVar.isShowing() && x >= 0 && x < npVar.getWidth() && y >= 0 && y < npVar.getHeight()) {
                    handler.postDelayed(w96Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(w96Var);
                    break;
                }
                break;
        }
        return false;
    }
}
