// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zwb implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jyb b;

    public /* synthetic */ zwb(jyb jybVar, byte b) {
        this.a = b;
        this.b = jybVar;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        jyb jybVar = this.b;
        switch (b) {
            case 0:
                jybVar.p1 = ((Float) obj).floatValue();
                jybVar.z0.invalidate();
                jybVar.X0();
                break;
            case 1:
                jybVar.X1 = (TL_stories.TL_premium_boostsStatus) obj;
                jybVar.W1 = true;
                jybVar.m1(true);
                jybVar.V1 = false;
                break;
            default:
                jybVar.Y0((di1) obj);
                break;
        }
    }
}
