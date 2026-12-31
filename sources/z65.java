// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class z65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ z65(rjf rjfVar, Exception exc, byte b) {
        this.a = b;
        this.b = rjfVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                rjfVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                rjfVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                rjfVar.a(null, exc.getMessage());
                break;
            default:
                rjfVar.a(null, exc.getMessage());
                break;
        }
    }
}
