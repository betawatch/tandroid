// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class wc1 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eeb b;

    public /* synthetic */ wc1(eeb eebVar, byte b) {
        this.a = b;
        this.b = eebVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        eeb eebVar = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                eebVar.setPeriod(num.intValue());
                yjf yjfVar = eebVar.E1;
                if (yjfVar != null) {
                    yjfVar.a(num);
                    break;
                }
                break;
            default:
                yjf yjfVar2 = eebVar.F1;
                if (yjfVar2 != null) {
                    yjfVar2.a(num);
                    break;
                }
                break;
        }
    }
}
