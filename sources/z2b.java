// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a3b b;

    public /* synthetic */ z2b(a3b a3bVar, byte b) {
        this.a = b;
        this.b = a3bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 0;
        a3b a3bVar = this.b;
        switch (b) {
            case 0:
                a3bVar.r = false;
                a3bVar.invalidate();
                a3bVar.a();
                a3bVar.c();
                break;
            case 1:
                a3bVar.invalidate();
                break;
            default:
                a3bVar.setMessageCell(null);
                ArrayList arrayList = a3bVar.K;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((d99) obj).y(true);
                }
                arrayList.clear();
                break;
        }
    }
}
