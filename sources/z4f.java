// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z4f extends FrameLayout implements tue {
    public boolean a;
    public wf0 b;
    public TextView c;
    public TextView d;

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.W8));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(pm.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.h0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // tue
    public final void updateColors() {
        wf0 wf0Var = this.b;
        if (wf0Var != null) {
            try {
                if (wf0Var.getImageReceiver() == null || !(wf0Var.getImageReceiver().s() instanceof wq4)) {
                    return;
                }
                ((wq4) wf0Var.getImageReceiver().s()).a(ave.v0(null, ave.W8, false));
                wf0Var.invalidate();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
