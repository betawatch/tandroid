// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class z7c extends FrameLayout implements oxb {
    public boolean a;
    public mf0 b;
    public TextView c;
    public TextView d;

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, vxb.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        mf0 mf0Var = this.b;
        if (mf0Var != null) {
            try {
                if (mf0Var.getImageReceiver() == null || !(mf0Var.getImageReceiver().t() instanceof ls4)) {
                    return;
                }
                ((ls4) mf0Var.getImageReceiver().t()).a(vxb.v0(null, vxb.W8, false));
                mf0Var.invalidate();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
