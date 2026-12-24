// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class yfe implements pk9, nre, cod {
    public Object a;

    public /* synthetic */ yfe(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    @Override // pk9
    public final void accept(Object obj, Object obj2) {
        i84 i84Var = (i84) this.a;
        v5f v5fVar = new v5f((TaskCompletionSource) obj2, (byte) 0);
        the theVar = (the) ((cjf) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = e0e.a;
        obtain.writeStrongBinder(v5fVar);
        obtain.writeInt(1);
        i84Var.writeToParcel(obtain, 0);
        theVar.a(obtain, 2);
    }

    public final void b(long j) {
        long c = c();
        if (c != j) {
            if (c != -1) {
                if (c != -2) {
                    return;
                } else {
                    c = -2;
                }
            }
            StringBuilder o = vu8.o(j, "expected non-string scope or scope ", " but found ");
            o.append(c);
            throw new IOException(o.toString());
        }
    }

    public final long c() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }

    public final void d(int i, Object obj, vzf vzfVar) {
        jxf jxfVar = (jxf) this.a;
        jxfVar.i(i, 3);
        vzfVar.g((lwf) obj, jxfVar.a);
        jxfVar.i(i, 4);
    }

    public final void e(int i, Object obj, due dueVar) {
        ffe ffeVar = (ffe) this.a;
        ffeVar.m(i, 3);
        dueVar.b((vae) obj, ffeVar.a);
        ffeVar.m(i, 4);
    }

    public final void f(int i, Object obj, vzf vzfVar) {
        lwf lwfVar = (lwf) obj;
        jxf jxfVar = (jxf) this.a;
        jxfVar.j((i << 3) | 2);
        jxfVar.j(lwfVar.a(vzfVar));
        vzfVar.g(lwfVar, jxfVar.a);
    }

    public final void g(int i, Object obj, due dueVar) {
        vae vaeVar = (vae) obj;
        ffe ffeVar = (ffe) this.a;
        ffeVar.o((i << 3) | 2);
        ffeVar.o(vaeVar.b(dueVar));
        dueVar.b(vaeVar, ffeVar.a);
    }

    @Override // cod
    public final void r(Bitmap bitmap) {
        ((mzf) this.a).e(3, bitmap);
    }

    @Override // nre
    public final xte zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            nre nreVar = ((nre[]) this.a)[i];
            if (nreVar.zzc(cls)) {
                return nreVar.zzb(cls);
            }
        }
        xhc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // nre
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((nre[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
