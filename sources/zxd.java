// default package

import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zxd implements j58 {
    public static final /* synthetic */ zxd b = new zxd(0);
    public static final /* synthetic */ zxd c = new zxd(1);
    public static final /* synthetic */ zxd d = new zxd(2);
    public static final /* synthetic */ zxd e = new zxd(3);
    public static final /* synthetic */ zxd f = new zxd(4);
    public static final /* synthetic */ zxd g = new zxd(5);
    public static final /* synthetic */ zxd h = new zxd(6);
    public static final /* synthetic */ zxd i = new zxd(7);
    public final /* synthetic */ byte a;

    public /* synthetic */ zxd(byte b2) {
        this.a = b2;
    }

    @Override // g94
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                k58 k58Var = (k58) obj2;
                k58Var.a(fyd.f, entry.getKey());
                k58Var.a(fyd.g, entry.getValue());
                return;
            case 1:
                throw new l94("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                k58 k58Var2 = (k58) obj2;
                k58Var2.a(vyd.f, entry2.getKey());
                k58Var2.a(vyd.g, entry2.getValue());
                return;
            case 3:
                throw new l94("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 4:
                Map.Entry entry3 = (Map.Entry) obj;
                k58 k58Var3 = (k58) obj2;
                k58Var3.a(r8e.f, entry3.getKey());
                k58Var3.a(r8e.g, entry3.getValue());
                return;
            case 5:
                throw new l94("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
            case 6:
                Map.Entry entry4 = (Map.Entry) obj;
                k58 k58Var4 = (k58) obj2;
                k58Var4.a(vae.f, entry4.getKey());
                k58Var4.a(vae.g, entry4.getValue());
                return;
            default:
                throw new l94("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    }
}
