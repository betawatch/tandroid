// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x0d implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c1d b;

    public /* synthetic */ x0d(c1d c1dVar, byte b) {
        this.a = b;
        this.b = c1dVar;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        c1d c1dVar = this.b;
        switch (b) {
            case 0:
                c1dVar.h0((fkc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    u31 I = c41.b0(c1dVar).I(R.raw.contact_check, ag6.M0(2131742780, null), ag6.M0(2131742778, null));
                    I.j = 5000;
                    I.j();
                    c1dVar.a.g3.O(true);
                    break;
                } else {
                    c41.b0(c1dVar).f0(str, false);
                    break;
                }
            default:
                c1dVar.e0((Boolean) obj);
                break;
        }
    }
}
