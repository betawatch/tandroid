// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
