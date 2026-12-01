// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class y45 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohc b;

    public /* synthetic */ y45(ohc ohcVar, byte b) {
        this.a = b;
        this.b = ohcVar;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ohc ohcVar = this.b;
        switch (b) {
            case 0:
                ohcVar.a((r55) obj, (String) obj2);
                break;
            default:
                ohcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
