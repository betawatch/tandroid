// default package

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w02 implements s65 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c b;
    public final /* synthetic */ FrameLayout c;

    public /* synthetic */ w02(c cVar, FrameLayout frameLayout, byte b) {
        this.a = b;
        this.b = cVar;
        this.c = frameLayout;
    }

    @Override // s65
    public final void b(Canvas canvas) {
        pt1 pt1Var;
        byte b = this.a;
        FrameLayout frameLayout = this.c;
        c cVar = this.b;
        cVar.getClass();
        switch (b) {
            case 0:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                b6b b6bVar = chatActivityEnterView.e2;
                b6bVar.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage = b6bVar.getBackgroundImage();
                if (backgroundImage != null) {
                    backgroundImage.draw(canvas);
                }
                rx1 rx1Var = chatActivityEnterView.H3;
                pt1Var = rx1Var != null ? rx1Var.E0 : null;
                if (pt1Var != null && pt1Var.getWidth() > 0) {
                    canvas.translate(pt1Var.getX(), pt1Var.getY());
                    pt1Var.draw(canvas);
                }
                canvas.restore();
                break;
            default:
                frameLayout.getLocationInWindow(new int[2]);
                ChatActivityEnterView chatActivityEnterView2 = cVar.a;
                b6b b6bVar2 = chatActivityEnterView2.e2;
                b6bVar2.getLocationInWindow(new int[2]);
                canvas.save();
                canvas.translate(r4[0] - r0[0], r4[1] - r0[1]);
                Drawable backgroundImage2 = b6bVar2.getBackgroundImage();
                if (backgroundImage2 != null) {
                    backgroundImage2.draw(canvas);
                }
                rx1 rx1Var2 = chatActivityEnterView2.H3;
                pt1Var = rx1Var2 != null ? rx1Var2.E0 : null;
                if (pt1Var != null && pt1Var.getWidth() > 0) {
                    canvas.translate(pt1Var.getX(), pt1Var.getY());
                    pt1Var.draw(canvas);
                }
                canvas.restore();
                break;
        }
    }
}
