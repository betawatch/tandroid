// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vc1 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ehb b;

    public /* synthetic */ vc1(ehb ehbVar, byte b) {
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
