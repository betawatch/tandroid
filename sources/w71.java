// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w71 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y71 b;
    public final /* synthetic */ x71 c;

    public /* synthetic */ w71(y71 y71Var, x71 x71Var, byte b) {
        this.a = b;
        this.b = y71Var;
        this.c = x71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        x71 x71Var = this.c;
        y71 y71Var = this.b;
        switch (b) {
            case 0:
                y71Var.a.post(new w71(y71Var, x71Var, b2));
                break;
            default:
                y71Var.f0 = false;
                ic2 ic2Var = y71Var.a;
                ic2Var.getMessageObject().N0 = true;
                x71Var.f.clear();
                ic2Var.invalidate();
                break;
        }
    }
}
