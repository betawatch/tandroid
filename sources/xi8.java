// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi8 implements xfe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ TL_stars.TL_starGiftUnique b;
    public final /* synthetic */ long c;
    public final /* synthetic */ m28 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xi8(m28 m28Var, Object obj, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, Object obj2, byte b) {
        this.a = b;
        this.d = m28Var;
        this.e = obj;
        this.b = tL_starGiftUnique;
        this.c = j;
        this.f = obj2;
    }

    @Override // xfe
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        Object obj4 = this.e;
        m28 m28Var = this.d;
        switch (b) {
            case 0:
                ((xj8) m28Var).P0((boolean[]) obj4, this.b, this.c, (ui8) obj3, (kcb) obj, (e31) obj2);
                break;
            default:
                hdb hdbVar = (hdb) m28Var;
                f75 f75Var = (f75) obj3;
                ((e31) obj4).b();
                if (((Boolean) obj).booleanValue()) {
                    qbb qbbVar = hdbVar.O2;
                    if (qbbVar != null) {
                        qbbVar.a(this.b, this.c, f75Var != null);
                    }
                    if (f75Var != null) {
                        an.h3(new x65(f75Var, (byte) 3));
                        hdbVar.P0 = true;
                    }
                    hdbVar.dismiss();
                    break;
                }
                break;
        }
    }
}
