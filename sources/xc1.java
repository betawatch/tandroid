// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xc1 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ieb b;

    public /* synthetic */ xc1(ieb iebVar, byte b) {
        this.a = b;
        this.b = iebVar;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        ieb iebVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                iebVar.setPeriod(num.intValue());
                rfc rfcVar = iebVar.B1;
                if (rfcVar != null) {
                    rfcVar.a(num);
                    break;
                }
                break;
            default:
                rfc rfcVar2 = iebVar.C1;
                if (rfcVar2 != null) {
                    rfcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
