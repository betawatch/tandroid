// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vu7 extends sn8 implements e16 {
    private final Path b;
    public final Matrix c;

    public vu7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // e16
    public final void e(c16 c16Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof in0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((in0) getBackground()).m().transform(matrix, this.b);
        c16Var.a(this.b);
    }
}
