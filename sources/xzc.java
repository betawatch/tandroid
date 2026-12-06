// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class xzc implements yu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c0d b;

    public /* synthetic */ xzc(c0d c0dVar, byte b) {
        this.a = b;
        this.b = c0dVar;
    }

    @Override // yu3
    public final void a(jxa jxaVar, float f, float f2) {
        byte b = this.a;
        c0d c0dVar = this.b;
        switch (b) {
            case 0:
                c0dVar.c.setScaleX(f);
                c0dVar.c.setScaleY(f);
                break;
            default:
                c0dVar.Q = f2;
                break;
        }
    }
}
