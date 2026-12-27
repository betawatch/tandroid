// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wtb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lvb b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wtb(lvb lvbVar, boolean z, byte b) {
        this.a = b;
        this.b = lvbVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        lvb lvbVar = this.b;
        switch (b) {
            case 0:
                lvbVar.V = null;
                lvbVar.e = false;
                lvbVar.p(z);
                break;
            case 1:
                lvbVar.d(z);
                break;
            default:
                if (!z) {
                    lvbVar.N0.b(false, false);
                    break;
                }
                break;
        }
    }
}
