// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class z59 implements n64 {
    public final HashMap a;
    public final HashMap b;

    public z59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // n64
    public final /* bridge */ /* synthetic */ n64 a(Class cls, iz7 iz7Var) {
        this.a.put(cls, iz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        y59 y59Var = new y59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        iz7 iz7Var = (iz7) hashMap2.get(obj.getClass());
        if (iz7Var != null) {
            iz7Var.a(obj, y59Var);
            return;
        }
        throw new p64("No encoder for " + obj.getClass());
    }

    public z59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
