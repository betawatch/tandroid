// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;

    public /* synthetic */ wc1(ehb ehbVar, byte b) {
        this.a = b;
        this.b = ehbVar;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        ehb ehbVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                ehbVar.setPeriod(num.intValue());
                qic qicVar = ehbVar.B1;
                if (qicVar != null) {
                    qicVar.a(num);
                    break;
                }
                break;
            default:
                qic qicVar2 = ehbVar.C1;
                if (qicVar2 != null) {
                    qicVar2.a(num);
                    break;
                }
                break;
        }
    }
}
