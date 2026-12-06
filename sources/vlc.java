// default package

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class vlc {
    public final ht a;
    public final ht b;
    public final ht c;

    public vlc(ht htVar, ht htVar2, ht htVar3) {
        this.a = htVar;
        this.b = htVar2;
        this.c = htVar3;
    }

    public abstract wlc a();

    public final Class b(Class cls) {
        String name = cls.getName();
        ht htVar = this.c;
        Class cls2 = (Class) htVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        htVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) {
        ht htVar = this.a;
        Method method = (Method) htVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, vlc.class.getClassLoader()).getDeclaredMethod("read", vlc.class);
        htVar.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method d(Class cls) {
        String name = cls.getName();
        ht htVar = this.b;
        Method method = (Method) htVar.get(name);
        if (method != null) {
            return method;
        }
        Class b = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = b.getDeclaredMethod("write", cls, vlc.class);
        htVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((wlc) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((wlc) this).e.readParcelable(wlc.class.getClassLoader());
    }

    public final xlc h() {
        String readString = ((wlc) this).e.readString();
        if (readString == null) {
            return null;
        }
        try {
            return (xlc) c(readString).invoke(null, a());
        } catch (ClassNotFoundException e) {
            lec.g("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            lec.g("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            lec.g("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            lec.g("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((wlc) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((wlc) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(xlc xlcVar) {
        if (xlcVar == null) {
            ((wlc) this).e.writeString(null);
            return;
        }
        try {
            ((wlc) this).e.writeString(b(xlcVar.getClass()).getName());
            wlc a = a();
            try {
                d(xlcVar.getClass()).invoke(null, xlcVar, a);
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
                lec.g("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                lec.g("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                lec.g("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                lec.g("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            lec.g(xlcVar.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
