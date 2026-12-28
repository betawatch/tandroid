// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class xg9 {
    public static final yg9 a;

    static {
        yg9 yg9Var = null;
        try {
            yg9Var = (yg9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (yg9Var == null) {
            yg9Var = new yg9();
        }
        a = yg9Var;
    }

    public static ek2 a(Class cls) {
        a.getClass();
        return new ek2(cls);
    }
}
