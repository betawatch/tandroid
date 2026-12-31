// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x16 implements i38 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rse b;
    public final /* synthetic */ float c;

    public /* synthetic */ x16(rse rseVar, float f, byte b) {
        this.a = b;
        this.b = rseVar;
        this.c = f;
    }

    @Override // i38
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

    @Override // i38
    public final void x1(float f) {
        byte b = this.a;
        float f2 = this.c;
        rse rseVar = this.b;
        switch (b) {
            case 0:
                rseVar.E0 = true;
                rseVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                rseVar.E0 = true;
                rseVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }
}
