// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dvc b;
    public final /* synthetic */ int c;

    public /* synthetic */ yuc(dvc dvcVar, int i, byte b) {
        this.a = b;
        this.b = dvcVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dvc dvcVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new yuc(dvcVar, i, (byte) 2));
                break;
            case 1:
                ul.e3(new yuc(dvcVar, i, (byte) 3));
                break;
            case 2:
                dvcVar.c(i);
                break;
            default:
                dvcVar.a(i);
                break;
        }
    }
}
