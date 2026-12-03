// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class zia extends mc9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ zja g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zia(zja zjaVar, Context context, stb stbVar, byte b) {
        super(context, stbVar);
        this.f3 = b;
        this.g3 = zjaVar;
    }

    @Override // mc9
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        zja zjaVar = this.g3;
        switch (b) {
            case 0:
                if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= ol.M(f2) + zjaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= ol.M(f2) + zjaVar.x2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.f3;
        float f = 58.0f;
        zja zjaVar = this.g3;
        switch (b) {
            case 0:
                mc9 mc9Var = zjaVar.v1;
                if (mc9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = zjaVar.g2;
                    if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, ol.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (mc9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                mc9 mc9Var2 = zjaVar.v1;
                if (mc9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = zjaVar.g2;
                    if (zjaVar.Y1 && zjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, ol.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (mc9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
