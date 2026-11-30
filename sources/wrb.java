// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wrb implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftb b;

    public /* synthetic */ wrb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        ftb ftbVar = this.b;
        switch (b) {
            case 0:
                ftbVar.p1 = ((Float) obj).floatValue();
                ftbVar.z0.invalidate();
                ftbVar.W0();
                break;
            case 1:
                ftbVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                ftbVar.W1 = true;
                ftbVar.l1(true);
                ftbVar.V1 = false;
                break;
            default:
                ftbVar.X0((yg1) obj);
                break;
        }
    }
}
