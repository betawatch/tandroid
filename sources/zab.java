// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ abb b;

    public /* synthetic */ zab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                bbb bbbVar = abbVar.v;
                bbbVar.s = 0;
                bbbVar.requestLayout();
                cbb cbbVar = bbbVar.L;
                cbbVar.L(cbbVar.getWidth(), cbbVar.getHeight());
                cbbVar.requestLayout();
                break;
            case 1:
                bbb bbbVar2 = abbVar.v;
                bbbVar2.s = 0;
                bbbVar2.requestLayout();
                cbb cbbVar2 = bbbVar2.L;
                cbbVar2.L(cbbVar2.getWidth(), cbbVar2.getHeight());
                cbbVar2.requestLayout();
                break;
            case 2:
                abbVar.v.post(new zab(abbVar, (byte) 3));
                break;
            default:
                abbVar.v.y = true;
                break;
        }
    }
}
