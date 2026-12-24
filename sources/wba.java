// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wba implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b00 b;

    public /* synthetic */ wba(b00 b00Var, byte b) {
        this.a = b;
        this.b = b00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b00 b00Var = this.b;
        switch (b) {
            case 0:
                bm.I3(((aba) b00Var.g2).h);
                break;
            default:
                b00Var.requestFocus();
                break;
        }
    }
}
