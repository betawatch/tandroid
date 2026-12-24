// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e5b b;

    public /* synthetic */ xz0(e5b e5bVar, byte b) {
        this.a = b;
        this.b = e5bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e5b e5bVar = this.b;
        switch (b) {
            case 0:
                e5bVar.a(true);
                break;
            case 1:
                e5bVar.a(true);
                break;
            case 2:
                e5bVar.a(true);
                break;
            case 3:
                if (!e5bVar.L && e5bVar.c0) {
                    e5bVar.c();
                    break;
                }
                break;
            default:
                e5bVar.a(true);
                break;
        }
    }
}
