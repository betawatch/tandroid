// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp3 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ cnc c;

    public /* synthetic */ wp3(cnc cncVar, String str) {
        this.c = cncVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnc cncVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                cncVar.a(str);
                break;
            default:
                bm.f3(new zz8((Object) cncVar, (Object) y79.c(str, bm.M(240.0f), r74.c, 0.75f, null), (byte) 20));
                break;
        }
    }

    public /* synthetic */ wp3(String str, cnc cncVar) {
        this.b = str;
        this.c = cncVar;
    }
}
