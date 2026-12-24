// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr1 implements cyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // cyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object run() {
        View view;
        byte b = this.a;
        int i = 0;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return ((yx1) obj2).L8((Context) obj);
            case 1:
                llb llbVar = (llb) obj2;
                ykb ykbVar = (ykb) obj;
                int childCount = llbVar.W.getChildCount();
                while (true) {
                    mkb mkbVar = llbVar.W;
                    if (i >= childCount) {
                        mkbVar.setItemAnimator(null);
                        llbVar.F0.e();
                        return null;
                    }
                    View childAt = mkbVar.getChildAt(i);
                    if (childAt instanceof xkb) {
                        xkb xkbVar = (xkb) childAt;
                        if (xkbVar.r == ykbVar) {
                            return xkbVar;
                        }
                    }
                    i++;
                }
            default:
                suc sucVar = (suc) obj2;
                Object obj3 = ((htc) obj).H;
                uo9 uo9Var = sucVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < sucVar.H.size()) {
                        htc G = sucVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < uo9Var.getChildCount()) {
                        view = uo9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof klb) {
                                return null;
                            }
                            return (klb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof klb) {
                }
                break;
        }
    }
}
