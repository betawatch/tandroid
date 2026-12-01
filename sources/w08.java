// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class w08 extends oz7 {
    private Path o3;
    public final /* synthetic */ zfb p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w08(zfb zfbVar, Context context) {
        super(context);
        this.p3 = zfbVar;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = gl.P;
        rectF.set(gl.V1(r0.t1, barView.getLeft() - getLeft(), 0), gl.V1(r0.t1, barView.getTop() - getTop(), 0), gl.V1(r0.t1, barView.getRight() - getLeft(), getWidth()), gl.V1(r0.t1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, gl.M(32.0f), gl.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
