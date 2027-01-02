// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xb2 implements xjf {
    public final /* synthetic */ uv5 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ku1 e;
    public final /* synthetic */ ave f;

    public /* synthetic */ xb2(uv5 uv5Var, int i, long j, long j2, ku1 ku1Var, ave aveVar) {
        this.a = uv5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = ku1Var;
        this.f = aveVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        ku1 ku1Var = this.e;
        ave aveVar = this.f;
        if (intValue != 0) {
            is7.o(i).M(j, num.intValue(), j2);
            if (d41.a(ku1Var)) {
                d41.z(ku1Var, 5, num.intValue(), aveVar).j();
                return;
            }
            return;
        }
        if (rd7.w1(i).t2(j, j2, null)) {
            is7.o(i).L(j, j2, false);
        }
        if (d41.a(ku1Var)) {
            d41.z(ku1Var, 4, num.intValue(), aveVar).j();
        }
    }
}
