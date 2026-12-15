// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class va3 extends dqb implements hw4 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ va3(Object obj, qz2 qz2Var, byte b) {
        super(2, qz2Var);
        this.a = b;
        this.e = obj;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                va3 va3Var = new va3((jb3) obj2, qz2Var, (byte) 0);
                va3Var.c = obj;
                return va3Var;
            default:
                va3 va3Var2 = new va3((File) obj2, qz2Var, (byte) 1);
                va3Var2.c = obj;
                return va3Var2;
        }
    }

    @Override // hw4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        ojc ojcVar = ojc.a;
        switch (b) {
            case 0:
                return ((va3) create((lq4) obj, (qz2) obj2)).invokeSuspend(ojcVar);
            default:
                return ((va3) create((ox8) obj, (qz2) obj2)).invokeSuspend(ojcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (a8f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof tl4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        lq4 lq4Var;
        Object obj2;
        ox8 ox8Var;
        uk5 uk5Var;
        qz2 qz2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ojc ojcVar = ojc.a;
                jb3 jb3Var = (jb3) this.e;
                m03 m03Var = m03.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    c9f.b(obj);
                    lq4 lq4Var2 = (lq4) this.c;
                    this.c = lq4Var2;
                    this.b = (byte) 1;
                    Object c = u5e.c(jb3Var.c.c(), new za3(jb3Var, qz2Var, b2), this);
                    if (c != m03Var) {
                        lq4Var = lq4Var2;
                        obj = c;
                    }
                    return m03Var;
                }
                if (b3 == 1) {
                    lq4 lq4Var3 = (lq4) this.c;
                    c9f.b(obj);
                    lq4Var = lq4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            c9f.b(obj);
                            return ojcVar;
                        }
                        trb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (f93) this.d;
                    lq4Var = (lq4) this.c;
                    c9f.b(obj);
                    byte b4 = 29;
                    pq4 pq4Var = new pq4(new zv9(new rq4(new v37(new rq4(new pa3(jb3Var, qz2Var, b), (hab) jb3Var.h.a, z3 ? 1 : 0), new qa3(2, null, (byte) 0), z2 ? 1 : 0, b4), new ra3(obj2, qz2Var, z ? 1 : 0), b2), b4), new sa3(jb3Var, (qz2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(lq4Var instanceof r1c)) {
                        throw ((r1c) lq4Var).a;
                    }
                    Object g = pq4Var.g(lq4Var, this);
                    if (g != m03Var) {
                        g = ojcVar;
                        break;
                    }
                }
                obj2 = (fab) obj;
                if (obj2 instanceof f93) {
                    f93 f93Var = (f93) obj2;
                    Object obj3 = f93Var.b;
                    this.c = lq4Var;
                    this.d = f93Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof uic) {
                        trb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ce9)) {
                        break;
                    } else {
                        throw ((ce9) obj2).b;
                    }
                }
                byte b42 = 29;
                pq4 pq4Var2 = new pq4(new zv9(new rq4(new v37(new rq4(new pa3(jb3Var, qz2Var, b), (hab) jb3Var.h.a, z3 ? 1 : 0), new qa3(2, null, (byte) 0), z2 ? 1 : 0, b42), new ra3(obj2, qz2Var, z ? 1 : 0), b2), b42), new sa3(jb3Var, (qz2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(lq4Var instanceof r1c)) {
                }
                break;
            default:
                m03 m03Var2 = m03.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    c9f.b(obj);
                    ox8Var = (ox8) this.c;
                    File file = (File) this.e;
                    pp7 pp7Var = new pp7(file, ox8Var, (byte) 0);
                    Object obj4 = qp7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (qp7.b) {
                        LinkedHashMap linkedHashMap = qp7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            qp7 qp7Var = new qp7(path);
                            linkedHashMap.put(path, qp7Var);
                            obj6 = qp7Var;
                        }
                        qp7 qp7Var2 = (qp7) obj6;
                        qp7Var2.a.add(pp7Var);
                        if (qp7Var2.a.size() == 1) {
                            qp7Var2.startWatching();
                        }
                    }
                    uk5 uk5Var2 = new uk5(path, pp7Var, (byte) 1);
                    ojc ojcVar2 = ojc.a;
                    this.c = ox8Var;
                    this.d = uk5Var2;
                    this.b = (byte) 1;
                    if (ox8Var.e.a(this, ojcVar2) != m03Var2) {
                        uk5Var = uk5Var2;
                    }
                    return m03Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        c9f.b(obj);
                        return ojc.a;
                    }
                    trb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                uk5Var = (uk5) this.d;
                ox8Var = (ox8) this.c;
                c9f.b(obj);
                bh4 bh4Var = new bh4(uk5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
