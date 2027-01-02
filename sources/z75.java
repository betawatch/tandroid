// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class z75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ b85 c;
    public final /* synthetic */ zl7 d;

    public /* synthetic */ z75(boolean[] zArr, b85 b85Var, zl7 zl7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = b85Var;
        this.d = zl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zl7 zl7Var = this.d;
        b85 b85Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!b85Var.m) {
                        zl7Var.dismiss();
                        break;
                    } else {
                        pm.i3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!b85Var.m) {
                        zl7Var.dismiss();
                        break;
                    } else {
                        pm.i3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
