// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class y41 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y41(String str, x41 x41Var) {
        super(r2.toString());
        StringBuilder l = f10.l(str, ", frames: ");
        l.append(x41Var.a());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y41(String str, x41 x41Var, Exception exc) {
        super(r2.toString(), exc);
        StringBuilder l = f10.l(str, ", frames: ");
        l.append(x41Var.a());
    }
}
