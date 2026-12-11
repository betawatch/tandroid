// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class wze {
    public static vpc a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (vpc) newInstance;
        } catch (IllegalAccessException e) {
            xw9.f("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            xw9.f("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            xw9.f("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
