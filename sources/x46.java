// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x46 implements u58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvb b;
    public final /* synthetic */ float c;

    public /* synthetic */ x46(yvb yvbVar, float f, byte b) {
        this.a = b;
        this.b = yvbVar;
        this.c = f;
    }

    @Override // u58
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        yvb yvbVar = this.b;
        switch (b) {
            case 0:
                yvbVar.B0 = true;
                yvbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                yvbVar.B0 = true;
                yvbVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // u58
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
