// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xc3 extends b0c implements k15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xc3(Object obj, p13 p13Var, byte b) {
        super(2, p13Var);
        this.a = b;
        this.e = obj;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                xc3 xc3Var = new xc3((ld3) obj2, p13Var, (byte) 0);
                xc3Var.c = obj;
                return xc3Var;
            default:
                xc3 xc3Var2 = new xc3((File) obj2, p13Var, (byte) 1);
                xc3Var2.c = obj;
                return xc3Var2;
        }
    }

    @Override // k15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        rde rdeVar = rde.a;
        switch (b) {
            case 0:
                return ((xc3) create((dv4) obj, (p13) obj2)).invokeSuspend(rdeVar);
            default:
                return ((xc3) create((s59) obj, (p13) obj2)).invokeSuspend(rdeVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (q4h.a(r5, r12, r11) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0162, code lost:
    
        if (r11 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r11) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r3 instanceof hq4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        dv4 dv4Var;
        Object obj2;
        s59 s59Var;
        mq5 mq5Var;
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        p13 p13Var = null;
        switch (this.a) {
            case 0:
                rde rdeVar = rde.a;
                ld3 ld3Var = (ld3) this.e;
                l23 l23Var = l23.a;
                byte b4 = this.b;
                byte b5 = 3;
                if (b4 == 0) {
                    q5h.b(obj);
                    dv4 dv4Var2 = (dv4) this.c;
                    this.c = dv4Var2;
                    this.b = (byte) 1;
                    Object c = i2g.c(ld3Var.c.c(), new bd3(ld3Var, p13Var, b3), this);
                    if (c != l23Var) {
                        dv4Var = dv4Var2;
                        obj = c;
                    }
                    return l23Var;
                }
                if (b4 == 1) {
                    dv4 dv4Var3 = (dv4) this.c;
                    q5h.b(obj);
                    dv4Var = dv4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            q5h.b(obj);
                            return rdeVar;
                        }
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (hb3) this.d;
                    dv4Var = (dv4) this.c;
                    q5h.b(obj);
                    hv4 hv4Var = new hv4(new xv6(new ti4(new us4(new ti4(new rc3(ld3Var, p13Var, b2), (tjb) ld3Var.h.b, b5), new sc3(2, null, (byte) 0), b), new tc3(obj2, p13Var, b2), (byte) 4)), new uc3(ld3Var, (p13) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(dv4Var instanceof evd)) {
                        throw ((evd) dv4Var).a;
                    }
                    Object f = hv4Var.f(dv4Var, this);
                    if (f != l23Var) {
                        f = rdeVar;
                        break;
                    }
                }
                obj2 = (rjb) obj;
                if (obj2 instanceof hb3) {
                    hb3 hb3Var = (hb3) obj2;
                    Object obj3 = hb3Var.b;
                    this.c = dv4Var;
                    this.d = hb3Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof xce) {
                        dld.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof nm9)) {
                        break;
                    } else {
                        throw ((nm9) obj2).b;
                    }
                }
                hv4 hv4Var2 = new hv4(new xv6(new ti4(new us4(new ti4(new rc3(ld3Var, p13Var, b2), (tjb) ld3Var.h.b, b5), new sc3(2, null, (byte) 0), b), new tc3(obj2, p13Var, b2), (byte) 4)), new uc3(ld3Var, (p13) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(dv4Var instanceof evd)) {
                }
                break;
            default:
                l23 l23Var2 = l23.a;
                byte b6 = this.b;
                if (b6 == 0) {
                    q5h.b(obj);
                    s59Var = (s59) this.c;
                    File file = (File) this.e;
                    tw7 tw7Var = new tw7(file, s59Var, (byte) 0);
                    Object obj4 = uw7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (uw7.b) {
                        LinkedHashMap linkedHashMap = uw7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new uw7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        uw7 uw7Var = (uw7) obj5;
                        uw7Var.a.add(tw7Var);
                        if (uw7Var.a.size() == 1) {
                            uw7Var.startWatching();
                        }
                    }
                    mq5 mq5Var2 = new mq5(path, tw7Var, (byte) 1);
                    rde rdeVar2 = rde.a;
                    this.c = s59Var;
                    this.d = mq5Var2;
                    this.b = (byte) 1;
                    if (s59Var.e.a(this, rdeVar2) != l23Var2) {
                        mq5Var = mq5Var2;
                    }
                    return l23Var2;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        q5h.b(obj);
                        return rde.a;
                    }
                    dld.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mq5Var = (mq5) this.d;
                s59Var = (s59) this.c;
                q5h.b(obj);
                nl4 nl4Var = new nl4(mq5Var, (byte) 1);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
