// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb8 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ov7 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yb8(ov7 ov7Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = ov7Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        ov7 ov7Var = this.d;
        switch (b) {
            case 0:
                ((yc8) ov7Var).I0((boolean[]) obj4, this.b, this.c, (vb8) obj3, (v3b) obj, (u11) obj2);
                break;
            default:
                t4b t4bVar = (t4b) ov7Var;
                b25 b25Var = (b25) obj3;
                ((u11) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    d3b d3bVar = t4bVar.L2;
                    if (d3bVar != null) {
                        d3bVar.a(this.b, this.c, b25Var != null);
                    }
                    if (b25Var != null) {
                        bm.f3(new u15(b25Var, (byte) 3));
                        t4bVar.M0 = true;
                    }
                    t4bVar.dismiss();
                    break;
                }
                break;
        }
    }
}
