// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zkc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ tw5 a;

    public zkc(tw5 tw5Var) {
        this.a = tw5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        tw5 tw5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, tw5Var.a, tw5Var.b, Shader.TileMode.CLAMP);
    }
}
