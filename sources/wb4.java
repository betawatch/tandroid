// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wb4 {
    public static final /* synthetic */ int c = 0;
    public final kqa a = kqa.g();
    public boolean b;

    static {
        new wb4(0);
    }

    public wb4(int i) {
        a();
        a();
    }

    public static void b(em2 em2Var, i6d i6dVar, int i, Object obj) {
        if (i6dVar == i6d.d) {
            em2Var.A(i, 3);
            ((p3) obj).b(em2Var);
            em2Var.A(i, 4);
        }
        em2Var.A(i, i6dVar.b);
        switch (i6dVar.ordinal()) {
            case 0:
                em2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                em2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                em2Var.E(((Long) obj).longValue());
                break;
            case 3:
                em2Var.E(((Long) obj).longValue());
                break;
            case 4:
                em2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                em2Var.t(((Long) obj).longValue());
                break;
            case 6:
                em2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                em2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof n61)) {
                    em2Var.z((String) obj);
                    break;
                } else {
                    em2Var.p((n61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(em2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                em2Var.C(((bw4) p3Var).a(null));
                p3Var.b(em2Var);
                break;
            case 11:
                if (!(obj instanceof n61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    em2Var.C(length);
                    em2Var.m(bArr, 0, length);
                    break;
                } else {
                    em2Var.p((n61) obj);
                    break;
                }
            case 12:
                em2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                em2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                em2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                em2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                em2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                em2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        kqa kqaVar = this.a;
        int size = kqaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = kqaVar.d(i);
            if (d.getValue() instanceof bw4) {
                bw4 bw4Var = (bw4) d.getValue();
                bw4Var.getClass();
                dz8 dz8Var = dz8.c;
                dz8Var.getClass();
                dz8Var.a(bw4Var.getClass()).c(bw4Var);
                bw4Var.h();
            }
        }
        if (!kqaVar.c) {
            if (kqaVar.a.size() > 0) {
                kqaVar.d(0).getKey().getClass();
                xjc.d();
                return;
            } else {
                Iterator it = kqaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    xjc.d();
                    return;
                }
            }
        }
        if (!kqaVar.c) {
            kqaVar.b = kqaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(kqaVar.b);
            kqaVar.e = kqaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(kqaVar.e);
            kqaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        wb4 wb4Var = new wb4();
        kqa kqaVar = this.a;
        if (kqaVar.a.size() > 0) {
            Map.Entry d = kqaVar.d(0);
            if (d.getKey() != null) {
                xjc.d();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = kqaVar.e().iterator();
        if (!it.hasNext()) {
            return wb4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            xjc.d();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wb4) {
            return this.a.equals(((wb4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public wb4() {
    }
}
