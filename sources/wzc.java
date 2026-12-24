// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class wzc {
    public final ru a;
    public final ru b;
    public final ru c;

    public wzc(ru ruVar, ru ruVar2, ru ruVar3) {
        this.a = ruVar;
        this.b = ruVar2;
        this.c = ruVar3;
    }

    public abstract xzc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ru ruVar = this.c;
        Class cls2 = (Class) ruVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        ruVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        ru ruVar = this.a;
        Method method = (Method) ruVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, wzc.class.getClassLoader()).getDeclaredMethod("read", wzc.class);
        ruVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        ru ruVar = this.b;
        Method method = (Method) ruVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, wzc.class);
        ruVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((xzc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((xzc) this).e.readParcelable(xzc.class.getClassLoader());
    }

    public final yzc h() {
        String readString = ((xzc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (yzc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            w5c.i("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            w5c.i("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            w5c.i("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            w5c.i("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((xzc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((xzc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(yzc yzcVar) {
        if (yzcVar == null) {
            ((xzc) this).e.writeString(null);
            return;
        }
        try {
            ((xzc) this).e.writeString(b(yzcVar.getClass()).getName());
            xzc a = a();
            try {
                d(yzcVar.getClass()).invoke(null, yzcVar, a);
                Parcel parcel = a.e;
                int i = a.i;
                if (i >= 0) {
                    int i2 = a.d.get(i);
                    int dataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(dataPosition - i2);
                    parcel.setDataPosition(dataPosition);
                }
            } catch (ClassNotFoundException e) {
                w5c.i("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                w5c.i("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                w5c.i("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                w5c.i("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            w5c.i(yzcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
