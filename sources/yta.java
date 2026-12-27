// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jua b;

    public /* synthetic */ yta(jua juaVar, byte b) {
        this.a = b;
        this.b = juaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jua juaVar = this.b;
        switch (b) {
            case 0:
                juaVar.k0();
                break;
            case 1:
                g31.u(juaVar.getParentActivity(), qo6.M0(2131752077, null));
                break;
            default:
                juaVar.c.j3.O(true);
                break;
        }
    }
}
