// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class zbi {
    public static boolean a(xxc xxcVar) {
        long j = xxcVar.amount;
        return j == 0 ? xxcVar.nanos < 0 : j < 0;
    }

    public static yxc b(long j) {
        yxc yxcVar = new yxc();
        yxcVar.amount = j;
        return yxcVar;
    }

    public static boolean c(xxc xxcVar) {
        long j = xxcVar.amount;
        return j == 0 ? xxcVar.nanos > 0 : j > 0;
    }

    public static double d(xxc xxcVar) {
        return (xxcVar.nanos / 1.0E9d) + xxcVar.amount;
    }
}
