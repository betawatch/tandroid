// default package

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements fgc {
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
    @Override // fgc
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
                return ((cv1) obj2).D8((Context) obj);
            case 1:
                q5b q5bVar = (q5b) obj2;
                c5b c5bVar = (c5b) obj;
                int childCount = q5bVar.T.getChildCount();
                while (true) {
                    q4b q4bVar = q5bVar.T;
                    if (i >= childCount) {
                        q4bVar.setItemAnimator(null);
                        q5bVar.C0.e();
                        return null;
                    }
                    View childAt = q4bVar.getChildAt(i);
                    if (childAt instanceof b5b) {
                        b5b b5bVar = (b5b) childAt;
                        if (b5bVar.r == c5bVar) {
                            return b5bVar;
                        }
                    }
                    i++;
                }
            default:
                jdc jdcVar = (jdc) obj2;
                Object obj3 = ((acc) obj).H;
                ra9 ra9Var = jdcVar.d;
                int i2 = 0;
                while (true) {
                    if (i2 < jdcVar.E.size()) {
                        acc G = jdcVar.G(i2);
                        if (G == null || G.H != obj3) {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                    }
                }
                if (i2 != -1) {
                    while (i < ra9Var.getChildCount()) {
                        view = ra9Var.getChildAt(i);
                        int S = RecyclerView.S(view);
                        if (S != -1 && S == i2) {
                            if (view instanceof o5b) {
                                return null;
                            }
                            return (o5b) view;
                        }
                        i++;
                    }
                }
                view = null;
                if (view instanceof o5b) {
                }
                break;
        }
    }
}
