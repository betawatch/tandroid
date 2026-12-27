// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wxg {
    public static ime a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (ime) newInstance;
        } catch (IllegalAccessException e) {
            ku9.c("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            ku9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ku9.c("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
