// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class w0g implements qu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1g b;

    public /* synthetic */ w0g(b1g b1gVar, byte b) {
        this.a = b;
        this.b = b1gVar;
    }

    @Override // qu3
    public final void a(ata ataVar, float f, float f2) {
        byte b = this.a;
        b1g b1gVar = this.b;
        switch (b) {
            case 0:
                b1gVar.c.setScaleX(f);
                b1gVar.c.setScaleY(f);
                break;
            default:
                b1gVar.T = f2;
                break;
        }
    }
}
