// default package

import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vdg implements s08 {
    public static final /* synthetic */ vdg b = new vdg(0);
    public static final /* synthetic */ vdg c = new vdg(1);
    public static final /* synthetic */ vdg d = new vdg(2);
    public static final /* synthetic */ vdg e = new vdg(3);
    public static final /* synthetic */ vdg f = new vdg(4);
    public static final /* synthetic */ vdg g = new vdg(5);
    public static final /* synthetic */ vdg h = new vdg(6);
    public static final /* synthetic */ vdg i = new vdg(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ vdg(byte b2) {
        this.a = b2;
    }

    @Override // s64
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                t08 t08Var = (t08) obj2;
                t08Var.a(beg.f, entry.getKey());
                t08Var.a(beg.g, entry.getValue());
                return;
            case 1:
                throw new x64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                t08 t08Var2 = (t08) obj2;
                t08Var2.a(reg.f, entry2.getKey());
                t08Var2.a(reg.g, entry2.getValue());
                return;
            case 3:
                throw new x64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                t08 t08Var3 = (t08) obj2;
                t08Var3.a(pog.f, entry3.getKey());
                t08Var3.a(pog.g, entry3.getValue());
                return;
            case 5:
                throw new x64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                t08 t08Var4 = (t08) obj2;
                t08Var4.a(tqg.f, entry4.getKey());
                t08Var4.a(tqg.g, entry4.getValue());
                return;
            default:
                throw new x64("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
