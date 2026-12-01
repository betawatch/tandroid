// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zo2 extends FrameLayout implements xsb {
    public final ne0 a;

    public zo2(Context context) {
        super(context);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var, vxe.d(72, 72.0f, 81, 0.0f, 0.0f, 0.0f, 28.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Drawable drawable = etb.R0;
        ne0 ne0Var = this.a;
        is3.a(canvas, drawable, (ne0Var.getWidth() / 2.0f) + ne0Var.getLeft(), (ne0Var.getHeight() / 2.0f) + ne0Var.getTop(), ne0Var.getHeight());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(136.0f), TLObject.FLAG_30));
    }

    @Override // xsb
    public final void updateColors() {
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
