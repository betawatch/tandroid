// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class zph {
    public static kef a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (kef) newInstance;
        } catch (IllegalAccessException e) {
            dm9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            dm9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            dm9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
