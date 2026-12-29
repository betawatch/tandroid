// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class w65 extends BitmapShader {
    public final Bitmap a;
    public final x65 b;
    public final Matrix c;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w65(Bitmap bitmap) {
        super(bitmap, r0, r0);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new x65();
        this.c = new Matrix();
        this.a = bitmap;
        if (Build.VERSION.SDK_INT >= 33) {
            setFilterMode(2);
        }
    }
}
