// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zya implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2b b;

    public /* synthetic */ zya(a2b a2bVar, byte b) {
        this.a = b;
        this.b = a2bVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        aha ahaVar;
        byte b = this.a;
        a2b a2bVar = this.b;
        npb npbVar = (npb) obj;
        switch (b) {
            case 0:
                a2bVar.getClass();
                ahaVar = new aha(a2bVar, npbVar, (byte) 17);
                break;
            default:
                int[] iArr = a2b.i2;
                ahaVar = new aha(a2bVar, npbVar, (byte) 17);
                break;
        }
        cn.h3(ahaVar, 100L);
    }
}
