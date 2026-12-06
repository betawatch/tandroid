// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi2 b;

    public /* synthetic */ vi2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                ya yaVar = wi2Var.a;
                if (yaVar != null) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
            default:
                ya yaVar2 = wi2Var.a;
                if (yaVar2 != null) {
                    yaVar2.h3.O(true);
                    break;
                }
                break;
        }
    }
}
