// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw8 implements d94, hgc {
    public final /* synthetic */ wja a;

    public /* synthetic */ xw8(wja wjaVar) {
        this.a = wjaVar;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        this.a.l();
    }

    @Override // hgc
    public final Object g(Integer num, Object obj) {
        wja wjaVar = this.a;
        wjaVar.i();
        if (num.intValue() != -1) {
            return Boolean.FALSE;
        }
        wjaVar.h(new yw8(wjaVar, (byte) 1), null);
        return Boolean.TRUE;
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
