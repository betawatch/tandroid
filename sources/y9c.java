// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class y9c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ yp5 a;

    public y9c(yp5 yp5Var) {
        this.a = yp5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        yp5 yp5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, yp5Var.a, yp5Var.b, Shader.TileMode.CLAMP);
    }
}
