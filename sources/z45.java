// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class z45 implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhc b;

    public /* synthetic */ z45(lhc lhcVar, byte b) {
        this.a = b;
        this.b = lhcVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                lhcVar.a((s55) obj, (String) obj2);
                break;
            default:
                lhcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
