// default package

import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class x3c extends FrameLayout implements ptb {
    public boolean a;
    public af0 b;
    public TextView c;
    public TextView d;

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.c9));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.a) {
            canvas.drawLine(ol.M(72.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(56.0f), TLObject.FLAG_30));
    }

    @Override // ptb
    public final void updateColors() {
        af0 af0Var = this.b;
        if (af0Var != null) {
            try {
                if (af0Var.getImageReceiver() == null || !(af0Var.getImageReceiver().t() instanceof jr4)) {
                    return;
                }
                ((jr4) af0Var.getImageReceiver().t()).a(xtb.w0(null, xtb.c9, false));
                af0Var.invalidate();
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }
}
