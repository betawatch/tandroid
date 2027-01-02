// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vz5 implements s08 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wse b;
    public final /* synthetic */ float c;

    public /* synthetic */ vz5(wse wseVar, float f, byte b) {
        this.a = b;
        this.b = wseVar;
        this.c = f;
    }

    @Override // s08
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

    @Override // s08
    public final void n1(float f) {
        byte b = this.a;
        float f2 = this.c;
        wse wseVar = this.b;
        switch (b) {
            case 0:
                wseVar.E0 = true;
                wseVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                wseVar.E0 = true;
                wseVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }
}
