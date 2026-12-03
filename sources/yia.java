// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yia extends lc9 {
    public final /* synthetic */ byte f3;
    public final /* synthetic */ yja g3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yia(yja yjaVar, Context context, rtb rtbVar, byte b) {
        super(context, rtbVar);
        this.f3 = b;
        this.g3 = yjaVar;
    }

    @Override // lc9
    public final boolean I0(float f) {
        byte b = this.f3;
        float f2 = 58.0f;
        yja yjaVar = this.g3;
        switch (b) {
            case 0:
                if (yjaVar.Y1 && yjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= ol.M(f2) + yjaVar.x2.b) {
                    break;
                }
                break;
            default:
                if (yjaVar.Y1 && yjaVar.f2[1] != null) {
                    f2 = 111.0f;
                }
                if (f >= ol.M(f2) + yjaVar.x2.b) {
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
        yja yjaVar = this.g3;
        switch (b) {
            case 0:
                lc9 lc9Var = yjaVar.v1;
                if (lc9Var.getVisibility() != 8) {
                    canvas.save();
                    int i = yjaVar.g2;
                    if (yjaVar.Y1 && yjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, ol.M(f) + i, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (lc9Var.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
            default:
                lc9 lc9Var2 = yjaVar.v1;
                if (lc9Var2.getVisibility() != 8) {
                    canvas.save();
                    int i2 = yjaVar.g2;
                    if (yjaVar.Y1 && yjaVar.f2[1] != null) {
                        f = 111.0f;
                    }
                    canvas.clipRect(0, ol.M(f) + i2, getWidth(), getHeight());
                }
                super.draw(canvas);
                if (lc9Var2.getVisibility() != 8) {
                    canvas.restore();
                    break;
                }
                break;
        }
    }
}
