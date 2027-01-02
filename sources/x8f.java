// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x8f extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ zm5 a;

    public x8f(zm5 zm5Var) {
        this.a = zm5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        zm5 zm5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, zm5Var.a, zm5Var.b, Shader.TileMode.CLAMP);
    }
}
