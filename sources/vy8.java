// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vy8(kz8 kz8Var, int i, byte b) {
        this.a = b;
        this.b = kz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kz8 kz8Var = this.b;
        switch (b) {
            case 0:
                kz8Var.f.scrollBy(0, i);
                break;
            default:
                wa waVar = kz8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
