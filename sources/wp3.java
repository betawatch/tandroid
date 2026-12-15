// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ zmc c;

    public /* synthetic */ wp3(zmc zmcVar, String str) {
        this.c = zmcVar;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zmc zmcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                zmcVar.a(str);
                break;
            default:
                bm.f3(new xz8((Object) zmcVar, (Object) w79.c(str, bm.M(240.0f), r74.c, 0.75f, null), (byte) 20));
                break;
        }
    }

    public /* synthetic */ wp3(String str, zmc zmcVar) {
        this.b = str;
        this.c = zmcVar;
    }
}
