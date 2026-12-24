// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zac extends FrameLayout implements h0c {
    public boolean a;
    public mf0 b;
    public TextView c;
    public TextView d;

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(bm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // h0c
    public final void updateColors() {
        mf0 mf0Var = this.b;
        if (mf0Var != null) {
            try {
                if (mf0Var.getImageReceiver() == null || !(mf0Var.getImageReceiver().s() instanceof os4)) {
                    return;
                }
                ((os4) mf0Var.getImageReceiver().s()).a(p0c.v0(null, p0c.W8, false));
                mf0Var.invalidate();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }
}
