// default package

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w24 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w24(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                w34 w34Var = ((z24) obj).J;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w34Var.f = false;
                        break;
                    }
                } else {
                    w34Var.f = true;
                    break;
                }
                break;
            case 1:
                w34 w34Var2 = ((o14) obj).K;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w34Var2.f = false;
                        break;
                    }
                } else {
                    w34Var2.f = true;
                    break;
                }
                break;
            case 2:
                w34 w34Var3 = ((s34) obj).U;
                if (motionEvent.getAction() != 0) {
                    if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                        w34Var3.f = false;
                        break;
                    }
                } else {
                    w34Var3.f = true;
                    break;
                }
                break;
            default:
                db6 db6Var = (db6) obj;
                bb6 bb6Var = db6Var.K;
                Handler handler = db6Var.O;
                br brVar = db6Var.S;
                int action = motionEvent.getAction();
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                if (action == 0 && brVar != null && brVar.isShowing() && x >= 0 && x < brVar.getWidth() && y >= 0 && y < brVar.getHeight()) {
                    handler.postDelayed(bb6Var, 250L);
                    break;
                } else if (action == 1) {
                    handler.removeCallbacks(bb6Var);
                    break;
                }
                break;
        }
        return false;
    }
}
