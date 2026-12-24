// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class vs8 extends yd2 {
    public final /* synthetic */ int Ae;
    public final /* synthetic */ int Be;
    public final /* synthetic */ byte ze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vs8(Context context, int i, k0c k0cVar, int i2, int i3, byte b) {
        super(context, i, false, null, k0cVar);
        this.ze = b;
        this.Ae = i2;
        this.Be = i3;
    }

    @Override // yd2
    public final void j1(Canvas canvas) {
        switch (this.ze) {
            case 0:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.j1(canvas);
                break;
            default:
                this.V4 = 0;
                this.W4 = this.T4.size() - 1;
                super.j1(canvas);
                break;
        }
    }

    @Override // yd2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.ze) {
            case 0:
                setMeasuredDimension(this.Ae, this.Be);
                break;
            default:
                setMeasuredDimension(this.Ae, this.Be);
                break;
        }
    }

    @Override // yd2, android.view.View
    public final void setPressed(boolean z) {
        byte b = this.ze;
    }

    private final void w4(boolean z) {
    }

    private final void x4(boolean z) {
    }
}
