// default package

import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class vle implements ui9, foe, ukd {
    public Object a;

    public /* synthetic */ vle(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
    }

    @Override // ui9
    public final void accept(Object obj, Object obj2) {
        l84 l84Var = (l84) this.a;
        m2f m2fVar = new m2f((TaskCompletionSource) obj2, (byte) 0);
        kee keeVar = (kee) ((tff) obj).k();
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken("com.google.android.gms.recaptchabase.internal.IRecaptchaBaseService");
        int i = twd.a;
        obtain.writeStrongBinder(m2fVar);
        obtain.writeInt(1);
        l84Var.writeToParcel(obtain, 0);
        keeVar.a(obtain, 2);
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
            StringBuilder o = ft8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, nwf nwfVar) {
        buf bufVar = (buf) this.a;
        bufVar.i(i, 3);
        nwfVar.g((dtf) obj, bufVar.a);
        bufVar.i(i, 4);
    }

    public final void e(int i, Object obj, nwf nwfVar) {
        dtf dtfVar = (dtf) obj;
        buf bufVar = (buf) this.a;
        bufVar.j((i << 3) | 2);
        bufVar.j(dtfVar.a(nwfVar));
        nwfVar.g(dtfVar, bufVar.a);
    }

    @Override // ukd
    public final void f(Bitmap bitmap) {
        ((ewf) this.a).e(3, bitmap);
    }

    @Override // foe
    public final pqe zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            foe foeVar = ((foe[]) this.a)[i];
            if (foeVar.zzc(cls)) {
                return foeVar.zzb(cls);
            }
        }
        rfc.g("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // foe
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((foe[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
