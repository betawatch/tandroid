// default package

import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at7 b;
    public final /* synthetic */ TLRPC.Message c;

    public /* synthetic */ vs7(at7 at7Var, TLRPC.Message message, byte b) {
        this.a = b;
        this.b = at7Var;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Message message = this.c;
        at7 at7Var = this.b;
        switch (b) {
            case 0:
                if (!at7Var.e(message, at7.l(at7Var.a))) {
                    at7Var.b(message, new vs7(at7Var, message, (byte) 3));
                    break;
                } else {
                    at7Var.b.a(message);
                    break;
                }
            case 1:
                at7Var.getClass();
                at7Var.b(message, new vs7(at7Var, message, (byte) 2));
                break;
            case 2:
                ArrayList arrayList = at7Var.i;
                HashSet hashSet = at7Var.e;
                sq7 sq7Var = at7Var.b;
                String l = at7.l(at7Var.a);
                if (!at7Var.e(message, l)) {
                    String a = at7.a(message, l);
                    if (at7Var.m((String) at7Var.c.get(at7.g(message)), l) && !at7Var.f.contains(a) && !hashSet.contains(a)) {
                        hashSet.add(a);
                        arrayList.add(message);
                        sq7Var.a(message);
                        at7Var.k = message.message.length() + at7Var.k;
                        if (arrayList.size() < 20 && at7Var.k < 32000) {
                            if (at7Var.j == null) {
                                ub7 ub7Var = new ub7(at7Var, (byte) 17);
                                at7Var.j = ub7Var;
                                ul.f3(ub7Var, 80L);
                                break;
                            }
                        } else {
                            ub7 ub7Var2 = at7Var.j;
                            if (ub7Var2 != null) {
                                ul.r(ub7Var2);
                            }
                            at7Var.c();
                            break;
                        }
                    }
                } else {
                    sq7Var.a(message);
                    break;
                }
                break;
            default:
                at7Var.b.a(message);
                break;
        }
    }
}
