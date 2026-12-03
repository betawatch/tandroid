// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc1 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dhb b;

    public /* synthetic */ vc1(dhb dhbVar, byte b) {
        this.a = b;
        this.b = dhbVar;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        dhb dhbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                dhbVar.setPeriod(num.intValue());
                pic picVar = dhbVar.B1;
                if (picVar != null) {
                    picVar.a(num);
                    break;
                }
                break;
            default:
                pic picVar2 = dhbVar.C1;
                if (picVar2 != null) {
                    picVar2.a(num);
                    break;
                }
                break;
        }
    }
}
