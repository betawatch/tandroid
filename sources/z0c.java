// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z0c extends FrameLayout implements tqb {
    public boolean a;
    public df0 b;
    public TextView c;
    public TextView d;

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(hm.L(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(56.0f), TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        df0 df0Var = this.b;
        if (df0Var != null) {
            try {
                if (df0Var.getImageReceiver() == null || !(df0Var.getImageReceiver().t() instanceof tp4)) {
                    return;
                }
                ((tp4) df0Var.getImageReceiver().t()).a(brb.w0(null, brb.c9, false));
                df0Var.invalidate();
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }
}
