// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x1d implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c2d b;

    public /* synthetic */ x1d(c2d c2dVar, byte b) {
        this.a = b;
        this.b = c2dVar;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        c2d c2dVar = this.b;
        switch (b) {
            case 0:
                c2dVar.h0((glc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    e41 I = m41.b0(c2dVar).I(R.raw.contact_check, kh6.M0(2131742772, null), kh6.M0(2131742770, null));
                    I.j = 5000;
                    I.j();
                    c2dVar.a.h3.O(true);
                    break;
                } else {
                    m41.b0(c2dVar).f0(str, false);
                    break;
                }
            default:
                c2dVar.e0((Boolean) obj);
                break;
        }
    }
}
