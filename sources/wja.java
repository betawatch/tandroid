// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wja implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yja b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ wja(yja yjaVar, boolean z, byte b) {
        this.a = b;
        this.b = yjaVar;
        this.c = z;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        yja yjaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = yjaVar.a2;
                if (z) {
                    yjaVar.b2.addAll(list);
                }
                if (yjaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    yjaVar.e1(true, true);
                    yjaVar.a1(true);
                    break;
                }
                break;
            default:
                yjaVar.V0(z, (Pair) obj);
                break;
        }
    }
}
