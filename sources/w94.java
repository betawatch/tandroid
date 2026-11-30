// default package

import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class w94 extends View implements fv5 {
    public static void c(float f, RectF rectF, RectF rectF2, RectF rectF3) {
        rectF.set(gl.S1(rectF2.left, rectF3.left, f), gl.S1(rectF2.top, rectF3.top, f), gl.S1(rectF2.right, rectF3.right, f), gl.S1(rectF2.bottom, rectF3.bottom, f));
    }

    public abstract gxe a();

    public abstract float b();

    public abstract void d(float f);
}
