// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wma extends gg9 {
    public final /* synthetic */ byte g3;
    public final /* synthetic */ wna h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wma(wna wnaVar, Context context, cyb cybVar, byte b) {
        super(context, cybVar);
        this.g3 = b;
        this.h3 = wnaVar;
    }

    @Override // gg9
    public final boolean K0(float f) {
        byte b = this.g3;
        float f2 = 58.0f;
        wna wnaVar = this.h3;
        switch (b) {
            case 0:
                if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + wnaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= bm.M(f2) + wnaVar.x2.b) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        byte b = this.g3;
        float f = 58.0f;
        wna wnaVar = this.h3;
        switch (b) {
            case 0:
                gg9 gg9Var = wnaVar.v1;
                if (gg9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = wnaVar.g2;
                    if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (gg9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                gg9 gg9Var2 = wnaVar.v1;
                if (gg9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = wnaVar.g2;
                    if (wnaVar.Y1 && wnaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, bm.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (gg9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
