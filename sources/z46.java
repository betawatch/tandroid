// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z46 implements w58 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ awb b;
    public final /* synthetic */ float c;

    public /* synthetic */ z46(awb awbVar, float f, byte b) {
        this.a = b;
        this.b = awbVar;
        this.c = f;
    }

    @Override // w58
    public final void K1(float f) {
        byte b = this.a;
        float f2 = this.c;
        awb awbVar = this.b;
        switch (b) {
            case 0:
                awbVar.B0 = true;
                awbVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                awbVar.B0 = true;
                awbVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // w58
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
