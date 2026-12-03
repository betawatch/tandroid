// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class x3c extends FrameLayout implements ptb {
    public boolean a;
    public bf0 b;
    public TextView c;
    public TextView d;

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(pl.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        bf0 bf0Var = this.b;
        if (bf0Var != null) {
            try {
                if (bf0Var.getImageReceiver() == null || !(bf0Var.getImageReceiver().t() instanceof kr4)) {
                    return;
                }
                ((kr4) bf0Var.getImageReceiver().t()).a(wtb.w0(null, wtb.c9, false));
                bf0Var.invalidate();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
