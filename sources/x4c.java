// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class x4c extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ nm5 a;

    public x4c(nm5 nm5Var) {
        this.a = nm5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        nm5 nm5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, nm5Var.a, nm5Var.b, Shader.TileMode.CLAMP);
    }
}
