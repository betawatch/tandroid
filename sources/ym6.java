// default package

import j$.util.DesugarCollections;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ym6 extends fzg {
    public final ArrayList a;
    public qrc b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final fn6 e = new fn6(new cj2((byte) 22), new kfi());
    public final ArrayDeque f;

    public ym6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof wm6) {
                list.add(((wm6) obj).a);
            } else if (obj instanceof xm6) {
                C((xm6) obj, list, i);
            }
        }
    }

    public static int B(wk6 wk6Var) {
        ure ureVar;
        String str;
        wk6 wk6Var2 = (wk6) wk6Var.c;
        if (!(wk6Var2 instanceof n18)) {
            return -1;
        }
        wk6 wk6Var3 = (wk6) wk6Var2.c;
        if (!(wk6Var3 instanceof ure) || (str = (ureVar = (ure) wk6Var3).g) == null) {
            return -1;
        }
        int i = 3;
        if (str.length() < 3) {
            return -1;
        }
        int i2 = 0;
        if (str.charAt(0) != '[' || str.charAt(2) != ']') {
            return -1;
        }
        char charAt = str.charAt(1);
        if (charAt != ' ') {
            if (charAt != 'x' && charAt != 'X') {
                return -1;
            }
            i2 = 1;
        }
        if (str.length() > 3 && str.charAt(3) == ' ') {
            i = 4;
        }
        ureVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(xm6 xm6Var, List list, int i) {
        String str;
        uj5 uj5Var = xm6Var.a;
        ArrayList arrayList = xm6Var.c;
        String str2 = uj5Var.a;
        String lowerCase = str2 == null ? "" : str2.toLowerCase();
        if (i >= 64) {
            A(arrayList, list, i + 1);
        }
        switch (lowerCase.hashCode()) {
            case -1857640538:
                if (lowerCase.equals("summary")) {
                }
                A(arrayList, list, i + 1);
                break;
            case -1268861541:
                str = "footer";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case -1221270899:
                str = "header";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case -732377866:
                str = "article";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case jq7.w1 /* 112 */:
                str = "p";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 99473:
                str = "div";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 108835:
                str = "nav";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 3343801:
                str = "main";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 93111608:
                str = "aside";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            case 1557721666:
                if (lowerCase.equals("details")) {
                    ejc ejcVar = new ejc();
                    Map map = uj5Var.c;
                    int i2 = 0;
                    ejcVar.open = map != null && map.containsKey("open");
                    ejcVar.title = new fsc();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof xm6;
                        if (z) {
                            xm6 xm6Var2 = (xm6) obj;
                            if ("summary".equalsIgnoreCase(xm6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, xm6Var2.c);
                                String trim = sb.toString().trim();
                                ejcVar.title = trim.isEmpty() ? new fsc() : cn6.l(trim);
                            }
                        }
                        if (obj instanceof wm6) {
                            arrayList2.add(((wm6) obj).a);
                        } else if (z) {
                            C((xm6) obj, arrayList2, i + 1);
                        }
                    }
                    ejcVar.blocks.addAll(arrayList2);
                    list.add(ejcVar);
                    break;
                }
                A(arrayList, list, i + 1);
                break;
            case 1970241253:
                str = "section";
                lowerCase.equals(str);
                A(arrayList, list, i + 1);
                break;
            default:
                A(arrayList, list, i + 1);
                break;
        }
    }

    public static void w(StringBuilder sb, ArrayList arrayList) {
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (obj instanceof wm6) {
                oic oicVar = ((wm6) obj).a;
                if (oicVar instanceof akc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(cn6.o(((akc) oicVar).text));
                } else if (oicVar instanceof njc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(cn6.o(((njc) oicVar).text));
                } else if (oicVar instanceof ikc) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(cn6.o(((ikc) oicVar).text));
                }
            } else if (obj instanceof xm6) {
                w(sb, ((xm6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            uj5 uj5Var = (uj5) it.next();
            arrayList.add(uj5Var);
            ArrayList arrayList2 = uj5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // fzg
    public final void a(bm0 bm0Var) {
        for (qrc qrcVar : cn6.p(cn6.n(bm0Var, null))) {
            vic vicVar = new vic();
            vicVar.text = qrcVar;
            vicVar.caption_text = new fsc();
            x(vicVar);
        }
    }

    @Override // fzg
    public final void b(j21 j21Var) {
        vjc vjcVar = new vjc();
        for (wk6 wk6Var = (wk6) j21Var.c; wk6Var != null; wk6Var = (wk6) wk6Var.f) {
            if (wk6Var instanceof r86) {
                int B = B(wk6Var);
                vkc vkcVar = new vkc();
                if (B >= 0) {
                    vkcVar.checkbox = true;
                    vkcVar.checked = B == 1;
                }
                vkcVar.text = cn6.b(cn6.n(wk6Var, vjcVar));
                vjcVar.items.add(vkcVar);
            }
        }
        x(vjcVar);
    }

    @Override // fzg
    public final void f(kb4 kb4Var) {
        dkc dkcVar = new dkc();
        dkcVar.text = cn6.b(cn6.l(kb4Var.k));
        String str = kb4Var.j;
        if (str == null) {
            str = "";
        }
        dkcVar.language = str;
        x(dkcVar);
    }

    @Override // fzg
    public final void g(dh5 dh5Var) {
        qrc b = cn6.b(cn6.n(dh5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (dh5Var.g) {
            case 1:
                ojc ojcVar = new ojc();
                ojcVar.text = b;
                x(ojcVar);
                break;
            case 2:
                pjc pjcVar = new pjc();
                pjcVar.text = b;
                x(pjcVar);
                break;
            case 3:
                qjc qjcVar = new qjc();
                qjcVar.text = b;
                x(qjcVar);
                break;
            case 4:
                rjc rjcVar = new rjc();
                rjcVar.text = b;
                x(rjcVar);
                break;
            case 5:
                sjc sjcVar = new sjc();
                sjcVar.text = b;
                x(sjcVar);
                break;
            case 6:
                tjc tjcVar = new tjc();
                tjcVar.text = b;
                x(tjcVar);
                break;
            default:
                njc njcVar = new njc();
                njcVar.text = b;
                x(njcVar);
                break;
        }
    }

    @Override // fzg
    public final void h(rj5 rj5Var) {
        StringBuilder sb = this.d;
        String str = rj5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            xc4.g(th, true);
            sb.append(str);
        }
    }

    @Override // fzg
    public final void j(uq5 uq5Var) {
        dkc dkcVar = new dkc();
        dkcVar.text = cn6.b(cn6.l(uq5Var.g));
        dkcVar.language = "";
        x(dkcVar);
    }

    @Override // fzg
    public final void k(k86 k86Var) {
        if (!(k86Var instanceof lpe)) {
            if (!(k86Var instanceof jw5)) {
                v(k86Var);
                return;
            }
            oic akcVar = new akc();
            akcVar.text = cn6.h(((jw5) k86Var).g);
            x(akcVar);
            return;
        }
        kkc kkcVar = new kkc();
        kkcVar.bordered = true;
        kkcVar.title = new fsc();
        for (wk6 wk6Var = (wk6) ((lpe) k86Var).c; wk6Var != null; wk6Var = (wk6) wk6Var.f) {
            boolean z = wk6Var instanceof wpe;
            if (z || (wk6Var instanceof npe)) {
                for (wk6 wk6Var2 = (wk6) wk6Var.c; wk6Var2 != null; wk6Var2 = (wk6) wk6Var2.f) {
                    if (wk6Var2 instanceof mqe) {
                        ArrayList<elc> arrayList = kkcVar.rows;
                        elc elcVar = new elc();
                        for (wk6 wk6Var3 = (wk6) ((mqe) wk6Var2).c; wk6Var3 != null; wk6Var3 = (wk6) wk6Var3.f) {
                            if (wk6Var3 instanceof upe) {
                                ArrayList<dlc> arrayList2 = elcVar.cells;
                                upe upeVar = (upe) wk6Var3;
                                dlc dlcVar = new dlc();
                                dlcVar.header = z || upeVar.g;
                                spe speVar = upeVar.h;
                                if (speVar == spe.b) {
                                    dlcVar.align_center = true;
                                } else if (speVar == spe.c) {
                                    dlcVar.align_right = true;
                                }
                                dlcVar.text = cn6.b(cn6.n(upeVar, null));
                                arrayList2.add(dlcVar);
                            }
                        }
                        arrayList.add(elcVar);
                    }
                }
            }
        }
        x(kkcVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    @Override // fzg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(px7 px7Var) {
        String valueOf;
        int B;
        yjc yjcVar = new yjc();
        boolean z = ((zl0) ((wk6) px7Var.b)) instanceof zp3;
        int i = px7Var.g;
        for (wk6 wk6Var = (wk6) px7Var.c; wk6Var != null; wk6Var = (wk6) wk6Var.f) {
            if (wk6Var instanceof r86) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(wk6Var);
                        alc alcVar = new alc();
                        if (B >= 0) {
                            alcVar.checkbox = true;
                            alcVar.checked = B == 1;
                        }
                        alcVar.num = valueOf;
                        alcVar.text = cn6.b(cn6.n(wk6Var, yjcVar));
                        yjcVar.items.add(alcVar);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(wk6Var);
                alc alcVar2 = new alc();
                if (B >= 0) {
                }
                alcVar2.num = valueOf;
                alcVar2.text = cn6.b(cn6.n(wk6Var, yjcVar));
                yjcVar.items.add(alcVar2);
            }
        }
        x(yjcVar);
    }

    @Override // fzg
    public final void n(n18 n18Var) {
        for (qrc qrcVar : cn6.p(cn6.n(n18Var, null))) {
            akc akcVar = new akc();
            akcVar.text = qrcVar;
            x(akcVar);
        }
    }

    @Override // fzg
    public final void p(oue oueVar) {
        x(new fjc());
    }

    public final void x(oic oicVar) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new wm6(length, oicVar));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            fn6 fn6Var = this.e;
            int length = sb.length();
            uj5 uj5Var = fn6Var.b;
            while (true) {
                uj5 uj5Var2 = uj5Var.e;
                if (uj5Var2 == null) {
                    break;
                } else {
                    uj5Var = uj5Var2;
                }
            }
            if (length > -1) {
                uj5Var.b(length);
            }
            ArrayList arrayList2 = uj5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            fn6Var.b = new uj5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            xc4.g(th, true);
        }
        ArrayList arrayList3 = new ArrayList();
        z(arrayList3, arrayList);
        HashMap hashMap = new HashMap();
        ArrayList arrayList4 = this.c;
        int size = arrayList4.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList4.get(i);
            i++;
            wm6 wm6Var = (wm6) obj;
            hashMap.put(Integer.valueOf(wm6Var.b), wm6Var);
        }
        TreeSet treeSet = new TreeSet();
        treeSet.add(0);
        treeSet.add(Integer.valueOf(sb.length()));
        for (Integer num : hashMap.keySet()) {
            treeSet.add(num);
            treeSet.add(Integer.valueOf(num.intValue() + 1));
        }
        int size2 = arrayList3.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            uj5 uj5Var3 = (uj5) obj2;
            treeSet.add(Integer.valueOf(uj5Var3.b));
            treeSet.add(Integer.valueOf(uj5Var3.d));
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it = treeSet.iterator();
        Integer num2 = null;
        while (it.hasNext()) {
            Integer num3 = (Integer) it.next();
            if (num2 != null && num3.intValue() > num2.intValue()) {
                int intValue = num2.intValue();
                int intValue2 = num3.intValue();
                if (intValue2 - intValue == 1 && hashMap.containsKey(num2)) {
                    arrayList5.add((wm6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        akc akcVar = new akc();
                        akcVar.text = cn6.b(cn6.l(trim));
                        arrayList5.add(new wm6(intValue, akcVar));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ia6((byte) 7));
        xm6 xm6Var = new xm6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(xm6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            wm6 wm6Var2 = (wm6) obj3;
            while (i3 < arrayList3.size() && ((uj5) arrayList3.get(i3)).b <= wm6Var2.b) {
                int i5 = i3 + 1;
                uj5 uj5Var4 = (uj5) arrayList3.get(i3);
                int i6 = uj5Var4.d;
                int i7 = uj5Var4.b;
                if (i6 >= wm6Var2.b) {
                    while (arrayDeque.peek() != xm6Var && ((xm6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    xm6 xm6Var2 = new xm6(uj5Var4, uj5Var4.d);
                    ((xm6) arrayDeque.peek()).c.add(xm6Var2);
                    arrayDeque.push(xm6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != xm6Var && ((xm6) arrayDeque.peek()).b <= wm6Var2.b) {
                arrayDeque.pop();
            }
            oic oicVar = wm6Var2.a;
            ((xm6) arrayDeque.peek()).c.add(wm6Var2);
        }
        A(xm6Var.c, this.a, 0);
    }
}
