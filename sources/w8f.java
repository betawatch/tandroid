// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class w8f extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ xo5 a;

    public w8f(xo5 xo5Var) {
        this.a = xo5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        xo5 xo5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, xo5Var.a, xo5Var.b, Shader.TileMode.CLAMP);
    }
}
