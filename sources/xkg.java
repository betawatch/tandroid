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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class xkg implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ xkg(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: xkg.b(java.util.Set):void");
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
                kmg kmgVar = (kmg) this.d;
                if (kmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    kmg kmgVar2 = new kmg(1, nmgVar.h, nmgVar.f);
                    this.d = kmgVar2;
                    kmgVar = kmgVar2;
                }
                return kmgVar.contains(obj);
            case 1:
                yrg yrgVar = (yrg) this.d;
                if (yrgVar == null) {
                    yrg yrgVar2 = new yrg(1, ((bsg) this).e);
                    this.d = yrgVar2;
                    yrgVar = yrgVar2;
                }
                return yrgVar.contains(obj);
            case 2:
                ptg ptgVar = (ptg) this.d;
                if (ptgVar == null) {
                    ptg ptgVar2 = new ptg(1, ((vtg) this).e);
                    this.d = ptgVar2;
                    ptgVar = ptgVar2;
                }
                return ptgVar.contains(obj);
            case 3:
                zvg zvgVar = (zvg) this.d;
                if (zvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    zvg zvgVar2 = new zvg(1, fwgVar.h, fwgVar.f);
                    this.d = zvgVar2;
                    zvgVar = zvgVar2;
                }
                return zvgVar.contains(obj);
            case 4:
                ekh ekhVar = (ekh) this.d;
                if (ekhVar == null) {
                    kkh kkhVar = (kkh) this;
                    ekh ekhVar2 = new ekh(1, kkhVar.h, kkhVar.f);
                    this.d = ekhVar2;
                    ekhVar = ekhVar2;
                }
                return ekhVar.contains(obj);
            case 5:
                yui yuiVar = (yui) this.d;
                if (yuiVar == null) {
                    yui yuiVar2 = new yui(1, ((fvi) this).e);
                    this.d = yuiVar2;
                    yuiVar = yuiVar2;
                }
                return yuiVar.contains(obj);
            default:
                njg njgVar = (njg) this.d;
                if (njgVar == null) {
                    njg njgVar2 = new njg(1, ((wjg) this).e);
                    this.d = njgVar2;
                    njgVar = njgVar2;
                }
                return njgVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                dmg dmgVar = (dmg) this.b;
                if (dmgVar != null) {
                    return dmgVar;
                }
                nmg nmgVar = (nmg) this;
                dmg dmgVar2 = new dmg(nmgVar, nmgVar.f, nmgVar.h);
                this.b = dmgVar2;
                return dmgVar2;
            case 1:
                rrg rrgVar = (rrg) this.b;
                if (rrgVar != null) {
                    return rrgVar;
                }
                bsg bsgVar = (bsg) this;
                rrg rrgVar2 = new rrg(bsgVar, bsgVar.e);
                this.b = rrgVar2;
                return rrgVar2;
            case 2:
                gtg gtgVar = (gtg) this.b;
                if (gtgVar != null) {
                    return gtgVar;
                }
                vtg vtgVar = (vtg) this;
                gtg gtgVar2 = new gtg(vtgVar, vtgVar.e);
                this.b = gtgVar2;
                return gtgVar2;
            case 3:
                qvg qvgVar = (qvg) this.b;
                if (qvgVar != null) {
                    return qvgVar;
                }
                fwg fwgVar = (fwg) this;
                qvg qvgVar2 = new qvg(fwgVar, fwgVar.f, fwgVar.h);
                this.b = qvgVar2;
                return qvgVar2;
            case 4:
                gjh gjhVar = (gjh) this.b;
                if (gjhVar != null) {
                    return gjhVar;
                }
                kkh kkhVar = (kkh) this;
                gjh gjhVar2 = new gjh(kkhVar, kkhVar.f, kkhVar.h);
                this.b = gjhVar2;
                return gjhVar2;
            case 5:
                aui auiVar = (aui) this.b;
                if (auiVar != null) {
                    return auiVar;
                }
                fvi fviVar = (fvi) this;
                aui auiVar2 = new aui(fviVar, fviVar.e);
                this.b = auiVar2;
                return auiVar2;
            default:
                xig xigVar = (xig) this.b;
                if (xigVar != null) {
                    return xigVar;
                }
                wjg wjgVar = (wjg) this;
                xig xigVar2 = new xig(wjgVar, wjgVar.e);
                this.b = xigVar2;
                return xigVar2;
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
                dmg dmgVar = (dmg) this.b;
                if (dmgVar == null) {
                    nmg nmgVar = (nmg) this;
                    dmg dmgVar2 = new dmg(nmgVar, nmgVar.f, nmgVar.h);
                    this.b = dmgVar2;
                    dmgVar = dmgVar2;
                }
                Iterator it = dmgVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                rrg rrgVar = (rrg) this.b;
                if (rrgVar == null) {
                    bsg bsgVar = (bsg) this;
                    rrg rrgVar2 = new rrg(bsgVar, bsgVar.e);
                    this.b = rrgVar2;
                    rrgVar = rrgVar2;
                }
                Iterator it2 = rrgVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                gtg gtgVar = (gtg) this.b;
                if (gtgVar == null) {
                    vtg vtgVar = (vtg) this;
                    gtg gtgVar2 = new gtg(vtgVar, vtgVar.e);
                    this.b = gtgVar2;
                    gtgVar = gtgVar2;
                }
                Iterator it3 = gtgVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                qvg qvgVar = (qvg) this.b;
                if (qvgVar == null) {
                    fwg fwgVar = (fwg) this;
                    qvg qvgVar2 = new qvg(fwgVar, fwgVar.f, fwgVar.h);
                    this.b = qvgVar2;
                    qvgVar = qvgVar2;
                }
                Iterator it4 = qvgVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                gjh gjhVar = (gjh) this.b;
                if (gjhVar == null) {
                    kkh kkhVar = (kkh) this;
                    gjh gjhVar2 = new gjh(kkhVar, kkhVar.f, kkhVar.h);
                    this.b = gjhVar2;
                    gjhVar = gjhVar2;
                }
                Iterator it5 = gjhVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                aui auiVar = (aui) this.b;
                if (auiVar == null) {
                    fvi fviVar = (fvi) this;
                    aui auiVar2 = new aui(fviVar, fviVar.e);
                    this.b = auiVar2;
                    auiVar = auiVar2;
                }
                Iterator it6 = auiVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                xig xigVar = (xig) this.b;
                if (xigVar == null) {
                    wjg wjgVar = (wjg) this;
                    xig xigVar2 = new xig(wjgVar, wjgVar.e);
                    this.b = xigVar2;
                    xigVar = xigVar2;
                }
                Iterator it7 = xigVar.iterator();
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
                if (((nmg) this).size() == 0) {
                }
                break;
            case 3:
                if (((fwg) this).size() == 0) {
                }
                break;
            case 4:
                if (((kkh) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                gmg gmgVar = (gmg) this.c;
                if (gmgVar != null) {
                    return gmgVar;
                }
                nmg nmgVar = (nmg) this;
                gmg gmgVar2 = new gmg(nmgVar, new kmg(0, nmgVar.h, nmgVar.f));
                this.c = gmgVar2;
                return gmgVar2;
            case 1:
                vrg vrgVar = (vrg) this.c;
                if (vrgVar != null) {
                    return vrgVar;
                }
                bsg bsgVar = (bsg) this;
                vrg vrgVar2 = new vrg(bsgVar, new yrg(0, bsgVar.e));
                this.c = vrgVar2;
                return vrgVar2;
            case 2:
                ltg ltgVar = (ltg) this.c;
                if (ltgVar != null) {
                    return ltgVar;
                }
                vtg vtgVar = (vtg) this;
                ltg ltgVar2 = new ltg(vtgVar, new ptg(0, vtgVar.e));
                this.c = ltgVar2;
                return ltgVar2;
            case 3:
                wvg wvgVar = (wvg) this.c;
                if (wvgVar != null) {
                    return wvgVar;
                }
                fwg fwgVar = (fwg) this;
                wvg wvgVar2 = new wvg(fwgVar, new zvg(0, fwgVar.h, fwgVar.f));
                this.c = wvgVar2;
                return wvgVar2;
            case 4:
                yjh yjhVar = (yjh) this.c;
                if (yjhVar != null) {
                    return yjhVar;
                }
                kkh kkhVar = (kkh) this;
                yjh yjhVar2 = new yjh(kkhVar, new ekh(0, kkhVar.h, kkhVar.f));
                this.c = yjhVar2;
                return yjhVar2;
            case 5:
                pui puiVar = (pui) this.c;
                if (puiVar != null) {
                    return puiVar;
                }
                fvi fviVar = (fvi) this;
                pui puiVar2 = new pui(fviVar, new yui(0, fviVar.e));
                this.c = puiVar2;
                return puiVar2;
            default:
                ljg ljgVar = (ljg) this.c;
                if (ljgVar != null) {
                    return ljgVar;
                }
                wjg wjgVar = (wjg) this;
                ljg ljgVar2 = new ljg(wjgVar, new njg(0, wjgVar.e));
                this.c = ljgVar2;
                return ljgVar2;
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
                int i = ((nmg) this).h;
                if (i < 0) {
                    qf6.j(loa.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((dmg) entrySet()).iterator();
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
                Iterator it2 = ((rrg) entrySet()).iterator();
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
                Iterator it3 = ((gtg) entrySet()).iterator();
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
                int i2 = ((fwg) this).h;
                if (i2 < 0) {
                    qf6.j(loa.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((qvg) entrySet()).iterator();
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
                int i3 = ((kkh) this).h;
                if (i3 < 0) {
                    qf6.j(loa.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((gjh) entrySet()).iterator();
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
                Iterator it6 = ((aui) entrySet()).iterator();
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
                Iterator it7 = ((xig) entrySet()).iterator();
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
                kmg kmgVar = (kmg) this.d;
                if (kmgVar != null) {
                    return kmgVar;
                }
                nmg nmgVar = (nmg) this;
                kmg kmgVar2 = new kmg(1, nmgVar.h, nmgVar.f);
                this.d = kmgVar2;
                return kmgVar2;
            case 1:
                yrg yrgVar = (yrg) this.d;
                if (yrgVar != null) {
                    return yrgVar;
                }
                yrg yrgVar2 = new yrg(1, ((bsg) this).e);
                this.d = yrgVar2;
                return yrgVar2;
            case 2:
                ptg ptgVar = (ptg) this.d;
                if (ptgVar != null) {
                    return ptgVar;
                }
                ptg ptgVar2 = new ptg(1, ((vtg) this).e);
                this.d = ptgVar2;
                return ptgVar2;
            case 3:
                zvg zvgVar = (zvg) this.d;
                if (zvgVar != null) {
                    return zvgVar;
                }
                fwg fwgVar = (fwg) this;
                zvg zvgVar2 = new zvg(1, fwgVar.h, fwgVar.f);
                this.d = zvgVar2;
                return zvgVar2;
            case 4:
                ekh ekhVar = (ekh) this.d;
                if (ekhVar != null) {
                    return ekhVar;
                }
                kkh kkhVar = (kkh) this;
                ekh ekhVar2 = new ekh(1, kkhVar.h, kkhVar.f);
                this.d = ekhVar2;
                return ekhVar2;
            case 5:
                yui yuiVar = (yui) this.d;
                if (yuiVar != null) {
                    return yuiVar;
                }
                yui yuiVar2 = new yui(1, ((fvi) this).e);
                this.d = yuiVar2;
                return yuiVar2;
            default:
                njg njgVar = (njg) this.d;
                if (njgVar != null) {
                    return njgVar;
                }
                njg njgVar2 = new njg(1, ((wjg) this).e);
                this.d = njgVar2;
                return njgVar2;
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
