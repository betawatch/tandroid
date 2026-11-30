// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class w06 extends jy7 {
    private Path o3;
    public final /* synthetic */ pf8 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w06(pf8 pf8Var, Context context) {
        super(context);
        this.p3 = pf8Var;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = hl.P;
        rectF.set(hl.V1(r0.D1, barView.getLeft() - getLeft(), 0), hl.V1(r0.D1, barView.getTop() - getTop(), 0), hl.V1(r0.D1, barView.getRight() - getLeft(), getWidth()), hl.V1(r0.D1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, hl.M(32.0f), hl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
