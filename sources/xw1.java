// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw1 implements hyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ i01 d;

    public /* synthetic */ xw1(i01 i01Var, svb svbVar, View view, byte b) {
        this.a = b;
        this.d = i01Var;
        this.b = svbVar;
        this.c = view;
    }

    @Override // hyc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        mvb mvbVar = null;
        View view = this.c;
        svb svbVar = this.b;
        i01 i01Var = this.d;
        switch (b) {
            case 0:
                cx1 cx1Var = (cx1) i01Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new dl1(cx1Var, l, (byte) 24));
                    cx1Var.dismiss();
                    svbVar.Y(null);
                } else {
                    if ((view instanceof mxa) && view.isAttachedToWindow()) {
                        mvbVar = ovb.b((mxa) view);
                    }
                    svbVar.Y(mvbVar);
                }
                cn.g3(runnable);
                break;
            default:
                meb mebVar = (meb) i01Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cn.g3(new abb(mebVar, l2, (byte) 1));
                    svbVar.Y(null);
                    lcb lcbVar = mebVar.a3;
                    if (lcbVar != null) {
                        lcbVar.dismiss();
                        mebVar.a3 = null;
                    }
                } else {
                    if ((view instanceof mxa) && view.isAttachedToWindow()) {
                        mvbVar = ovb.b((mxa) view);
                    }
                    svbVar.Y(mvbVar);
                }
                cn.g3(runnable2);
                break;
        }
    }
}
