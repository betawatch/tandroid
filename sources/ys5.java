// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys5 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ String b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ ys5(int i, String str, boolean z) {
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
                ov7.f(i).k(ov7.X1, str, Boolean.valueOf(z));
                break;
            default:
                bbd bbdVar = (bbd) ebd.a.get(str);
                if (bbdVar != null && bbdVar.v != null) {
                    if (!ebd.g.contains(bbdVar)) {
                        bbdVar.M = i;
                        bbdVar.N = z;
                        ArrayList arrayList = ebd.f;
                        arrayList.remove(bbdVar);
                        arrayList.add(bbdVar);
                        ebd.o();
                        break;
                    } else {
                        bbdVar.M = i;
                        bbdVar.v.m(i);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ys5(String str, int i, boolean z) {
        this.b = str;
        this.c = i;
        this.d = z;
    }
}
