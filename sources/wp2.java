// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wp2 extends FrameLayout implements fwb {
    public final lf0 a;

    public wp2(Context context) {
        super(context);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        lf0Var.setRoundRadius(bm.M(20.0f));
        addView(lf0Var, k1f.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = nwb.R0;
        lf0 lf0Var = this.a;
        mt3.a(canvas, drawable, (lf0Var.getWidth() / 2.0f) + lf0Var.getLeft(), (lf0Var.getHeight() / 2.0f) + lf0Var.getTop(), lf0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(136.0f), TLObject.FLAG_30));
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // fwb
    public final void updateColors() {
    }
}
