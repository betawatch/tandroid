// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yv1 implements vvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qtb b;
    public final /* synthetic */ View c;
    public final /* synthetic */ jz0 d;

    public /* synthetic */ yv1(jz0 jz0Var, qtb qtbVar, View view, byte b) {
        this.a = b;
        this.d = jz0Var;
        this.b = qtbVar;
        this.c = view;
    }

    @Override // vvc
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        ktb ktbVar = null;
        View view = this.c;
        qtb qtbVar = this.b;
        jz0 jz0Var = this.d;
        switch (b) {
            case 0:
                dw1 dw1Var = (dw1) jz0Var;
                Runnable runnable = (Runnable) obj2;
                Long l = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cm.f3(new bl1(dw1Var, l, (byte) 23));
                    dw1Var.dismiss();
                    qtbVar.Y(null);
                } else {
                    if ((view instanceof xva) && view.isAttachedToWindow()) {
                        ktbVar = mtb.b((xva) view);
                    }
                    qtbVar.Y(ktbVar);
                }
                cm.f3(runnable);
                break;
            default:
                pcb pcbVar = (pcb) jz0Var;
                Runnable runnable2 = (Runnable) obj2;
                Long l2 = (Long) obj4;
                if (((Boolean) obj3).booleanValue()) {
                    cm.f3(new gka(pcbVar, l2, (byte) 23));
                    qtbVar.Y(null);
                    pab pabVar = pcbVar.Y2;
                    if (pabVar != null) {
                        pabVar.dismiss();
                        pcbVar.Y2 = null;
                    }
                } else {
                    if ((view instanceof xva) && view.isAttachedToWindow()) {
                        ktbVar = mtb.b((xva) view);
                    }
                    qtbVar.Y(ktbVar);
                }
                cm.f3(runnable2);
                break;
        }
    }
}
