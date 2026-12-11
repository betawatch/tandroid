// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ y46 d;

    public /* synthetic */ zg6(jh6 jh6Var, String str, y46 y46Var, byte b) {
        this.a = b;
        this.b = jh6Var;
        this.c = str;
        this.d = y46Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        y46 y46Var = this.d;
        String str = this.c;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                am.f3(new zg6(jh6Var, str, y46Var, b2));
                break;
            default:
                li7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                y46Var.run();
                jh6Var.Q = false;
                break;
        }
    }
}
