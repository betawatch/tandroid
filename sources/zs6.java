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
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zs6 extends xrg {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final gt6 e = new gt6(new wki((byte) 21), new lo7());
    public final ArrayDeque f;

    public zs6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof xs6) {
                list.add(((xs6) obj).a);
            } else if (obj instanceof ys6) {
                C((ys6) obj, list, i);
            }
        }
    }

    public static int B(rq6 rq6Var) {
        nie nieVar;
        String str;
        rq6 rq6Var2 = (rq6) rq6Var.c;
        if (!(rq6Var2 instanceof n88)) {
            return -1;
        }
        rq6 rq6Var3 = (rq6) rq6Var2.c;
        if (!(rq6Var3 instanceof nie) || (str = (nieVar = (nie) rq6Var3).g) == null) {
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
        nieVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(ys6 ys6Var, List list, int i) {
        String str;
        wo5 wo5Var = ys6Var.a;
        ArrayList arrayList = ys6Var.c;
        String str2 = wo5Var.a;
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
            case ex7.w1 /* 112 */:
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
                    TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
                    Map map = wo5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof ys6;
                        if (z) {
                            ys6 ys6Var2 = (ys6) obj;
                            if ("summary".equalsIgnoreCase(ys6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, ys6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : dt6.l(trim);
                            }
                        }
                        if (obj instanceof xs6) {
                            arrayList2.add(((xs6) obj).a);
                        } else if (z) {
                            C((ys6) obj, arrayList2, i + 1);
                        }
                    }
                    pageblockdetails.blocks.addAll(arrayList2);
                    list.add(pageblockdetails);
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
            if (obj instanceof xs6) {
                TL_iv.PageBlock pageBlock = ((xs6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(dt6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(dt6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(dt6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof ys6) {
                w(sb, ((ys6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wo5 wo5Var = (wo5) it.next();
            arrayList.add(wo5Var);
            ArrayList arrayList2 = wo5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // xrg
    public final void a(km0 km0Var) {
        for (TL_iv.RichText richText : dt6.p(dt6.n(km0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // xrg
    public final void b(a31 a31Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (rq6 rq6Var = (rq6) a31Var.c; rq6Var != null; rq6Var = (rq6) rq6Var.f) {
            if (rq6Var instanceof ie6) {
                int B = B(rq6Var);
                ckc ckcVar = new ckc();
                if (B >= 0) {
                    ckcVar.checkbox = true;
                    ckcVar.checked = B == 1;
                }
                ckcVar.text = dt6.b(dt6.n(rq6Var, pageblocklist));
                pageblocklist.items.add(ckcVar);
            }
        }
        x(pageblocklist);
    }

    @Override // xrg
    public final void f(gf4 gf4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = dt6.b(dt6.l(gf4Var.k));
        String str = gf4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // xrg
    public final void g(dm5 dm5Var) {
        TL_iv.RichText b = dt6.b(dt6.n(dm5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (dm5Var.g) {
            case 1:
                TL_iv.pageBlockHeading1 pageblockheading1 = new TL_iv.pageBlockHeading1();
                pageblockheading1.text = b;
                x(pageblockheading1);
                break;
            case 2:
                TL_iv.pageBlockHeading2 pageblockheading2 = new TL_iv.pageBlockHeading2();
                pageblockheading2.text = b;
                x(pageblockheading2);
                break;
            case 3:
                TL_iv.pageBlockHeading3 pageblockheading3 = new TL_iv.pageBlockHeading3();
                pageblockheading3.text = b;
                x(pageblockheading3);
                break;
            case 4:
                TL_iv.pageBlockHeading4 pageblockheading4 = new TL_iv.pageBlockHeading4();
                pageblockheading4.text = b;
                x(pageblockheading4);
                break;
            case 5:
                TL_iv.pageBlockHeading5 pageblockheading5 = new TL_iv.pageBlockHeading5();
                pageblockheading5.text = b;
                x(pageblockheading5);
                break;
            case 6:
                TL_iv.pageBlockHeading6 pageblockheading6 = new TL_iv.pageBlockHeading6();
                pageblockheading6.text = b;
                x(pageblockheading6);
                break;
            default:
                TL_iv.pageBlockHeader pageblockheader = new TL_iv.pageBlockHeader();
                pageblockheader.text = b;
                x(pageblockheader);
                break;
        }
    }

    @Override // xrg
    public final void h(to5 to5Var) {
        StringBuilder sb = this.d;
        String str = to5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            ug4.g(th, true);
            sb.append(str);
        }
    }

    @Override // xrg
    public final void j(cw5 cw5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = dt6.b(dt6.l(cw5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // xrg
    public final void k(be6 be6Var) {
        if (!(be6Var instanceof dge)) {
            if (!(be6Var instanceof x16)) {
                v(be6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = dt6.h(((x16) be6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (rq6 rq6Var = (rq6) ((dge) be6Var).c; rq6Var != null; rq6Var = (rq6) rq6Var.f) {
            boolean z = rq6Var instanceof oge;
            if (z || (rq6Var instanceof fge)) {
                for (rq6 rq6Var2 = (rq6) rq6Var.c; rq6Var2 != null; rq6Var2 = (rq6) rq6Var2.f) {
                    if (rq6Var2 instanceof ehe) {
                        ArrayList<jkc> arrayList = pageblocktable.rows;
                        jkc jkcVar = new jkc();
                        for (rq6 rq6Var3 = (rq6) ((ehe) rq6Var2).c; rq6Var3 != null; rq6Var3 = (rq6) rq6Var3.f) {
                            if (rq6Var3 instanceof mge) {
                                ArrayList<ikc> arrayList2 = jkcVar.cells;
                                mge mgeVar = (mge) rq6Var3;
                                ikc ikcVar = new ikc();
                                ikcVar.header = z || mgeVar.g;
                                kge kgeVar = mgeVar.h;
                                if (kgeVar == kge.b) {
                                    ikcVar.align_center = true;
                                } else if (kgeVar == kge.c) {
                                    ikcVar.align_right = true;
                                }
                                ikcVar.text = dt6.b(dt6.n(mgeVar, null));
                                ikcVar.flags |= 128;
                                arrayList2.add(ikcVar);
                            }
                        }
                        arrayList.add(jkcVar);
                    }
                }
            }
        }
        x(pageblocktable);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    @Override // xrg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(p48 p48Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((im0) ((rq6) p48Var.b)) instanceof ys3;
        int i = p48Var.g;
        for (rq6 rq6Var = (rq6) p48Var.c; rq6Var != null; rq6Var = (rq6) rq6Var.f) {
            if (rq6Var instanceof ie6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(rq6Var);
                        gkc gkcVar = new gkc();
                        if (B >= 0) {
                            gkcVar.checkbox = true;
                            gkcVar.checked = B == 1;
                        }
                        gkcVar.num = valueOf;
                        gkcVar.text = dt6.b(dt6.n(rq6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(gkcVar);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(rq6Var);
                gkc gkcVar2 = new gkc();
                if (B >= 0) {
                }
                gkcVar2.num = valueOf;
                gkcVar2.text = dt6.b(dt6.n(rq6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(gkcVar2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // xrg
    public final void n(n88 n88Var) {
        for (TL_iv.RichText richText : dt6.p(dt6.n(n88Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // xrg
    public final void p(ile ileVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new xs6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            gt6 gt6Var = this.e;
            int length = sb.length();
            wo5 wo5Var = gt6Var.b;
            while (true) {
                wo5 wo5Var2 = wo5Var.e;
                if (wo5Var2 == null) {
                    break;
                } else {
                    wo5Var = wo5Var2;
                }
            }
            if (length > -1) {
                wo5Var.b(length);
            }
            ArrayList arrayList2 = wo5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            gt6Var.b = new wo5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            ug4.g(th, true);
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
            xs6 xs6Var = (xs6) obj;
            hashMap.put(Integer.valueOf(xs6Var.b), xs6Var);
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
            wo5 wo5Var3 = (wo5) obj2;
            treeSet.add(Integer.valueOf(wo5Var3.b));
            treeSet.add(Integer.valueOf(wo5Var3.d));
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
                    arrayList5.add((xs6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = dt6.b(dt6.l(trim));
                        arrayList5.add(new xs6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new wf6((byte) 7));
        ys6 ys6Var = new ys6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(ys6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            xs6 xs6Var2 = (xs6) obj3;
            while (i3 < arrayList3.size() && ((wo5) arrayList3.get(i3)).b <= xs6Var2.b) {
                int i5 = i3 + 1;
                wo5 wo5Var4 = (wo5) arrayList3.get(i3);
                int i6 = wo5Var4.d;
                int i7 = wo5Var4.b;
                if (i6 >= xs6Var2.b) {
                    while (arrayDeque.peek() != ys6Var && ((ys6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    ys6 ys6Var2 = new ys6(wo5Var4, wo5Var4.d);
                    ((ys6) arrayDeque.peek()).c.add(ys6Var2);
                    arrayDeque.push(ys6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != ys6Var && ((ys6) arrayDeque.peek()).b <= xs6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = xs6Var2.a;
            ((ys6) arrayDeque.peek()).c.add(xs6Var2);
        }
        A(ys6Var.c, this.a, 0);
    }
}
