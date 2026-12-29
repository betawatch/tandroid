// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wnf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bof b;
    public final /* synthetic */ int c;

    public /* synthetic */ wnf(bof bofVar, int i, byte b) {
        this.a = b;
        this.b = bofVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        bof bofVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new wnf(bofVar, i, (byte) 2));
                break;
            case 1:
                nm.h3(new wnf(bofVar, i, (byte) 3));
                break;
            case 2:
                bofVar.c(i);
                break;
            default:
                bofVar.a(i);
                break;
        }
    }
}
