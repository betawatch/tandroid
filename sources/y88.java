// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class y88 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nxc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ss7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ y88(ss7 ss7Var, Object obj, nxc nxcVar, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ss7Var;
        this.e = obj;
        this.b = nxcVar;
        this.c = j;
        this.f = obj2;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                ((w98) ss7Var).P0((boolean[]) obj4, this.b, this.c, (v88) obj3, (dxa) obj, (t11) obj2);
                break;
            default:
                zxa zxaVar = (zxa) ss7Var;
                q05 q05Var = (q05) obj3;
                ((t11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    mwa mwaVar = zxaVar.O2;
                    if (mwaVar != null) {
                        mwaVar.a(this.b, this.c, q05Var != null);
                    }
                    if (q05Var != null) {
                        pm.h3(new i05(q05Var, (byte) 3));
                        zxaVar.P0 = true;
                    }
                    zxaVar.dismiss();
                    break;
                }
                break;
        }
    }
}
