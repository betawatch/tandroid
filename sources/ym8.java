// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ym8 extends yc2 {
    public final /* synthetic */ byte Md;
    public final /* synthetic */ int Nd;
    public final /* synthetic */ int Od;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ym8(Context context, int i, ysb ysbVar, int i2, int i3, byte b) {
        super(context, i, false, null, ysbVar);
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
