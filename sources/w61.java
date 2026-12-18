// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w61 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y61 b;
    public final /* synthetic */ x61 c;

    public /* synthetic */ w61(y61 y61Var, x61 x61Var, byte b) {
        this.a = b;
        this.b = y61Var;
        this.c = x61Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        x61 x61Var = this.c;
        y61 y61Var = this.b;
        switch (b) {
            case 0:
                y61Var.a.post(new w61(y61Var, x61Var, b2));
                break;
            default:
                y61Var.f0 = false;
                hb2 hb2Var = y61Var.a;
                hb2Var.getMessageObject().N0 = true;
                x61Var.f.clear();
                hb2Var.invalidate();
                break;
        }
    }
}
