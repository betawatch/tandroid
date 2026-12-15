// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class w59 implements m64 {
    public final HashMap a;
    public final HashMap b;

    public w59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // m64
    public final /* bridge */ /* synthetic */ m64 a(Class cls, fz7 fz7Var) {
        this.a.put(cls, fz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        v59 v59Var = new v59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        fz7 fz7Var = (fz7) hashMap2.get(obj.getClass());
        if (fz7Var != null) {
            fz7Var.a(obj, v59Var);
            return;
        }
        throw new o64("No encoder for " + obj.getClass());
    }

    public w59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
