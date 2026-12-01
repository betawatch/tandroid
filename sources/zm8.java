// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zm8 extends yc2 {
    public final /* synthetic */ byte Md;
    public final /* synthetic */ int Nd;
    public final /* synthetic */ int Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm8(Context context, int i, atb atbVar, int i2, int i3, byte b) {
        super(context, i, false, null, atbVar);
        this.Md = b;
        this.Nd = i2;
        this.Od = i3;
    }

    @Override // yc2
    public final void j1(Canvas canvas) {
        switch (this.Md) {
            case 0:
                this.S4 = 0;
                this.T4 = this.Q4.size() - 1;
                super.j1(canvas);
                break;
            default:
                this.S4 = 0;
                this.T4 = this.Q4.size() - 1;
                super.j1(canvas);
                break;
        }
    }

    @Override // yc2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Md) {
            case 0:
                setMeasuredDimension(this.Nd, this.Od);
                break;
            default:
                setMeasuredDimension(this.Nd, this.Od);
                break;
        }
    }

    @Override // yc2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Md;
    }

    private final void h4(boolean z) {
    }

    private final void i4(boolean z) {
    }
}
