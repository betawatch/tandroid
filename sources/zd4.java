// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zd4 {
    public static final /* synthetic */ int c = 0;
    public final bva a = bva.g();
    public boolean b;

    static {
        new zd4(0);
    }

    public zd4(int i) {
        a();
        a();
    }

    public static void b(sm2 sm2Var, nbd nbdVar, int i, Object obj) {
        if (nbdVar == nbd.d) {
            sm2Var.A(i, 3);
            ((p3) obj).b(sm2Var);
            sm2Var.A(i, 4);
        }
        sm2Var.A(i, nbdVar.b);
        switch (nbdVar.ordinal()) {
            case 0:
                sm2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                sm2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                sm2Var.E(((Long) obj).longValue());
                break;
            case 3:
                sm2Var.E(((Long) obj).longValue());
                break;
            case 4:
                sm2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                sm2Var.t(((Long) obj).longValue());
                break;
            case 6:
                sm2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                sm2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof r61)) {
                    sm2Var.z((String) obj);
                    break;
                } else {
                    sm2Var.p((r61) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(sm2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                sm2Var.C(((hy4) p3Var).a(null));
                p3Var.b(sm2Var);
                break;
            case 11:
                if (!(obj instanceof r61)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    sm2Var.C(length);
                    sm2Var.m(bArr, 0, length);
                    break;
                } else {
                    sm2Var.p((r61) obj);
                    break;
                }
            case 12:
                sm2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                sm2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                sm2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                sm2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                sm2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                sm2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        bva bvaVar = this.a;
        int size = bvaVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = bvaVar.d(i);
            if (d.getValue() instanceof hy4) {
                hy4 hy4Var = (hy4) d.getValue();
                hy4Var.getClass();
                o39 o39Var = o39.c;
                o39Var.getClass();
                o39Var.a(hy4Var.getClass()).c(hy4Var);
                hy4Var.h();
            }
        }
        if (!bvaVar.c) {
            if (bvaVar.a.size() > 0) {
                bvaVar.d(0).getKey().getClass();
                lec.d();
                return;
            } else {
                Iterator it = bvaVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    lec.d();
                    return;
                }
            }
        }
        if (!bvaVar.c) {
            bvaVar.b = bvaVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(bvaVar.b);
            bvaVar.e = bvaVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(bvaVar.e);
            bvaVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        zd4 zd4Var = new zd4();
        bva bvaVar = this.a;
        if (bvaVar.a.size() > 0) {
            Map.Entry d = bvaVar.d(0);
            if (d.getKey() != null) {
                lec.d();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = bvaVar.e().iterator();
        if (!it.hasNext()) {
            return zd4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            lec.d();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zd4) {
            return this.a.equals(((zd4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public zd4() {
    }
}
