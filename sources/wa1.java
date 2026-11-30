// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wa1 implements mt4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wa1(jm7 jm7Var, im7 im7Var) {
        this.a = (byte) 1;
        this.b = jm7Var;
    }

    @Override // mt4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        edc edcVar = edc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((a2) obj4).invoke((Throwable) obj);
                break;
            case 1:
                jm7 jm7Var = (jm7) obj4;
                jm7.h.set(jm7Var, null);
                jm7Var.f(null);
                break;
            default:
                ((c8a) obj4).b();
                break;
        }
        return edcVar;
    }

    public /* synthetic */ wa1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
