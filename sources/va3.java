// default package

import java.util.List;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class va3 implements v93 {
    public final lg4 a;
    public final tf8 b;
    public final yz2 c;
    public final fu8 d;
    public int f;
    public yya g;
    public final mga i;
    public final cpb k;
    public final mga l;
    public final kp7 e = new kp7();
    public final ou9 h = new ou9((byte) 29);
    public final cpb j = new cpb(new aa3(this, 1));

    public va3(lg4 lg4Var, List list, tf8 tf8Var, yz2 yz2Var) {
        this.a = lg4Var;
        this.b = tf8Var;
        this.c = yz2Var;
        dz2 dz2Var = null;
        byte b = 0;
        this.d = new fu8(new ha3(this, dz2Var, b), (byte) 10);
        this.i = new mga(this, list);
        this.k = new cpb(new aa3(this, b));
        this.l = new mga(yz2Var, new sa3(this, b), new rj1(this, dz2Var, (byte) 5));
    }

    @Override // v93
    public final Object a(rv4 rv4Var, ez2 ez2Var) {
        sic sicVar = (sic) ez2Var.getContext().get(hm7.d);
        if (sicVar != null) {
            sicVar.a(this);
        }
        return q3e.c(new sic(sicVar, this), new qj1(this, rv4Var, null, (byte) 1), ez2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x005d, TryCatch #0 {all -> 0x005d, blocks: (B:11:0x0046, B:13:0x004e, B:15:0x0052, B:16:0x0055), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ez2 ez2Var) {
        ia3 ia3Var;
        int i;
        kp7 kp7Var;
        int i2;
        try {
            if (ez2Var instanceof ia3) {
                ia3Var = (ia3) ez2Var;
                int i3 = ia3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ia3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ia3Var.c;
                    i = ia3Var.e;
                    if (i != 0) {
                        w6f.b(obj);
                        ia3Var.a = this;
                        kp7Var = this.e;
                        ia3Var.b = kp7Var;
                        ia3Var.e = 1;
                        Object d = kp7Var.d(ia3Var);
                        zz2 zz2Var = zz2.a;
                        if (d == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kp7 kp7Var2 = ia3Var.b;
                        va3 va3Var = ia3Var.a;
                        w6f.b(obj);
                        kp7Var = kp7Var2;
                        this = va3Var;
                    }
                    i2 = this.f - 1;
                    this.f = i2;
                    if (i2 == 0) {
                        yya yyaVar = this.g;
                        if (yyaVar != null) {
                            yyaVar.cancel(null);
                        }
                        this.g = null;
                    }
                    kp7Var.f(null);
                    return mhc.a;
                }
            }
            i2 = this.f - 1;
            this.f = i2;
            if (i2 == 0) {
            }
            kp7Var.f(null);
            return mhc.a;
        } catch (Throwable th) {
            kp7Var.f(null);
            throw th;
        }
        ia3Var = new ia3(this, ez2Var);
        Object obj2 = ia3Var.c;
        i = ia3Var.e;
        if (i != 0) {
        }
    }

    public final yw5 c() {
        return (yw5) this.k.getValue();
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
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object, ur2] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [ul9] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [va3] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v12, types: [va3] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [h16, ur2] */
    /* JADX WARN: Type inference failed for: r9v8, types: [tr2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(r87 r87Var, ez2 ez2Var) {
        ja3 ja3Var;
        int i;
        Throwable th;
        Throwable a;
        ur2 ur2Var;
        ?? r9;
        Object c;
        ur2 ur2Var2;
        if (ez2Var instanceof ja3) {
            ja3Var = (ja3) ez2Var;
            int i2 = ja3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ja3Var.f = i2 - TLObject.FLAG_31;
                ?? r11 = ja3Var.d;
                i = ja3Var.f;
                zz2 zz2Var = zz2.a;
                if (i == 0) {
                    try {
                        if (i != 1) {
                            if (i == 2) {
                                ur2 ur2Var3 = ja3Var.c;
                                va3 va3Var = ja3Var.b;
                                r87 r87Var2 = (r87) ja3Var.a;
                                w6f.b(r11);
                                ur2Var = ur2Var3;
                                r9 = va3Var;
                                r87Var = r87Var2;
                            } else if (i != 3) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                        }
                        this = (tr2) ja3Var.a;
                        w6f.b(r11);
                    } catch (Throwable th2) {
                        th = th2;
                        r11 = new ul9(th);
                        a = vl9.a(r11);
                        ?? r92 = (ur2) this;
                        if (a == null) {
                        }
                        return mhc.a;
                    }
                    a = vl9.a(r11);
                    ?? r922 = (ur2) this;
                    if (a == null) {
                        r922.B(r11);
                    } else {
                        r922.P(a);
                    }
                    return mhc.a;
                }
                w6f.b(r11);
                r11 = r87Var.b;
                try {
                    o8b A = this.h.A();
                    if (A instanceof r83) {
                        rv4 rv4Var = r87Var.a;
                        qz2 qz2Var = r87Var.d;
                        ja3Var.a = r11;
                        ja3Var.f = 1;
                        c = c().c(new ra3((va3) this, qz2Var, rv4Var, (dz2) null), ja3Var);
                        ur2Var2 = r11;
                    } else {
                        if (!(A instanceof wc9 ? true : A instanceof sgc)) {
                            if (A instanceof el4) {
                                throw ((el4) A).b;
                            }
                            throw new yr2();
                        }
                        if (A != r87Var.c) {
                            A.getClass();
                            throw ((wc9) A).b;
                        }
                        ja3Var.a = r87Var;
                        ja3Var.b = this;
                        ja3Var.c = r11;
                        ja3Var.f = 2;
                        Object f = f(ja3Var);
                        this = this;
                        ur2Var = r11;
                    }
                    return zz2Var;
                } catch (Throwable th3) {
                    th = th3;
                    this = r11;
                    r11 = new ul9(th);
                    a = vl9.a(r11);
                    ?? r9222 = (ur2) this;
                    if (a == null) {
                    }
                    return mhc.a;
                }
                rv4 rv4Var2 = r87Var.a;
                qz2 qz2Var2 = r87Var.d;
                ja3Var.a = ur2Var;
                ja3Var.b = null;
                ja3Var.c = null;
                ja3Var.f = 3;
                c = r9.c().c(new ra3((va3) r9, qz2Var2, rv4Var2, (dz2) null), ja3Var);
                ur2Var2 = ur2Var;
            }
        }
        ja3Var = new ja3(this, ez2Var);
        ?? r112 = ja3Var.d;
        i = ja3Var.f;
        zz2 zz2Var2 = zz2.a;
        if (i == 0) {
        }
        rv4 rv4Var22 = r87Var.a;
        qz2 qz2Var22 = r87Var.d;
        ja3Var.a = ur2Var;
        ja3Var.b = null;
        ja3Var.c = null;
        ja3Var.f = 3;
        c = r9.c().c(new ra3((va3) r9, qz2Var22, rv4Var22, (dz2) null), ja3Var);
        ur2Var2 = ur2Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004d A[Catch: all -> 0x0061, TRY_LEAVE, TryCatch #0 {all -> 0x0061, blocks: (B:11:0x0046, B:13:0x004d), top: B:10:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ez2 ez2Var) {
        ka3 ka3Var;
        int i;
        kp7 kp7Var;
        int i2;
        try {
            if (ez2Var instanceof ka3) {
                ka3Var = (ka3) ez2Var;
                int i3 = ka3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ka3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ka3Var.c;
                    i = ka3Var.e;
                    dz2 dz2Var = null;
                    if (i != 0) {
                        w6f.b(obj);
                        ka3Var.a = this;
                        kp7Var = this.e;
                        ka3Var.b = kp7Var;
                        ka3Var.e = 1;
                        Object d = kp7Var.d(ka3Var);
                        zz2 zz2Var = zz2.a;
                        if (d == zz2Var) {
                            return zz2Var;
                        }
                    } else {
                        if (i != 1) {
                            xpb.d("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        kp7 kp7Var2 = ka3Var.b;
                        va3 va3Var = ka3Var.a;
                        w6f.b(obj);
                        kp7Var = kp7Var2;
                        this = va3Var;
                    }
                    i2 = this.f + 1;
                    this.f = i2;
                    if (i2 == 1) {
                        this.g = q3e.b(this.c, new la3(this, dz2Var, (byte) 0));
                    }
                    kp7Var.f(null);
                    return mhc.a;
                }
            }
            i2 = this.f + 1;
            this.f = i2;
            if (i2 == 1) {
            }
            kp7Var.f(null);
            return mhc.a;
        } catch (Throwable th) {
            kp7Var.f(null);
            throw th;
        }
        ka3Var = new ka3(this, ez2Var);
        Object obj2 = ka3Var.c;
        i = ka3Var.e;
        dz2 dz2Var2 = null;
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
    public final Object f(ez2 ez2Var) {
        ma3 ma3Var;
        int i;
        int intValue;
        va3 va3Var;
        int i2;
        Throwable th;
        try {
            if (ez2Var instanceof ma3) {
                ma3Var = (ma3) ez2Var;
                int i3 = ma3Var.e;
                if ((i3 & TLObject.FLAG_31) != 0) {
                    ma3Var.e = i3 - TLObject.FLAG_31;
                    Object obj = ma3Var.c;
                    i = ma3Var.e;
                    zz2 zz2Var = zz2.a;
                    if (i != 0) {
                        w6f.b(obj);
                        yw5 c = c();
                        ma3Var.a = this;
                        ma3Var.e = 1;
                        obj = c.b(ma3Var);
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                xpb.d("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            i2 = ma3Var.b;
                            va3Var = ma3Var.a;
                            try {
                                w6f.b(obj);
                                return mhc.a;
                            } catch (Throwable th2) {
                                th = th2;
                                va3Var.h.I(new wc9(i2, th));
                                throw th;
                            }
                        }
                        this = ma3Var.a;
                        w6f.b(obj);
                    }
                    intValue = ((Number) obj).intValue();
                    mga mgaVar = this.i;
                    ma3Var.a = this;
                    ma3Var.b = intValue;
                    ma3Var.e = 2;
                }
            }
            mga mgaVar2 = this.i;
            ma3Var.a = this;
            ma3Var.b = intValue;
            ma3Var.e = 2;
        } catch (Throwable th3) {
            va3Var = this;
            i2 = intValue;
            th = th3;
            va3Var.h.I(new wc9(i2, th));
            throw th;
        }
        ma3Var = new ma3(this, ez2Var);
        Object obj2 = ma3Var.c;
        i = ma3Var.e;
        zz2 zz2Var2 = zz2.a;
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
    public final Object g(boolean z, dz2 dz2Var) {
        na3 na3Var;
        int i;
        zz2 zz2Var;
        va3 va3Var;
        o8b o8bVar;
        boolean z2;
        va3 va3Var2;
        b58 b58Var;
        if (dz2Var instanceof na3) {
            na3Var = (na3) dz2Var;
            int i2 = na3Var.f;
            if ((i2 & TLObject.FLAG_31) != 0) {
                na3Var.f = i2 - TLObject.FLAG_31;
                Object obj = na3Var.d;
                i = na3Var.f;
                dz2 dz2Var2 = null;
                zz2Var = zz2.a;
                if (i != 0) {
                    w6f.b(obj);
                    o8b A = this.h.A();
                    if (A instanceof sgc) {
                        xpb.d("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    yw5 c = c();
                    na3Var.a = this;
                    na3Var.b = A;
                    na3Var.c = z;
                    na3Var.f = 1;
                    Object b = c.b(na3Var);
                    if (b != zz2Var) {
                        va3Var = this;
                        o8bVar = A;
                        obj = b;
                    }
                    return zz2Var;
                }
                if (i != 1) {
                    if (i == 2) {
                        va3Var2 = na3Var.a;
                        w6f.b(obj);
                        b58Var = (b58) obj;
                        o8b o8bVar2 = (o8b) b58Var.a;
                        if (((Boolean) b58Var.b).booleanValue()) {
                        }
                        return o8bVar2;
                    }
                    if (i != 3) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    va3Var2 = na3Var.a;
                    w6f.b(obj);
                    b58Var = (b58) obj;
                    o8b o8bVar22 = (o8b) b58Var.a;
                    if (((Boolean) b58Var.b).booleanValue()) {
                        va3Var2.h.I(o8bVar22);
                    }
                    return o8bVar22;
                }
                z = na3Var.c;
                o8bVar = na3Var.b;
                va3Var = na3Var.a;
                w6f.b(obj);
                int intValue = ((Number) obj).intValue();
                z2 = o8bVar instanceof r83;
                int i3 = !z2 ? o8bVar.a : -1;
                if (!z2 && intValue == i3) {
                    return o8bVar;
                }
                if (z) {
                    yw5 c2 = va3Var.c();
                    pa3 pa3Var = new pa3(va3Var, i3, dz2Var2, (byte) 0);
                    na3Var.a = va3Var;
                    na3Var.b = null;
                    na3Var.f = 3;
                    obj = c2.e(pa3Var, na3Var);
                    if (obj != zz2Var) {
                        va3Var2 = va3Var;
                        b58Var = (b58) obj;
                        o8b o8bVar222 = (o8b) b58Var.a;
                        if (((Boolean) b58Var.b).booleanValue()) {
                        }
                        return o8bVar222;
                    }
                } else {
                    yw5 c3 = va3Var.c();
                    oa3 oa3Var = new oa3(va3Var, null);
                    na3Var.a = va3Var;
                    na3Var.b = null;
                    na3Var.f = 2;
                    obj = c3.c(oa3Var, na3Var);
                    if (obj != zz2Var) {
                        va3Var2 = va3Var;
                        b58Var = (b58) obj;
                        o8b o8bVar2222 = (o8b) b58Var.a;
                        if (((Boolean) b58Var.b).booleanValue()) {
                        }
                        return o8bVar2222;
                    }
                }
                return zz2Var;
            }
        }
        na3Var = new na3(this, dz2Var);
        Object obj2 = na3Var.d;
        i = na3Var.f;
        dz2 dz2Var22 = null;
        zz2Var = zz2.a;
        if (i != 0) {
        }
        int intValue2 = ((Number) obj2).intValue();
        z2 = o8bVar instanceof r83;
        if (!z2) {
        }
        if (!z2) {
        }
        if (z) {
        }
        return zz2Var;
    }

    @Override // v93
    public final up4 getData() {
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
    public final Object h(boolean z, ez2 ez2Var) {
        qa3 qa3Var;
        int i;
        jg9 jg9Var;
        d03 d03Var;
        va3 va3Var;
        boolean z2;
        jg9 jg9Var2;
        d03 d03Var2;
        Object c;
        hg9 hg9Var;
        jg9 jg9Var3;
        va3 va3Var2;
        int i2;
        Object obj;
        if (ez2Var instanceof qa3) {
            qa3Var = (qa3) ez2Var;
            int i3 = qa3Var.r;
            if ((i3 & TLObject.FLAG_31) != 0) {
                qa3Var.r = i3 - TLObject.FLAG_31;
                Object obj2 = qa3Var.h;
                i = qa3Var.r;
                byte b = 1;
                dz2 dz2Var = null;
                zz2 zz2Var = zz2.a;
                switch (i) {
                    case 0:
                        w6f.b(obj2);
                        int i4 = 3;
                        if (!z) {
                            yw5 c2 = c();
                            qa3Var.a = this;
                            qa3Var.e = z;
                            qa3Var.r = 3;
                            obj2 = c2.b(qa3Var);
                            break;
                        } else {
                            qa3Var.a = this;
                            qa3Var.e = z;
                            qa3Var.r = 1;
                            obj2 = ((og4) this.j.getValue()).a(new ea3(i4, dz2Var), qa3Var);
                            break;
                        }
                        return zz2Var;
                    case 1:
                        z = qa3Var.e;
                        this = (va3) qa3Var.a;
                        w6f.b(obj2);
                        int hashCode = obj2 != null ? obj2.hashCode() : 0;
                        yw5 c3 = this.c();
                        qa3Var.a = this;
                        qa3Var.b = obj2;
                        qa3Var.e = z;
                        qa3Var.f = hashCode;
                        qa3Var.r = 2;
                        Object b2 = c3.b(qa3Var);
                        if (b2 != zz2Var) {
                            va3Var2 = this;
                            i2 = hashCode;
                            obj = obj2;
                            obj2 = b2;
                            return new r83(i2, ((Number) obj2).intValue(), obj);
                        }
                        return zz2Var;
                    case 2:
                        i2 = qa3Var.f;
                        z = qa3Var.e;
                        obj = qa3Var.b;
                        va3Var2 = (va3) qa3Var.a;
                        try {
                            w6f.b(obj2);
                            return new r83(i2, ((Number) obj2).intValue(), obj);
                        } catch (d03 e) {
                            e = e;
                            this = va3Var2;
                            jg9Var = new jg9();
                            tf8 tf8Var = this.b;
                            qa3Var.a = this;
                            qa3Var.b = e;
                            qa3Var.c = jg9Var;
                            qa3Var.d = jg9Var;
                            qa3Var.e = z;
                            qa3Var.r = 5;
                            Object invoke = ((dv4) tf8Var.b).invoke(e);
                            if (invoke != zz2Var) {
                                d03Var = e;
                                obj2 = invoke;
                                va3Var = this;
                                z2 = z;
                                jg9Var2 = jg9Var;
                                jg9Var2.a = obj2;
                                hg9 hg9Var2 = new hg9();
                                try {
                                    ra3 ra3Var = new ra3(jg9Var, va3Var, hg9Var2, (dz2) null);
                                    qa3Var.a = d03Var;
                                    qa3Var.b = jg9Var;
                                    qa3Var.c = hg9Var2;
                                    qa3Var.d = null;
                                    qa3Var.r = 6;
                                    if (z2) {
                                    }
                                    if (c != zz2Var) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    d03Var2 = d03Var;
                                    mte.a(d03Var2, th);
                                    throw d03Var2;
                                }
                            }
                            return zz2Var;
                        }
                    case 3:
                        z = qa3Var.e;
                        this = (va3) qa3Var.a;
                        w6f.b(obj2);
                        int intValue = ((Number) obj2).intValue();
                        yw5 c4 = this.c();
                        pa3 pa3Var = new pa3(this, intValue, dz2Var, b);
                        qa3Var.a = this;
                        qa3Var.e = z;
                        qa3Var.r = 4;
                        obj2 = c4.e(pa3Var, qa3Var);
                        break;
                    case 4:
                        boolean z3 = qa3Var.e;
                        w6f.b(obj2);
                        return (r83) obj2;
                    case 5:
                        z2 = qa3Var.e;
                        jg9Var2 = qa3Var.d;
                        jg9Var = (jg9) qa3Var.c;
                        d03Var = (d03) qa3Var.b;
                        va3Var = (va3) qa3Var.a;
                        w6f.b(obj2);
                        jg9Var2.a = obj2;
                        hg9 hg9Var22 = new hg9();
                        ra3 ra3Var2 = new ra3(jg9Var, va3Var, hg9Var22, (dz2) null);
                        qa3Var.a = d03Var;
                        qa3Var.b = jg9Var;
                        qa3Var.c = hg9Var22;
                        qa3Var.d = null;
                        qa3Var.r = 6;
                        if (z2) {
                            c = va3Var.c().c(new e93(ra3Var2, dz2Var, b), qa3Var);
                        } else {
                            va3Var.getClass();
                            c = ra3Var2.invoke(qa3Var);
                        }
                        if (c != zz2Var) {
                            hg9Var = hg9Var22;
                            jg9Var3 = jg9Var;
                            Object obj3 = jg9Var3.a;
                            return new r83(obj3 != null ? obj3.hashCode() : 0, hg9Var.a, obj3);
                        }
                        return zz2Var;
                    case 6:
                        hg9Var = (hg9) qa3Var.c;
                        jg9Var3 = (jg9) qa3Var.b;
                        d03Var2 = (d03) qa3Var.a;
                        try {
                            w6f.b(obj2);
                            Object obj32 = jg9Var3.a;
                            return new r83(obj32 != null ? obj32.hashCode() : 0, hg9Var.a, obj32);
                        } catch (Throwable th2) {
                            th = th2;
                            mte.a(d03Var2, th);
                            throw d03Var2;
                        }
                    default:
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            }
        }
        qa3Var = new qa3(this, ez2Var);
        Object obj22 = qa3Var.h;
        i = qa3Var.r;
        byte b3 = 1;
        dz2 dz2Var2 = null;
        zz2 zz2Var2 = zz2.a;
        switch (i) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, boolean z, ez2 ez2Var) {
        ta3 ta3Var;
        int i;
        hg9 hg9Var;
        if (ez2Var instanceof ta3) {
            ta3Var = (ta3) ez2Var;
            int i2 = ta3Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                ta3Var.d = i2 - TLObject.FLAG_31;
                Object obj2 = ta3Var.b;
                i = ta3Var.d;
                if (i != 0) {
                    w6f.b(obj2);
                    hg9 hg9Var2 = new hg9();
                    og4 og4Var = (og4) this.j.getValue();
                    ua3 ua3Var = new ua3(hg9Var2, this, obj, z, null);
                    ta3Var.a = hg9Var2;
                    ta3Var.d = 1;
                    Object b = og4Var.b(ua3Var, ta3Var);
                    zz2 zz2Var = zz2.a;
                    if (b == zz2Var) {
                        return zz2Var;
                    }
                    hg9Var = hg9Var2;
                } else {
                    if (i != 1) {
                        xpb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hg9Var = ta3Var.a;
                    w6f.b(obj2);
                }
                return new Integer(hg9Var.a);
            }
        }
        ta3Var = new ta3(this, ez2Var);
        Object obj22 = ta3Var.b;
        i = ta3Var.d;
        if (i != 0) {
        }
        return new Integer(hg9Var.a);
    }
}
