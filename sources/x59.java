// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class x59 implements n64 {
    public final HashMap a;
    public final HashMap b;

    public x59() {
        this.a = new HashMap();
        this.b = new HashMap();
    }

    @Override // n64
    public final /* bridge */ /* synthetic */ n64 a(Class cls, gz7 gz7Var) {
        this.a.put(cls, gz7Var);
        this.b.remove(cls);
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.a;
        w59 w59Var = new w59(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        gz7 gz7Var = (gz7) hashMap2.get(obj.getClass());
        if (gz7Var != null) {
            gz7Var.a(obj, w59Var);
            return;
        }
        throw new p64("No encoder for " + obj.getClass());
    }

    public x59(HashMap hashMap, HashMap hashMap2) {
        this.a = hashMap;
        this.b = hashMap2;
    }
}
