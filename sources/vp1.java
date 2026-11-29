// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp1 implements jfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // jfc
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
                return ((zv1) obj2).F8((Context) obj);
            case 1:
                q4b q4bVar = (q4b) obj2;
                c4b c4bVar = (c4b) obj;
                int childCount = q4bVar.T.getChildCount();
                while (true) {
                    q3b q3bVar = q4bVar.T;
                    if (i >= childCount) {
                        q3bVar.setItemAnimator(null);
                        q4bVar.C0.e();
                        return null;
                    }
                    View childAt = q3bVar.getChildAt(i);
                    if (childAt instanceof b4b) {
                        b4b b4bVar = (b4b) childAt;
                        if (b4bVar.r == c4bVar) {
                            return b4bVar;
                        }
                    }
                    i++;
                }
            default:
                ncc nccVar = (ncc) obj2;
                Object obj3 = ((ebc) obj).H;
                u99 u99Var = nccVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < nccVar.E.size()) {
                        ebc G = nccVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < u99Var.getChildCount()) {
                        view = u99Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof o4b) {
                                return null;
                            }
                            return (o4b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof o4b) {
                }
                break;
        }
    }
}
