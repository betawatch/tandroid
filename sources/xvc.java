// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xvc implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cwc b;

    public /* synthetic */ xvc(cwc cwcVar, byte b) {
        this.a = b;
        this.b = cwcVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        cwc cwcVar = this.b;
        switch (b) {
            case 0:
                cwcVar.f0((gfc) obj);
                break;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    w21 I = e31.b0(cwcVar).I(R.raw.contact_check, sc6.M0(2131742831, null), sc6.M0(2131742829, null));
                    I.j = 5000;
                    I.j();
                    cwcVar.a.g3.O(true);
                    break;
                } else {
                    e31.b0(cwcVar).f0(str, false);
                    break;
                }
            default:
                cwcVar.c0((Boolean) obj);
                break;
        }
    }
}
