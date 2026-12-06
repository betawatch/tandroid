// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ v36 d;

    public /* synthetic */ vf6(fg6 fg6Var, String str, v36 v36Var, byte b) {
        this.a = b;
        this.b = fg6Var;
        this.c = str;
        this.d = v36Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        v36 v36Var = this.d;
        String str = this.c;
        fg6 fg6Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new vf6(fg6Var, str, v36Var, b2));
                break;
            default:
                qh7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                v36Var.run();
                fg6Var.Q = false;
                break;
        }
    }
}
