// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ze2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ze2(hf2 hf2Var, long j, byte b) {
        this.a = b;
        this.b = hf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hf2 hf2Var = this.b;
        switch (b) {
            case 0:
                hf2Var.n = j;
                hf2Var.r = true;
                hf2Var.d0();
                break;
            default:
                hf2Var.i0(j);
                break;
        }
    }
}
