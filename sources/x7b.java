// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y7b b;
    public final /* synthetic */ int c;

    public /* synthetic */ x7b(y7b y7bVar, int i, byte b) {
        this.a = b;
        this.b = y7bVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        y7b y7bVar = this.b;
        switch (b) {
            case 0:
                y7bVar.post(new x7b(y7bVar, i, b2));
                break;
            default:
                if (i == y7bVar.h) {
                    y7bVar.f = false;
                    y7bVar.d = true;
                    y7bVar.b();
                    break;
                }
                break;
        }
    }
}
