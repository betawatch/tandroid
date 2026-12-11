// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class w6f {
    public static final ul9 a(Throwable th) {
        th.getClass();
        return new ul9(th);
    }

    public static final void b(Object obj) {
        if (obj instanceof ul9) {
            throw ((ul9) obj).a;
        }
    }
}
