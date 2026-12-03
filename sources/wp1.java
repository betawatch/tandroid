// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements hic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // hic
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
                return ((bw1) obj2).E8((Context) obj);
            case 1:
                o7b o7bVar = (o7b) obj2;
                a7b a7bVar = (a7b) obj;
                int childCount = o7bVar.T.getChildCount();
                while (true) {
                    n6b n6bVar = o7bVar.T;
                    if (i >= childCount) {
                        n6bVar.setItemAnimator(null);
                        o7bVar.C0.e();
                        return null;
                    }
                    View childAt = n6bVar.getChildAt(i);
                    if (childAt instanceof z6b) {
                        z6b z6bVar = (z6b) childAt;
                        if (z6bVar.r == a7bVar) {
                            return z6bVar;
                        }
                    }
                    i++;
                }
            default:
                kfc kfcVar = (kfc) obj2;
                Object obj3 = ((bec) obj).H;
                lc9 lc9Var = kfcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < kfcVar.E.size()) {
                        bec G = kfcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < lc9Var.getChildCount()) {
                        view = lc9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof m7b) {
                                return null;
                            }
                            return (m7b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof m7b) {
                }
                break;
        }
    }
}
