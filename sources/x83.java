// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x83 implements x73 {
    public final xd4 a;
    public final r29 b;
    public final dy2 c;
    public final t29 d;
    public int f;
    public gta g;
    public final hba i;
    public final jjb j;
    public final jjb k;
    public final i1d l;
    public final hl7 e = new hl7();
    public final wj6 h = new wj6((byte) 24);

    public x83(xd4 xd4Var, List list, r29 r29Var, dy2 dy2Var) {
        this.a = xd4Var;
        this.b = r29Var;
        this.c = dy2Var;
        ix2 ix2Var = null;
        byte b = 0;
        this.d = new t29(new j83(this, ix2Var, b), (byte) 6);
        hba hbaVar = new hba();
        hbaVar.d = this;
        hbaVar.a = new hl7();
        hbaVar.b = uzd.a();
        hbaVar.c = bm2.k(list);
        this.i = hbaVar;
        this.j = new jjb(new c83(this, (byte) 1));
        this.k = new jjb(new c83(this, b));
        this.l = new i1d(dy2Var, new u83(this, b), new ki1(this, ix2Var, (byte) 5));
    }

    @Override // x73
    public final Object a(ft4 ft4Var, jx2 jx2Var) {
        edc edcVar = (edc) jx2Var.getContext().get(zh7.d);
        if (edcVar != null) {
            edcVar.a(this);
        }
        return cxd.c(new edc(edcVar, this), new ji1(this, ft4Var, null, (byte) 1), jx2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(jx2 jx2Var) {
        k83 k83Var;
        int i;
        hl7 hl7Var;
        int i2;
        try {
            if (jx2Var instanceof k83) {
                k83Var = (k83) jx2Var;
                int i3 = k83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    k83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = k83Var.c;
                    i = k83Var.e;
                    if (i != 0) {
                        k0f.b(obj);
                        k83Var.a = this;
                        hl7Var = this.e;
                        k83Var.b = hl7Var;
                        k83Var.e = 1;
                        Object d = hl7Var.d(k83Var);
                        ey2 ey2Var = ey2.a;
                        if (d == ey2Var) {
                            return ey2Var;
                        }
                    } else {
                        if (i != 1) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hl7 hl7Var2 = k83Var.b;
                        x83 x83Var = k83Var.a;
                        k0f.b(obj);
                        hl7Var = hl7Var2;
                        this = x83Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        gta gtaVar = this.g;
                        if (gtaVar != null) {
                            gtaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    hl7Var.f(null);
                    return xbc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            hl7Var.f(null);
            return xbc.a;
        } catch (Throwable th) {
            hl7Var.f(null);
            throw th;
        }
        k83Var = new k83(this, jx2Var);
        Object obj2 = k83Var.c;
        i = k83Var.e;
        if (i != 0) {
        }
    }

    public final ns5 c() {
        return (ns5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [eq2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [qg9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [x83] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [x83] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [eq2, tw5] */
    /* JADX WARN: Type inference failed for: r9v8, types: [dq2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(o47 o47Var, jx2 jx2Var) {
        l83 l83Var;
        int i;
        Throwable th;
        Throwable a;
        eq2 eq2Var;
        ?? r9;
        Object c;
        eq2 eq2Var2;
        if (jx2Var instanceof l83) {
            l83Var = (l83) jx2Var;
            int i2 = l83Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                l83Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = l83Var.d;
                i = l83Var.f;
                ey2 ey2Var = ey2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                eq2 eq2Var3 = l83Var.c;
                                x83 x83Var = l83Var.b;
                                o47 o47Var2 = (o47) l83Var.a;
                                k0f.b(r11);
                                eq2Var = eq2Var3;
                                r9 = x83Var;
                                o47Var = o47Var2;
                            } else if (i != 3) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (dq2) l83Var.a;
                        k0f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new qg9(th);
                        a = rg9.a(r11);
                        ?? r92 = (eq2) this;
                        if (a == null) {
                        }
                        return xbc.a;
                    }
                    a = rg9.a(r11);
                    ?? r922 = (eq2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return xbc.a;
                }
                k0f.b(r11);
                r11 = o47Var.b;
                try {
                    w2b r = this.h.r();
                    if (r instanceof t63) {
                        ft4 ft4Var = o47Var.a;
                        vx2 vx2Var = o47Var.d;
                        l83Var.a = r11;
                        l83Var.f = 1;
                        c = c().c(new t83((x83) this, vx2Var, ft4Var, (ix2) null), l83Var);
                        eq2Var2 = r11;
                    } else {
                        if (!(r instanceof i79 ? true : r instanceof fbc)) {
                            if (r instanceof pi4) {
                                throw ((pi4) r).b;
                            }
                            throw new iq2();
                        }
                        if (r != o47Var.c) {
                            r.getClass();
                            throw ((i79) r).b;
                        }
                        l83Var.a = o47Var;
                        l83Var.b = this;
                        l83Var.c = r11;
                        l83Var.f = 2;
                        Object f = f(l83Var);
                        this = this;
                        eq2Var = r11;
                    }
                    return ey2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new qg9(th);
                    a = rg9.a(r11);
                    ?? r9222 = (eq2) this;
                    if (a == null) {
                    }
                    return xbc.a;
                }
                ft4 ft4Var2 = o47Var.a;
                vx2 vx2Var2 = o47Var.d;
                l83Var.a = eq2Var;
                l83Var.b = null;
                l83Var.c = null;
                l83Var.f = 3;
                c = r9.c().c(new t83((x83) r9, vx2Var2, ft4Var2, (ix2) null), l83Var);
                eq2Var2 = eq2Var;
            }
        }
        l83Var = new l83(this, jx2Var);
        ?? r112 = l83Var.d;
        i = l83Var.f;
        ey2 ey2Var2 = ey2.a;
        if (i == 0) {
        }
        ft4 ft4Var22 = o47Var.a;
        vx2 vx2Var22 = o47Var.d;
        l83Var.a = eq2Var;
        l83Var.b = null;
        l83Var.c = null;
        l83Var.f = 3;
        c = r9.c().c(new t83((x83) r9, vx2Var22, ft4Var22, (ix2) null), l83Var);
        eq2Var2 = eq2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jx2 jx2Var) {
        m83 m83Var;
        int i;
        hl7 hl7Var;
        int i2;
        try {
            if (jx2Var instanceof m83) {
                m83Var = (m83) jx2Var;
                int i3 = m83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    m83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = m83Var.c;
                    i = m83Var.e;
                    ix2 ix2Var = null;
                    if (i != 0) {
                        k0f.b(obj);
                        m83Var.a = this;
                        hl7Var = this.e;
                        m83Var.b = hl7Var;
                        m83Var.e = 1;
                        Object d = hl7Var.d(m83Var);
                        ey2 ey2Var = ey2.a;
                        if (d == ey2Var) {
                            return ey2Var;
                        }
                    } else {
                        if (i != 1) {
                            wtb.i("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hl7 hl7Var2 = m83Var.b;
                        x83 x83Var = m83Var.a;
                        k0f.b(obj);
                        hl7Var = hl7Var2;
                        this = x83Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = cxd.b(this.c, new n83(this, ix2Var, (byte) 0));
                    }
                    hl7Var.f(null);
                    return xbc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            hl7Var.f(null);
            return xbc.a;
        } catch (Throwable th) {
            hl7Var.f(null);
            throw th;
        }
        m83Var = new m83(this, jx2Var);
        Object obj2 = m83Var.c;
        i = m83Var.e;
        ix2 ix2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.F(r0) != r4) goto L26;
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
    public final Object f(jx2 jx2Var) {
        o83 o83Var;
        int i;
        int intValue;
        x83 x83Var;
        int i2;
        Throwable th;
        try {
            if (jx2Var instanceof o83) {
                o83Var = (o83) jx2Var;
                int i3 = o83Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    o83Var.e = i3 - TLObject.FLAG_31;
                    Object obj = o83Var.c;
                    i = o83Var.e;
                    ey2 ey2Var = ey2.a;
                    if (i != 0) {
                        k0f.b(obj);
                        ns5 c = c();
                        o83Var.a = this;
                        o83Var.e = 1;
                        obj = c.b(o83Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                wtb.i("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = o83Var.b;
                            x83Var = o83Var.a;
                            try {
                                k0f.b(obj);
                                return xbc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                x83Var.h.H(new i79(i2, th));
                                throw th;
                            }
                        }
                        this = o83Var.a;
                        k0f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    hba hbaVar = this.i;
                    o83Var.a = this;
                    o83Var.b = intValue;
                    o83Var.e = 2;
                }
            }
            hba hbaVar2 = this.i;
            o83Var.a = this;
            o83Var.b = intValue;
            o83Var.e = 2;
        } catch (Throwable th3) {
            x83Var = this;
            i2 = intValue;
            th = th3;
            x83Var.h.H(new i79(i2, th));
            throw th;
        }
        o83Var = new o83(this, jx2Var);
        Object obj2 = o83Var.c;
        i = o83Var.e;
        ey2 ey2Var2 = ey2.a;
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
    public final Object g(boolean z, ix2 ix2Var) {
        p83 p83Var;
        int i;
        ey2 ey2Var;
        x83 x83Var;
        w2b w2bVar;
        boolean z2;
        x83 x83Var2;
        oz7 oz7Var;
        if (ix2Var instanceof p83) {
            p83Var = (p83) ix2Var;
            int i2 = p83Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                p83Var.f = i2 - TLObject.FLAG_31;
                Object obj = p83Var.d;
                i = p83Var.f;
                ix2 ix2Var2 = null;
                ey2Var = ey2.a;
                if (i != 0) {
                    k0f.b(obj);
                    w2b r = this.h.r();
                    if (r instanceof fbc) {
                        wtb.i("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    ns5 c = c();
                    p83Var.a = this;
                    p83Var.b = r;
                    p83Var.c = z;
                    p83Var.f = 1;
                    Object b = c.b(p83Var);
                    if (b != ey2Var) {
                        x83Var = this;
                        w2bVar = r;
                        obj = b;
                    }
                    return ey2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        x83Var2 = p83Var.a;
                        k0f.b(obj);
                        oz7Var = (oz7) obj;
                        w2b w2bVar2 = (w2b) oz7Var.a;
                        if (((Boolean) oz7Var.b).booleanValue()) {
                        }
                        return w2bVar2;
                    }
                    if (i != 3) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    x83Var2 = p83Var.a;
                    k0f.b(obj);
                    oz7Var = (oz7) obj;
                    w2b w2bVar22 = (w2b) oz7Var.a;
                    if (((Boolean) oz7Var.b).booleanValue()) {
                        x83Var2.h.H(w2bVar22);
                    }
                    return w2bVar22;
                }
                z = p83Var.c;
                w2bVar = p83Var.b;
                x83Var = p83Var.a;
                k0f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = w2bVar instanceof t63;
                int i3 = !z2 ? w2bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return w2bVar;
                }
                if (z) {
                    ns5 c2 = x83Var.c();
                    r83 r83Var = new r83(x83Var, i3, ix2Var2, (byte) 0);
                    p83Var.a = x83Var;
                    p83Var.b = null;
                    p83Var.f = 3;
                    obj = c2.e(r83Var, p83Var);
                    if (obj != ey2Var) {
                        x83Var2 = x83Var;
                        oz7Var = (oz7) obj;
                        w2b w2bVar222 = (w2b) oz7Var.a;
                        if (((Boolean) oz7Var.b).booleanValue()) {
                        }
                        return w2bVar222;
                    }
                } else {
                    ns5 c3 = x83Var.c();
                    q83 q83Var = new q83(x83Var, null);
                    p83Var.a = x83Var;
                    p83Var.b = null;
                    p83Var.f = 2;
                    obj = c3.c(q83Var, p83Var);
                    if (obj != ey2Var) {
                        x83Var2 = x83Var;
                        oz7Var = (oz7) obj;
                        w2b w2bVar2222 = (w2b) oz7Var.a;
                        if (((Boolean) oz7Var.b).booleanValue()) {
                        }
                        return w2bVar2222;
                    }
                }
                return ey2Var;
            }
        }
        p83Var = new p83(this, ix2Var);
        Object obj2 = p83Var.d;
        i = p83Var.f;
        ix2 ix2Var22 = null;
        ey2Var = ey2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = w2bVar instanceof t63;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return ey2Var;
    }

    @Override // x73
    public final jn4 getData() {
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
    public final Object h(boolean z, jx2 jx2Var) {
        s83 s83Var;
        int i;
        xa9 xa9Var;
        iy2 iy2Var;
        x83 x83Var;
        boolean z2;
        xa9 xa9Var2;
        iy2 iy2Var2;
        Object c;
        va9 va9Var;
        xa9 xa9Var3;
        x83 x83Var2;
        int i2;
        Object obj;
        if (jx2Var instanceof s83) {
            s83Var = (s83) jx2Var;
            int i3 = s83Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                s83Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = s83Var.h;
                i = s83Var.r;
                byte b = 1;
                ix2 ix2Var = null;
                ey2 ey2Var = ey2.a;
                switch (i) {
                    case 0:
                        k0f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            ns5 c2 = c();
                            s83Var.a = this;
                            s83Var.e = z;
                            s83Var.r = 3;
                            obj2 = c2.b(s83Var);
                            break;
                        } else {
                            s83Var.a = this;
                            s83Var.e = z;
                            s83Var.r = 1;
                            obj2 = ((ae4) this.j.getValue()).a(new g83(i4, ix2Var), s83Var);
                            break;
                        }
                        return ey2Var;
                    case 1:
                        z = s83Var.e;
                        this = (x83) s83Var.a;
                        k0f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        ns5 c3 = this.c();
                        s83Var.a = this;
                        s83Var.b = obj2;
                        s83Var.e = z;
                        s83Var.f = hashCode;
                        s83Var.r = 2;
                        Object b2 = c3.b(s83Var);
                        if (b2 != ey2Var) {
                            x83Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new t63(i2, ((Number) obj2).intValue(), obj);
                        }
                        return ey2Var;
                    case 2:
                        i2 = s83Var.f;
                        z = s83Var.e;
                        obj = s83Var.b;
                        x83Var2 = (x83) s83Var.a;
                        try {
                            k0f.b(obj2);
                            return new t63(i2, ((Number) obj2).intValue(), obj);
                        } catch (iy2 e) {
                            e = e;
                            this = x83Var2;
                            xa9Var = new xa9();
                            r29 r29Var = this.b;
                            s83Var.a = this;
                            s83Var.b = e;
                            s83Var.c = xa9Var;
                            s83Var.d = xa9Var;
                            s83Var.e = z;
                            s83Var.r = 5;
                            Object invoke = ((rs4) r29Var.b).invoke(e);
                            if (invoke != ey2Var) {
                                iy2Var = e;
                                obj2 = invoke;
                                x83Var = this;
                                z2 = z;
                                xa9Var2 = xa9Var;
                                xa9Var2.a = obj2;
                                va9 va9Var2 = new va9();
                                try {
                                    t83 t83Var = new t83(xa9Var, x83Var, va9Var2, (ix2) null);
                                    s83Var.a = iy2Var;
                                    s83Var.b = xa9Var;
                                    s83Var.c = va9Var2;
                                    s83Var.d = null;
                                    s83Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != ey2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    iy2Var2 = iy2Var;
                                    hne.a(iy2Var2, th);
                                    throw iy2Var2;
                                }
                            }
                            return ey2Var;
                        }
                    case 3:
                        z = s83Var.e;
                        this = (x83) s83Var.a;
                        k0f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        ns5 c4 = this.c();
                        r83 r83Var = new r83(this, intValue, ix2Var, b);
                        s83Var.a = this;
                        s83Var.e = z;
                        s83Var.r = 4;
                        obj2 = c4.e(r83Var, s83Var);
                        break;
                    case 4:
                        boolean z3 = s83Var.e;
                        k0f.b(obj2);
                        return (t63) obj2;
                    case 5:
                        z2 = s83Var.e;
                        xa9Var2 = s83Var.d;
                        xa9Var = (xa9) s83Var.c;
                        iy2Var = (iy2) s83Var.b;
                        x83Var = (x83) s83Var.a;
                        k0f.b(obj2);
                        xa9Var2.a = obj2;
                        va9 va9Var22 = new va9();
                        t83 t83Var2 = new t83(xa9Var, x83Var, va9Var22, (ix2) null);
                        s83Var.a = iy2Var;
                        s83Var.b = xa9Var;
                        s83Var.c = va9Var22;
                        s83Var.d = null;
                        s83Var.r = 6;
                        if (z2) {
                            c = x83Var.c().c(new g73(t83Var2, ix2Var, b), s83Var);
                        } else {
                            x83Var.getClass();
                            c = t83Var2.invoke(s83Var);
                        }
                        if (c != ey2Var) {
                            va9Var = va9Var22;
                            xa9Var3 = xa9Var;
                            Object obj3 = xa9Var3.a;
                            return new t63(obj3 != null ? obj3.hashCode() : 0, va9Var.a, obj3);
                        }
                        return ey2Var;
                    case 6:
                        va9Var = (va9) s83Var.c;
                        xa9Var3 = (xa9) s83Var.b;
                        iy2Var2 = (iy2) s83Var.a;
                        try {
                            k0f.b(obj2);
                            Object obj32 = xa9Var3.a;
                            return new t63(obj32 != null ? obj32.hashCode() : 0, va9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            hne.a(iy2Var2, th);
                            throw iy2Var2;
                        }
                    default:
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        s83Var = new s83(this, jx2Var);
        Object obj22 = s83Var.h;
        i = s83Var.r;
        byte b3 = 1;
        ix2 ix2Var2 = null;
        ey2 ey2Var2 = ey2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, jx2 jx2Var) {
        v83 v83Var;
        int i;
        va9 va9Var;
        if (jx2Var instanceof v83) {
            v83Var = (v83) jx2Var;
            int i2 = v83Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                v83Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = v83Var.b;
                i = v83Var.d;
                if (i != 0) {
                    k0f.b(obj2);
                    va9 va9Var2 = new va9();
                    ae4 ae4Var = (ae4) this.j.getValue();
                    w83 w83Var = new w83(va9Var2, this, obj, z, null);
                    v83Var.a = va9Var2;
                    v83Var.d = 1;
                    Object b = ae4Var.b(w83Var, v83Var);
                    ey2 ey2Var = ey2.a;
                    if (b == ey2Var) {
                        return ey2Var;
                    }
                    va9Var = va9Var2;
                } else {
                    if (i != 1) {
                        wtb.i("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    va9Var = v83Var.a;
                    k0f.b(obj2);
                }
                return new Integer(va9Var.a);
            }
        }
        v83Var = new v83(this, jx2Var);
        Object obj22 = v83Var.b;
        i = v83Var.d;
        if (i != 0) {
        }
        return new Integer(va9Var.a);
    }
}
