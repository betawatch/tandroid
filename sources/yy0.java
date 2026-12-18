// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i3b b;

    public /* synthetic */ yy0(i3b i3bVar, byte b) {
        this.a = b;
        this.b = i3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i3b i3bVar = this.b;
        switch (b) {
            case 0:
                i3bVar.a(true);
                break;
            case 1:
                i3bVar.a(true);
                break;
            case 2:
                i3bVar.a(true);
                break;
            case 3:
                if (!i3bVar.L && i3bVar.c0) {
                    i3bVar.c();
                    break;
                }
                break;
            default:
                i3bVar.a(true);
                break;
        }
    }
}
