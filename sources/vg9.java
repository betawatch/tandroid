// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class vg9 {
    public static final wg9 a;

    static {
        wg9 wg9Var = null;
        try {
            wg9Var = (wg9) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (wg9Var == null) {
            wg9Var = new wg9();
        }
        a = wg9Var;
    }

    public static ik2 a(Class cls) {
        a.getClass();
        return new ik2(cls);
    }
}
