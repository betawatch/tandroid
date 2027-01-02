// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class wt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wt3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void a(int i, boolean z) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = ((yt3) obj).b;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    ((wt3) obj2).a(i, z);
                }
                break;
            case 1:
                n15 n15Var = (n15) obj;
                n15Var.h++;
                n15Var.j += z ? 1 : -1;
                break;
            case 2:
                ((Runnable) obj).run();
                break;
            default:
                szf szfVar = (szf) obj;
                wq9 wq9Var = szfVar.w;
                if ((i == 1 || i == 3) && (zaVar = szfVar.a) != null) {
                    szfVar.s = z;
                    zaVar.removeCallbacks(wq9Var);
                    wq9Var.run();
                    break;
                }
                break;
        }
    }
}
