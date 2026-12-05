// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class z93 extends hnb implements jv4 {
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

    @Override // og0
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

    @Override // jv4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        vgc vgcVar = vgc.a;
        switch (b) {
            case 0:
                return ((z93) create((pp4) obj, (wy2) obj2)).invokeSuspend(vgcVar);
            default:
                return ((z93) create((jv8) obj, (wy2) obj2)).invokeSuspend(vgcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (t4f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof yk4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        pp4 pp4Var;
        Object obj2;
        jv8 jv8Var;
        ni5 ni5Var;
        byte b = 2;
        byte b2 = 0;
        wy2 wy2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                vgc vgcVar = vgc.a;
                na3 na3Var = (na3) this.e;
                sz2 sz2Var = sz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    e6f.b(obj);
                    pp4 pp4Var2 = (pp4) this.c;
                    this.c = pp4Var2;
                    this.b = (byte) 1;
                    Object c = z2e.c(na3Var.c.c(), new da3(na3Var, wy2Var, b3), this);
                    if (c != sz2Var) {
                        pp4Var = pp4Var2;
                        obj = c;
                    }
                    return sz2Var;
                }
                if (b4 == 1) {
                    pp4 pp4Var3 = (pp4) this.c;
                    e6f.b(obj);
                    pp4Var = pp4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            e6f.b(obj);
                            return vgcVar;
                        }
                        xob.c("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (j83) this.d;
                    pp4Var = (pp4) this.c;
                    e6f.b(obj);
                    tp4 tp4Var = new tp4(new ghd(new nm4(new cq4(new nm4(new t93(na3Var, wy2Var, b2), (q7b) na3Var.h.b, b3), new u93(2, null, (byte) 0), b2), new v93(obj2, wy2Var, b2), b)), new w93(na3Var, (wy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(pp4Var instanceof vyb)) {
                        throw ((vyb) pp4Var).a;
                    }
                    Object k = tp4Var.k(pp4Var, this);
                    if (k != sz2Var) {
                        k = vgcVar;
                        break;
                    }
                }
                obj2 = (o7b) obj;
                if (obj2 instanceof j83) {
                    j83 j83Var = (j83) obj2;
                    Object obj3 = j83Var.b;
                    this.c = pp4Var;
                    this.d = j83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof dgc) {
                        xob.c("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof rb9)) {
                        break;
                    } else {
                        throw ((rb9) obj2).b;
                    }
                }
                tp4 tp4Var2 = new tp4(new ghd(new nm4(new cq4(new nm4(new t93(na3Var, wy2Var, b2), (q7b) na3Var.h.b, b3), new u93(2, null, (byte) 0), b2), new v93(obj2, wy2Var, b2), b)), new w93(na3Var, (wy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(pp4Var instanceof vyb)) {
                }
                break;
            default:
                sz2 sz2Var2 = sz2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    e6f.b(obj);
                    jv8Var = (jv8) this.c;
                    File file = (File) this.e;
                    pn7 pn7Var = new pn7(file, jv8Var, (byte) 0);
                    Object obj4 = qn7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (qn7.b) {
                        LinkedHashMap linkedHashMap = qn7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new qn7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        qn7 qn7Var = (qn7) obj5;
                        qn7Var.a.add(pn7Var);
                        if (qn7Var.a.size() == 1) {
                            qn7Var.startWatching();
                        }
                    }
                    ni5 ni5Var2 = new ni5(path, pn7Var, (byte) 1);
                    vgc vgcVar2 = vgc.a;
                    this.c = jv8Var;
                    this.d = ni5Var2;
                    this.b = (byte) 1;
                    if (jv8Var.e.a(this, vgcVar2) != sz2Var2) {
                        ni5Var = ni5Var2;
                    }
                    return sz2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        e6f.b(obj);
                        return vgc.a;
                    }
                    xob.c("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ni5Var = (ni5) this.d;
                jv8Var = (jv8) this.c;
                e6f.b(obj);
                dg4 dg4Var = new dg4(ni5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
