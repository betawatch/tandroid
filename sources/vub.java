// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yub b;
    public final /* synthetic */ xub c;

    public /* synthetic */ vub(yub yubVar, xub xubVar, byte b) {
        this.a = b;
        this.b = yubVar;
        this.c = xubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xub xubVar = this.c;
        yub yubVar = this.b;
        switch (b) {
            case 0:
                yubVar.a(xubVar);
                break;
            case 1:
                yubVar.a(xubVar);
                break;
            default:
                yubVar.a(xubVar);
                break;
        }
    }
}
