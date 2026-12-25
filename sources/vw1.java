// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw1 implements zwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uub b;
    public final /* synthetic */ View c;
    public final /* synthetic */ h01 d;

    public /* synthetic */ vw1(h01 h01Var, uub uubVar, View view, byte b) {
        this.a = b;
        this.d = h01Var;
        this.b = uubVar;
        this.c = view;
    }

    @Override // zwc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        nub nubVar = null;
        View view = this.c;
        uub uubVar = this.b;
        h01 h01Var = this.d;
        switch (b) {
            case 0:
                ax1 ax1Var = (ax1) h01Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new bl1(ax1Var, l, (byte) 24));
                    ax1Var.dismiss();
                    uubVar.Y(null);
                } else {
                    if ((view instanceof mwa) && view.isAttachedToWindow()) {
                        nubVar = pub.b((mwa) view);
                    }
                    uubVar.Y(nubVar);
                }
                cn.g3(runnable);
                break;
            default:
                ndb ndbVar = (ndb) h01Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new yka(ndbVar, l2, (byte) 28));
                    uubVar.Y(null);
                    nbb nbbVar = ndbVar.a3;
                    if (nbbVar != null) {
                        nbbVar.dismiss();
                        ndbVar.a3 = null;
                    }
                } else {
                    if ((view instanceof mwa) && view.isAttachedToWindow()) {
                        nubVar = pub.b((mwa) view);
                    }
                    uubVar.Y(nubVar);
                }
                cn.g3(runnable2);
                break;
        }
    }
}
