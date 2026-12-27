// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xa5 extends BitmapShader {
    public final Bitmap a;
    public final ya5 b;
    public final Matrix c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xa5(Bitmap bitmap) {
        super(bitmap, r0, r0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new ya5();
        this.c = new Matrix();
        this.a = bitmap;
        if (Build.VERSION.SDK_INT >= 33) {
            setFilterMode(2);
        }
    }
}
