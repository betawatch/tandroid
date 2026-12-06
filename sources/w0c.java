// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f1c b;

    public /* synthetic */ w0c(f1c f1cVar, byte b) {
        this.a = b;
        this.b = f1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f1c f1cVar = this.b;
        switch (b) {
            case 0:
                f1cVar.b(false);
                break;
            case 1:
                f1cVar.c();
                break;
            default:
                f1cVar.b(false);
                break;
        }
    }
}
