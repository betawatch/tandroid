// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
