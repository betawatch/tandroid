// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr1 implements uwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wr1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    @Override // uwc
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
                return ((wx1) obj2).M8((Context) obj);
            case 1:
                mkb mkbVar = (mkb) obj2;
                zjb zjbVar = (zjb) obj;
                int childCount = mkbVar.W.getChildCount();
                while (true) {
                    njb njbVar = mkbVar.W;
                    if (i >= childCount) {
                        njbVar.setItemAnimator(null);
                        mkbVar.F0.e();
                        return null;
                    }
                    View childAt = njbVar.getChildAt(i);
                    if (childAt instanceof yjb) {
                        yjb yjbVar = (yjb) childAt;
                        if (yjbVar.r == zjbVar) {
                            return yjbVar;
                        }
                    }
                    i++;
                }
            default:
                jtc jtcVar = (jtc) obj2;
                Object obj3 = ((yrc) obj).H;
                un9 un9Var = jtcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < jtcVar.H.size()) {
                        yrc G = jtcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < un9Var.getChildCount()) {
                        view = un9Var.getChildAt(i);
                        int U = RecyclerView.U(view);
                        if (U != -1 && U == i2) {
                            if (view instanceof lkb) {
                                return null;
                            }
                            return (lkb) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof lkb) {
                }
                break;
        }
    }
}
