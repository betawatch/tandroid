// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class v68 extends k58 {
    private Path o3;
    public final /* synthetic */ bnb p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v68(bnb bnbVar, Context context) {
        super(context);
        this.p3 = bnbVar;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.Y1(r0.g1, barView.getLeft() - getLeft(), 0), bm.Y1(r0.g1, barView.getTop() - getTop(), 0), bm.Y1(r0.g1, barView.getRight() - getLeft(), getWidth()), bm.Y1(r0.g1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
