// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wx8 extends bf2 {
    public final /* synthetic */ byte qe;
    public final /* synthetic */ int re;
    public final /* synthetic */ int se;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wx8(Context context, int i, f6c f6cVar, int i2, int i3, byte b) {
        super(context, i, false, null, f6cVar);
        this.qe = b;
        this.re = i2;
        this.se = i3;
    }

    @Override // bf2
    public final void i1(Canvas canvas) {
        switch (this.qe) {
            case 0:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.i1(canvas);
                break;
            default:
                this.Y4 = 0;
                this.Z4 = this.W4.size() - 1;
                super.i1(canvas);
                break;
        }
    }

    @Override // bf2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.qe) {
            case 0:
                setMeasuredDimension(this.re, this.se);
                break;
            default:
                setMeasuredDimension(this.re, this.se);
                break;
        }
    }

    @Override // bf2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.qe;
    }

    private final void p4(boolean z) {
    }

    private final void q4(boolean z) {
    }
}
