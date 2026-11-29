// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yu1 implements ofc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ my0 d;

    public /* synthetic */ yu1(my0 my0Var, seb sebVar, View view, byte b) {
        this.a = b;
        this.d = my0Var;
        this.b = sebVar;
        this.c = view;
    }

    @Override // ofc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        leb lebVar = null;
        View view = this.c;
        seb sebVar = this.b;
        my0 my0Var = this.d;
        switch (b) {
            case 0:
                dv1 dv1Var = (dv1) my0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hm.c3(new vj1(dv1Var, l, (byte) 24));
                    dv1Var.dismiss();
                    sebVar.Y(null);
                } else {
                    if ((view instanceof hha) && view.isAttachedToWindow()) {
                        lebVar = neb.b((hha) view);
                    }
                    sebVar.Y(lebVar);
                }
                hm.c3(runnable);
                break;
            default:
                sxa sxaVar = (sxa) my0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    hm.c3(new naa(sxaVar, l2, (byte) 14));
                    sebVar.Y(null);
                    uva uvaVar = sxaVar.U2;
                    if (uvaVar != null) {
                        uvaVar.dismiss();
                        sxaVar.U2 = null;
                    }
                } else {
                    if ((view instanceof hha) && view.isAttachedToWindow()) {
                        lebVar = neb.b((hha) view);
                    }
                    sebVar.Y(lebVar);
                }
                hm.c3(runnable2);
                break;
        }
    }
}
