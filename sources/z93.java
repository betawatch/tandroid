// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class z93 extends ulb implements av4 {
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

    @Override // av4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = gfc.a;
        switch (b) {
            case 0:
                return ((z93) create((gp4) obj, (wy2) obj2)).invokeSuspend(gfcVar);
            default:
                return ((z93) create((bu8) obj, (wy2) obj2)).invokeSuspend(gfcVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (b3f.a(r5, r13, r12) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0161, code lost:
    
        if (r12 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r9.c(r10, r12) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r7 instanceof nk4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0165  */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        gp4 gp4Var;
        Object obj2;
        bu8 bu8Var;
        ei5 ei5Var;
        byte b = 2;
        byte b2 = 0;
        wy2 wy2Var = null;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                gfc gfcVar = gfc.a;
                na3 na3Var = (na3) this.e;
                sz2 sz2Var = sz2.a;
                byte b4 = this.b;
                if (b4 == 0) {
                    k4f.b(obj);
                    gp4 gp4Var2 = (gp4) this.c;
                    this.c = gp4Var2;
                    this.b = (byte) 1;
                    Object c = k1e.c(na3Var.c.c(), new da3(na3Var, wy2Var, b3), this);
                    if (c != sz2Var) {
                        gp4Var = gp4Var2;
                        obj = c;
                    }
                    return sz2Var;
                }
                if (b4 == 1) {
                    gp4 gp4Var3 = (gp4) this.c;
                    k4f.b(obj);
                    gp4Var = gp4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            k4f.b(obj);
                            return gfcVar;
                        }
                        knb.g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (j83) this.d;
                    gp4Var = (gp4) this.c;
                    k4f.b(obj);
                    kp4 kp4Var = new kp4(new sfd(new em4(new tp4(new em4(new t93(na3Var, wy2Var, b2), (c6b) na3Var.h.b, b3), new u93(2, null, (byte) 0), b2), new v93(obj2, wy2Var, b2), b)), new w93(na3Var, (wy2) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(gp4Var instanceof fxb)) {
                        throw ((fxb) gp4Var).a;
                    }
                    Object k = kp4Var.k(gp4Var, this);
                    if (k != sz2Var) {
                        k = gfcVar;
                        break;
                    }
                }
                obj2 = (a6b) obj;
                if (obj2 instanceof j83) {
                    j83 j83Var = (j83) obj2;
                    Object obj3 = j83Var.b;
                    this.c = gp4Var;
                    this.d = j83Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof oec) {
                        knb.g("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ja9)) {
                        break;
                    } else {
                        throw ((ja9) obj2).b;
                    }
                }
                kp4 kp4Var2 = new kp4(new sfd(new em4(new tp4(new em4(new t93(na3Var, wy2Var, b2), (c6b) na3Var.h.b, b3), new u93(2, null, (byte) 0), b2), new v93(obj2, wy2Var, b2), b)), new w93(na3Var, (wy2) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(gp4Var instanceof fxb)) {
                }
                break;
            default:
                sz2 sz2Var2 = sz2.a;
                byte b5 = this.b;
                if (b5 == 0) {
                    k4f.b(obj);
                    bu8Var = (bu8) this.c;
                    File file = (File) this.e;
                    en7 en7Var = new en7(file, bu8Var, (byte) 0);
                    Object obj4 = fn7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (fn7.b) {
                        LinkedHashMap linkedHashMap = fn7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new fn7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        fn7 fn7Var = (fn7) obj5;
                        fn7Var.a.add(en7Var);
                        if (fn7Var.a.size() == 1) {
                            fn7Var.startWatching();
                        }
                    }
                    ei5 ei5Var2 = new ei5(path, en7Var, (byte) 1);
                    gfc gfcVar2 = gfc.a;
                    this.c = bu8Var;
                    this.d = ei5Var2;
                    this.b = (byte) 1;
                    if (bu8Var.e.a(this, gfcVar2) != sz2Var2) {
                        ei5Var = ei5Var2;
                    }
                    return sz2Var2;
                }
                if (b5 != 1) {
                    if (b5 == 2) {
                        k4f.b(obj);
                        return gfc.a;
                    }
                    knb.g("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ei5Var = (ei5) this.d;
                bu8Var = (bu8) this.c;
                k4f.b(obj);
                tf4 tf4Var = new tf4(ei5Var, b3);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
