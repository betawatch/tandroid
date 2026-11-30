// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d21 b;

    public /* synthetic */ x21(d21 d21Var, byte b) {
        this.a = b;
        this.b = d21Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d21 d21Var = this.b;
        switch (b) {
            case 0:
                d21Var.performHapticFeedback(3, 2);
                break;
            default:
                d21Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
