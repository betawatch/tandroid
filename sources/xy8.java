// default package

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xy8 implements v34 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public xy8(byte b) {
        this.a = b;
        switch (b) {
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 3:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    @Override // v34
    public final /* bridge */ /* synthetic */ v34 a(Class cls, us7 us7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 1:
                hashMap2.put(cls, us7Var);
                hashMap.remove(cls);
                break;
            case 2:
                hashMap2.put(cls, us7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, us7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }

    public final void b(Object obj, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        wy8 wy8Var = new wy8(byteArrayOutputStream, hashMap2, hashMap);
        if (obj == null) {
            return;
        }
        us7 us7Var = (us7) hashMap2.get(obj.getClass());
        if (us7Var != null) {
            us7Var.a(obj, wy8Var);
            return;
        }
        throw new x34("No encoder for " + obj.getClass());
    }

    public xy8(HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 0;
        this.b = hashMap;
        this.c = hashMap2;
    }
}
