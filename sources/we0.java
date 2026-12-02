// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class we0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ we0(jx4 jx4Var, Object obj, byte b) {
        this.a = b;
        this.b = jx4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                if (jx4Var.a == 0) {
                    jx4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = jx4Var.a - 1;
                jx4Var.a = i;
                if (i == 0) {
                    jx4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
