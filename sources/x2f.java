// default package

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LocalTranslate.LocalTranslate;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class x2f implements nbf {
    public final /* synthetic */ x3f a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ String d;
    public final /* synthetic */ o3f e;
    public final /* synthetic */ String f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ int h;
    public final /* synthetic */ xma i;
    public final /* synthetic */ dc7 j;
    public final /* synthetic */ TLRPC.TL_textWithEntities k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ HashSet n;
    public final /* synthetic */ Runnable[] o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ String q;
    public final /* synthetic */ qz6 r;
    public final /* synthetic */ long s;

    public /* synthetic */ x2f(x3f x3fVar, boolean[] zArr, boolean z, String str, o3f o3fVar, String str2, boolean z2, int i, xma xmaVar, dc7 dc7Var, TLRPC.TL_textWithEntities tL_textWithEntities, String str3, boolean z3, HashSet hashSet, Runnable[] runnableArr, boolean z4, String str4, qz6 qz6Var, long j) {
        this.a = x3fVar;
        this.b = zArr;
        this.c = z;
        this.d = str;
        this.e = o3fVar;
        this.f = str2;
        this.g = z2;
        this.h = i;
        this.i = xmaVar;
        this.j = dc7Var;
        this.k = tL_textWithEntities;
        this.l = str3;
        this.m = z3;
        this.n = hashSet;
        this.o = runnableArr;
        this.p = z4;
        this.q = str4;
        this.r = qz6Var;
        this.s = j;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        final x3f x3fVar = this.a;
        final boolean[] zArr = this.b;
        boolean z = this.c;
        final String str = this.d;
        o3f o3fVar = this.e;
        final String str2 = this.f;
        final boolean z2 = this.g;
        int i = this.h;
        final xma xmaVar = this.i;
        final dc7 dc7Var = this.j;
        final TLRPC.TL_textWithEntities tL_textWithEntities = this.k;
        final String str3 = this.l;
        final boolean z3 = this.m;
        HashSet hashSet = this.n;
        final Runnable[] runnableArr = this.o;
        final boolean z4 = this.p;
        final String str4 = this.q;
        final qz6 qz6Var = this.r;
        long j = this.s;
        String str5 = (String) obj;
        Float f = (Float) obj2;
        if (zArr[0]) {
            return;
        }
        String i2 = LocalTranslate.i(str5);
        if (i2 != null ? i2.equals(str) || qi6.b(qi6.o(i2, str)) || o3fVar.a(i2) : !z) {
            str2 = i2;
        } else if (str2 == null || f.floatValue() >= 0.9f) {
            if (z || z2) {
                o3fVar.c.put(Integer.valueOf(i), i2);
            }
            xmaVar.run();
            return;
        }
        if (str2 == null || str2.equals(str)) {
            xmaVar.run();
            x3fVar.a(dc7Var, z2, tL_textWithEntities, -1, str3, z3, false);
        } else {
            synchronized (x3fVar) {
                hashSet.add(Integer.valueOf(i));
            }
            ex7.f(x3fVar.currentAccount).k(ex7.P1, dc7Var);
            LocalTranslate.d(str2, str, new Runnable() { // from class: f3f
                @Override // java.lang.Runnable
                public final void run() {
                    boolean[] zArr2 = zArr;
                    if (zArr2[0]) {
                        return;
                    }
                    runnableArr[0] = LocalTranslate.m(tL_textWithEntities, str2, str, false, new m3f(x3f.this, zArr2, z4, dc7Var, str4, new int[]{-1, -1}, str3, z3, xmaVar, qz6Var, z2));
                }
            }, new sh7((Object) x3fVar, (Object) zArr, (Object) xmaVar, (Object) qz6Var, j, (byte) 22));
        }
    }
}
