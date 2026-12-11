// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zp8 extends td2 {
    public final /* synthetic */ byte Yd;
    public final /* synthetic */ int Zd;
    public final /* synthetic */ int ae;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zp8(Context context, int i, ewb ewbVar, int i2, int i3, byte b) {
        super(context, i, false, null, ewbVar);
        this.Yd = b;
        this.Zd = i2;
        this.ae = i3;
    }

    @Override // td2
    public final void k1(Canvas canvas) {
        switch (this.Yd) {
            case 0:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.k1(canvas);
                break;
            default:
                this.U4 = 0;
                this.V4 = this.S4.size() - 1;
                super.k1(canvas);
                break;
        }
    }

    @Override // td2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Yd) {
            case 0:
                setMeasuredDimension(this.Zd, this.ae);
                break;
            default:
                setMeasuredDimension(this.Zd, this.ae);
                break;
        }
    }

    @Override // td2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.Yd;
    }

    private final void j4(boolean z) {
    }

    private final void k4(boolean z) {
    }
}
