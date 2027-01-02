// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class yk9 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zk9 b;
    public final /* synthetic */ al9 c;
    public final /* synthetic */ View d;

    public /* synthetic */ yk9(zk9 zk9Var, al9 al9Var, View view) {
        this.b = zk9Var;
        this.c = al9Var;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.d;
        al9 al9Var = this.c;
        zk9 zk9Var = this.b;
        switch (b) {
            case 0:
                zk9Var.getClass();
                if (view != null) {
                    view.post(new yk9(zk9Var, al9Var, view));
                    break;
                }
                break;
            default:
                if (al9Var != null) {
                    zk9Var.getClass();
                    n57 n57Var = al9Var.b;
                    if (n57Var != null) {
                        n57Var.N0 = true;
                    }
                    ArrayList arrayList = al9Var.n;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ote oteVar = (ote) obj;
                        if (oteVar instanceof zk9) {
                            ((zk9) oteVar).x.clear();
                        }
                    }
                } else {
                    zk9Var.x.clear();
                }
                view.invalidate();
                break;
        }
    }

    public /* synthetic */ yk9(zk9 zk9Var, View view, al9 al9Var) {
        this.b = zk9Var;
        this.d = view;
        this.c = al9Var;
    }
}
