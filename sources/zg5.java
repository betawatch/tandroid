// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class zg5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ bh5 c;
    public final /* synthetic */ xy7 d;

    public /* synthetic */ zg5(boolean[] zArr, bh5 bh5Var, xy7 xy7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = bh5Var;
        this.d = xy7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xy7 xy7Var = this.d;
        bh5 bh5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (!bh5Var.m) {
                        xy7Var.dismiss();
                        break;
                    } else {
                        cn.h3(this, 1000L);
                        break;
                    }
                }
                break;
            default:
                if (!zArr[0]) {
                    if (!bh5Var.m) {
                        xy7Var.dismiss();
                        break;
                    } else {
                        cn.h3(this, 1000L);
                        break;
                    }
                }
                break;
        }
    }
}
