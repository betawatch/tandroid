// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc1 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rib b;

    public /* synthetic */ wc1(rib ribVar, byte b) {
        this.a = b;
        this.b = ribVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        rib ribVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ribVar.setPeriod(num.intValue());
                fkc fkcVar = ribVar.B1;
                if (fkcVar != null) {
                    fkcVar.a(num);
                    break;
                }
                break;
            default:
                fkc fkcVar2 = ribVar.C1;
                if (fkcVar2 != null) {
                    fkcVar2.a(num);
                    break;
                }
                break;
        }
    }
}
