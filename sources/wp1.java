// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements iic {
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
    @Override // iic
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
                p7b p7bVar = (p7b) obj2;
                b7b b7bVar = (b7b) obj;
                int childCount = p7bVar.T.getChildCount();
                while (true) {
                    o6b o6bVar = p7bVar.T;
                    if (i >= childCount) {
                        o6bVar.setItemAnimator(null);
                        p7bVar.C0.e();
                        return null;
                    }
                    View childAt = o6bVar.getChildAt(i);
                    if (childAt instanceof a7b) {
                        a7b a7bVar = (a7b) childAt;
                        if (a7bVar.r == b7bVar) {
                            return a7bVar;
                        }
                    }
                    i++;
                }
            default:
                lfc lfcVar = (lfc) obj2;
                Object obj3 = ((cec) obj).H;
                mc9 mc9Var = lfcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < lfcVar.E.size()) {
                        cec G = lfcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < mc9Var.getChildCount()) {
                        view = mc9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof n7b) {
                                return null;
                            }
                            return (n7b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof n7b) {
                }
                break;
        }
    }
}
