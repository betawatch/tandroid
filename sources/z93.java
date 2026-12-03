// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class z93 extends tlb implements zu4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z93(Object obj, wy2 wy2Var, byte b) {
        super(2, wy2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                z93 z93Var = new z93((na3) obj2, wy2Var, (byte) 0);
                z93Var.c = obj;
                return z93Var;
            default:
                z93 z93Var2 = new z93((File) obj2, wy2Var, (byte) 1);
                z93Var2.c = obj;
                return z93Var2;
        }
    }

    @Override // zu4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ffc ffcVar = ffc.a;
        switch (b) {
            case 0:
                return ((z93) create((fp4) obj, (wy2) obj2)).invokeSuspend(ffcVar);
            default:
                return ((z93) create((au8) obj, (wy2) obj2)).invokeSuspend(ffcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (a3f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof mk4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        fp4 fp4Var;
        Object obj2;
        au8 au8Var;
        di5 di5Var;
        byte b = 2;
        byte b2 = 0;
        wy2 wy2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                ffc ffcVar = ffc.a;
                na3 na3Var = (na3) this.e;
                sz2 sz2Var = sz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    j4f.b(obj);
                    fp4 fp4Var2 = (fp4) this.c;
                    this.c = fp4Var2;
                    this.b = (byte) 1;
                    Object c = j1e.c(na3Var.c.c(), new da3(na3Var, wy2Var, b3), this);
                    if (c != sz2Var) {
                        fp4Var = fp4Var2;
                        obj = c;
                    }
                    return sz2Var;
                }
                if (b4 == 1) {
                    fp4 fp4Var3 = (fp4) this.c;
                    j4f.b(obj);
                    fp4Var = fp4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            j4f.b(obj);
                            return ffcVar;
                        }
                        jnb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (j83) this.d;
                    fp4Var = (fp4) this.c;
                    j4f.b(obj);
                    jp4 jp4Var = new jp4(new rfd(new dm4(new sp4(new dm4(new t93(na3Var, wy2Var, b2), (b6b) na3Var.h.b, b3), new u93(2, null, (byte) 0), b2), new v93(obj2, wy2Var, b2), b)), new w93(na3Var, (wy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(fp4Var instanceof exb)) {
                        throw ((exb) fp4Var).a;
                    }
                    Object k = jp4Var.k(fp4Var, this);
                    if (k != sz2Var) {
                        k = ffcVar;
                        break;
                    }
                }
                obj2 = (z5b) obj;
                if (obj2 instanceof j83) {
                    j83 j83Var = (j83) obj2;
                    Object obj3 = j83Var.b;
                    this.c = fp4Var;
                    this.d = j83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof nec) {
                        jnb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ia9)) {
                        break;
                    } else {
                        throw ((ia9) obj2).b;
                    }
                }
                jp4 jp4Var2 = new jp4(new rfd(new dm4(new sp4(new dm4(new t93(na3Var, wy2Var, b2), (b6b) na3Var.h.b, b3), new u93(2, null, (byte) 0), b2), new v93(obj2, wy2Var, b2), b)), new w93(na3Var, (wy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(fp4Var instanceof exb)) {
                }
                break;
            default:
                sz2 sz2Var2 = sz2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    j4f.b(obj);
                    au8Var = (au8) this.c;
                    File file = (File) this.e;
                    dn7 dn7Var = new dn7(file, au8Var, (byte) 0);
                    Object obj4 = en7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (en7.b) {
                        LinkedHashMap linkedHashMap = en7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new en7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        en7 en7Var = (en7) obj5;
                        en7Var.a.add(dn7Var);
                        if (en7Var.a.size() == 1) {
                            en7Var.startWatching();
                        }
                    }
                    di5 di5Var2 = new di5(path, dn7Var, (byte) 1);
                    ffc ffcVar2 = ffc.a;
                    this.c = au8Var;
                    this.d = di5Var2;
                    this.b = (byte) 1;
                    if (au8Var.e.a(this, ffcVar2) != sz2Var2) {
                        di5Var = di5Var2;
                    }
                    return sz2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        j4f.b(obj);
                        return ffc.a;
                    }
                    jnb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                di5Var = (di5) this.d;
                au8Var = (au8) this.c;
                j4f.b(obj);
                sf4 sf4Var = new sf4(di5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
