// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yx5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ yx5(int i, String str, boolean z) {
        this.c = i;
        this.b = str;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        int i = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                v18.f(i).k(v18.X1, str, Boolean.valueOf(z));
                break;
            default:
                xld xldVar = (xld) amd.a.get(str);
                if (xldVar != null && xldVar.v != null) {
                    if (!amd.g.contains(xldVar)) {
                        xldVar.M = i;
                        xldVar.N = z;
                        ArrayList arrayList = amd.f;
                        arrayList.remove(xldVar);
                        arrayList.add(xldVar);
                        amd.o();
                        break;
                    } else {
                        xldVar.M = i;
                        xldVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ yx5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
