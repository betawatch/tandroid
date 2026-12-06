// default package

import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class xkd implements nx7 {
    public static final /* synthetic */ xkd b = new xkd(0);
    public static final /* synthetic */ xkd c = new xkd(1);
    public static final /* synthetic */ xkd d = new xkd(2);
    public static final /* synthetic */ xkd e = new xkd(3);
    public static final /* synthetic */ xkd f = new xkd(4);
    public static final /* synthetic */ xkd g = new xkd(5);
    public static final /* synthetic */ xkd h = new xkd(6);
    public static final /* synthetic */ xkd i = new xkd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ xkd(byte b2) {
        this.a = b2;
    }

    @Override // t54
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                ox7 ox7Var = (ox7) obj2;
                ox7Var.a(dld.f, entry.getKey());
                ox7Var.a(dld.g, entry.getValue());
                return;
            case 1:
                throw new w54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                ox7 ox7Var2 = (ox7) obj2;
                ox7Var2.a(tld.f, entry2.getKey());
                ox7Var2.a(tld.g, entry2.getValue());
                return;
            case 3:
                throw new w54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                ox7 ox7Var3 = (ox7) obj2;
                ox7Var3.a(tvd.f, entry3.getKey());
                ox7Var3.a(tvd.g, entry3.getValue());
                return;
            case 5:
                throw new w54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                ox7 ox7Var4 = (ox7) obj2;
                ox7Var4.a(xxd.f, entry4.getKey());
                ox7Var4.a(xxd.g, entry4.getValue());
                return;
            default:
                throw new w54("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
