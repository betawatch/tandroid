// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w98 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ut7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w98(ut7 ut7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ut7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ut7 ut7Var = this.d;
        switch (b) {
            case 0:
                ((wa8) ut7Var).H0((boolean[]) obj4, this.b, this.c, (t98) obj3, (p1b) obj, (p11) obj2);
                break;
            default:
                m2b m2bVar = (m2b) ut7Var;
                f05 f05Var = (f05) obj3;
                ((p11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    y0b y0bVar = m2bVar.I2;
                    if (y0bVar != null) {
                        y0bVar.b(this.b, this.c, f05Var != null);
                    }
                    if (f05Var != null) {
                        ul.e3(new yz4(f05Var, (byte) 3));
                        m2bVar.M0 = true;
                    }
                    m2bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
