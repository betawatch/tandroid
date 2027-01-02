// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xci {
    public static boolean a(ayc aycVar) {
        long j = aycVar.amount;
        return j == 0 ? aycVar.nanos < 0 : j < 0;
    }

    public static byc b(long j) {
        byc bycVar = new byc();
        bycVar.amount = j;
        return bycVar;
    }

    public static boolean c(ayc aycVar) {
        long j = aycVar.amount;
        return j == 0 ? aycVar.nanos > 0 : j > 0;
    }

    public static double d(ayc aycVar) {
        return (aycVar.nanos / 1.0E9d) + aycVar.amount;
    }
}
