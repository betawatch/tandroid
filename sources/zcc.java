// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zcc implements zkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ndc b;
    public final /* synthetic */ dlc c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ String f;
    public final /* synthetic */ long g;

    public /* synthetic */ zcc(ndc ndcVar, dlc dlcVar, boolean z, int i, String str, long j, byte b) {
        this.a = b;
        this.b = ndcVar;
        this.c = dlcVar;
        this.d = z;
        this.e = i;
        this.f = str;
        this.g = j;
    }

    @Override // zkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        long j = this.g;
        String str = this.f;
        int i = this.e;
        boolean z = this.d;
        dlc dlcVar = this.c;
        ndc ndcVar = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (str2 == null) {
                    ndcVar.L(j, false);
                    dv7.e().k(dv7.U4, 1, kh6.M0(bool.booleanValue() ? 2131743535 : 2131743534, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities.text = str2;
                    dlcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities, str);
                    break;
                }
            default:
                String str3 = (String) obj;
                Boolean bool2 = (Boolean) obj2;
                if (str3 == null) {
                    ndcVar.L(j, false);
                    dv7.e().k(dv7.U4, 1, kh6.M0(bool2.booleanValue() ? 2131743535 : 2131743534, null));
                    break;
                } else {
                    TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                    tL_textWithEntities2.text = str3;
                    dlcVar.a(Boolean.valueOf(z), Integer.valueOf(i), tL_textWithEntities2, str);
                    break;
                }
        }
    }
}
