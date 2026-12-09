// default package

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xs7 extends mz8 implements tz5 {
    private final Path b;
    public final Matrix c;

    public xs7(Context context) {
        super(context);
        this.b = new Path();
        this.c = new Matrix();
    }

    @Override // tz5
    public final void d(rz5 rz5Var) {
        if (getAlpha() <= 0.0f || !(getBackground() instanceof qm0)) {
            return;
        }
        float scaleX = getScaleX();
        float scaleY = getScaleY();
        Matrix matrix = this.c;
        matrix.setScale(scaleX, scaleY);
        ((qm0) getBackground()).m().transform(matrix, this.b);
        rz5Var.a(this.b);
    }
}
