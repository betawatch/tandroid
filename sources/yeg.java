// default package

import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yeg implements t64 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public yeg(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    @Override // t64
    public final /* bridge */ /* synthetic */ t64 a(Class cls, s08 s08Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, s08Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, s08Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, s08Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
