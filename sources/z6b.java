// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l7b b;

    public /* synthetic */ z6b(l7b l7bVar, byte b) {
        this.a = b;
        this.b = l7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l7b l7bVar = this.b;
        switch (b) {
            case 0:
                l7bVar.m1.f();
                break;
            case 1:
                l7bVar.m1.f();
                break;
            case 2:
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 1, l7bVar.E1, false, false);
                break;
            case 3:
                gg7.w1(l7bVar.a).M3("stickers", l7bVar.E1, 1, null);
                break;
            default:
                l7bVar.dismiss();
                cw6.e0(l7bVar.a).j2(l7bVar.getContext(), l7bVar.L1, 1, l7bVar.E1, false, false);
                break;
        }
    }
}
