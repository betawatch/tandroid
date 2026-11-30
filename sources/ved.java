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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class ved implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ ved(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: ved.b(java.util.Set):void");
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
                igd igdVar = (igd) this.d;
                if (igdVar == null) {
                    lgd lgdVar = (lgd) this;
                    igd igdVar2 = new igd(1, lgdVar.h, lgdVar.f);
                    this.d = igdVar2;
                    igdVar = igdVar2;
                }
                return igdVar.contains(obj);
            case 1:
                xld xldVar = (xld) this.d;
                if (xldVar == null) {
                    xld xldVar2 = new xld(1, ((amd) this).e);
                    this.d = xldVar2;
                    xldVar = xldVar2;
                }
                return xldVar.contains(obj);
            case 2:
                ond ondVar = (ond) this.d;
                if (ondVar == null) {
                    ond ondVar2 = new ond(1, ((und) this).e);
                    this.d = ondVar2;
                    ondVar = ondVar2;
                }
                return ondVar.contains(obj);
            case 3:
                ypd ypdVar = (ypd) this.d;
                if (ypdVar == null) {
                    eqd eqdVar = (eqd) this;
                    ypd ypdVar2 = new ypd(1, eqdVar.h, eqdVar.f);
                    this.d = ypdVar2;
                    ypdVar = ypdVar2;
                }
                return ypdVar.contains(obj);
            case 4:
                hee heeVar = (hee) this.d;
                if (heeVar == null) {
                    nee neeVar = (nee) this;
                    hee heeVar2 = new hee(1, neeVar.h, neeVar.f);
                    this.d = heeVar2;
                    heeVar = heeVar2;
                }
                return heeVar.contains(obj);
            case 5:
                gpf gpfVar = (gpf) this.d;
                if (gpfVar == null) {
                    gpf gpfVar2 = new gpf(1, ((npf) this).e);
                    this.d = gpfVar2;
                    gpfVar = gpfVar2;
                }
                return gpfVar.contains(obj);
            default:
                idd iddVar = (idd) this.d;
                if (iddVar == null) {
                    idd iddVar2 = new idd(1, ((sdd) this).e);
                    this.d = iddVar2;
                    iddVar = iddVar2;
                }
                return iddVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                bgd bgdVar = (bgd) this.b;
                if (bgdVar != null) {
                    return bgdVar;
                }
                lgd lgdVar = (lgd) this;
                bgd bgdVar2 = new bgd(lgdVar, lgdVar.f, lgdVar.h);
                this.b = bgdVar2;
                return bgdVar2;
            case 1:
                qld qldVar = (qld) this.b;
                if (qldVar != null) {
                    return qldVar;
                }
                amd amdVar = (amd) this;
                qld qldVar2 = new qld(amdVar, amdVar.e);
                this.b = qldVar2;
                return qldVar2;
            case 2:
                fnd fndVar = (fnd) this.b;
                if (fndVar != null) {
                    return fndVar;
                }
                und undVar = (und) this;
                fnd fndVar2 = new fnd(undVar, undVar.e);
                this.b = fndVar2;
                return fndVar2;
            case 3:
                ppd ppdVar = (ppd) this.b;
                if (ppdVar != null) {
                    return ppdVar;
                }
                eqd eqdVar = (eqd) this;
                ppd ppdVar2 = new ppd(eqdVar, eqdVar.f, eqdVar.h);
                this.b = ppdVar2;
                return ppdVar2;
            case 4:
                hde hdeVar = (hde) this.b;
                if (hdeVar != null) {
                    return hdeVar;
                }
                nee neeVar = (nee) this;
                hde hdeVar2 = new hde(neeVar, neeVar.f, neeVar.h);
                this.b = hdeVar2;
                return hdeVar2;
            case 5:
                iof iofVar = (iof) this.b;
                if (iofVar != null) {
                    return iofVar;
                }
                npf npfVar = (npf) this;
                iof iofVar2 = new iof(npfVar, npfVar.e);
                this.b = iofVar2;
                return iofVar2;
            default:
                scd scdVar = (scd) this.b;
                if (scdVar != null) {
                    return scdVar;
                }
                sdd sddVar = (sdd) this;
                scd scdVar2 = new scd(sddVar, sddVar.e);
                this.b = scdVar2;
                return scdVar2;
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
                bgd bgdVar = (bgd) this.b;
                if (bgdVar == null) {
                    lgd lgdVar = (lgd) this;
                    bgd bgdVar2 = new bgd(lgdVar, lgdVar.f, lgdVar.h);
                    this.b = bgdVar2;
                    bgdVar = bgdVar2;
                }
                Iterator it = bgdVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                qld qldVar = (qld) this.b;
                if (qldVar == null) {
                    amd amdVar = (amd) this;
                    qld qldVar2 = new qld(amdVar, amdVar.e);
                    this.b = qldVar2;
                    qldVar = qldVar2;
                }
                Iterator it2 = qldVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                fnd fndVar = (fnd) this.b;
                if (fndVar == null) {
                    und undVar = (und) this;
                    fnd fndVar2 = new fnd(undVar, undVar.e);
                    this.b = fndVar2;
                    fndVar = fndVar2;
                }
                Iterator it3 = fndVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                ppd ppdVar = (ppd) this.b;
                if (ppdVar == null) {
                    eqd eqdVar = (eqd) this;
                    ppd ppdVar2 = new ppd(eqdVar, eqdVar.f, eqdVar.h);
                    this.b = ppdVar2;
                    ppdVar = ppdVar2;
                }
                Iterator it4 = ppdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                hde hdeVar = (hde) this.b;
                if (hdeVar == null) {
                    nee neeVar = (nee) this;
                    hde hdeVar2 = new hde(neeVar, neeVar.f, neeVar.h);
                    this.b = hdeVar2;
                    hdeVar = hdeVar2;
                }
                Iterator it5 = hdeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                iof iofVar = (iof) this.b;
                if (iofVar == null) {
                    npf npfVar = (npf) this;
                    iof iofVar2 = new iof(npfVar, npfVar.e);
                    this.b = iofVar2;
                    iofVar = iofVar2;
                }
                Iterator it6 = iofVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                scd scdVar = (scd) this.b;
                if (scdVar == null) {
                    sdd sddVar = (sdd) this;
                    scd scdVar2 = new scd(sddVar, sddVar.e);
                    this.b = scdVar2;
                    scdVar = scdVar2;
                }
                Iterator it7 = scdVar.iterator();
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
                if (((lgd) this).size() == 0) {
                }
                break;
            case 3:
                if (((eqd) this).size() == 0) {
                }
                break;
            case 4:
                if (((nee) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                dgd dgdVar = (dgd) this.c;
                if (dgdVar != null) {
                    return dgdVar;
                }
                lgd lgdVar = (lgd) this;
                dgd dgdVar2 = new dgd(lgdVar, new igd(0, lgdVar.h, lgdVar.f));
                this.c = dgdVar2;
                return dgdVar2;
            case 1:
                uld uldVar = (uld) this.c;
                if (uldVar != null) {
                    return uldVar;
                }
                amd amdVar = (amd) this;
                uld uldVar2 = new uld(amdVar, new xld(0, amdVar.e));
                this.c = uldVar2;
                return uldVar2;
            case 2:
                knd kndVar = (knd) this.c;
                if (kndVar != null) {
                    return kndVar;
                }
                und undVar = (und) this;
                knd kndVar2 = new knd(undVar, new ond(0, undVar.e));
                this.c = kndVar2;
                return kndVar2;
            case 3:
                vpd vpdVar = (vpd) this.c;
                if (vpdVar != null) {
                    return vpdVar;
                }
                eqd eqdVar = (eqd) this;
                vpd vpdVar2 = new vpd(eqdVar, new ypd(0, eqdVar.h, eqdVar.f));
                this.c = vpdVar2;
                return vpdVar2;
            case 4:
                bee beeVar = (bee) this.c;
                if (beeVar != null) {
                    return beeVar;
                }
                nee neeVar = (nee) this;
                bee beeVar2 = new bee(neeVar, new hee(0, neeVar.h, neeVar.f));
                this.c = beeVar2;
                return beeVar2;
            case 5:
                xof xofVar = (xof) this.c;
                if (xofVar != null) {
                    return xofVar;
                }
                npf npfVar = (npf) this;
                xof xofVar2 = new xof(npfVar, new gpf(0, npfVar.e));
                this.c = xofVar2;
                return xofVar2;
            default:
                gdd gddVar = (gdd) this.c;
                if (gddVar != null) {
                    return gddVar;
                }
                sdd sddVar = (sdd) this;
                gdd gddVar2 = new gdd(sddVar, new idd(0, sddVar.e));
                this.c = gddVar2;
                return gddVar2;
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
                int i = ((lgd) this).h;
                if (i < 0) {
                    kr5.i(ck9.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((bgd) entrySet()).iterator();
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
                Iterator it2 = ((qld) entrySet()).iterator();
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
                Iterator it3 = ((fnd) entrySet()).iterator();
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
                int i2 = ((eqd) this).h;
                if (i2 < 0) {
                    kr5.i(ck9.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((ppd) entrySet()).iterator();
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
                int i3 = ((nee) this).h;
                if (i3 < 0) {
                    kr5.i(ck9.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((hde) entrySet()).iterator();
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
                Iterator it6 = ((iof) entrySet()).iterator();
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
                Iterator it7 = ((scd) entrySet()).iterator();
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
                igd igdVar = (igd) this.d;
                if (igdVar != null) {
                    return igdVar;
                }
                lgd lgdVar = (lgd) this;
                igd igdVar2 = new igd(1, lgdVar.h, lgdVar.f);
                this.d = igdVar2;
                return igdVar2;
            case 1:
                xld xldVar = (xld) this.d;
                if (xldVar != null) {
                    return xldVar;
                }
                xld xldVar2 = new xld(1, ((amd) this).e);
                this.d = xldVar2;
                return xldVar2;
            case 2:
                ond ondVar = (ond) this.d;
                if (ondVar != null) {
                    return ondVar;
                }
                ond ondVar2 = new ond(1, ((und) this).e);
                this.d = ondVar2;
                return ondVar2;
            case 3:
                ypd ypdVar = (ypd) this.d;
                if (ypdVar != null) {
                    return ypdVar;
                }
                eqd eqdVar = (eqd) this;
                ypd ypdVar2 = new ypd(1, eqdVar.h, eqdVar.f);
                this.d = ypdVar2;
                return ypdVar2;
            case 4:
                hee heeVar = (hee) this.d;
                if (heeVar != null) {
                    return heeVar;
                }
                nee neeVar = (nee) this;
                hee heeVar2 = new hee(1, neeVar.h, neeVar.f);
                this.d = heeVar2;
                return heeVar2;
            case 5:
                gpf gpfVar = (gpf) this.d;
                if (gpfVar != null) {
                    return gpfVar;
                }
                gpf gpfVar2 = new gpf(1, ((npf) this).e);
                this.d = gpfVar2;
                return gpfVar2;
            default:
                idd iddVar = (idd) this.d;
                if (iddVar != null) {
                    return iddVar;
                }
                idd iddVar2 = new idd(1, ((sdd) this).e);
                this.d = iddVar2;
                return iddVar2;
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
