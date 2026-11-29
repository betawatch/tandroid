// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ze0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sv4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ze0(sv4 sv4Var, Object obj, byte b) {
        this.a = b;
        this.b = sv4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        sv4 sv4Var = this.b;
        switch (b) {
            case 0:
                if (sv4Var.a == 0) {
                    sv4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = sv4Var.a - 1;
                sv4Var.a = i;
                if (i == 0) {
                    sv4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
