// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class va3 extends spb implements ew4 {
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

    @Override // ew4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fjc fjcVar = fjc.a;
        switch (b) {
            case 0:
                return ((va3) create((iq4) obj, (qz2) obj2)).invokeSuspend(fjcVar);
            default:
                return ((va3) create((kx8) obj, (qz2) obj2)).invokeSuspend(fjcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (o7f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0163, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof ql4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0167  */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        iq4 iq4Var;
        Object obj2;
        kx8 kx8Var;
        rk5 rk5Var;
        qz2 qz2Var = null;
        byte b = 0;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                fjc fjcVar = fjc.a;
                jb3 jb3Var = (jb3) this.e;
                m03 m03Var = m03.a;
                byte b3 = this.b;
                if (b3 == 0) {
                    q8f.b(obj);
                    iq4 iq4Var2 = (iq4) this.c;
                    this.c = iq4Var2;
                    this.b = (byte) 1;
                    Object c = i5e.c(jb3Var.c.c(), new za3(jb3Var, qz2Var, b2), this);
                    if (c != m03Var) {
                        iq4Var = iq4Var2;
                        obj = c;
                    }
                    return m03Var;
                }
                if (b3 == 1) {
                    iq4 iq4Var3 = (iq4) this.c;
                    q8f.b(obj);
                    iq4Var = iq4Var3;
                } else {
                    if (b3 != 2) {
                        if (b3 == 3) {
                            q8f.b(obj);
                            return fjcVar;
                        }
                        irb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (f93) this.d;
                    iq4Var = (iq4) this.c;
                    q8f.b(obj);
                    byte b4 = 29;
                    mq4 mq4Var = new mq4(new vv9(new oq4(new r37(new oq4(new pa3(jb3Var, qz2Var, b), (dab) jb3Var.h.a, z3 ? 1 : 0), new qa3(2, null, (byte) 0), z2 ? 1 : 0, b4), new ra3(obj2, qz2Var, z ? 1 : 0), b2), b4), new sa3(jb3Var, (qz2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(iq4Var instanceof i1c)) {
                        throw ((i1c) iq4Var).a;
                    }
                    Object g = mq4Var.g(iq4Var, this);
                    if (g != m03Var) {
                        g = fjcVar;
                        break;
                    }
                }
                obj2 = (bab) obj;
                if (obj2 instanceof f93) {
                    f93 f93Var = (f93) obj2;
                    Object obj3 = f93Var.b;
                    this.c = iq4Var;
                    this.d = f93Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof lic) {
                        irb.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof yd9)) {
                        break;
                    } else {
                        throw ((yd9) obj2).b;
                    }
                }
                byte b42 = 29;
                mq4 mq4Var2 = new mq4(new vv9(new oq4(new r37(new oq4(new pa3(jb3Var, qz2Var, b), (dab) jb3Var.h.a, z3 ? 1 : 0), new qa3(2, null, (byte) 0), z2 ? 1 : 0, b42), new ra3(obj2, qz2Var, z ? 1 : 0), b2), b42), new sa3(jb3Var, (qz2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(iq4Var instanceof i1c)) {
                }
                break;
            default:
                m03 m03Var2 = m03.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    q8f.b(obj);
                    kx8Var = (kx8) this.c;
                    File file = (File) this.e;
                    lp7 lp7Var = new lp7(file, kx8Var, (byte) 0);
                    Object obj4 = mp7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (mp7.b) {
                        LinkedHashMap linkedHashMap = mp7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        Object obj6 = obj5;
                        if (obj5 == null) {
                            mp7 mp7Var = new mp7(path);
                            linkedHashMap.put(path, mp7Var);
                            obj6 = mp7Var;
                        }
                        mp7 mp7Var2 = (mp7) obj6;
                        mp7Var2.a.add(lp7Var);
                        if (mp7Var2.a.size() == 1) {
                            mp7Var2.startWatching();
                        }
                    }
                    rk5 rk5Var2 = new rk5(path, lp7Var, (byte) 1);
                    fjc fjcVar2 = fjc.a;
                    this.c = kx8Var;
                    this.d = rk5Var2;
                    this.b = (byte) 1;
                    if (kx8Var.e.a(this, fjcVar2) != m03Var2) {
                        rk5Var = rk5Var2;
                    }
                    return m03Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        q8f.b(obj);
                        return fjc.a;
                    }
                    irb.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rk5Var = (rk5) this.d;
                kx8Var = (kx8) this.c;
                q8f.b(obj);
                yg4 yg4Var = new yg4(rk5Var, b2);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
