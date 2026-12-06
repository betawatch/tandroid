// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class yid extends er2 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ gr2 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yid(gr2 gr2Var, byte b) {
        super(gr2Var, (byte) 0);
        this.f = b;
        this.h = gr2Var;
    }

    @Override // er2
    public final Object b(int i) {
        byte b = this.f;
        gr2 gr2Var = this.h;
        switch (b) {
            case 0:
                Object[] objArr = gr2Var.d;
                objArr.getClass();
                return objArr[i];
            case 1:
                return new pkd(gr2Var, i);
            default:
                Object[] objArr2 = gr2Var.e;
                objArr2.getClass();
                return objArr2[i];
        }
    }
}
