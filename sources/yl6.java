// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class yl6 {
    public static volatile lp3 a;
    public static volatile lp3 b;
    public static final kfi c = new kfi();

    public static lp3 a() {
        if (b == null) {
            synchronized (yl6.class) {
                if (b == null) {
                    b = new lp3("mapIO", true);
                }
            }
        }
        return b;
    }

    public static lp3 b() {
        if (a == null) {
            synchronized (yl6.class) {
                if (a == null) {
                    a = new lp3("mapNetwork", true);
                }
            }
        }
        return a;
    }
}
