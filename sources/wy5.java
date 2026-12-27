// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wy5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wy5(int i, String str, boolean z) {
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
                e38.f(i).k(e38.X1, str, Boolean.valueOf(z));
                break;
            default:
                r7f r7fVar = (r7f) v7f.a.get(str);
                if (r7fVar != null && r7fVar.v != null) {
                    if (!v7f.g.contains(r7fVar)) {
                        r7fVar.M = i;
                        r7fVar.N = z;
                        ArrayList arrayList = v7f.f;
                        arrayList.remove(r7fVar);
                        arrayList.add(r7fVar);
                        v7f.o();
                        break;
                    } else {
                        r7fVar.M = i;
                        r7fVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ wy5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
