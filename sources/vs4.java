// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vs4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i6c b;

    public /* synthetic */ vs4(i6c i6cVar, byte b) {
        this.a = b;
        this.b = i6cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i6c i6cVar = this.b;
        switch (b) {
            case 0:
                v18.e().k(v18.y4, i6cVar, Boolean.TRUE, null, -1);
                break;
            default:
                i6cVar.r();
                break;
        }
    }
}
