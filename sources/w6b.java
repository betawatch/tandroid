// default package

import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class w6b implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e7b b;

    public /* synthetic */ w6b(e7b e7bVar, byte b) {
        this.a = b;
        this.b = e7bVar;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 1;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                j7b j7bVar = e7bVar.d0;
                j7bVar.l1 = (r2c) obj;
                HashSet hashSet = j7bVar.t1;
                hashSet.clear();
                if (j7bVar.D1 && j7bVar.z1) {
                    j7bVar.z1 = false;
                }
                xjf xjfVar = j7bVar.P1;
                if (xjfVar != null) {
                    xjfVar.a(j7bVar.l1);
                }
                o7b o7bVar = j7bVar.Q1;
                if (o7bVar != null) {
                    o7bVar.a(new HashSet(hashSet));
                }
                e7bVar.h(true);
                break;
            case 1:
                j7b j7bVar2 = e7bVar.d0;
                int i = j7b.W1;
                j7bVar2.C0(new h7b(5, j7bVar2.a, (ArrayList) obj), new t88(j7bVar2, b2), false);
                break;
            case 2:
                j7b j7bVar3 = e7bVar.d0;
                HashSet hashSet2 = j7bVar3.t1;
                hashSet2.add(Integer.valueOf(((h3b) obj).a));
                e7bVar.h(true);
                o7b o7bVar2 = j7bVar3.Q1;
                if (o7bVar2 != null) {
                    o7bVar2.a(new HashSet(hashSet2));
                    break;
                }
                break;
            default:
                String str = (String) obj;
                if (str != null && str.isEmpty()) {
                    str = null;
                }
                e7bVar.M = str;
                e7bVar.h(false);
                break;
        }
    }
}
