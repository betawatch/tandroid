// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zxa implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1b b;

    public /* synthetic */ zxa(a1b a1bVar, byte b) {
        this.a = b;
        this.b = a1bVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        yka ykaVar;
        byte b = this.a;
        a1b a1bVar = this.b;
        oob oobVar = (oob) obj;
        switch (b) {
            case 0:
                a1bVar.getClass();
                ykaVar = new yka(a1bVar, oobVar, (byte) 13);
                break;
            default:
                int[] iArr = a1b.i2;
                ykaVar = new yka(a1bVar, oobVar, (byte) 13);
                break;
        }
        cn.h3(ykaVar, 100L);
    }
}
