// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8b b;
    public final /* synthetic */ int c;

    public /* synthetic */ w8b(x8b x8bVar, int i, byte b) {
        this.a = b;
        this.b = x8bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        x8b x8bVar = this.b;
        switch (b) {
            case 0:
                x8bVar.post(new w8b(x8bVar, i, b2));
                break;
            default:
                if (i == x8bVar.h) {
                    x8bVar.f = false;
                    x8bVar.d = true;
                    x8bVar.b();
                    break;
                }
                break;
        }
    }
}
