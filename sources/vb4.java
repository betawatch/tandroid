// default package

import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vb4 {
    public static final /* synthetic */ int c = 0;
    public final jra a = jra.g();
    public boolean b;

    static {
        new vb4(0);
    }

    public vb4(int i) {
        a();
        a();
    }

    public static void b(hl2 hl2Var, p7d p7dVar, int i, Object obj) {
        if (p7dVar == p7d.d) {
            hl2Var.A(i, 3);
            ((p3) obj).b(hl2Var);
            hl2Var.A(i, 4);
        }
        hl2Var.A(i, p7dVar.b);
        switch (p7dVar.ordinal()) {
            case 0:
                hl2Var.t(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                hl2Var.r(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case 2:
                hl2Var.E(((Long) obj).longValue());
                break;
            case 3:
                hl2Var.E(((Long) obj).longValue());
                break;
            case 4:
                hl2Var.v(((Integer) obj).intValue());
                break;
            case 5:
                hl2Var.t(((Long) obj).longValue());
                break;
            case 6:
                hl2Var.r(((Integer) obj).intValue());
                break;
            case 7:
                hl2Var.l(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case 8:
                if (!(obj instanceof o51)) {
                    hl2Var.z((String) obj);
                    break;
                } else {
                    hl2Var.p((o51) obj);
                    break;
                }
            case 9:
                ((p3) obj).b(hl2Var);
                break;
            case 10:
                p3 p3Var = (p3) obj;
                hl2Var.C(((bw4) p3Var).a(null));
                p3Var.b(hl2Var);
                break;
            case 11:
                if (!(obj instanceof o51)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    hl2Var.C(length);
                    hl2Var.m(bArr, 0, length);
                    break;
                } else {
                    hl2Var.p((o51) obj);
                    break;
                }
            case 12:
                hl2Var.C(((Integer) obj).intValue());
                break;
            case 13:
                hl2Var.v(((Integer) obj).intValue());
                break;
            case 14:
                hl2Var.r(((Integer) obj).intValue());
                break;
            case 15:
                hl2Var.t(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                hl2Var.C((intValue << 1) ^ (intValue >> 31));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                hl2Var.E((longValue << 1) ^ (longValue >> 63));
                break;
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        jra jraVar = this.a;
        int size = jraVar.a.size();
        for (int i = 0; i < size; i++) {
            Map.Entry d = jraVar.d(i);
            if (d.getValue() instanceof bw4) {
                bw4 bw4Var = (bw4) d.getValue();
                bw4Var.getClass();
                d09 d09Var = d09.c;
                d09Var.getClass();
                d09Var.a(bw4Var.getClass()).c(bw4Var);
                bw4Var.h();
            }
        }
        if (!jraVar.c) {
            if (jraVar.a.size() > 0) {
                jraVar.d(0).getKey().getClass();
                fhc.d();
                return;
            } else {
                Iterator it = jraVar.e().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    fhc.d();
                    return;
                }
            }
        }
        if (!jraVar.c) {
            jraVar.b = jraVar.b.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(jraVar.b);
            jraVar.e = jraVar.e.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(jraVar.e);
            jraVar.c = true;
        }
        this.b = true;
    }

    public final Object clone() {
        vb4 vb4Var = new vb4();
        jra jraVar = this.a;
        if (jraVar.a.size() > 0) {
            Map.Entry d = jraVar.d(0);
            if (d.getKey() != null) {
                fhc.d();
                return null;
            }
            d.getValue();
            throw null;
        }
        Iterator it = jraVar.e().iterator();
        if (!it.hasNext()) {
            return vb4Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            fhc.d();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vb4) {
            return this.a.equals(((vb4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public vb4() {
    }
}
