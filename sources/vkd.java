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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class vkd implements Map, Serializable, j$.util.Map {
    public final /* synthetic */ byte a;
    public transient AbstractCollection b;
    public transient AbstractCollection c;
    public transient AbstractCollection d;

    public /* synthetic */ vkd(byte b) {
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
        throw new UnsupportedOperationException("Method not decompiled: vkd.b(java.util.Set):void");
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
                jmd jmdVar = (jmd) this.d;
                if (jmdVar == null) {
                    mmd mmdVar = (mmd) this;
                    jmd jmdVar2 = new jmd(1, mmdVar.h, mmdVar.f);
                    this.d = jmdVar2;
                    jmdVar = jmdVar2;
                }
                return jmdVar.contains(obj);
            case 1:
                asd asdVar = (asd) this.d;
                if (asdVar == null) {
                    asd asdVar2 = new asd(1, ((dsd) this).e);
                    this.d = asdVar2;
                    asdVar = asdVar2;
                }
                return asdVar.contains(obj);
            case 2:
                qtd qtdVar = (qtd) this.d;
                if (qtdVar == null) {
                    qtd qtdVar2 = new qtd(1, ((wtd) this).e);
                    this.d = qtdVar2;
                    qtdVar = qtdVar2;
                }
                return qtdVar.contains(obj);
            case 3:
                awd awdVar = (awd) this.d;
                if (awdVar == null) {
                    gwd gwdVar = (gwd) this;
                    awd awdVar2 = new awd(1, gwdVar.h, gwdVar.f);
                    this.d = awdVar2;
                    awdVar = awdVar2;
                }
                return awdVar.contains(obj);
            case 4:
                hke hkeVar = (hke) this.d;
                if (hkeVar == null) {
                    nke nkeVar = (nke) this;
                    hke hkeVar2 = new hke(1, nkeVar.h, nkeVar.f);
                    this.d = hkeVar2;
                    hkeVar = hkeVar2;
                }
                return hkeVar.contains(obj);
            case 5:
                hvf hvfVar = (hvf) this.d;
                if (hvfVar == null) {
                    hvf hvfVar2 = new hvf(1, ((ovf) this).e);
                    this.d = hvfVar2;
                    hvfVar = hvfVar2;
                }
                return hvfVar.contains(obj);
            default:
                ijd ijdVar = (ijd) this.d;
                if (ijdVar == null) {
                    ijd ijdVar2 = new ijd(1, ((sjd) this).e);
                    this.d = ijdVar2;
                    ijdVar = ijdVar2;
                }
                return ijdVar.contains(obj);
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        switch (this.a) {
            case 0:
                cmd cmdVar = (cmd) this.b;
                if (cmdVar != null) {
                    return cmdVar;
                }
                mmd mmdVar = (mmd) this;
                cmd cmdVar2 = new cmd(mmdVar, mmdVar.f, mmdVar.h);
                this.b = cmdVar2;
                return cmdVar2;
            case 1:
                trd trdVar = (trd) this.b;
                if (trdVar != null) {
                    return trdVar;
                }
                dsd dsdVar = (dsd) this;
                trd trdVar2 = new trd(dsdVar, dsdVar.e);
                this.b = trdVar2;
                return trdVar2;
            case 2:
                htd htdVar = (htd) this.b;
                if (htdVar != null) {
                    return htdVar;
                }
                wtd wtdVar = (wtd) this;
                htd htdVar2 = new htd(wtdVar, wtdVar.e);
                this.b = htdVar2;
                return htdVar2;
            case 3:
                rvd rvdVar = (rvd) this.b;
                if (rvdVar != null) {
                    return rvdVar;
                }
                gwd gwdVar = (gwd) this;
                rvd rvdVar2 = new rvd(gwdVar, gwdVar.f, gwdVar.h);
                this.b = rvdVar2;
                return rvdVar2;
            case 4:
                jje jjeVar = (jje) this.b;
                if (jjeVar != null) {
                    return jjeVar;
                }
                nke nkeVar = (nke) this;
                jje jjeVar2 = new jje(nkeVar, nkeVar.f, nkeVar.h);
                this.b = jjeVar2;
                return jjeVar2;
            case 5:
                iuf iufVar = (iuf) this.b;
                if (iufVar != null) {
                    return iufVar;
                }
                ovf ovfVar = (ovf) this;
                iuf iufVar2 = new iuf(ovfVar, ovfVar.e);
                this.b = iufVar2;
                return iufVar2;
            default:
                sid sidVar = (sid) this.b;
                if (sidVar != null) {
                    return sidVar;
                }
                sjd sjdVar = (sjd) this;
                sid sidVar2 = new sid(sjdVar, sjdVar.e);
                this.b = sidVar2;
                return sidVar2;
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
                cmd cmdVar = (cmd) this.b;
                if (cmdVar == null) {
                    mmd mmdVar = (mmd) this;
                    cmd cmdVar2 = new cmd(mmdVar, mmdVar.f, mmdVar.h);
                    this.b = cmdVar2;
                    cmdVar = cmdVar2;
                }
                Iterator it = cmdVar.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    i += next != null ? next.hashCode() : 0;
                }
                return i;
            case 1:
                trd trdVar = (trd) this.b;
                if (trdVar == null) {
                    dsd dsdVar = (dsd) this;
                    trd trdVar2 = new trd(dsdVar, dsdVar.e);
                    this.b = trdVar2;
                    trdVar = trdVar2;
                }
                Iterator it2 = trdVar.iterator();
                int i2 = 0;
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    i2 += next2 != null ? next2.hashCode() : 0;
                }
                return i2;
            case 2:
                htd htdVar = (htd) this.b;
                if (htdVar == null) {
                    wtd wtdVar = (wtd) this;
                    htd htdVar2 = new htd(wtdVar, wtdVar.e);
                    this.b = htdVar2;
                    htdVar = htdVar2;
                }
                Iterator it3 = htdVar.iterator();
                int i3 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    i3 += next3 != null ? next3.hashCode() : 0;
                }
                return i3;
            case 3:
                rvd rvdVar = (rvd) this.b;
                if (rvdVar == null) {
                    gwd gwdVar = (gwd) this;
                    rvd rvdVar2 = new rvd(gwdVar, gwdVar.f, gwdVar.h);
                    this.b = rvdVar2;
                    rvdVar = rvdVar2;
                }
                Iterator it4 = rvdVar.iterator();
                int i4 = 0;
                while (it4.hasNext()) {
                    Object next4 = it4.next();
                    i4 += next4 != null ? next4.hashCode() : 0;
                }
                return i4;
            case 4:
                jje jjeVar = (jje) this.b;
                if (jjeVar == null) {
                    nke nkeVar = (nke) this;
                    jje jjeVar2 = new jje(nkeVar, nkeVar.f, nkeVar.h);
                    this.b = jjeVar2;
                    jjeVar = jjeVar2;
                }
                Iterator it5 = jjeVar.iterator();
                int i5 = 0;
                while (it5.hasNext()) {
                    Object next5 = it5.next();
                    i5 += next5 != null ? next5.hashCode() : 0;
                }
                return i5;
            case 5:
                iuf iufVar = (iuf) this.b;
                if (iufVar == null) {
                    ovf ovfVar = (ovf) this;
                    iuf iufVar2 = new iuf(ovfVar, ovfVar.e);
                    this.b = iufVar2;
                    iufVar = iufVar2;
                }
                Iterator it6 = iufVar.iterator();
                int i6 = 0;
                while (it6.hasNext()) {
                    Object next6 = it6.next();
                    i6 += next6 != null ? next6.hashCode() : 0;
                }
                return i6;
            default:
                sid sidVar = (sid) this.b;
                if (sidVar == null) {
                    sjd sjdVar = (sjd) this;
                    sid sidVar2 = new sid(sjdVar, sjdVar.e);
                    this.b = sidVar2;
                    sidVar = sidVar2;
                }
                Iterator it7 = sidVar.iterator();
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
                if (((mmd) this).size() == 0) {
                }
                break;
            case 3:
                if (((gwd) this).size() == 0) {
                }
                break;
            case 4:
                if (((nke) this).size() == 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Map
    public final Set keySet() {
        switch (this.a) {
            case 0:
                emd emdVar = (emd) this.c;
                if (emdVar != null) {
                    return emdVar;
                }
                mmd mmdVar = (mmd) this;
                emd emdVar2 = new emd(mmdVar, new jmd(0, mmdVar.h, mmdVar.f));
                this.c = emdVar2;
                return emdVar2;
            case 1:
                xrd xrdVar = (xrd) this.c;
                if (xrdVar != null) {
                    return xrdVar;
                }
                dsd dsdVar = (dsd) this;
                xrd xrdVar2 = new xrd(dsdVar, new asd(0, dsdVar.e));
                this.c = xrdVar2;
                return xrdVar2;
            case 2:
                mtd mtdVar = (mtd) this.c;
                if (mtdVar != null) {
                    return mtdVar;
                }
                wtd wtdVar = (wtd) this;
                mtd mtdVar2 = new mtd(wtdVar, new qtd(0, wtdVar.e));
                this.c = mtdVar2;
                return mtdVar2;
            case 3:
                xvd xvdVar = (xvd) this.c;
                if (xvdVar != null) {
                    return xvdVar;
                }
                gwd gwdVar = (gwd) this;
                xvd xvdVar2 = new xvd(gwdVar, new awd(0, gwdVar.h, gwdVar.f));
                this.c = xvdVar2;
                return xvdVar2;
            case 4:
                bke bkeVar = (bke) this.c;
                if (bkeVar != null) {
                    return bkeVar;
                }
                nke nkeVar = (nke) this;
                bke bkeVar2 = new bke(nkeVar, new hke(0, nkeVar.h, nkeVar.f));
                this.c = bkeVar2;
                return bkeVar2;
            case 5:
                yuf yufVar = (yuf) this.c;
                if (yufVar != null) {
                    return yufVar;
                }
                ovf ovfVar = (ovf) this;
                yuf yufVar2 = new yuf(ovfVar, new hvf(0, ovfVar.e));
                this.c = yufVar2;
                return yufVar2;
            default:
                gjd gjdVar = (gjd) this.c;
                if (gjdVar != null) {
                    return gjdVar;
                }
                sjd sjdVar = (sjd) this;
                gjd gjdVar2 = new gjd(sjdVar, new ijd(0, sjdVar.e));
                this.c = gjdVar2;
                return gjdVar2;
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
                int i = ((mmd) this).h;
                if (i < 0) {
                    ih6.i(gp9.k(i, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb = new StringBuilder((int) Math.min(i << 3, 1073741824L));
                sb.append('{');
                Iterator it = ((cmd) entrySet()).iterator();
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
                Iterator it2 = ((trd) entrySet()).iterator();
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
                Iterator it3 = ((htd) entrySet()).iterator();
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
                int i2 = ((gwd) this).h;
                if (i2 < 0) {
                    ih6.i(gp9.k(i2, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb4 = new StringBuilder((int) Math.min(i2 << 3, 1073741824L));
                sb4.append('{');
                Iterator it4 = ((rvd) entrySet()).iterator();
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
                int i3 = ((nke) this).h;
                if (i3 < 0) {
                    ih6.i(gp9.k(i3, "size cannot be negative but was: "));
                    return null;
                }
                StringBuilder sb5 = new StringBuilder((int) Math.min(i3 << 3, 1073741824L));
                sb5.append('{');
                Iterator it5 = ((jje) entrySet()).iterator();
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
                Iterator it6 = ((iuf) entrySet()).iterator();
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
                Iterator it7 = ((sid) entrySet()).iterator();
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
                jmd jmdVar = (jmd) this.d;
                if (jmdVar != null) {
                    return jmdVar;
                }
                mmd mmdVar = (mmd) this;
                jmd jmdVar2 = new jmd(1, mmdVar.h, mmdVar.f);
                this.d = jmdVar2;
                return jmdVar2;
            case 1:
                asd asdVar = (asd) this.d;
                if (asdVar != null) {
                    return asdVar;
                }
                asd asdVar2 = new asd(1, ((dsd) this).e);
                this.d = asdVar2;
                return asdVar2;
            case 2:
                qtd qtdVar = (qtd) this.d;
                if (qtdVar != null) {
                    return qtdVar;
                }
                qtd qtdVar2 = new qtd(1, ((wtd) this).e);
                this.d = qtdVar2;
                return qtdVar2;
            case 3:
                awd awdVar = (awd) this.d;
                if (awdVar != null) {
                    return awdVar;
                }
                gwd gwdVar = (gwd) this;
                awd awdVar2 = new awd(1, gwdVar.h, gwdVar.f);
                this.d = awdVar2;
                return awdVar2;
            case 4:
                hke hkeVar = (hke) this.d;
                if (hkeVar != null) {
                    return hkeVar;
                }
                nke nkeVar = (nke) this;
                hke hkeVar2 = new hke(1, nkeVar.h, nkeVar.f);
                this.d = hkeVar2;
                return hkeVar2;
            case 5:
                hvf hvfVar = (hvf) this.d;
                if (hvfVar != null) {
                    return hvfVar;
                }
                hvf hvfVar2 = new hvf(1, ((ovf) this).e);
                this.d = hvfVar2;
                return hvfVar2;
            default:
                ijd ijdVar = (ijd) this.d;
                if (ijdVar != null) {
                    return ijdVar;
                }
                ijd ijdVar2 = new ijd(1, ((sjd) this).e);
                this.d = ijdVar2;
                return ijdVar2;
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
