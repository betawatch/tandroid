// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ze3 implements zrb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ze3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zrb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (e77) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    ila.m(e);
                    return null;
                }
            case 1:
                return (we3) obj;
            case 2:
                return (eg3) obj;
            case 3:
                return (gf3) obj;
            default:
                return (h2a) obj;
        }
    }
}
