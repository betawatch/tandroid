// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w3d implements cnc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b4d b;

    public /* synthetic */ w3d(b4d b4dVar, byte b) {
        this.a = b;
        this.b = b4dVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        b4d b4dVar = this.b;
        switch (b) {
            case 0:
                b4dVar.i0((cnc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    e41 I = m41.b0(b4dVar).I(R.raw.contact_check, ki6.M0(2131742741, null), ki6.M0(2131742739, null));
                    I.j = 5000;
                    I.j();
                    b4dVar.a.h3.O(true);
                    break;
                } else {
                    m41.b0(b4dVar).f0(str, false);
                    break;
                }
            default:
                b4dVar.f0((Boolean) obj);
                break;
        }
    }
}
