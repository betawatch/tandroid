// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class xac implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;
    public final /* synthetic */ String c;

    public /* synthetic */ xac(fkc fkcVar, String str, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                fkcVar.a(null, str);
                break;
            case 2:
                fkcVar.a(null, str);
                break;
            default:
                fkcVar.a(null, str);
                break;
        }
    }
}
