// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xq9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du8 b;

    public /* synthetic */ xq9(du8 du8Var, byte b) {
        this.a = b;
        this.b = du8Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        du8 du8Var = this.b;
        switch (b) {
            case 0:
                ((at9) du8Var.b).i.post(new qs9(du8Var, exc, (byte) 0));
                break;
            default:
                ((at9) du8Var.b).i.post(new qs9(du8Var, exc, (byte) 1));
                break;
        }
    }
}
