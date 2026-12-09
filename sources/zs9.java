// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zs9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ at9 b;
    public final /* synthetic */ bt9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ zs9(at9 at9Var, bt9 bt9Var, View view) {
        this.b = at9Var;
        this.c = bt9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        bt9 bt9Var = this.c;
        at9 at9Var = this.b;
        switch (b) {
            case 0:
                at9Var.getClass();
                if (view != null) {
                    view.post(new zs9(at9Var, bt9Var, view));
                    break;
                }
                break;
            default:
                if (bt9Var != null) {
                    at9Var.getClass();
                    pa7 pa7Var = bt9Var.b;
                    if (pa7Var != null) {
                        pa7Var.N0 = true;
                    }
                    ArrayList arrayList = bt9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        zub zubVar = (zub) obj;
                        if (zubVar instanceof at9) {
                            ((at9) zubVar).x.clear();
                        }
                    }
                } else {
                    at9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ zs9(at9 at9Var, View view, bt9 bt9Var) {
        this.b = at9Var;
        this.d = view;
        this.c = bt9Var;
    }
}
