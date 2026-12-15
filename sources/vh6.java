// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ u56 d;

    public /* synthetic */ vh6(fi6 fi6Var, String str, u56 u56Var, byte b) {
        this.a = b;
        this.b = fi6Var;
        this.c = str;
        this.d = u56Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        u56 u56Var = this.d;
        String str = this.c;
        fi6 fi6Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vh6(fi6Var, str, u56Var, b2));
                break;
            default:
                ij7.e1().edit().putBoolean("langpack_patched" + str, true).apply();
                u56Var.run();
                fi6Var.Q = false;
                break;
        }
    }
}
