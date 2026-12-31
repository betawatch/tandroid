// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class wb1 implements xu4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wb1(on7 on7Var, nn7 nn7Var) {
        this.a = (byte) 1;
        this.b = on7Var;
    }

    @Override // xu4
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fgf fgfVar = fgf.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                on7 on7Var = (on7) obj4;
                on7.h.set(on7Var, null);
                on7Var.f(null);
                break;
            default:
                ((f8a) obj4).b();
                break;
        }
        return fgfVar;
    }

    public /* synthetic */ wb1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
