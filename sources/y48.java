// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y48 extends o38 {
    private Path p3;
    public final /* synthetic */ rkb q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y48(rkb rkbVar, Context context) {
        super(context);
        this.q3 = rkbVar;
        this.p3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.q3.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(r0.e1, barView.getLeft() - getLeft(), 0), bm.X1(r0.e1, barView.getTop() - getTop(), 0), bm.X1(r0.e1, barView.getRight() - getLeft(), getWidth()), bm.X1(r0.e1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
