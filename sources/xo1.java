// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements yec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xo1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // yec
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
                return ((cv1) obj2).E8((Context) obj);
            case 1:
                k4b k4bVar = (k4b) obj2;
                w3b w3bVar = (w3b) obj;
                int childCount = k4bVar.T.getChildCount();
                while (true) {
                    k3b k3bVar = k4bVar.T;
                    if (i >= childCount) {
                        k3bVar.setItemAnimator(null);
                        k4bVar.C0.e();
                        return null;
                    }
                    View childAt = k3bVar.getChildAt(i);
                    if (childAt instanceof v3b) {
                        v3b v3bVar = (v3b) childAt;
                        if (v3bVar.r == w3bVar) {
                            return v3bVar;
                        }
                    }
                    i++;
                }
            default:
                ccc cccVar = (ccc) obj2;
                Object obj3 = ((tac) obj).H;
                l99 l99Var = cccVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < cccVar.E.size()) {
                        tac G = cccVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < l99Var.getChildCount()) {
                        view = l99Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof i4b) {
                                return null;
                            }
                            return (i4b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof i4b) {
                }
                break;
        }
    }
}
