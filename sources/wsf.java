// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class wsf implements gw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ btf b;

    public /* synthetic */ wsf(btf btfVar, byte b) {
        this.a = b;
        this.b = btfVar;
    }

    @Override // gw3
    public final void a(sza szaVar, float f, float f2) {
        byte b = this.a;
        btf btfVar = this.b;
        switch (b) {
            case 0:
                btfVar.c.setScaleX(f);
                btfVar.c.setScaleY(f);
                break;
            default:
                btfVar.T = f2;
                break;
        }
    }
}
