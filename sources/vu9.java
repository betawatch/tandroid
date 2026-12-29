// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class vu9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ wu9 b;
    public final /* synthetic */ xu9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ vu9(wu9 wu9Var, xu9 xu9Var, View view) {
        this.b = wu9Var;
        this.c = xu9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        xu9 xu9Var = this.c;
        wu9 wu9Var = this.b;
        switch (b) {
            case 0:
                wu9Var.getClass();
                if (view != null) {
                    view.post(new vu9(wu9Var, xu9Var, view));
                    break;
                }
                break;
            default:
                if (xu9Var != null) {
                    wu9Var.getClass();
                    dc7 dc7Var = xu9Var.b;
                    if (dc7Var != null) {
                        dc7Var.N0 = true;
                    }
                    ArrayList arrayList = xu9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ike ikeVar = (ike) obj;
                        if (ikeVar instanceof wu9) {
                            ((wu9) ikeVar).x.clear();
                        }
                    }
                } else {
                    wu9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ vu9(wu9 wu9Var, View view, xu9 xu9Var) {
        this.b = wu9Var;
        this.d = view;
        this.c = xu9Var;
    }
}
