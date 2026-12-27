// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w08 extends k79 implements v66 {
    private final Path b;
    public final Matrix c;

    public w08(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // v66
    public final void e(t66 t66Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof eo0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((eo0) getBackground()).m().transform(matrix, this.b);
        t66Var.a(this.b);
    }
}
