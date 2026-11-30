// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yfa extends l99 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ xga g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yfa(xga xgaVar, Context context, kqb kqbVar, byte b) {
        super(context, kqbVar);
        this.f3 = b;
        this.g3 = xgaVar;
    }

    @Override // l99
    public final boolean H0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        xga xgaVar = this.g3;
        switch (b) {
            case 0:
                if (xgaVar.c2 && xgaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= gl.M(f2) + xgaVar.B2.b) {
                    break;
                }
                break;
            default:
                if (xgaVar.c2 && xgaVar.j2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= gl.M(f2) + xgaVar.B2.b) {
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
        xga xgaVar = this.g3;
        switch (b) {
            case 0:
                l99 l99Var = xgaVar.z1;
                if (l99Var.getVisibility() != 8) {
                    canvas.save();
                    int i = xgaVar.k2;
                    if (xgaVar.c2 && xgaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (l99Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                l99 l99Var2 = xgaVar.z1;
                if (l99Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = xgaVar.k2;
                    if (xgaVar.c2 && xgaVar.j2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, gl.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (l99Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
