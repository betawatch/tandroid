// default package

import java.io.File;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wc3 extends uyb implements j15 {
    public final /* synthetic */ byte a;
    public byte b;
    public /* synthetic */ Object c;
    public Object d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wc3(Object obj, o13 o13Var, byte b) {
        super(2, o13Var);
        this.a = b;
        this.e = obj;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        byte b = this.a;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                wc3 wc3Var = new wc3((kd3) obj2, o13Var, (byte) 0);
                wc3Var.c = obj;
                return wc3Var;
            default:
                wc3 wc3Var2 = new wc3((File) obj2, o13Var, (byte) 1);
                wc3Var2.c = obj;
                return wc3Var2;
        }
    }

    @Override // j15
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.a;
        fce fceVar = fce.a;
        switch (b) {
            case 0:
                return ((wc3) create((cv4) obj, (o13) obj2)).invokeSuspend(fceVar);
            default:
                return ((wc3) create((t49) obj, (o13) obj2)).invokeSuspend(fceVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x009b, code lost:
    
        if (c3h.a(r5, r12, r11) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0162, code lost:
    
        if (r11 == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
    
        if (r7.c(r9, r11) == r6) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011b, code lost:
    
        if ((r3 instanceof gq4) == false) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0166  */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cv4 cv4Var;
        Object obj2;
        t49 t49Var;
        kq5 kq5Var;
        byte b = 2;
        byte b2 = 0;
        byte b3 = 1;
        o13 o13Var = null;
        switch (this.a) {
            case 0:
                fce fceVar = fce.a;
                kd3 kd3Var = (kd3) this.e;
                k23 k23Var = k23.a;
                byte b4 = this.b;
                byte b5 = 3;
                if (b4 == 0) {
                    c4h.b(obj);
                    cv4 cv4Var2 = (cv4) this.c;
                    this.c = cv4Var2;
                    this.b = (byte) 1;
                    Object c = z0g.c(kd3Var.c.c(), new ad3(kd3Var, o13Var, b3), this);
                    if (c != k23Var) {
                        cv4Var = cv4Var2;
                        obj = c;
                    }
                    return k23Var;
                }
                if (b4 == 1) {
                    cv4 cv4Var3 = (cv4) this.c;
                    c4h.b(obj);
                    cv4Var = cv4Var3;
                } else {
                    if (b4 != 2) {
                        if (b4 == 3) {
                            c4h.b(obj);
                            return fceVar;
                        }
                        ujd.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = (gb3) this.d;
                    cv4Var = (cv4) this.c;
                    c4h.b(obj);
                    gv4 gv4Var = new gv4(new vv6(new si4(new ts4(new si4(new qc3(kd3Var, o13Var, b2), (uib) kd3Var.h.b, b5), new rc3(2, null, (byte) 0), b), new sc3(obj2, o13Var, b2), (byte) 4)), new tc3(kd3Var, (o13) null));
                    this.c = null;
                    this.d = null;
                    this.b = (byte) 3;
                    if (!(cv4Var instanceof utd)) {
                        throw ((utd) cv4Var).a;
                    }
                    Object f = gv4Var.f(cv4Var, this);
                    if (f != k23Var) {
                        f = fceVar;
                        break;
                    }
                }
                obj2 = (sib) obj;
                if (obj2 instanceof gb3) {
                    gb3 gb3Var = (gb3) obj2;
                    Object obj3 = gb3Var.b;
                    this.c = cv4Var;
                    this.d = gb3Var;
                    this.b = (byte) 2;
                    break;
                } else {
                    if (obj2 instanceof lbe) {
                        ujd.b("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                        return null;
                    }
                    if (!(obj2 instanceof ol9)) {
                        break;
                    } else {
                        throw ((ol9) obj2).b;
                    }
                }
                gv4 gv4Var2 = new gv4(new vv6(new si4(new ts4(new si4(new qc3(kd3Var, o13Var, b2), (uib) kd3Var.h.b, b5), new rc3(2, null, (byte) 0), b), new sc3(obj2, o13Var, b2), (byte) 4)), new tc3(kd3Var, (o13) null));
                this.c = null;
                this.d = null;
                this.b = (byte) 3;
                if (!(cv4Var instanceof utd)) {
                }
                break;
            default:
                k23 k23Var2 = k23.a;
                byte b6 = this.b;
                if (b6 == 0) {
                    c4h.b(obj);
                    t49Var = (t49) this.c;
                    File file = (File) this.e;
                    fw7 fw7Var = new fw7(file, t49Var, (byte) 0);
                    Object obj4 = gw7.b;
                    File parentFile = file.getParentFile();
                    parentFile.getClass();
                    String path = parentFile.getCanonicalFile().getPath();
                    synchronized (gw7.b) {
                        LinkedHashMap linkedHashMap = gw7.c;
                        path.getClass();
                        Object obj5 = linkedHashMap.get(path);
                        if (obj5 == null) {
                            obj5 = new gw7(path);
                            linkedHashMap.put(path, obj5);
                        }
                        gw7 gw7Var = (gw7) obj5;
                        gw7Var.a.add(fw7Var);
                        if (gw7Var.a.size() == 1) {
                            gw7Var.startWatching();
                        }
                    }
                    kq5 kq5Var2 = new kq5(path, fw7Var, (byte) 1);
                    fce fceVar2 = fce.a;
                    this.c = t49Var;
                    this.d = kq5Var2;
                    this.b = (byte) 1;
                    if (t49Var.e.a(this, fceVar2) != k23Var2) {
                        kq5Var = kq5Var2;
                    }
                    return k23Var2;
                }
                if (b6 != 1) {
                    if (b6 == 2) {
                        c4h.b(obj);
                        return fce.a;
                    }
                    ujd.b("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kq5Var = (kq5) this.d;
                t49Var = (t49) this.c;
                c4h.b(obj);
                ml4 ml4Var = new ml4(kq5Var, (byte) 1);
                this.c = null;
                this.d = null;
                this.b = (byte) 2;
                break;
        }
    }
}
