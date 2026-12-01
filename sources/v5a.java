// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bz b;

    public /* synthetic */ v5a(bz bzVar, byte b) {
        this.a = b;
        this.b = bzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bz bzVar = this.b;
        switch (b) {
            case 0:
                gl.F3(((z4a) bzVar.g2).h);
                break;
            default:
                bzVar.requestFocus();
                break;
        }
    }
}
