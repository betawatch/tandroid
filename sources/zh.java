// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Region;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zh extends bf0 {
    final Path H;

    public zh(Context context) {
        super(context);
        this.H = new Path();
    }

    @Override // bf0, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        this.H.rewind();
        this.H.addCircle(pl.M(54.0f), pl.M(53.0f), pl.M(14.0f), Path.Direction.CW);
        canvas.clipPath(this.H, Region.Op.DIFFERENCE);
        super.onDraw(canvas);
        canvas.restore();
    }
}
