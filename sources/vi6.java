// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ j66 d;

    public /* synthetic */ vi6(fj6 fj6Var, String str, j66 j66Var, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = str;
        this.d = j66Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        j66 j66Var = this.d;
        String str = this.c;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new vi6(fj6Var, str, j66Var, b2));
                break;
            default:
                mk7.g1().edit().putBoolean("langpack_patched" + str, true).apply();
                j66Var.run();
                fj6Var.Q = false;
                break;
        }
    }
}
