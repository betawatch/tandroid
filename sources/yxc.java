// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yxc implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eyc b;

    public /* synthetic */ yxc(eyc eycVar, byte b) {
        this.a = b;
        this.b = eycVar;
    }

    @Override // su3
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        eyc eycVar = this.b;
        switch (b) {
            case 0:
                eycVar.c.setScaleX(f);
                eycVar.c.setScaleY(f);
                break;
            default:
                eycVar.Q = f2;
                break;
        }
    }
}
