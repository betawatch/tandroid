// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;
    public final /* synthetic */ yxb c;

    public /* synthetic */ wl7(cn7 cn7Var, yxb yxbVar, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.c = yxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yxb yxbVar = this.c;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                ex7 notificationCenter = cn7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, yxbVar, 0, bool, bool);
                break;
            default:
                ex7 notificationCenter2 = cn7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, yxbVar, 0, bool2, bool2);
                break;
        }
    }
}
