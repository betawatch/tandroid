// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xic extends FrameLayout implements e8c {
    public boolean a;
    public yg0 b;
    public TextView c;
    public TextView d;

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(cn.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, l8c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
    }

    @Override // e8c
    public final void updateColors() {
        yg0 yg0Var = this.b;
        if (yg0Var != null) {
            try {
                if (yg0Var.getImageReceiver() == null || !(yg0Var.getImageReceiver().s() instanceof ox4)) {
                    return;
                }
                ((ox4) yg0Var.getImageReceiver().s()).a(l8c.v0(null, l8c.W8, false));
                yg0Var.invalidate();
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
