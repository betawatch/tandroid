// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class zff {
    public static r4d a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (r4d) newInstance;
        } catch (IllegalAccessException e) {
            ov9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ov9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ov9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
