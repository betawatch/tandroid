// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class yjc {
    public final bt a;
    public final bt b;
    public final bt c;

    public yjc(bt btVar, bt btVar2, bt btVar3) {
        this.a = btVar;
        this.b = btVar2;
        this.c = btVar3;
    }

    public abstract zjc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        bt btVar = this.c;
        Class cls2 = (Class) btVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        btVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        bt btVar = this.a;
        Method method = (Method) btVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, yjc.class.getClassLoader()).getDeclaredMethod("read", yjc.class);
        btVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        bt btVar = this.b;
        Method method = (Method) btVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, yjc.class);
        btVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((zjc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((zjc) this).e.readParcelable(zjc.class.getClassLoader());
    }

    public final akc h() {
        String readString = ((zjc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (akc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            qkc.f("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            qkc.f("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            qkc.f("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            qkc.f("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((zjc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((zjc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(akc akcVar) {
        if (akcVar == null) {
            ((zjc) this).e.writeString(null);
            return;
        }
        try {
            ((zjc) this).e.writeString(b(akcVar.getClass()).getName());
            zjc a = a();
            try {
                d(akcVar.getClass()).invoke(null, akcVar, a);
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
                qkc.f("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                qkc.f("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                qkc.f("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                qkc.f("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            qkc.f(akcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
