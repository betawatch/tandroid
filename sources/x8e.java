// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x8e implements jhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l9e b;
    public final /* synthetic */ nhe c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ x8e(l9e l9eVar, nhe nheVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = l9eVar;
        this.c = nheVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // jhe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        nhe nheVar = this.c;
        l9e l9eVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    l9eVar.M(j, false);
                    e38.e().k(e38.Y4, 1, qo6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    nheVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    l9eVar.M(j, false);
                    e38.e().k(e38.Y4, 1, qo6.M0(bool2.booleanValue() ? 2131743396 : 2131743395, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    nheVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
