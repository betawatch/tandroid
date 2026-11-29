// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class w93 implements w83 {
    public final ee4 a;
    public final ha9 b;
    public final az2 c;
    public final e29 d;
    public int f;
    public pta g;
    public final nba i;
    public final tjb j;
    public final tjb k;
    public final t1d l;
    public final cm7 e = new cm7();
    public final rk6 h = new rk6((byte) 23);

    public w93(ee4 ee4Var, List list, ha9 ha9Var, az2 az2Var) {
        this.a = ee4Var;
        this.b = ha9Var;
        this.c = az2Var;
        fy2 fy2Var = null;
        byte b = 0;
        this.d = new e29(new i93(this, fy2Var, b), (byte) 7);
        nba nbaVar = new nba();
        nbaVar.d = this;
        nbaVar.a = new cm7();
        nbaVar.b = z0e.a();
        nbaVar.c = zm2.k(list);
        this.i = nbaVar;
        this.j = new tjb(new b93(this, (byte) 1));
        this.k = new tjb(new b93(this, b));
        this.l = new t1d(az2Var, new t93(this, b), new ij1(this, fy2Var, (byte) 5));
    }

    @Override // w83
    public final Object a(kt4 kt4Var, gy2 gy2Var) {
        pdc pdcVar = (pdc) gy2Var.getContext().get(vi7.d);
        if (pdcVar != null) {
            pdcVar.a(this);
        }
        return vxd.c(new pdc(pdcVar, this), new hj1(this, kt4Var, null, (byte) 1), gy2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(gy2 gy2Var) {
        j93 j93Var;
        int i;
        cm7 cm7Var;
        int i2;
        try {
            if (gy2Var instanceof j93) {
                j93Var = (j93) gy2Var;
                int i3 = j93Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    j93Var.e = i3 - TLObject.FLAG_31;
                    Object obj = j93Var.c;
                    i = j93Var.e;
                    if (i != 0) {
                        w0f.b(obj);
                        j93Var.a = this;
                        cm7Var = this.e;
                        j93Var.b = cm7Var;
                        j93Var.e = 1;
                        Object d = cm7Var.d(j93Var);
                        bz2 bz2Var = bz2.a;
                        if (d == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cm7 cm7Var2 = j93Var.b;
                        w93 w93Var = j93Var.a;
                        w0f.b(obj);
                        cm7Var = cm7Var2;
                        this = w93Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        pta ptaVar = this.g;
                        if (ptaVar != null) {
                            ptaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    cm7Var.f(null);
                    return icc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            cm7Var.f(null);
            return icc.a;
        } catch (Throwable th) {
            cm7Var.f(null);
            throw th;
        }
        j93Var = new j93(this, gy2Var);
        Object obj2 = j93Var.c;
        i = j93Var.e;
        if (i != 0) {
        }
    }

    public final it5 c() {
        return (it5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [br2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [ah9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [w93] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [w93] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [br2, ox5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [ar2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(i57 i57Var, gy2 gy2Var) {
        k93 k93Var;
        int i;
        Throwable th;
        Throwable a;
        br2 br2Var;
        ?? r9;
        Object c;
        br2 br2Var2;
        if (gy2Var instanceof k93) {
            k93Var = (k93) gy2Var;
            int i2 = k93Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                k93Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = k93Var.d;
                i = k93Var.f;
                bz2 bz2Var = bz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                br2 br2Var3 = k93Var.c;
                                w93 w93Var = k93Var.b;
                                i57 i57Var2 = (i57) k93Var.a;
                                w0f.b(r11);
                                br2Var = br2Var3;
                                r9 = w93Var;
                                i57Var = i57Var2;
                            } else if (i != 3) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (ar2) k93Var.a;
                        w0f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new ah9(th);
                        a = bh9.a(r11);
                        ?? r92 = (br2) this;
                        if (a == null) {
                        }
                        return icc.a;
                    }
                    a = bh9.a(r11);
                    ?? r922 = (br2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return icc.a;
                }
                w0f.b(r11);
                r11 = i57Var.b;
                try {
                    c3b p = this.h.p();
                    if (p instanceof s73) {
                        kt4 kt4Var = i57Var.a;
                        sy2 sy2Var = i57Var.d;
                        k93Var.a = r11;
                        k93Var.f = 1;
                        c = c().c(new s93((w93) this, sy2Var, kt4Var, (fy2) null), k93Var);
                        br2Var2 = r11;
                    } else {
                        if (!(p instanceof p79 ? true : p instanceof qbc)) {
                            if (p instanceof yi4) {
                                throw ((yi4) p).b;
                            }
                            throw new fr2();
                        }
                        if (p != i57Var.c) {
                            p.getClass();
                            throw ((p79) p).b;
                        }
                        k93Var.a = i57Var;
                        k93Var.b = this;
                        k93Var.c = r11;
                        k93Var.f = 2;
                        Object f = f(k93Var);
                        this = this;
                        br2Var = r11;
                    }
                    return bz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new ah9(th);
                    a = bh9.a(r11);
                    ?? r9222 = (br2) this;
                    if (a == null) {
                    }
                    return icc.a;
                }
                kt4 kt4Var2 = i57Var.a;
                sy2 sy2Var2 = i57Var.d;
                k93Var.a = br2Var;
                k93Var.b = null;
                k93Var.c = null;
                k93Var.f = 3;
                c = r9.c().c(new s93((w93) r9, sy2Var2, kt4Var2, (fy2) null), k93Var);
                br2Var2 = br2Var;
            }
        }
        k93Var = new k93(this, gy2Var);
        ?? r112 = k93Var.d;
        i = k93Var.f;
        bz2 bz2Var2 = bz2.a;
        if (i == 0) {
        }
        kt4 kt4Var22 = i57Var.a;
        sy2 sy2Var22 = i57Var.d;
        k93Var.a = br2Var;
        k93Var.b = null;
        k93Var.c = null;
        k93Var.f = 3;
        c = r9.c().c(new s93((w93) r9, sy2Var22, kt4Var22, (fy2) null), k93Var);
        br2Var2 = br2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(gy2 gy2Var) {
        l93 l93Var;
        int i;
        cm7 cm7Var;
        int i2;
        try {
            if (gy2Var instanceof l93) {
                l93Var = (l93) gy2Var;
                int i3 = l93Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    l93Var.e = i3 - TLObject.FLAG_31;
                    Object obj = l93Var.c;
                    i = l93Var.e;
                    fy2 fy2Var = null;
                    if (i != 0) {
                        w0f.b(obj);
                        l93Var.a = this;
                        cm7Var = this.e;
                        l93Var.b = cm7Var;
                        l93Var.e = 1;
                        Object d = cm7Var.d(l93Var);
                        bz2 bz2Var = bz2.a;
                        if (d == bz2Var) {
                            return bz2Var;
                        }
                    } else {
                        if (i != 1) {
                            okb.g("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        cm7 cm7Var2 = l93Var.b;
                        w93 w93Var = l93Var.a;
                        w0f.b(obj);
                        cm7Var = cm7Var2;
                        this = w93Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = vxd.b(this.c, new m93(this, fy2Var, (byte) 0));
                    }
                    cm7Var.f(null);
                    return icc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            cm7Var.f(null);
            return icc.a;
        } catch (Throwable th) {
            cm7Var.f(null);
            throw th;
        }
        l93Var = new l93(this, gy2Var);
        Object obj2 = l93Var.c;
        i = l93Var.e;
        fy2 fy2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.D(r0) != r4) goto L26;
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
    public final Object f(gy2 gy2Var) {
        n93 n93Var;
        int i;
        int intValue;
        w93 w93Var;
        int i2;
        Throwable th;
        try {
            if (gy2Var instanceof n93) {
                n93Var = (n93) gy2Var;
                int i3 = n93Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    n93Var.e = i3 - TLObject.FLAG_31;
                    Object obj = n93Var.c;
                    i = n93Var.e;
                    bz2 bz2Var = bz2.a;
                    if (i != 0) {
                        w0f.b(obj);
                        it5 c = c();
                        n93Var.a = this;
                        n93Var.e = 1;
                        obj = c.b(n93Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                okb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = n93Var.b;
                            w93Var = n93Var.a;
                            try {
                                w0f.b(obj);
                                return icc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                w93Var.h.G(new p79(i2, th));
                                throw th;
                            }
                        }
                        this = n93Var.a;
                        w0f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    nba nbaVar = this.i;
                    n93Var.a = this;
                    n93Var.b = intValue;
                    n93Var.e = 2;
                }
            }
            nba nbaVar2 = this.i;
            n93Var.a = this;
            n93Var.b = intValue;
            n93Var.e = 2;
        } catch (Throwable th3) {
            w93Var = this;
            i2 = intValue;
            th = th3;
            w93Var.h.G(new p79(i2, th));
            throw th;
        }
        n93Var = new n93(this, gy2Var);
        Object obj2 = n93Var.c;
        i = n93Var.e;
        bz2 bz2Var2 = bz2.a;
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
    public final Object g(boolean z, fy2 fy2Var) {
        o93 o93Var;
        int i;
        bz2 bz2Var;
        w93 w93Var;
        c3b c3bVar;
        boolean z2;
        w93 w93Var2;
        a08 a08Var;
        if (fy2Var instanceof o93) {
            o93Var = (o93) fy2Var;
            int i2 = o93Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                o93Var.f = i2 - TLObject.FLAG_31;
                Object obj = o93Var.d;
                i = o93Var.f;
                fy2 fy2Var2 = null;
                bz2Var = bz2.a;
                if (i != 0) {
                    w0f.b(obj);
                    c3b p = this.h.p();
                    if (p instanceof qbc) {
                        okb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    it5 c = c();
                    o93Var.a = this;
                    o93Var.b = p;
                    o93Var.c = z;
                    o93Var.f = 1;
                    Object b = c.b(o93Var);
                    if (b != bz2Var) {
                        w93Var = this;
                        c3bVar = p;
                        obj = b;
                    }
                    return bz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        w93Var2 = o93Var.a;
                        w0f.b(obj);
                        a08Var = (a08) obj;
                        c3b c3bVar2 = (c3b) a08Var.a;
                        if (((Boolean) a08Var.b).booleanValue()) {
                        }
                        return c3bVar2;
                    }
                    if (i != 3) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    w93Var2 = o93Var.a;
                    w0f.b(obj);
                    a08Var = (a08) obj;
                    c3b c3bVar22 = (c3b) a08Var.a;
                    if (((Boolean) a08Var.b).booleanValue()) {
                        w93Var2.h.G(c3bVar22);
                    }
                    return c3bVar22;
                }
                z = o93Var.c;
                c3bVar = o93Var.b;
                w93Var = o93Var.a;
                w0f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = c3bVar instanceof s73;
                int i3 = !z2 ? c3bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return c3bVar;
                }
                if (z) {
                    it5 c2 = w93Var.c();
                    q93 q93Var = new q93(w93Var, i3, fy2Var2, (byte) 0);
                    o93Var.a = w93Var;
                    o93Var.b = null;
                    o93Var.f = 3;
                    obj = c2.e(q93Var, o93Var);
                    if (obj != bz2Var) {
                        w93Var2 = w93Var;
                        a08Var = (a08) obj;
                        c3b c3bVar222 = (c3b) a08Var.a;
                        if (((Boolean) a08Var.b).booleanValue()) {
                        }
                        return c3bVar222;
                    }
                } else {
                    it5 c3 = w93Var.c();
                    p93 p93Var = new p93(w93Var, null);
                    o93Var.a = w93Var;
                    o93Var.b = null;
                    o93Var.f = 2;
                    obj = c3.c(p93Var, o93Var);
                    if (obj != bz2Var) {
                        w93Var2 = w93Var;
                        a08Var = (a08) obj;
                        c3b c3bVar2222 = (c3b) a08Var.a;
                        if (((Boolean) a08Var.b).booleanValue()) {
                        }
                        return c3bVar2222;
                    }
                }
                return bz2Var;
            }
        }
        o93Var = new o93(this, fy2Var);
        Object obj2 = o93Var.d;
        i = o93Var.f;
        fy2 fy2Var22 = null;
        bz2Var = bz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = c3bVar instanceof s73;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return bz2Var;
    }

    @Override // w83
    public final pn4 getData() {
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
    /* JADX WARN: Removed duplicated region for block: B:29:0x013e A[Catch: all -> 0x016a, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0146 A[Catch: all -> 0x016a, TRY_LEAVE, TryCatch #2 {all -> 0x016a, blocks: (B:27:0x012c, B:29:0x013e, B:33:0x0146), top: B:26:0x012c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boolean z, gy2 gy2Var) {
        r93 r93Var;
        int i;
        hb9 hb9Var;
        fz2 fz2Var;
        w93 w93Var;
        boolean z2;
        hb9 hb9Var2;
        fz2 fz2Var2;
        Object c;
        fb9 fb9Var;
        hb9 hb9Var3;
        w93 w93Var2;
        int i2;
        Object obj;
        if (gy2Var instanceof r93) {
            r93Var = (r93) gy2Var;
            int i3 = r93Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                r93Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = r93Var.h;
                i = r93Var.r;
                byte b = 1;
                fy2 fy2Var = null;
                bz2 bz2Var = bz2.a;
                switch (i) {
                    case 0:
                        w0f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            it5 c2 = c();
                            r93Var.a = this;
                            r93Var.e = z;
                            r93Var.r = 3;
                            obj2 = c2.b(r93Var);
                            break;
                        } else {
                            r93Var.a = this;
                            r93Var.e = z;
                            r93Var.r = 1;
                            obj2 = ((he4) this.j.getValue()).a(new f93(i4, fy2Var), r93Var);
                            break;
                        }
                        return bz2Var;
                    case 1:
                        z = r93Var.e;
                        this = (w93) r93Var.a;
                        w0f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        it5 c3 = this.c();
                        r93Var.a = this;
                        r93Var.b = obj2;
                        r93Var.e = z;
                        r93Var.f = hashCode;
                        r93Var.r = 2;
                        Object b2 = c3.b(r93Var);
                        if (b2 != bz2Var) {
                            w93Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new s73(i2, ((Number) obj2).intValue(), obj);
                        }
                        return bz2Var;
                    case 2:
                        i2 = r93Var.f;
                        z = r93Var.e;
                        obj = r93Var.b;
                        w93Var2 = (w93) r93Var.a;
                        try {
                            w0f.b(obj2);
                            return new s73(i2, ((Number) obj2).intValue(), obj);
                        } catch (fz2 e) {
                            e = e;
                            this = w93Var2;
                            hb9Var = new hb9();
                            ha9 ha9Var = this.b;
                            r93Var.a = this;
                            r93Var.b = e;
                            r93Var.c = hb9Var;
                            r93Var.d = hb9Var;
                            r93Var.e = z;
                            r93Var.r = 5;
                            Object invoke = ((ws4) ha9Var.b).invoke(e);
                            if (invoke != bz2Var) {
                                fz2Var = e;
                                obj2 = invoke;
                                w93Var = this;
                                z2 = z;
                                hb9Var2 = hb9Var;
                                hb9Var2.a = obj2;
                                fb9 fb9Var2 = new fb9();
                                try {
                                    s93 s93Var = new s93(hb9Var, w93Var, fb9Var2, (fy2) null);
                                    r93Var.a = fz2Var;
                                    r93Var.b = hb9Var;
                                    r93Var.c = fb9Var2;
                                    r93Var.d = null;
                                    r93Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != bz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    fz2Var2 = fz2Var;
                                    une.a(fz2Var2, th);
                                    throw fz2Var2;
                                }
                            }
                            return bz2Var;
                        }
                    case 3:
                        z = r93Var.e;
                        this = (w93) r93Var.a;
                        w0f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        it5 c4 = this.c();
                        q93 q93Var = new q93(this, intValue, fy2Var, b);
                        r93Var.a = this;
                        r93Var.e = z;
                        r93Var.r = 4;
                        obj2 = c4.e(q93Var, r93Var);
                        break;
                    case 4:
                        boolean z3 = r93Var.e;
                        w0f.b(obj2);
                        return (s73) obj2;
                    case 5:
                        z2 = r93Var.e;
                        hb9Var2 = r93Var.d;
                        hb9Var = (hb9) r93Var.c;
                        fz2Var = (fz2) r93Var.b;
                        w93Var = (w93) r93Var.a;
                        w0f.b(obj2);
                        hb9Var2.a = obj2;
                        fb9 fb9Var22 = new fb9();
                        s93 s93Var2 = new s93(hb9Var, w93Var, fb9Var22, (fy2) null);
                        r93Var.a = fz2Var;
                        r93Var.b = hb9Var;
                        r93Var.c = fb9Var22;
                        r93Var.d = null;
                        r93Var.r = 6;
                        if (z2) {
                            c = w93Var.c().c(new f83(s93Var2, fy2Var, b), r93Var);
                        } else {
                            w93Var.getClass();
                            c = s93Var2.invoke(r93Var);
                        }
                        if (c != bz2Var) {
                            fb9Var = fb9Var22;
                            hb9Var3 = hb9Var;
                            Object obj3 = hb9Var3.a;
                            return new s73(obj3 != null ? obj3.hashCode() : 0, fb9Var.a, obj3);
                        }
                        return bz2Var;
                    case 6:
                        fb9Var = (fb9) r93Var.c;
                        hb9Var3 = (hb9) r93Var.b;
                        fz2Var2 = (fz2) r93Var.a;
                        try {
                            w0f.b(obj2);
                            Object obj32 = hb9Var3.a;
                            return new s73(obj32 != null ? obj32.hashCode() : 0, fb9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            une.a(fz2Var2, th);
                            throw fz2Var2;
                        }
                    default:
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        r93Var = new r93(this, gy2Var);
        Object obj22 = r93Var.h;
        i = r93Var.r;
        byte b3 = 1;
        fy2 fy2Var2 = null;
        bz2 bz2Var2 = bz2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, gy2 gy2Var) {
        u93 u93Var;
        int i;
        fb9 fb9Var;
        if (gy2Var instanceof u93) {
            u93Var = (u93) gy2Var;
            int i2 = u93Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                u93Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = u93Var.b;
                i = u93Var.d;
                if (i != 0) {
                    w0f.b(obj2);
                    fb9 fb9Var2 = new fb9();
                    he4 he4Var = (he4) this.j.getValue();
                    v93 v93Var = new v93(fb9Var2, this, obj, z, null);
                    u93Var.a = fb9Var2;
                    u93Var.d = 1;
                    Object b = he4Var.b(v93Var, u93Var);
                    bz2 bz2Var = bz2.a;
                    if (b == bz2Var) {
                        return bz2Var;
                    }
                    fb9Var = fb9Var2;
                } else {
                    if (i != 1) {
                        okb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fb9Var = u93Var.a;
                    w0f.b(obj2);
                }
                return new Integer(fb9Var.a);
            }
        }
        u93Var = new u93(this, gy2Var);
        Object obj22 = u93Var.b;
        i = u93Var.d;
        if (i != 0) {
        }
        return new Integer(fb9Var.a);
    }
}
