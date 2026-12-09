// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class wha extends lob implements tv4 {
    public aw5 a;
    public yha b;
    public vha c;
    public sl4 d;
    public sha e;
    public bja f;
    public byte h;
    public final /* synthetic */ yha n;
    public final /* synthetic */ sha r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wha(yha yhaVar, sha shaVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.n = yhaVar;
        this.r = shaVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new wha(this.n, this.r, gz2Var);
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        return ((wha) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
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
        Object z;
        aw5 aw5Var;
        vha vhaVar;
        sl4 sl4Var;
        bja bjaVar;
        Object b;
        sha shaVar;
        a13 a13Var;
        String str;
        b93 b93Var;
        a13 a13Var2;
        byte b2 = this.h;
        yha yhaVar = this.n;
        c03 c03Var = c03.a;
        if (b2 == 0) {
            f7f.b(obj);
            this.h = (byte) 1;
            int i = yha.g;
            a = yhaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    f7f.b(obj);
                    z = obj;
                    aw5Var = (aw5) z;
                    vhaVar = vha.a;
                    sl4Var = yhaVar.a;
                    bjaVar = yhaVar.c;
                    wm4 wm4Var = wm4.a;
                    this.a = aw5Var;
                    this.b = yhaVar;
                    this.c = vhaVar;
                    this.d = sl4Var;
                    sha shaVar2 = this.r;
                    this.e = shaVar2;
                    this.f = bjaVar;
                    this.h = (byte) 3;
                    b = wm4Var.b(this);
                    if (b != c03Var) {
                        shaVar = shaVar2;
                        Map map = (Map) b;
                        String str2 = aw5Var.a;
                        String str3 = aw5Var.b;
                        vhaVar.getClass();
                        sl4Var.getClass();
                        shaVar.getClass();
                        bjaVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = shaVar.a;
                        String str5 = shaVar.b;
                        int i2 = shaVar.c;
                        long j = shaVar.d;
                        a13Var = (a13) map.get(iia.b);
                        b93 b93Var2 = b93.d;
                        b93 b93Var3 = b93.c;
                        b93 b93Var4 = b93.b;
                        if (a13Var != null) {
                        }
                        a13Var2 = (a13) map.get(iia.a);
                        if (a13Var2 != null) {
                        }
                        uha uhaVar = new uha(new aia(str4, str5, i2, j, new c93(b93Var, b93Var2, bjaVar.a()), str2, str), vha.a(sl4Var));
                        int i3 = yha.g;
                        yhaVar.getClass();
                        yhaVar.d.a(uhaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return whc.a;
                    }
                    return c03Var;
                }
                if (b2 != 3) {
                    bqb.d("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bja bjaVar2 = this.f;
                shaVar = this.e;
                sl4Var = this.d;
                vhaVar = this.c;
                yhaVar = this.b;
                aw5 aw5Var2 = this.a;
                f7f.b(obj);
                bjaVar = bjaVar2;
                aw5Var = aw5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = aw5Var.a;
                String str32 = aw5Var.b;
                vhaVar.getClass();
                sl4Var.getClass();
                shaVar.getClass();
                bjaVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = shaVar.a;
                String str52 = shaVar.b;
                int i22 = shaVar.c;
                long j2 = shaVar.d;
                a13Var = (a13) map2.get(iia.b);
                b93 b93Var22 = b93.d;
                b93 b93Var32 = b93.c;
                b93 b93Var42 = b93.b;
                if (a13Var != null) {
                    str = str32;
                    b93Var = b93Var42;
                } else {
                    str = str32;
                    b93Var = a13Var.a.a() ? b93Var32 : b93Var22;
                }
                a13Var2 = (a13) map2.get(iia.a);
                if (a13Var2 != null) {
                    b93Var22 = b93Var42;
                } else if (a13Var2.a.a()) {
                    b93Var22 = b93Var32;
                }
                uha uhaVar2 = new uha(new aia(str42, str52, i22, j2, new c93(b93Var, b93Var22, bjaVar.a()), str22, str), vha.a(sl4Var));
                int i32 = yha.g;
                yhaVar.getClass();
                try {
                    yhaVar.d.a(uhaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return whc.a;
            }
            f7f.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            bm4 bm4Var = yhaVar.b;
            this.h = (byte) 2;
            z = aw5.c.z(bm4Var, this);
        }
        return whc.a;
    }
}
