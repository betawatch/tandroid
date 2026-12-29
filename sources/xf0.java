// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xf0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xf0(tz4 tz4Var, Object obj, byte b) {
        this.a = b;
        this.b = tz4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        tz4 tz4Var = this.b;
        switch (b) {
            case 0:
                if (tz4Var.a == 0) {
                    tz4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = tz4Var.a - 1;
                tz4Var.a = i;
                if (i == 0) {
                    tz4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
