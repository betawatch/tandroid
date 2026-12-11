// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y36 implements o48 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bub b;
    public final /* synthetic */ float c;

    public /* synthetic */ y36(bub bubVar, float f, byte b) {
        this.a = b;
        this.b = bubVar;
        this.c = f;
    }

    @Override // o48
    public final void O(float f) {
        byte b = this.a;
        float f2 = this.c;
        bub bubVar = this.b;
        switch (b) {
            case 0:
                bubVar.B0 = true;
                bubVar.setBaseFontSize((int) (f2 * f));
                break;
            default:
                bubVar.B0 = true;
                bubVar.setBaseFontSize((int) (f2 * f));
                break;
        }
    }

    @Override // o48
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
