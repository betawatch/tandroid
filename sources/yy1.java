// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yy1 implements View.OnTouchListener {
    public final /* synthetic */ byte a = 2;
    public final Rect b = new Rect();
    public final /* synthetic */ zu7 c;

    public yy1(qf8 qf8Var) {
        this.c = qf8Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zy1 zy1Var;
        o8 o8Var;
        o8 o8Var2;
        byte b = this.a;
        zu7 zu7Var = this.c;
        Rect rect = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) zu7Var;
                if (motionEvent.getActionMasked() == 0 && (zy1Var = chatActivityEnterView.O0) != null && zy1Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        chatActivityEnterView.O0.dismiss();
                        break;
                    }
                }
                break;
            case 1:
                qf8 qf8Var = (qf8) zu7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var = qf8Var.L) != null && o8Var.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        qf8Var.L.d(true);
                        break;
                    }
                }
                break;
            default:
                eh8 eh8Var = (eh8) zu7Var;
                if (motionEvent.getActionMasked() == 0 && (o8Var2 = eh8Var.n0) != null && o8Var2.isShowing()) {
                    view.getHitRect(rect);
                    if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                        eh8Var.n0.d(true);
                        break;
                    }
                }
                break;
        }
        return false;
    }

    public yy1(eh8 eh8Var) {
        this.c = eh8Var;
    }

    public yy1(ChatActivityEnterView chatActivityEnterView) {
        this.c = chatActivityEnterView;
    }
}
