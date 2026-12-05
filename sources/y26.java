// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y26 extends l18 {
    private Path o3;
    public final /* synthetic */ ri8 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y26(ri8 ri8Var, Context context) {
        super(context);
        this.p3 = ri8Var;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = pl.P;
        rectF.set(pl.W1(r0.H1, barView.getLeft() - getLeft(), 0), pl.W1(r0.H1, barView.getTop() - getTop(), 0), pl.W1(r0.H1, barView.getRight() - getLeft(), getWidth()), pl.W1(r0.H1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, pl.M(32.0f), pl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
