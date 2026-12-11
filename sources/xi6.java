// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dj6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ xi6(dj6 dj6Var, Integer num, byte b) {
        this.a = b;
        this.b = dj6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        dj6 dj6Var = this.b;
        switch (b) {
            case 0:
                if (!dj6Var.b.isEmpty()) {
                    am.f3(new xi6(dj6Var, num, b2));
                    break;
                }
                break;
            default:
                dj6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
