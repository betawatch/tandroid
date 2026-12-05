// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp1 implements xjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xp1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // xjc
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
                c9b c9bVar = (c9b) obj2;
                o8b o8bVar = (o8b) obj;
                int childCount = c9bVar.T.getChildCount();
                while (true) {
                    c8b c8bVar = c9bVar.T;
                    if (i >= childCount) {
                        c8bVar.setItemAnimator(null);
                        c9bVar.C0.e();
                        return null;
                    }
                    View childAt = c8bVar.getChildAt(i);
                    if (childAt instanceof n8b) {
                        n8b n8bVar = (n8b) childAt;
                        if (n8bVar.r == o8bVar) {
                            return n8bVar;
                        }
                    }
                    i++;
                }
            default:
                ahc ahcVar = (ahc) obj2;
                Object obj3 = ((rfc) obj).H;
                td9 td9Var = ahcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < ahcVar.E.size()) {
                        rfc G = ahcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < td9Var.getChildCount()) {
                        view = td9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof a9b) {
                                return null;
                            }
                            return (a9b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof a9b) {
                }
                break;
        }
    }
}
