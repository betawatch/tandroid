// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zc1 implements n05 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zc1(lw7 lw7Var, kw7 kw7Var) {
        this.a = (byte) 1;
        this.b = lw7Var;
    }

    @Override // n05
    public final Object a(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        fsc fscVar = fsc.a;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                ((z1) obj4).invoke((Throwable) obj);
                break;
            case 1:
                lw7 lw7Var = (lw7) obj4;
                lw7.h.set(lw7Var, null);
                lw7Var.f(null);
                break;
            default:
                ((gla) obj4).b();
                break;
        }
        return fscVar;
    }

    public /* synthetic */ zc1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
