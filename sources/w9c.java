// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w9c implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbc b;

    public /* synthetic */ w9c(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 0:
                hbcVar.s1 = ((Float) obj).floatValue();
                hbcVar.C0.invalidate();
                hbcVar.f1();
                break;
            case 1:
                hbcVar.a2 = (TL_stories.TL_premium_boostsStatus) obj;
                hbcVar.Z1 = true;
                hbcVar.u1(true);
                hbcVar.Y1 = false;
                break;
            default:
                hbcVar.g1((ak1) obj);
                break;
        }
    }
}
