// default package

import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class xqd implements m08 {
    public static final /* synthetic */ xqd b = new xqd(0);
    public static final /* synthetic */ xqd c = new xqd(1);
    public static final /* synthetic */ xqd d = new xqd(2);
    public static final /* synthetic */ xqd e = new xqd(3);
    public static final /* synthetic */ xqd f = new xqd(4);
    public static final /* synthetic */ xqd g = new xqd(5);
    public static final /* synthetic */ xqd h = new xqd(6);
    public static final /* synthetic */ xqd i = new xqd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ xqd(byte b2) {
        this.a = b2;
    }

    @Override // k64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                n08 n08Var = (n08) obj2;
                n08Var.a(drd.f, entry.getKey());
                n08Var.a(drd.g, entry.getValue());
                return;
            case 1:
                throw new n64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                n08 n08Var2 = (n08) obj2;
                n08Var2.a(trd.f, entry2.getKey());
                n08Var2.a(trd.g, entry2.getValue());
                return;
            case 3:
                throw new n64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                n08 n08Var3 = (n08) obj2;
                n08Var3.a(v1e.f, entry3.getKey());
                n08Var3.a(v1e.g, entry3.getValue());
                return;
            case 5:
                throw new n64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                n08 n08Var4 = (n08) obj2;
                n08Var4.a(z3e.f, entry4.getKey());
                n08Var4.a(z3e.g, entry4.getValue());
                return;
            default:
                throw new n64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
