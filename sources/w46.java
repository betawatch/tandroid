// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w46 implements t58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wvb b;
    public final /* synthetic */ float c;

    public /* synthetic */ w46(wvb wvbVar, float f, byte b) {
        this.a = b;
        this.b = wvbVar;
        this.c = f;
    }

    @Override // t58
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        wvb wvbVar = this.b;
        switch (b) {
            case 0:
                wvbVar.B0 = true;
                wvbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                wvbVar.B0 = true;
                wvbVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // t58
    public final float get() {
        float baseFontSize;
        float f;
        switch (this.a) {
            case 0:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
            default:
                baseFontSize = this.b.getBaseFontSize();
                f = this.c;
                break;
        }
        return baseFontSize / f;
    }
}
