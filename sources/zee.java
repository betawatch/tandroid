// default package

import android.graphics.Bitmap;
import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zee implements lge, zcd {
    public Object a;

    public /* synthetic */ zee(Object obj) {
        this.a = obj;
    }

    public final void a() {
        ArrayDeque arrayDeque = (ArrayDeque) this.a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + c());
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
            StringBuilder o = um8.o(j, "expected non-string scope or scope ", " but found ");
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

    public final void d(int i, Object obj, sof sofVar) {
        gmf gmfVar = (gmf) this.a;
        gmfVar.i(i, 3);
        sofVar.e((ilf) obj, gmfVar.a);
        gmfVar.i(i, 4);
    }

    public final void e(int i, Object obj, sof sofVar) {
        ilf ilfVar = (ilf) obj;
        gmf gmfVar = (gmf) this.a;
        gmfVar.j((i << 3) | 2);
        gmfVar.j(ilfVar.a(sofVar));
        sofVar.e(ilfVar, gmfVar.a);
    }

    @Override // zcd
    public final void g(Bitmap bitmap) {
        ((jof) this.a).e(3, bitmap);
    }

    @Override // lge
    public final vie zzb(Class cls) {
        for (int i = 0; i < 2; i++) {
            lge lgeVar = ((lge[]) this.a)[i];
            if (lgeVar.zzc(cls)) {
                return lgeVar.zzb(cls);
            }
        }
        xjc.f("No factory is available for message type: ".concat(cls.getName()));
        return null;
    }

    @Override // lge
    public final boolean zzc(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (((lge[]) this.a)[i].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
