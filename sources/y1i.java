// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class y1i {
    public static jqf a(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            newInstance.getClass();
            return (jqf) newInstance;
        } catch (IllegalAccessException e) {
            bl9.d("Cannot create an instance of ", cls, e);
            return null;
        } catch (InstantiationException e2) {
            bl9.d("Cannot create an instance of ", cls, e2);
            return null;
        } catch (NoSuchMethodException e3) {
            bl9.d("Cannot create an instance of ", cls, e3);
            return null;
        }
    }
}
