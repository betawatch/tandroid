// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class zjc {
    public final ct a;
    public final ct b;
    public final ct c;

    public zjc(ct ctVar, ct ctVar2, ct ctVar3) {
        this.a = ctVar;
        this.b = ctVar2;
        this.c = ctVar3;
    }

    public abstract akc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ct ctVar = this.c;
        Class cls2 = (Class) ctVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        ctVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        ct ctVar = this.a;
        Method method = (Method) ctVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, zjc.class.getClassLoader()).getDeclaredMethod("read", zjc.class);
        ctVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        ct ctVar = this.b;
        Method method = (Method) ctVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, zjc.class);
        ctVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((akc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((akc) this).e.readParcelable(akc.class.getClassLoader());
    }

    public final bkc h() {
        String readString = ((akc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (bkc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            rkc.f("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            rkc.f("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            rkc.f("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            rkc.f("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((akc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((akc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(bkc bkcVar) {
        if (bkcVar == null) {
            ((akc) this).e.writeString(null);
            return;
        }
        try {
            ((akc) this).e.writeString(b(bkcVar.getClass()).getName());
            akc a = a();
            try {
                d(bkcVar.getClass()).invoke(null, bkcVar, a);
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
                rkc.f("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                rkc.f("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                rkc.f("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                rkc.f("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            rkc.f(bkcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
