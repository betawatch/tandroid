// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yl1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ yl1(cv1 cv1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.U9(j2, j);
                break;
            default:
                cv1Var.s9(j2, j);
                break;
        }
    }
}
