// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class v4e extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ px5 a;

    public v4e(px5 px5Var) {
        this.a = px5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        px5 px5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, px5Var.a, px5Var.b, Shader.TileMode.CLAMP);
    }
}
