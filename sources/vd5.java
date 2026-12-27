// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jhe b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ vd5(jhe jheVar, Exception exc, byte b) {
        this.a = b;
        this.b = jheVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                jheVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                jheVar.a(null, exc.getMessage());
                break;
            default:
                jheVar.a(null, exc.getMessage());
                break;
        }
    }
}
