// default package

import j$.util.Map;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class ymd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ ymd(byte b) {
        this.a = b;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Several immutable types in one variable: [short[], byte[]], vars: [r5v5 ??, r5v11 ??, r5v6 ??, r5v8 ??, r5v7 ??, r5v9 ??, r5v10 ??, r5v13 ??]
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVarType(InitCodeVariables.java:107)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:83)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.rerun(InitCodeVariables.java:36)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryToFixIncompatiblePrimitives(FixTypesVisitor.java:695)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:91)
        */
    public static void b(java.util.Set r18) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ymd.b(java.util.Set):void");
    }

    @Override // java.util.Map
    public final void clear() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object compute(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$compute(this, obj, biFunction);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object computeIfAbsent(Object obj, Function function) {
        byte b = this.a;
        return Map.-CC.$default$computeIfAbsent(this, obj, function);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object computeIfPresent(Object obj, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$computeIfPresent(this, obj, biFunction);
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        switch (this.a) {
            case 0:
                if (get(obj) != null) {
                }
                break;
            case 1:
                if (get(obj) != null) {
                }
                break;
            case 2:
                if (get(obj) != null) {
                }
                break;
            case 3:
                if (get(obj) != null) {
                }
                break;
            case 4:
                if (get(obj) != null) {
                }
                break;
            case 5:
                if (get(obj) != null) {
                }
                break;
            default:
                if (get(obj) != null) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        switch (this.a) {
            case 0:
                lod lodVar = (lod) this.d;
                if (lodVar == null) {
                    ood oodVar = (ood) this;
                    lod lodVar2 = new lod(1, oodVar.h, oodVar.f);
                    this.d = lodVar2;
                    lodVar = lodVar2;
                }
                return lodVar.contains(obj);
            case 1:
                bud budVar = (bud) this.d;
                if (budVar == null) {
                    bud budVar2 = new bud(1, ((eud) this).e);
                    this.d = budVar2;
                    budVar = budVar2;
                }
                return budVar.contains(obj);
            case 2:
                rvd rvdVar = (rvd) this.d;
                if (rvdVar == null) {
                    rvd rvdVar2 = new rvd(1, ((xvd) this).e);
                    this.d = rvdVar2;
                    rvdVar = rvdVar2;
                }
                return rvdVar.contains(obj);
            case 3:
                cyd cydVar = (cyd) this.d;
                if (cydVar == null) {
                    iyd iydVar = (iyd) this;
                    cyd cydVar2 = new cyd(1, iydVar.h, iydVar.f);
                    this.d = cydVar2;
                    cydVar = cydVar2;
                }
                return cydVar.contains(obj);
            case 4:
                kme kmeVar = (kme) this.d;
                if (kmeVar == null) {
                    qme qmeVar = (qme) this;
                    kme kmeVar2 = new kme(1, qmeVar.h, qmeVar.f);
                    this.d = kmeVar2;
                    kmeVar = kmeVar2;
                }
                return kmeVar.contains(obj);
            case 5:
                jxf jxfVar = (jxf) this.d;
                if (jxfVar == null) {
                    jxf jxfVar2 = new jxf(1, ((qxf) this).e);
                    this.d = jxfVar2;
                    jxfVar = jxfVar2;
                }
                return jxfVar.contains(obj);
            default:
                lld lldVar = (lld) this.d;
                if (lldVar == null) {
                    lld lldVar2 = new lld(1, ((vld) this).e);
                    this.d = lldVar2;
                    lldVar = lldVar2;
                }
                return lldVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                eod eodVar = (eod) this.b;
                if (eodVar != null) {
                    return eodVar;
                }
                ood oodVar = (ood) this;
                eod eodVar2 = new eod(oodVar, oodVar.f, oodVar.h);
                this.b = eodVar2;
                return eodVar2;
            case 1:
                utd utdVar = (utd) this.b;
                if (utdVar != null) {
                    return utdVar;
                }
                eud eudVar = (eud) this;
                utd utdVar2 = new utd(eudVar, eudVar.e);
                this.b = utdVar2;
                return utdVar2;
            case 2:
                ivd ivdVar = (ivd) this.b;
                if (ivdVar != null) {
                    return ivdVar;
                }
                xvd xvdVar = (xvd) this;
                ivd ivdVar2 = new ivd(xvdVar, xvdVar.e);
                this.b = ivdVar2;
                return ivdVar2;
            case 3:
                sxd sxdVar = (sxd) this.b;
                if (sxdVar != null) {
                    return sxdVar;
                }
                iyd iydVar = (iyd) this;
                sxd sxdVar2 = new sxd(iydVar, iydVar.f, iydVar.h);
                this.b = sxdVar2;
                return sxdVar2;
            case 4:
                lle lleVar = (lle) this.b;
                if (lleVar != null) {
                    return lleVar;
                }
                qme qmeVar = (qme) this;
                lle lleVar2 = new lle(qmeVar, qmeVar.f, qmeVar.h);
                this.b = lleVar2;
                return lleVar2;
            case 5:
                lwf lwfVar = (lwf) this.b;
                if (lwfVar != null) {
                    return lwfVar;
                }
                qxf qxfVar = (qxf) this;
                lwf lwfVar2 = new lwf(qxfVar, qxfVar.e);
                this.b = lwfVar2;
                return lwfVar2;
            default:
                vkd vkdVar = (vkd) this.b;
                if (vkdVar != null) {
                    return vkdVar;
                }
                vld vldVar = (vld) this;
                vkd vkdVar2 = new vkd(vldVar, vldVar.e);
                this.b = vkdVar2;
                return vkdVar2;
        }
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 1:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 2:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 3:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 4:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            case 5:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
            default:
                if (this != obj) {
                    if (obj instanceof java.util.Map) {
                        break;
                    }
                } else {
                    break;
                }
                break;
        }
        return entrySet().equals(((java.util.Map) obj).entrySet());
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ void forEach(BiConsumer biConsumer) {
        byte b = this.a;
        Map.-CC.$default$forEach(this, biConsumer);
    }

    @Override // java.util.Map
    public abstract Object get(Object obj);

    @Override // java.util.Map, j$.util.Map
    public final Object getOrDefault(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                Object obj3 = get(obj);
                return obj3 != null ? obj3 : obj2;
            case 1:
                Object obj4 = get(obj);
                return obj4 != null ? obj4 : obj2;
            case 2:
                Object obj5 = get(obj);
                return obj5 != null ? obj5 : obj2;
            case 3:
                Object obj6 = get(obj);
                return obj6 != null ? obj6 : obj2;
            case 4:
                Object obj7 = get(obj);
                return obj7 != null ? obj7 : obj2;
            case 5:
                Object obj8 = get(obj);
                return obj8 != null ? obj8 : obj2;
            default:
                Object obj9 = get(obj);
                return obj9 != null ? obj9 : obj2;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        switch (this.a) {
            case 0:
                eod eodVar = (eod) this.b;
                if (eodVar == null) {
                    ood oodVar = (ood) this;
                    eod eodVar2 = new eod(oodVar, oodVar.f, oodVar.h);
                    this.b = eodVar2;
                    eodVar = eodVar2;
                }
                Iterator it = eodVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                utd utdVar = (utd) this.b;
                if (utdVar == null) {
                    eud eudVar = (eud) this;
                    utd utdVar2 = new utd(eudVar, eudVar.e);
                    this.b = utdVar2;
                    utdVar = utdVar2;
                }
                Iterator it2 = utdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                ivd ivdVar = (ivd) this.b;
                if (ivdVar == null) {
                    xvd xvdVar = (xvd) this;
                    ivd ivdVar2 = new ivd(xvdVar, xvdVar.e);
                    this.b = ivdVar2;
                    ivdVar = ivdVar2;
                }
                Iterator it3 = ivdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                sxd sxdVar = (sxd) this.b;
                if (sxdVar == null) {
                    iyd iydVar = (iyd) this;
                    sxd sxdVar2 = new sxd(iydVar, iydVar.f, iydVar.h);
                    this.b = sxdVar2;
                    sxdVar = sxdVar2;
                }
                Iterator it4 = sxdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                lle lleVar = (lle) this.b;
                if (lleVar == null) {
                    qme qmeVar = (qme) this;
                    lle lleVar2 = new lle(qmeVar, qmeVar.f, qmeVar.h);
                    this.b = lleVar2;
                    lleVar = lleVar2;
                }
                Iterator it5 = lleVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                lwf lwfVar = (lwf) this.b;
                if (lwfVar == null) {
                    qxf qxfVar = (qxf) this;
                    lwf lwfVar2 = new lwf(qxfVar, qxfVar.e);
                    this.b = lwfVar2;
                    lwfVar = lwfVar2;
                }
                Iterator it6 = lwfVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                vkd vkdVar = (vkd) this.b;
                if (vkdVar == null) {
                    vld vldVar = (vld) this;
                    vkd vkdVar2 = new vkd(vldVar, vldVar.e);
                    this.b = vkdVar2;
                    vkdVar = vkdVar2;
                }
                Iterator it7 = vkdVar.iterator();
                int i7 = 0;
                while (it7.hasNext()) {
                    Object next7 = it7.next();
                    i7 += next7 != null ? next7.hashCode() : 0;
                }
                return i7;
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        switch (this.a) {
            case 0:
                if (((ood) this).size() == 0) {
                }
                break;
            case 3:
                if (((iyd) this).size() == 0) {
                }
                break;
            case 4:
                if (((qme) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                god godVar = (god) this.c;
                if (godVar != null) {
                    return godVar;
                }
                ood oodVar = (ood) this;
                god godVar2 = new god(oodVar, new lod(0, oodVar.h, oodVar.f));
                this.c = godVar2;
                return godVar2;
            case 1:
                ytd ytdVar = (ytd) this.c;
                if (ytdVar != null) {
                    return ytdVar;
                }
                eud eudVar = (eud) this;
                ytd ytdVar2 = new ytd(eudVar, new bud(0, eudVar.e));
                this.c = ytdVar2;
                return ytdVar2;
            case 2:
                nvd nvdVar = (nvd) this.c;
                if (nvdVar != null) {
                    return nvdVar;
                }
                xvd xvdVar = (xvd) this;
                nvd nvdVar2 = new nvd(xvdVar, new rvd(0, xvdVar.e));
                this.c = nvdVar2;
                return nvdVar2;
            case 3:
                yxd yxdVar = (yxd) this.c;
                if (yxdVar != null) {
                    return yxdVar;
                }
                iyd iydVar = (iyd) this;
                yxd yxdVar2 = new yxd(iydVar, new cyd(0, iydVar.h, iydVar.f));
                this.c = yxdVar2;
                return yxdVar2;
            case 4:
                eme emeVar = (eme) this.c;
                if (emeVar != null) {
                    return emeVar;
                }
                qme qmeVar = (qme) this;
                eme emeVar2 = new eme(qmeVar, new kme(0, qmeVar.h, qmeVar.f));
                this.c = emeVar2;
                return emeVar2;
            case 5:
                axf axfVar = (axf) this.c;
                if (axfVar != null) {
                    return axfVar;
                }
                qxf qxfVar = (qxf) this;
                axf axfVar2 = new axf(qxfVar, new jxf(0, qxfVar.e));
                this.c = axfVar2;
                return axfVar2;
            default:
                jld jldVar = (jld) this.c;
                if (jldVar != null) {
                    return jldVar;
                }
                vld vldVar = (vld) this;
                jld jldVar2 = new jld(vldVar, new lld(0, vldVar.e));
                this.c = jldVar2;
                return jldVar2;
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object merge(Object obj, Object obj2, BiFunction biFunction) {
        byte b = this.a;
        return Map.-CC.$default$merge(this, obj, obj2, biFunction);
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void putAll(java.util.Map map) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object putIfAbsent(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$putIfAbsent(this, obj, obj2);
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            case 3:
                throw new UnsupportedOperationException();
            case 4:
                throw new UnsupportedOperationException();
            case 5:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ Object replace(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$replace(this, obj, obj2);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ void replaceAll(BiFunction biFunction) {
        byte b = this.a;
        Map.-CC.$default$replaceAll(this, biFunction);
    }

    public final String toString() {
        boolean z = true;
        switch (this.a) {
            case 0:
                int i = ((ood) this).h;
                if (i < 0) {
                    gi6.j(ps9.j(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((eod) entrySet()).iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (!z) {
                        sb.append(", ");
                    }
                    sb.append(entry.getKey());
                    sb.append('=');
                    sb.append(entry.getValue());
                    z = false;
                }
                sb.append('}');
                return sb.toString();
            case 1:
                StringBuilder sb2 = new StringBuilder((int) 8);
                sb2.append('{');
                Iterator it2 = ((utd) entrySet()).iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    if (!z) {
                        sb2.append(", ");
                    }
                    sb2.append(entry2.getKey());
                    sb2.append('=');
                    sb2.append(entry2.getValue());
                    z = false;
                }
                sb2.append('}');
                return sb2.toString();
            case 2:
                StringBuilder sb3 = new StringBuilder((int) 8);
                sb3.append('{');
                Iterator it3 = ((ivd) entrySet()).iterator();
                while (it3.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it3.next();
                    if (!z) {
                        sb3.append(", ");
                    }
                    sb3.append(entry3.getKey());
                    sb3.append('=');
                    sb3.append(entry3.getValue());
                    z = false;
                }
                sb3.append('}');
                return sb3.toString();
            case 3:
                int i2 = ((iyd) this).h;
                if (i2 < 0) {
                    gi6.j(ps9.j(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((sxd) entrySet()).iterator();
                while (it4.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it4.next();
                    if (!z) {
                        sb4.append(", ");
                    }
                    sb4.append(entry4.getKey());
                    sb4.append('=');
                    sb4.append(entry4.getValue());
                    z = false;
                }
                sb4.append('}');
                return sb4.toString();
            case 4:
                int i3 = ((qme) this).h;
                if (i3 < 0) {
                    gi6.j(ps9.j(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((lle) entrySet()).iterator();
                while (it5.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it5.next();
                    if (!z) {
                        sb5.append(", ");
                    }
                    sb5.append(entry5.getKey());
                    sb5.append('=');
                    sb5.append(entry5.getValue());
                    z = false;
                }
                sb5.append('}');
                return sb5.toString();
            case 5:
                StringBuilder sb6 = new StringBuilder((int) 8);
                sb6.append('{');
                Iterator it6 = ((lwf) entrySet()).iterator();
                while (it6.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it6.next();
                    if (!z) {
                        sb6.append(", ");
                    }
                    sb6.append(entry6.getKey());
                    sb6.append('=');
                    sb6.append(entry6.getValue());
                    z = false;
                }
                sb6.append('}');
                return sb6.toString();
            default:
                StringBuilder sb7 = new StringBuilder((int) 8);
                sb7.append('{');
                Iterator it7 = ((vkd) entrySet()).iterator();
                while (it7.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) it7.next();
                    if (!z) {
                        sb7.append(", ");
                    }
                    sb7.append(entry7.getKey());
                    sb7.append('=');
                    sb7.append(entry7.getValue());
                    z = false;
                }
                sb7.append('}');
                return sb7.toString();
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        switch (this.a) {
            case 0:
                lod lodVar = (lod) this.d;
                if (lodVar != null) {
                    return lodVar;
                }
                ood oodVar = (ood) this;
                lod lodVar2 = new lod(1, oodVar.h, oodVar.f);
                this.d = lodVar2;
                return lodVar2;
            case 1:
                bud budVar = (bud) this.d;
                if (budVar != null) {
                    return budVar;
                }
                bud budVar2 = new bud(1, ((eud) this).e);
                this.d = budVar2;
                return budVar2;
            case 2:
                rvd rvdVar = (rvd) this.d;
                if (rvdVar != null) {
                    return rvdVar;
                }
                rvd rvdVar2 = new rvd(1, ((xvd) this).e);
                this.d = rvdVar2;
                return rvdVar2;
            case 3:
                cyd cydVar = (cyd) this.d;
                if (cydVar != null) {
                    return cydVar;
                }
                iyd iydVar = (iyd) this;
                cyd cydVar2 = new cyd(1, iydVar.h, iydVar.f);
                this.d = cydVar2;
                return cydVar2;
            case 4:
                kme kmeVar = (kme) this.d;
                if (kmeVar != null) {
                    return kmeVar;
                }
                qme qmeVar = (qme) this;
                kme kmeVar2 = new kme(1, qmeVar.h, qmeVar.f);
                this.d = kmeVar2;
                return kmeVar2;
            case 5:
                jxf jxfVar = (jxf) this.d;
                if (jxfVar != null) {
                    return jxfVar;
                }
                jxf jxfVar2 = new jxf(1, ((qxf) this).e);
                this.d = jxfVar2;
                return jxfVar2;
            default:
                lld lldVar = (lld) this.d;
                if (lldVar != null) {
                    return lldVar;
                }
                lld lldVar2 = new lld(1, ((vld) this).e);
                this.d = lldVar2;
                return lldVar2;
        }
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ boolean replace(Object obj, Object obj2, Object obj3) {
        byte b = this.a;
        return Map.-CC.$default$replace(this, obj, obj2, obj3);
    }

    @Override // java.util.Map, j$.util.Map
    public final /* synthetic */ boolean remove(Object obj, Object obj2) {
        byte b = this.a;
        return Map.-CC.$default$remove(this, obj, obj2);
    }
}
