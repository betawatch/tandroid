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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wo6 extends axd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final dp6 e = new dp6(new wgf((byte) 20), new gl2((byte) 28));
    public final ArrayDeque f;

    public wo6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof uo6) {
                list.add(((uo6) obj).a);
            } else if (obj instanceof vo6) {
                C((vo6) obj, list, i);
            }
        }
    }

    public static int B(xm6 xm6Var) {
        nqb nqbVar;
        String str;
        xm6 xm6Var2 = (xm6) xm6Var.c;
        if (!(xm6Var2 instanceof y28)) {
            return -1;
        }
        xm6 xm6Var3 = (xm6) xm6Var2.c;
        if (!(xm6Var3 instanceof nqb) || (str = (nqbVar = (nqb) xm6Var3).g) == null) {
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
        nqbVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(vo6 vo6Var, List list, int i) {
        String str;
        bm5 bm5Var = vo6Var.a;
        ArrayList arrayList = vo6Var.c;
        String str2 = bm5Var.a;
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
            case ds7.w1 /* 112 */:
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
                    Map map = bm5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof vo6;
                        if (z) {
                            vo6 vo6Var2 = (vo6) obj;
                            if ("summary".equalsIgnoreCase(vo6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, vo6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : ap6.l(trim);
                            }
                        }
                        if (obj instanceof uo6) {
                            arrayList2.add(((uo6) obj).a);
                        } else if (z) {
                            C((vo6) obj, arrayList2, i + 1);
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
            if (obj instanceof uo6) {
                TL_iv.PageBlock pageBlock = ((uo6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ap6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ap6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(ap6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof vo6) {
                w(sb, ((vo6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bm5 bm5Var = (bm5) it.next();
            arrayList.add(bm5Var);
            ArrayList arrayList2 = bm5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // axd
    public final void a(gl0 gl0Var) {
        for (TL_iv.RichText richText : ap6.p(ap6.n(gl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // axd
    public final void b(e21 e21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (xm6 xm6Var = (xm6) e21Var.c; xm6Var != null; xm6Var = (xm6) xm6Var.f) {
            if (xm6Var instanceof gb6) {
                int B = B(xm6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = ap6.b(ap6.n(xm6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // axd
    public final void f(gd4 gd4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ap6.b(ap6.l(gd4Var.k));
        String str = gd4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // axd
    public final void g(hj5 hj5Var) {
        TL_iv.RichText b = ap6.b(ap6.n(hj5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (hj5Var.g) {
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

    @Override // axd
    public final void h(yl5 yl5Var) {
        StringBuilder sb = this.d;
        String str = yl5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            ue4.g(th, true);
            sb.append(str);
        }
    }

    @Override // axd
    public final void j(dt5 dt5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = ap6.b(ap6.l(dt5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // axd
    public final void k(za6 za6Var) {
        if (!(za6Var instanceof vnb)) {
            if (!(za6Var instanceof py5)) {
                v(za6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = ap6.h(((py5) za6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (xm6 xm6Var = (xm6) ((vnb) za6Var).c; xm6Var != null; xm6Var = (xm6) xm6Var.f) {
            boolean z = xm6Var instanceof gob;
            if (z || (xm6Var instanceof xnb)) {
                for (xm6 xm6Var2 = (xm6) xm6Var.c; xm6Var2 != null; xm6Var2 = (xm6) xm6Var2.f) {
                    if (xm6Var2 instanceof xob) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (xm6 xm6Var3 = (xm6) ((xob) xm6Var2).c; xm6Var3 != null; xm6Var3 = (xm6) xm6Var3.f) {
                            if (xm6Var3 instanceof eob) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                eob eobVar = (eob) xm6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || eobVar.g;
                                cob cobVar = eobVar.h;
                                if (cobVar == cob.b) {
                                    pagetablecell.align_center = true;
                                } else if (cobVar == cob.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = ap6.b(ap6.n(eobVar, null));
                                pagetablecell.flags |= 128;
                                arrayList2.add(pagetablecell);
                            }
                        }
                        arrayList.add(pagetablerow);
                    }
                }
            }
        }
        x(pageblocktable);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    @Override // axd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(az7 az7Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((el0) ((xm6) az7Var.b)) instanceof jr3;
        int i = az7Var.g;
        for (xm6 xm6Var = (xm6) az7Var.c; xm6Var != null; xm6Var = (xm6) xm6Var.f) {
            if (xm6Var instanceof gb6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(xm6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = ap6.b(ap6.n(xm6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(xm6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = ap6.b(ap6.n(xm6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // axd
    public final void n(y28 y28Var) {
        for (TL_iv.RichText richText : ap6.p(ap6.n(y28Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // axd
    public final void p(ftb ftbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new uo6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            dp6 dp6Var = this.e;
            int length = sb.length();
            bm5 bm5Var = dp6Var.b;
            while (true) {
                bm5 bm5Var2 = bm5Var.e;
                if (bm5Var2 == null) {
                    break;
                } else {
                    bm5Var = bm5Var2;
                }
            }
            if (length > -1) {
                bm5Var.b(length);
            }
            ArrayList arrayList2 = bm5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            dp6Var.b = new bm5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            ue4.g(th, true);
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
            uo6 uo6Var = (uo6) obj;
            hashMap.put(Integer.valueOf(uo6Var.b), uo6Var);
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
            bm5 bm5Var3 = (bm5) obj2;
            treeSet.add(Integer.valueOf(bm5Var3.b));
            treeSet.add(Integer.valueOf(bm5Var3.d));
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
                    arrayList5.add((uo6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = ap6.b(ap6.l(trim));
                        arrayList5.add(new uo6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new cd6((byte) 2));
        vo6 vo6Var = new vo6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(vo6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            uo6 uo6Var2 = (uo6) obj3;
            while (i3 < arrayList3.size() && ((bm5) arrayList3.get(i3)).b <= uo6Var2.b) {
                int i5 = i3 + 1;
                bm5 bm5Var4 = (bm5) arrayList3.get(i3);
                int i6 = bm5Var4.d;
                int i7 = bm5Var4.b;
                if (i6 >= uo6Var2.b) {
                    while (arrayDeque.peek() != vo6Var && ((vo6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    vo6 vo6Var2 = new vo6(bm5Var4, bm5Var4.d);
                    ((vo6) arrayDeque.peek()).c.add(vo6Var2);
                    arrayDeque.push(vo6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != vo6Var && ((vo6) arrayDeque.peek()).b <= uo6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = uo6Var2.a;
            ((vo6) arrayDeque.peek()).c.add(uo6Var2);
        }
        A(vo6Var.c, this.a, 0);
    }
}
