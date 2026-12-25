// default package

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class vlc extends ShapeDrawable.ShaderFactory {
    public final /* synthetic */ wx5 a;

    public vlc(wx5 wx5Var) {
        this.a = wx5Var;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        wx5 wx5Var = this.a;
        return new LinearGradient(0.0f, 0.0f, 0.0f, i2, wx5Var.a, wx5Var.b, Shader.TileMode.CLAMP);
    }
}
