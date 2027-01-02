// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w73 implements w63 {
    public final zd4 a;
    public final dk8 b;
    public final cx2 c;
    public final vm7 d;
    public int f;
    public bpa g;
    public final f8a i;
    public final neb j;
    public final neb k;
    public final f8a l;
    public final zk7 e = new zk7();
    public final pk6 h = new pk6((byte) 27);

    public w73(zd4 zd4Var, List list, dk8 dk8Var, cx2 cx2Var) {
        this.a = zd4Var;
        this.b = dk8Var;
        this.c = cx2Var;
        iw2 iw2Var = null;
        byte b = 0;
        this.d = new vm7(new i73(this, iw2Var, b), (byte) 19);
        f8a f8aVar = new f8a();
        f8aVar.d = this;
        f8aVar.a = new zk7();
        f8aVar.b = yoh.a();
        f8aVar.c = dl2.k(list);
        this.i = f8aVar;
        byte b2 = 1;
        this.j = new neb(new b73(this, b2));
        this.k = new neb(new b73(this, b));
        t73 t73Var = new t73(this, b);
        zi1 zi1Var = new zi1(this, iw2Var, (byte) 5);
        f8a f8aVar2 = new f8a();
        f8aVar2.a = cx2Var;
        f8aVar2.b = zi1Var;
        f8aVar2.c = zlh.a(ConnectionsManager.DEFAULT_DATACENTER_ID, null, 6);
        f8aVar2.d = new mm9((byte) 7);
        vw5 vw5Var = (vw5) cx2Var.c().get(qh7.c);
        if (vw5Var != null) {
            vw5Var.invokeOnCompletion(new zj7(t73Var, f8aVar2, b2));
        }
        this.l = f8aVar2;
    }

    @Override // w63
    public final Object a(bt4 bt4Var, jw2 jw2Var) {
        mhf mhfVar = (mhf) jw2Var.getContext().get(kci.e);
        if (mhfVar != null) {
            mhfVar.a(this);
        }
        return v4h.c(new mhf(mhfVar, this), new yi1(this, bt4Var, null, (byte) 1), jw2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(jw2 jw2Var) {
        j73 j73Var;
        int i;
        zk7 zk7Var;
        int i2;
        try {
            if (jw2Var instanceof j73) {
                j73Var = (j73) jw2Var;
                int i3 = j73Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    j73Var.e = i3 - TLObject.FLAG_31;
                    Object obj = j73Var.c;
                    i = j73Var.e;
                    if (i != 0) {
                        d8i.b(obj);
                        j73Var.a = this;
                        zk7Var = this.e;
                        j73Var.b = zk7Var;
                        j73Var.e = 1;
                        Object d = zk7Var.d(j73Var);
                        dx2 dx2Var = dx2.a;
                        if (d == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zk7 zk7Var2 = j73Var.b;
                        w73 w73Var = j73Var.a;
                        d8i.b(obj);
                        zk7Var = zk7Var2;
                        this = w73Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        bpa bpaVar = this.g;
                        if (bpaVar != null) {
                            bpaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    zk7Var.f(null);
                    return egf.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            zk7Var.f(null);
            return egf.a;
        } catch (Throwable th) {
            zk7Var.f(null);
            throw th;
        }
        j73Var = new j73(this, jw2Var);
        Object obj2 = j73Var.c;
        i = j73Var.e;
        if (i != 0) {
        }
    }

    public final ft5 c() {
        return (ft5) this.k.getValue();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(8:49|(1:(1:(2:53|54))(3:55|56|57))|58|59|18|(1:20)(1:24)|21|22)(5:9|10|11|(2:13|14)(3:27|(1:29)|(2:31|(1:33)(2:38|39))(2:40|(2:42|43)(2:44|45)))|26)|35|36))|63|6|7|(0)(0)|35|36|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006f, code lost:
    
        if (r9 == r6) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00a8, code lost:
    
        r8 = r11;
        r11 = r9;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        if (r1 != r6) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a5, code lost:
    
        if (r9 != r6) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ae, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ac, code lost:
    
        r10 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0024 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004b  */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v10, types: [gp2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [te9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [w73] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [w73] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [gp2, jx5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [fp2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(k47 k47Var, jw2 jw2Var) {
        k73 k73Var;
        int i;
        Throwable th;
        Throwable a;
        gp2 gp2Var;
        ?? r9;
        Object c;
        gp2 gp2Var2;
        if (jw2Var instanceof k73) {
            k73Var = (k73) jw2Var;
            int i2 = k73Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                k73Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = k73Var.d;
                i = k73Var.f;
                dx2 dx2Var = dx2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                gp2 gp2Var3 = k73Var.c;
                                w73 w73Var = k73Var.b;
                                k47 k47Var2 = (k47) k73Var.a;
                                d8i.b(r11);
                                gp2Var = gp2Var3;
                                r9 = w73Var;
                                k47Var = k47Var2;
                            } else if (i != 3) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (fp2) k73Var.a;
                        d8i.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new te9(th);
                        a = ue9.a(r11);
                        ?? r92 = (gp2) this;
                        if (a == null) {
                        }
                        return egf.a;
                    }
                    a = ue9.a(r11);
                    ?? r922 = (gp2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return egf.a;
                }
                d8i.b(r11);
                r11 = k47Var.b;
                try {
                    jya r = this.h.r();
                    if (r instanceof s53) {
                        bt4 bt4Var = k47Var.a;
                        uw2 uw2Var = k47Var.d;
                        k73Var.a = r11;
                        k73Var.f = 1;
                        c = c().c(new s73((w73) this, uw2Var, bt4Var, (iw2) null), k73Var);
                        gp2Var2 = r11;
                    } else {
                        if (!(r instanceof d69 ? true : r instanceof lff)) {
                            if (r instanceof hi4) {
                                throw ((hi4) r).b;
                            }
                            throw new kp2();
                        }
                        if (r != k47Var.c) {
                            r.getClass();
                            throw ((d69) r).b;
                        }
                        k73Var.a = k47Var;
                        k73Var.b = this;
                        k73Var.c = r11;
                        k73Var.f = 2;
                        Object f = f(k73Var);
                        this = this;
                        gp2Var = r11;
                    }
                    return dx2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new te9(th);
                    a = ue9.a(r11);
                    ?? r9222 = (gp2) this;
                    if (a == null) {
                    }
                    return egf.a;
                }
                bt4 bt4Var2 = k47Var.a;
                uw2 uw2Var2 = k47Var.d;
                k73Var.a = gp2Var;
                k73Var.b = null;
                k73Var.c = null;
                k73Var.f = 3;
                c = r9.c().c(new s73((w73) r9, uw2Var2, bt4Var2, (iw2) null), k73Var);
                gp2Var2 = gp2Var;
            }
        }
        k73Var = new k73(this, jw2Var);
        ?? r112 = k73Var.d;
        i = k73Var.f;
        dx2 dx2Var2 = dx2.a;
        if (i == 0) {
        }
        bt4 bt4Var22 = k47Var.a;
        uw2 uw2Var22 = k47Var.d;
        k73Var.a = gp2Var;
        k73Var.b = null;
        k73Var.c = null;
        k73Var.f = 3;
        c = r9.c().c(new s73((w73) r9, uw2Var22, bt4Var22, (iw2) null), k73Var);
        gp2Var2 = gp2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jw2 jw2Var) {
        l73 l73Var;
        int i;
        zk7 zk7Var;
        int i2;
        try {
            if (jw2Var instanceof l73) {
                l73Var = (l73) jw2Var;
                int i3 = l73Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    l73Var.e = i3 - TLObject.FLAG_31;
                    Object obj = l73Var.c;
                    i = l73Var.e;
                    iw2 iw2Var = null;
                    if (i != 0) {
                        d8i.b(obj);
                        l73Var.a = this;
                        zk7Var = this.e;
                        l73Var.b = zk7Var;
                        l73Var.e = 1;
                        Object d = zk7Var.d(l73Var);
                        dx2 dx2Var = dx2.a;
                        if (d == dx2Var) {
                            return dx2Var;
                        }
                    } else {
                        if (i != 1) {
                            fce.b("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        zk7 zk7Var2 = l73Var.b;
                        w73 w73Var = l73Var.a;
                        d8i.b(obj);
                        zk7Var = zk7Var2;
                        this = w73Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = v4h.b(this.c, new m73(this, iw2Var, (byte) 0));
                    }
                    zk7Var.f(null);
                    return egf.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            zk7Var.f(null);
            return egf.a;
        } catch (Throwable th) {
            zk7Var.f(null);
            throw th;
        }
        l73Var = new l73(this, jw2Var);
        Object obj2 = l73Var.c;
        i = l73Var.e;
        iw2 iw2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.s0(r0) != r4) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004c, code lost:
    
        if (r7 != r4) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(jw2 jw2Var) {
        n73 n73Var;
        int i;
        int intValue;
        w73 w73Var;
        int i2;
        Throwable th;
        try {
            if (jw2Var instanceof n73) {
                n73Var = (n73) jw2Var;
                int i3 = n73Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    n73Var.e = i3 - TLObject.FLAG_31;
                    Object obj = n73Var.c;
                    i = n73Var.e;
                    dx2 dx2Var = dx2.a;
                    if (i != 0) {
                        d8i.b(obj);
                        ft5 c = c();
                        n73Var.a = this;
                        n73Var.e = 1;
                        obj = c.b(n73Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                fce.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = n73Var.b;
                            w73Var = n73Var.a;
                            try {
                                d8i.b(obj);
                                return egf.a;
                            } catch (Throwable th2) {
                                th = th2;
                                w73Var.h.D(new d69(i2, th));
                                throw th;
                            }
                        }
                        this = n73Var.a;
                        d8i.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    f8a f8aVar = this.i;
                    n73Var.a = this;
                    n73Var.b = intValue;
                    n73Var.e = 2;
                }
            }
            f8a f8aVar2 = this.i;
            n73Var.a = this;
            n73Var.b = intValue;
            n73Var.e = 2;
        } catch (Throwable th3) {
            w73Var = this;
            i2 = intValue;
            th = th3;
            w73Var.h.D(new d69(i2, th));
            throw th;
        }
        n73Var = new n73(this, jw2Var);
        Object obj2 = n73Var.c;
        i = n73Var.e;
        dx2 dx2Var2 = dx2.a;
        if (i != 0) {
        }
        intValue = ((Number) obj2).intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(boolean z, iw2 iw2Var) {
        o73 o73Var;
        int i;
        dx2 dx2Var;
        w73 w73Var;
        jya jyaVar;
        boolean z2;
        w73 w73Var2;
        e18 e18Var;
        if (iw2Var instanceof o73) {
            o73Var = (o73) iw2Var;
            int i2 = o73Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                o73Var.f = i2 - TLObject.FLAG_31;
                Object obj = o73Var.d;
                i = o73Var.f;
                iw2 iw2Var2 = null;
                dx2Var = dx2.a;
                if (i != 0) {
                    d8i.b(obj);
                    jya r = this.h.r();
                    if (r instanceof lff) {
                        fce.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    ft5 c = c();
                    o73Var.a = this;
                    o73Var.b = r;
                    o73Var.c = z;
                    o73Var.f = 1;
                    Object b = c.b(o73Var);
                    if (b != dx2Var) {
                        w73Var = this;
                        jyaVar = r;
                        obj = b;
                    }
                    return dx2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        w73Var2 = o73Var.a;
                        d8i.b(obj);
                        e18Var = (e18) obj;
                        jya jyaVar2 = (jya) e18Var.a;
                        if (((Boolean) e18Var.b).booleanValue()) {
                        }
                        return jyaVar2;
                    }
                    if (i != 3) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w73Var2 = o73Var.a;
                    d8i.b(obj);
                    e18Var = (e18) obj;
                    jya jyaVar22 = (jya) e18Var.a;
                    if (((Boolean) e18Var.b).booleanValue()) {
                        w73Var2.h.D(jyaVar22);
                    }
                    return jyaVar22;
                }
                z = o73Var.c;
                jyaVar = o73Var.b;
                w73Var = o73Var.a;
                d8i.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = jyaVar instanceof s53;
                int i3 = !z2 ? jyaVar.a : -1;
                if (!z2 && intValue == i3) {
                    return jyaVar;
                }
                if (z) {
                    ft5 c2 = w73Var.c();
                    q73 q73Var = new q73(w73Var, i3, iw2Var2, (byte) 0);
                    o73Var.a = w73Var;
                    o73Var.b = null;
                    o73Var.f = 3;
                    obj = c2.e(q73Var, o73Var);
                    if (obj != dx2Var) {
                        w73Var2 = w73Var;
                        e18Var = (e18) obj;
                        jya jyaVar222 = (jya) e18Var.a;
                        if (((Boolean) e18Var.b).booleanValue()) {
                        }
                        return jyaVar222;
                    }
                } else {
                    ft5 c3 = w73Var.c();
                    p73 p73Var = new p73(w73Var, null);
                    o73Var.a = w73Var;
                    o73Var.b = null;
                    o73Var.f = 2;
                    obj = c3.c(p73Var, o73Var);
                    if (obj != dx2Var) {
                        w73Var2 = w73Var;
                        e18Var = (e18) obj;
                        jya jyaVar2222 = (jya) e18Var.a;
                        if (((Boolean) e18Var.b).booleanValue()) {
                        }
                        return jyaVar2222;
                    }
                }
                return dx2Var;
            }
        }
        o73Var = new o73(this, iw2Var);
        Object obj2 = o73Var.d;
        i = o73Var.f;
        iw2 iw2Var22 = null;
        dx2Var = dx2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = jyaVar instanceof s53;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return dx2Var;
    }

    @Override // w63
    public final zm4 getData() {
        return this.d;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|8))|70|6|7|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fb, code lost:
    
        if (r12 != r5) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x009e, code lost:
    
        if (r12 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00df, code lost:
    
        if (r12 != r5) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0100, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #1 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #1 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, jw2 jw2Var) {
        r73 r73Var;
        int i;
        j99 j99Var;
        hx2 hx2Var;
        w73 w73Var;
        boolean z2;
        j99 j99Var2;
        hx2 hx2Var2;
        Object c;
        h99 h99Var;
        j99 j99Var3;
        w73 w73Var2;
        int i2;
        Object obj;
        if (jw2Var instanceof r73) {
            r73Var = (r73) jw2Var;
            int i3 = r73Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                r73Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = r73Var.h;
                i = r73Var.r;
                byte b = 1;
                iw2 iw2Var = null;
                dx2 dx2Var = dx2.a;
                switch (i) {
                    case 0:
                        d8i.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            ft5 c2 = c();
                            r73Var.a = this;
                            r73Var.e = z;
                            r73Var.r = 3;
                            obj2 = c2.b(r73Var);
                            break;
                        } else {
                            r73Var.a = this;
                            r73Var.e = z;
                            r73Var.r = 1;
                            obj2 = ((ce4) this.j.getValue()).a(new f73(i4, iw2Var), r73Var);
                            break;
                        }
                        return dx2Var;
                    case 1:
                        z = r73Var.e;
                        this = (w73) r73Var.a;
                        d8i.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        ft5 c3 = this.c();
                        r73Var.a = this;
                        r73Var.b = obj2;
                        r73Var.e = z;
                        r73Var.f = hashCode;
                        r73Var.r = 2;
                        Object b2 = c3.b(r73Var);
                        if (b2 != dx2Var) {
                            w73Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new s53(i2, ((Number) obj2).intValue(), obj);
                        }
                        return dx2Var;
                    case 2:
                        i2 = r73Var.f;
                        z = r73Var.e;
                        obj = r73Var.b;
                        w73Var2 = (w73) r73Var.a;
                        try {
                            d8i.b(obj2);
                            return new s53(i2, ((Number) obj2).intValue(), obj);
                        } catch (hx2 e) {
                            e = e;
                            this = w73Var2;
                            j99Var = new j99();
                            dk8 dk8Var = this.b;
                            r73Var.a = this;
                            r73Var.b = e;
                            r73Var.c = j99Var;
                            r73Var.d = j99Var;
                            r73Var.e = z;
                            r73Var.r = 5;
                            Object invoke = ((ns4) dk8Var.b).invoke(e);
                            if (invoke != dx2Var) {
                                hx2Var = e;
                                obj2 = invoke;
                                w73Var = this;
                                z2 = z;
                                j99Var2 = j99Var;
                                j99Var2.a = obj2;
                                h99 h99Var2 = new h99();
                                try {
                                    s73 s73Var = new s73(j99Var, w73Var, h99Var2, (iw2) null);
                                    r73Var.a = hx2Var;
                                    r73Var.b = j99Var;
                                    r73Var.c = h99Var2;
                                    r73Var.d = null;
                                    r73Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != dx2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    hx2Var2 = hx2Var;
                                    ewh.a(hx2Var2, th);
                                    throw hx2Var2;
                                }
                            }
                            return dx2Var;
                        }
                    case 3:
                        z = r73Var.e;
                        this = (w73) r73Var.a;
                        d8i.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        ft5 c4 = this.c();
                        q73 q73Var = new q73(this, intValue, iw2Var, b);
                        r73Var.a = this;
                        r73Var.e = z;
                        r73Var.r = 4;
                        obj2 = c4.e(q73Var, r73Var);
                        break;
                    case 4:
                        boolean z3 = r73Var.e;
                        d8i.b(obj2);
                        return (s53) obj2;
                    case 5:
                        z2 = r73Var.e;
                        j99Var2 = r73Var.d;
                        j99Var = (j99) r73Var.c;
                        hx2Var = (hx2) r73Var.b;
                        w73Var = (w73) r73Var.a;
                        d8i.b(obj2);
                        j99Var2.a = obj2;
                        h99 h99Var22 = new h99();
                        s73 s73Var2 = new s73(j99Var, w73Var, h99Var22, (iw2) null);
                        r73Var.a = hx2Var;
                        r73Var.b = j99Var;
                        r73Var.c = h99Var22;
                        r73Var.d = null;
                        r73Var.r = 6;
                        if (z2) {
                            c = w73Var.c().c(new f63(s73Var2, iw2Var, b), r73Var);
                        } else {
                            w73Var.getClass();
                            c = s73Var2.invoke(r73Var);
                        }
                        if (c != dx2Var) {
                            h99Var = h99Var22;
                            j99Var3 = j99Var;
                            Object obj3 = j99Var3.a;
                            return new s53(obj3 != null ? obj3.hashCode() : 0, h99Var.a, obj3);
                        }
                        return dx2Var;
                    case 6:
                        h99Var = (h99) r73Var.c;
                        j99Var3 = (j99) r73Var.b;
                        hx2Var2 = (hx2) r73Var.a;
                        try {
                            d8i.b(obj2);
                            Object obj32 = j99Var3.a;
                            return new s53(obj32 != null ? obj32.hashCode() : 0, h99Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            ewh.a(hx2Var2, th);
                            throw hx2Var2;
                        }
                    default:
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        r73Var = new r73(this, jw2Var);
        Object obj22 = r73Var.h;
        i = r73Var.r;
        byte b3 = 1;
        iw2 iw2Var2 = null;
        dx2 dx2Var2 = dx2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, jw2 jw2Var) {
        u73 u73Var;
        int i;
        h99 h99Var;
        if (jw2Var instanceof u73) {
            u73Var = (u73) jw2Var;
            int i2 = u73Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                u73Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = u73Var.b;
                i = u73Var.d;
                if (i != 0) {
                    d8i.b(obj2);
                    h99 h99Var2 = new h99();
                    ce4 ce4Var = (ce4) this.j.getValue();
                    v73 v73Var = new v73(h99Var2, this, obj, z, null);
                    u73Var.a = h99Var2;
                    u73Var.d = 1;
                    Object b = ce4Var.b(v73Var, u73Var);
                    dx2 dx2Var = dx2.a;
                    if (b == dx2Var) {
                        return dx2Var;
                    }
                    h99Var = h99Var2;
                } else {
                    if (i != 1) {
                        fce.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    h99Var = u73Var.a;
                    d8i.b(obj2);
                }
                return new Integer(h99Var.a);
            }
        }
        u73Var = new u73(this, jw2Var);
        Object obj22 = u73Var.b;
        i = u73Var.d;
        if (i != 0) {
        }
        return new Integer(h99Var.a);
    }
}
