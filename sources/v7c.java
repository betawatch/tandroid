// default package

import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7c implements hkc {
    public final /* synthetic */ f8c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Boolean d;

    public /* synthetic */ v7c(f8c f8cVar, String str, long j, Boolean bool) {
        this.a = f8cVar;
        this.b = str;
        this.c = j;
        this.d = bool;
    }

    @Override // hkc
    public final void a(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) obj;
        k6c k6cVar = (k6c) obj2;
        Integer num = (Integer) obj3;
        f8c f8cVar = this.a;
        ArrayList arrayList2 = f8cVar.N;
        f8cVar.O = 0;
        if (this.b.equals(f8cVar.M)) {
            if (this.c == f8cVar.V) {
                if (Objects.equals(this.d, f8cVar.W)) {
                    arrayList2.addAll(arrayList);
                    f8cVar.Q = k6cVar;
                    f8cVar.R = k6cVar == null || arrayList2.size() >= num.intValue();
                    f8cVar.n();
                }
            }
        }
    }
}
