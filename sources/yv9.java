// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class yv9 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zv9 b;
    public final /* synthetic */ aw9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yv9(zv9 zv9Var, aw9 aw9Var, View view) {
        this.b = zv9Var;
        this.c = aw9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        aw9 aw9Var = this.c;
        zv9 zv9Var = this.b;
        switch (b) {
            case 0:
                zv9Var.getClass();
                if (view != null) {
                    view.post(new yv9(zv9Var, aw9Var, view));
                    break;
                }
                break;
            default:
                if (aw9Var != null) {
                    zv9Var.getClass();
                    fc7 fc7Var = aw9Var.b;
                    if (fc7Var != null) {
                        fc7Var.N0 = true;
                    }
                    ArrayList arrayList = aw9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        azb azbVar = (azb) obj;
                        if (azbVar instanceof zv9) {
                            ((zv9) azbVar).x.clear();
                        }
                    }
                } else {
                    zv9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ yv9(zv9 zv9Var, View view, aw9 aw9Var) {
        this.b = zv9Var;
        this.d = view;
        this.c = aw9Var;
    }
}
