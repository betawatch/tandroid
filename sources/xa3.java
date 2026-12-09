// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xa3 implements x93 {
    public final mg4 a;
    public final wl8 b;
    public final b03 c;
    public final n19 d;
    public int f;
    public eza g;
    public final uga i;
    public final gpb k;
    public final uga l;
    public final xp7 e = new xp7();
    public final fid h = new fid((byte) 27);
    public final gpb j = new gpb(new ca3(this, 1));

    public xa3(mg4 mg4Var, List list, wl8 wl8Var, b03 b03Var) {
        this.a = mg4Var;
        this.b = wl8Var;
        this.c = b03Var;
        gz2 gz2Var = null;
        byte b = 0;
        this.d = new n19(new ja3(this, gz2Var, b), (byte) 8);
        this.i = new uga(this, list);
        this.k = new gpb(new ca3(this, b));
        this.l = new uga(b03Var, new ua3(this, b), new tj1(this, gz2Var, (byte) 5));
    }

    @Override // x93
    public final Object a(tv4 tv4Var, hz2 hz2Var) {
        cjc cjcVar = (cjc) hz2Var.getContext().get(um7.d);
        if (cjcVar != null) {
            cjcVar.a(this);
        }
        return x3e.c(new cjc(cjcVar, this), new sj1(this, tv4Var, null, (byte) 1), hz2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(hz2 hz2Var) {
        ka3 ka3Var;
        int i;
        xp7 xp7Var;
        int i2;
        try {
            if (hz2Var instanceof ka3) {
                ka3Var = (ka3) hz2Var;
                int i3 = ka3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ka3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ka3Var.c;
                    i = ka3Var.e;
                    if (i != 0) {
                        f7f.b(obj);
                        ka3Var.a = this;
                        xp7Var = this.e;
                        ka3Var.b = xp7Var;
                        ka3Var.e = 1;
                        Object d = xp7Var.d(ka3Var);
                        c03 c03Var = c03.a;
                        if (d == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xp7 xp7Var2 = ka3Var.b;
                        xa3 xa3Var = ka3Var.a;
                        f7f.b(obj);
                        xp7Var = xp7Var2;
                        this = xa3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        eza ezaVar = this.g;
                        if (ezaVar != null) {
                            ezaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    xp7Var.f(null);
                    return whc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            xp7Var.f(null);
            return whc.a;
        } catch (Throwable th) {
            xp7Var.f(null);
            throw th;
        }
        ka3Var = new ka3(this, hz2Var);
        Object obj2 = ka3Var.c;
        i = ka3Var.e;
        if (i != 0) {
        }
    }

    public final ax5 c() {
        return (ax5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, vr2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [cm9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [xa3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [xa3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [j16, vr2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [ur2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(d97 d97Var, hz2 hz2Var) {
        la3 la3Var;
        int i;
        Throwable th;
        Throwable a;
        vr2 vr2Var;
        ?? r9;
        Object c;
        vr2 vr2Var2;
        if (hz2Var instanceof la3) {
            la3Var = (la3) hz2Var;
            int i2 = la3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                la3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = la3Var.d;
                i = la3Var.f;
                c03 c03Var = c03.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                vr2 vr2Var3 = la3Var.c;
                                xa3 xa3Var = la3Var.b;
                                d97 d97Var2 = (d97) la3Var.a;
                                f7f.b(r11);
                                vr2Var = vr2Var3;
                                r9 = xa3Var;
                                d97Var = d97Var2;
                            } else if (i != 3) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (ur2) la3Var.a;
                        f7f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new cm9(th);
                        a = dm9.a(r11);
                        ?? r92 = (vr2) this;
                        if (a == null) {
                        }
                        return whc.a;
                    }
                    a = dm9.a(r11);
                    ?? r922 = (vr2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return whc.a;
                }
                f7f.b(r11);
                r11 = d97Var.b;
                try {
                    t8b D = this.h.D();
                    if (D instanceof t83) {
                        tv4 tv4Var = d97Var.a;
                        tz2 tz2Var = d97Var.d;
                        la3Var.a = r11;
                        la3Var.f = 1;
                        c = c().c(new ta3((xa3) this, tz2Var, tv4Var, (gz2) null), la3Var);
                        vr2Var2 = r11;
                    } else {
                        if (!(D instanceof fd9 ? true : D instanceof ehc)) {
                            if (D instanceof el4) {
                                throw ((el4) D).b;
                            }
                            throw new zr2();
                        }
                        if (D != d97Var.c) {
                            D.getClass();
                            throw ((fd9) D).b;
                        }
                        la3Var.a = d97Var;
                        la3Var.b = this;
                        la3Var.c = r11;
                        la3Var.f = 2;
                        Object f = f(la3Var);
                        this = this;
                        vr2Var = r11;
                    }
                    return c03Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new cm9(th);
                    a = dm9.a(r11);
                    ?? r9222 = (vr2) this;
                    if (a == null) {
                    }
                    return whc.a;
                }
                tv4 tv4Var2 = d97Var.a;
                tz2 tz2Var2 = d97Var.d;
                la3Var.a = vr2Var;
                la3Var.b = null;
                la3Var.c = null;
                la3Var.f = 3;
                c = r9.c().c(new ta3((xa3) r9, tz2Var2, tv4Var2, (gz2) null), la3Var);
                vr2Var2 = vr2Var;
            }
        }
        la3Var = new la3(this, hz2Var);
        ?? r112 = la3Var.d;
        i = la3Var.f;
        c03 c03Var2 = c03.a;
        if (i == 0) {
        }
        tv4 tv4Var22 = d97Var.a;
        tz2 tz2Var22 = d97Var.d;
        la3Var.a = vr2Var;
        la3Var.b = null;
        la3Var.c = null;
        la3Var.f = 3;
        c = r9.c().c(new ta3((xa3) r9, tz2Var22, tv4Var22, (gz2) null), la3Var);
        vr2Var2 = vr2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(hz2 hz2Var) {
        ma3 ma3Var;
        int i;
        xp7 xp7Var;
        int i2;
        try {
            if (hz2Var instanceof ma3) {
                ma3Var = (ma3) hz2Var;
                int i3 = ma3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ma3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ma3Var.c;
                    i = ma3Var.e;
                    gz2 gz2Var = null;
                    if (i != 0) {
                        f7f.b(obj);
                        ma3Var.a = this;
                        xp7Var = this.e;
                        ma3Var.b = xp7Var;
                        ma3Var.e = 1;
                        Object d = xp7Var.d(ma3Var);
                        c03 c03Var = c03.a;
                        if (d == c03Var) {
                            return c03Var;
                        }
                    } else {
                        if (i != 1) {
                            bqb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        xp7 xp7Var2 = ma3Var.b;
                        xa3 xa3Var = ma3Var.a;
                        f7f.b(obj);
                        xp7Var = xp7Var2;
                        this = xa3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = x3e.b(this.c, new na3(this, gz2Var, (byte) 0));
                    }
                    xp7Var.f(null);
                    return whc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            xp7Var.f(null);
            return whc.a;
        } catch (Throwable th) {
            xp7Var.f(null);
            throw th;
        }
        ma3Var = new ma3(this, hz2Var);
        Object obj2 = ma3Var.c;
        i = ma3Var.e;
        gz2 gz2Var2 = null;
        if (i != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        if (r1.Z(r0) != r4) goto L26;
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
    public final Object f(hz2 hz2Var) {
        oa3 oa3Var;
        int i;
        int intValue;
        xa3 xa3Var;
        int i2;
        Throwable th;
        try {
            if (hz2Var instanceof oa3) {
                oa3Var = (oa3) hz2Var;
                int i3 = oa3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    oa3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = oa3Var.c;
                    i = oa3Var.e;
                    c03 c03Var = c03.a;
                    if (i != 0) {
                        f7f.b(obj);
                        ax5 c = c();
                        oa3Var.a = this;
                        oa3Var.e = 1;
                        obj = c.b(oa3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                bqb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = oa3Var.b;
                            xa3Var = oa3Var.a;
                            try {
                                f7f.b(obj);
                                return whc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                xa3Var.h.G(new fd9(i2, th));
                                throw th;
                            }
                        }
                        this = oa3Var.a;
                        f7f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    uga ugaVar = this.i;
                    oa3Var.a = this;
                    oa3Var.b = intValue;
                    oa3Var.e = 2;
                }
            }
            uga ugaVar2 = this.i;
            oa3Var.a = this;
            oa3Var.b = intValue;
            oa3Var.e = 2;
        } catch (Throwable th3) {
            xa3Var = this;
            i2 = intValue;
            th = th3;
            xa3Var.h.G(new fd9(i2, th));
            throw th;
        }
        oa3Var = new oa3(this, hz2Var);
        Object obj2 = oa3Var.c;
        i = oa3Var.e;
        c03 c03Var2 = c03.a;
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
    public final Object g(boolean z, gz2 gz2Var) {
        pa3 pa3Var;
        int i;
        c03 c03Var;
        xa3 xa3Var;
        t8b t8bVar;
        boolean z2;
        xa3 xa3Var2;
        m58 m58Var;
        if (gz2Var instanceof pa3) {
            pa3Var = (pa3) gz2Var;
            int i2 = pa3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                pa3Var.f = i2 - TLObject.FLAG_31;
                Object obj = pa3Var.d;
                i = pa3Var.f;
                gz2 gz2Var2 = null;
                c03Var = c03.a;
                if (i != 0) {
                    f7f.b(obj);
                    t8b D = this.h.D();
                    if (D instanceof ehc) {
                        bqb.d("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    ax5 c = c();
                    pa3Var.a = this;
                    pa3Var.b = D;
                    pa3Var.c = z;
                    pa3Var.f = 1;
                    Object b = c.b(pa3Var);
                    if (b != c03Var) {
                        xa3Var = this;
                        t8bVar = D;
                        obj = b;
                    }
                    return c03Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        xa3Var2 = pa3Var.a;
                        f7f.b(obj);
                        m58Var = (m58) obj;
                        t8b t8bVar2 = (t8b) m58Var.a;
                        if (((Boolean) m58Var.b).booleanValue()) {
                        }
                        return t8bVar2;
                    }
                    if (i != 3) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xa3Var2 = pa3Var.a;
                    f7f.b(obj);
                    m58Var = (m58) obj;
                    t8b t8bVar22 = (t8b) m58Var.a;
                    if (((Boolean) m58Var.b).booleanValue()) {
                        xa3Var2.h.G(t8bVar22);
                    }
                    return t8bVar22;
                }
                z = pa3Var.c;
                t8bVar = pa3Var.b;
                xa3Var = pa3Var.a;
                f7f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = t8bVar instanceof t83;
                int i3 = !z2 ? t8bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return t8bVar;
                }
                if (z) {
                    ax5 c2 = xa3Var.c();
                    ra3 ra3Var = new ra3(xa3Var, i3, gz2Var2, (byte) 0);
                    pa3Var.a = xa3Var;
                    pa3Var.b = null;
                    pa3Var.f = 3;
                    obj = c2.e(ra3Var, pa3Var);
                    if (obj != c03Var) {
                        xa3Var2 = xa3Var;
                        m58Var = (m58) obj;
                        t8b t8bVar222 = (t8b) m58Var.a;
                        if (((Boolean) m58Var.b).booleanValue()) {
                        }
                        return t8bVar222;
                    }
                } else {
                    ax5 c3 = xa3Var.c();
                    qa3 qa3Var = new qa3(xa3Var, null);
                    pa3Var.a = xa3Var;
                    pa3Var.b = null;
                    pa3Var.f = 2;
                    obj = c3.c(qa3Var, pa3Var);
                    if (obj != c03Var) {
                        xa3Var2 = xa3Var;
                        m58Var = (m58) obj;
                        t8b t8bVar2222 = (t8b) m58Var.a;
                        if (((Boolean) m58Var.b).booleanValue()) {
                        }
                        return t8bVar2222;
                    }
                }
                return c03Var;
            }
        }
        pa3Var = new pa3(this, gz2Var);
        Object obj2 = pa3Var.d;
        i = pa3Var.f;
        gz2 gz2Var22 = null;
        c03Var = c03.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = t8bVar instanceof t83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return c03Var;
    }

    @Override // x93
    public final wp4 getData() {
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
    public final Object h(boolean z, hz2 hz2Var) {
        sa3 sa3Var;
        int i;
        sg9 sg9Var;
        g03 g03Var;
        xa3 xa3Var;
        boolean z2;
        sg9 sg9Var2;
        g03 g03Var2;
        Object c;
        qg9 qg9Var;
        sg9 sg9Var3;
        xa3 xa3Var2;
        int i2;
        Object obj;
        if (hz2Var instanceof sa3) {
            sa3Var = (sa3) hz2Var;
            int i3 = sa3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                sa3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = sa3Var.h;
                i = sa3Var.r;
                byte b = 1;
                gz2 gz2Var = null;
                c03 c03Var = c03.a;
                switch (i) {
                    case 0:
                        f7f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            ax5 c2 = c();
                            sa3Var.a = this;
                            sa3Var.e = z;
                            sa3Var.r = 3;
                            obj2 = c2.b(sa3Var);
                            break;
                        } else {
                            sa3Var.a = this;
                            sa3Var.e = z;
                            sa3Var.r = 1;
                            obj2 = ((pg4) this.j.getValue()).a(new ga3(i4, gz2Var), sa3Var);
                            break;
                        }
                        return c03Var;
                    case 1:
                        z = sa3Var.e;
                        this = (xa3) sa3Var.a;
                        f7f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        ax5 c3 = this.c();
                        sa3Var.a = this;
                        sa3Var.b = obj2;
                        sa3Var.e = z;
                        sa3Var.f = hashCode;
                        sa3Var.r = 2;
                        Object b2 = c3.b(sa3Var);
                        if (b2 != c03Var) {
                            xa3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new t83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return c03Var;
                    case 2:
                        i2 = sa3Var.f;
                        z = sa3Var.e;
                        obj = sa3Var.b;
                        xa3Var2 = (xa3) sa3Var.a;
                        try {
                            f7f.b(obj2);
                            return new t83(i2, ((Number) obj2).intValue(), obj);
                        } catch (g03 e) {
                            e = e;
                            this = xa3Var2;
                            sg9Var = new sg9();
                            wl8 wl8Var = this.b;
                            sa3Var.a = this;
                            sa3Var.b = e;
                            sa3Var.c = sg9Var;
                            sa3Var.d = sg9Var;
                            sa3Var.e = z;
                            sa3Var.r = 5;
                            Object invoke = ((fv4) wl8Var.b).invoke(e);
                            if (invoke != c03Var) {
                                g03Var = e;
                                obj2 = invoke;
                                xa3Var = this;
                                z2 = z;
                                sg9Var2 = sg9Var;
                                sg9Var2.a = obj2;
                                qg9 qg9Var2 = new qg9();
                                try {
                                    ta3 ta3Var = new ta3(sg9Var, xa3Var, qg9Var2, (gz2) null);
                                    sa3Var.a = g03Var;
                                    sa3Var.b = sg9Var;
                                    sa3Var.c = qg9Var2;
                                    sa3Var.d = null;
                                    sa3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != c03Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    g03Var2 = g03Var;
                                    ute.a(g03Var2, th);
                                    throw g03Var2;
                                }
                            }
                            return c03Var;
                        }
                    case 3:
                        z = sa3Var.e;
                        this = (xa3) sa3Var.a;
                        f7f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        ax5 c4 = this.c();
                        ra3 ra3Var = new ra3(this, intValue, gz2Var, b);
                        sa3Var.a = this;
                        sa3Var.e = z;
                        sa3Var.r = 4;
                        obj2 = c4.e(ra3Var, sa3Var);
                        break;
                    case 4:
                        boolean z3 = sa3Var.e;
                        f7f.b(obj2);
                        return (t83) obj2;
                    case 5:
                        z2 = sa3Var.e;
                        sg9Var2 = sa3Var.d;
                        sg9Var = (sg9) sa3Var.c;
                        g03Var = (g03) sa3Var.b;
                        xa3Var = (xa3) sa3Var.a;
                        f7f.b(obj2);
                        sg9Var2.a = obj2;
                        qg9 qg9Var22 = new qg9();
                        ta3 ta3Var2 = new ta3(sg9Var, xa3Var, qg9Var22, (gz2) null);
                        sa3Var.a = g03Var;
                        sa3Var.b = sg9Var;
                        sa3Var.c = qg9Var22;
                        sa3Var.d = null;
                        sa3Var.r = 6;
                        if (z2) {
                            c = xa3Var.c().c(new g93(ta3Var2, gz2Var, b), sa3Var);
                        } else {
                            xa3Var.getClass();
                            c = ta3Var2.invoke(sa3Var);
                        }
                        if (c != c03Var) {
                            qg9Var = qg9Var22;
                            sg9Var3 = sg9Var;
                            Object obj3 = sg9Var3.a;
                            return new t83(obj3 != null ? obj3.hashCode() : 0, qg9Var.a, obj3);
                        }
                        return c03Var;
                    case 6:
                        qg9Var = (qg9) sa3Var.c;
                        sg9Var3 = (sg9) sa3Var.b;
                        g03Var2 = (g03) sa3Var.a;
                        try {
                            f7f.b(obj2);
                            Object obj32 = sg9Var3.a;
                            return new t83(obj32 != null ? obj32.hashCode() : 0, qg9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            ute.a(g03Var2, th);
                            throw g03Var2;
                        }
                    default:
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        sa3Var = new sa3(this, hz2Var);
        Object obj22 = sa3Var.h;
        i = sa3Var.r;
        byte b3 = 1;
        gz2 gz2Var2 = null;
        c03 c03Var2 = c03.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, hz2 hz2Var) {
        va3 va3Var;
        int i;
        qg9 qg9Var;
        if (hz2Var instanceof va3) {
            va3Var = (va3) hz2Var;
            int i2 = va3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                va3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = va3Var.b;
                i = va3Var.d;
                if (i != 0) {
                    f7f.b(obj2);
                    qg9 qg9Var2 = new qg9();
                    pg4 pg4Var = (pg4) this.j.getValue();
                    wa3 wa3Var = new wa3(qg9Var2, this, obj, z, null);
                    va3Var.a = qg9Var2;
                    va3Var.d = 1;
                    Object b = pg4Var.b(wa3Var, va3Var);
                    c03 c03Var = c03.a;
                    if (b == c03Var) {
                        return c03Var;
                    }
                    qg9Var = qg9Var2;
                } else {
                    if (i != 1) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    qg9Var = va3Var.a;
                    f7f.b(obj2);
                }
                return new Integer(qg9Var.a);
            }
        }
        va3Var = new va3(this, hz2Var);
        Object obj22 = va3Var.b;
        i = va3Var.d;
        if (i != 0) {
        }
        return new Integer(qg9Var.a);
    }
}
