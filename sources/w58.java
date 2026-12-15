// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;
    public final /* synthetic */ oy c;

    public /* synthetic */ w58(y58 y58Var, oy oyVar, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = oyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy oyVar = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.p(oyVar, true);
                break;
            default:
                y58Var.f.f(new w58(y58Var, oyVar, (byte) 0));
                break;
        }
    }
}
