// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class yia extends spb implements ew4 {
    public uw5 a;
    public aja b;
    public xia c;
    public gm4 d;
    public uia e;
    public eka f;
    public byte h;
    public final /* synthetic */ aja n;
    public final /* synthetic */ uia r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yia(aja ajaVar, uia uiaVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.n = ajaVar;
        this.r = uiaVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new yia(this.n, this.r, qz2Var);
    }

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        return ((yia) create((l03) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0059, code lost:
    
        if (r1 != r6) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0045, code lost:
    
        if (r1 != r6) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00b3  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object B;
        uw5 uw5Var;
        xia xiaVar;
        gm4 gm4Var;
        eka ekaVar;
        Object b;
        uia uiaVar;
        k13 k13Var;
        String str;
        n93 n93Var;
        k13 k13Var2;
        byte b2 = this.h;
        aja ajaVar = this.n;
        m03 m03Var = m03.a;
        if (b2 == 0) {
            q8f.b(obj);
            this.h = (byte) 1;
            int i = aja.g;
            a = ajaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    q8f.b(obj);
                    B = obj;
                    uw5Var = (uw5) B;
                    xiaVar = xia.a;
                    gm4Var = ajaVar.a;
                    ekaVar = ajaVar.c;
                    jn4 jn4Var = jn4.a;
                    this.a = uw5Var;
                    this.b = ajaVar;
                    this.c = xiaVar;
                    this.d = gm4Var;
                    uia uiaVar2 = this.r;
                    this.e = uiaVar2;
                    this.f = ekaVar;
                    this.h = (byte) 3;
                    b = jn4Var.b(this);
                    if (b != m03Var) {
                        uiaVar = uiaVar2;
                        Map map = (Map) b;
                        String str2 = uw5Var.a;
                        String str3 = uw5Var.b;
                        xiaVar.getClass();
                        gm4Var.getClass();
                        uiaVar.getClass();
                        ekaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = uiaVar.a;
                        String str5 = uiaVar.b;
                        int i2 = uiaVar.c;
                        long j = uiaVar.d;
                        k13Var = (k13) map.get(lja.b);
                        n93 n93Var2 = n93.d;
                        n93 n93Var3 = n93.c;
                        n93 n93Var4 = n93.b;
                        if (k13Var != null) {
                        }
                        k13Var2 = (k13) map.get(lja.a);
                        if (k13Var2 != null) {
                        }
                        wia wiaVar = new wia(new cja(str4, str5, i2, j, new o93(n93Var, n93Var2, ekaVar.a()), str2, str), xia.a(gm4Var));
                        int i3 = aja.g;
                        ajaVar.getClass();
                        ajaVar.d.a(wiaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return fjc.a;
                    }
                    return m03Var;
                }
                if (b2 != 3) {
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eka ekaVar2 = this.f;
                uiaVar = this.e;
                gm4Var = this.d;
                xiaVar = this.c;
                ajaVar = this.b;
                uw5 uw5Var2 = this.a;
                q8f.b(obj);
                ekaVar = ekaVar2;
                uw5Var = uw5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = uw5Var.a;
                String str32 = uw5Var.b;
                xiaVar.getClass();
                gm4Var.getClass();
                uiaVar.getClass();
                ekaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = uiaVar.a;
                String str52 = uiaVar.b;
                int i22 = uiaVar.c;
                long j2 = uiaVar.d;
                k13Var = (k13) map2.get(lja.b);
                n93 n93Var22 = n93.d;
                n93 n93Var32 = n93.c;
                n93 n93Var42 = n93.b;
                if (k13Var != null) {
                    str = str32;
                    n93Var = n93Var42;
                } else {
                    str = str32;
                    n93Var = k13Var.a.a() ? n93Var32 : n93Var22;
                }
                k13Var2 = (k13) map2.get(lja.a);
                if (k13Var2 != null) {
                    n93Var22 = n93Var42;
                } else if (k13Var2.a.a()) {
                    n93Var22 = n93Var32;
                }
                wia wiaVar2 = new wia(new cja(str42, str52, i22, j2, new o93(n93Var, n93Var22, ekaVar.a()), str22, str), xia.a(gm4Var));
                int i32 = aja.g;
                ajaVar.getClass();
                try {
                    ajaVar.d.a(wiaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return fjc.a;
            }
            q8f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            pm4 pm4Var = ajaVar.b;
            this.h = (byte) 2;
            B = uw5.c.B(pm4Var, this);
        }
        return fjc.a;
    }
}
