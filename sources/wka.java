// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wka implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yka b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wka(yka ykaVar, boolean z, byte b) {
        this.a = b;
        this.b = ykaVar;
        this.c = z;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = ykaVar.a2;
                if (z) {
                    ykaVar.b2.addAll(list);
                }
                if (ykaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    ykaVar.e1(true, true);
                    ykaVar.a1(true);
                    break;
                }
                break;
            default:
                ykaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
