// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
