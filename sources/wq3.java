// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr3 b;

    public /* synthetic */ wq3(fr3 fr3Var, byte b) {
        this.a = b;
        this.b = fr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fr3 fr3Var = this.b;
        switch (b) {
            case 0:
                fr3Var.h = true;
                fr3Var.d(null);
                break;
            case 1:
                fr3Var.d(null);
                break;
            case 2:
                fr3Var.d(null);
                break;
            default:
                fr3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
