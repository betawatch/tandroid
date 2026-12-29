// default package

import android.util.Log;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class wja extends lqb implements lx4 {
    public gx5 a;
    public yja b;
    public vja c;
    public en4 d;
    public sja e;
    public cla f;
    public byte h;
    public final /* synthetic */ yja n;
    public final /* synthetic */ sja r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wja(yja yjaVar, sja sjaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.n = yjaVar;
        this.r = sjaVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new wja(this.n, this.r, wy2Var);
    }

    @Override // lx4
    public final Object invoke(Object obj, Object obj2) {
        return ((wja) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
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
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object a;
        Object d;
        gx5 gx5Var;
        vja vjaVar;
        en4 en4Var;
        cla claVar;
        Object b;
        sja sjaVar;
        q03 q03Var;
        String str;
        t83 t83Var;
        q03 q03Var2;
        byte b2 = this.h;
        yja yjaVar = this.n;
        sz2 sz2Var = sz2.a;
        if (b2 == 0) {
            wzh.b(obj);
            this.h = (byte) 1;
            int i = yja.g;
            a = yjaVar.a(this);
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    wzh.b(obj);
                    d = obj;
                    gx5Var = (gx5) d;
                    vjaVar = vja.a;
                    en4Var = yjaVar.a;
                    claVar = yjaVar.c;
                    ho4 ho4Var = ho4.a;
                    this.a = gx5Var;
                    this.b = yjaVar;
                    this.c = vjaVar;
                    this.d = en4Var;
                    sja sjaVar2 = this.r;
                    this.e = sjaVar2;
                    this.f = claVar;
                    this.h = (byte) 3;
                    b = ho4Var.b(this);
                    if (b != sz2Var) {
                        sjaVar = sjaVar2;
                        Map map = (Map) b;
                        String str2 = gx5Var.a;
                        String str3 = gx5Var.b;
                        vjaVar.getClass();
                        en4Var.getClass();
                        sjaVar.getClass();
                        claVar.getClass();
                        map.getClass();
                        str3.getClass();
                        String str4 = sjaVar.a;
                        String str5 = sjaVar.b;
                        int i2 = sjaVar.c;
                        long j = sjaVar.d;
                        q03Var = (q03) map.get(ika.b);
                        t83 t83Var2 = t83.d;
                        t83 t83Var3 = t83.c;
                        t83 t83Var4 = t83.b;
                        if (q03Var != null) {
                        }
                        q03Var2 = (q03) map.get(ika.a);
                        if (q03Var2 != null) {
                        }
                        uja ujaVar = new uja(new aka(str4, str5, i2, j, new u83(t83Var, t83Var2, claVar.a()), str2, str), vja.a(en4Var));
                        int i3 = yja.g;
                        yjaVar.getClass();
                        yjaVar.d.a(ujaVar);
                        Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                        return a8f.a;
                    }
                    return sz2Var;
                }
                if (b2 != 3) {
                    rfe.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                cla claVar2 = this.f;
                sjaVar = this.e;
                en4Var = this.d;
                vjaVar = this.c;
                yjaVar = this.b;
                gx5 gx5Var2 = this.a;
                wzh.b(obj);
                claVar = claVar2;
                gx5Var = gx5Var2;
                b = obj;
                Map map2 = (Map) b;
                String str22 = gx5Var.a;
                String str32 = gx5Var.b;
                vjaVar.getClass();
                en4Var.getClass();
                sjaVar.getClass();
                claVar.getClass();
                map2.getClass();
                str32.getClass();
                String str42 = sjaVar.a;
                String str52 = sjaVar.b;
                int i22 = sjaVar.c;
                long j2 = sjaVar.d;
                q03Var = (q03) map2.get(ika.b);
                t83 t83Var22 = t83.d;
                t83 t83Var32 = t83.c;
                t83 t83Var42 = t83.b;
                if (q03Var != null) {
                    str = str32;
                    t83Var = t83Var42;
                } else {
                    str = str32;
                    t83Var = q03Var.a.a() ? t83Var32 : t83Var22;
                }
                q03Var2 = (q03) map2.get(ika.a);
                if (q03Var2 != null) {
                    t83Var22 = t83Var42;
                } else if (q03Var2.a.a()) {
                    t83Var22 = t83Var32;
                }
                uja ujaVar2 = new uja(new aka(str42, str52, i22, j2, new u83(t83Var, t83Var22, claVar.a()), str22, str), vja.a(en4Var));
                int i32 = yja.g;
                yjaVar.getClass();
                try {
                    yjaVar.d.a(ujaVar2);
                    Log.d("FirebaseSessions", "Successfully logged Session Start event.");
                } catch (RuntimeException e) {
                    Log.e("FirebaseSessions", "Error logging Session Start event to DataTransport: ", e);
                }
                return a8f.a;
            }
            wzh.b(obj);
            a = obj;
        }
        if (((Boolean) a).booleanValue()) {
            nn4 nn4Var = yjaVar.b;
            this.h = (byte) 2;
            d = gx5.c.d(nn4Var, this);
        }
        return a8f.a;
    }
}
