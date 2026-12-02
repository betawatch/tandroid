// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
