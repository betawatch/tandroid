// default package

import android.text.style.URLSpan;
import android.view.View;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq1 implements fge {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zq1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // fge
    public final Object a(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                qx1 qx1Var = (qx1) obj3;
                View view = (View) obj2;
                qx1Var.t6((URLSpan) obj, false, qx1Var.A5, view instanceof vf2 ? (vf2) view : null);
                return Boolean.TRUE;
            case 1:
                return yw8.d((View) obj, (String) obj3, (String) obj2, null, null);
            default:
                hdb hdbVar = (hdb) obj3;
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                ((ege) obj2).a(starGift);
                gcb gcbVar = hdbVar.Z1.Q;
                for (ecb ecbVar : gcbVar.n) {
                    if (ecbVar != null) {
                        TL_stars.StarGift starGift2 = ecbVar.r;
                        if (starGift2 == null) {
                            starGift2 = null;
                        }
                        if (starGift2 == starGift) {
                            ecbVar.c(true);
                        }
                    }
                }
                return new xm7((Object) hdbVar, (Object) starGift, (Object) new qt9(gcbVar, starGift, (byte) 19), (byte) 10);
        }
    }
}
