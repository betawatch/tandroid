// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xqf implements ne9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ xqf(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // ne9
    public final Object get() {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("json"), cyf.y);
            case 1:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("proto"), vrf.y);
            case 2:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("json"), ho2.H);
            case 3:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("proto"), q6g.H);
            case 4:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("json"), sye.y);
            case 5:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("proto"), nu7.y);
            case 6:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("json"), wuf.I);
            default:
                return mqcVar.a("FIREBASE_ML_SDK", new ra4("proto"), vrf.I);
        }
    }
}
