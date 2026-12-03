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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yo6 extends axd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final fp6 e = new fp6(new wgf((byte) 20), new hl2((byte) 28));
    public final ArrayDeque f;

    public yo6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof wo6) {
                list.add(((wo6) obj).a);
            } else if (obj instanceof xo6) {
                C((xo6) obj, list, i);
            }
        }
    }

    public static int B(zm6 zm6Var) {
        oqb oqbVar;
        String str;
        zm6 zm6Var2 = (zm6) zm6Var.c;
        if (!(zm6Var2 instanceof z28)) {
            return -1;
        }
        zm6 zm6Var3 = (zm6) zm6Var2.c;
        if (!(zm6Var3 instanceof oqb) || (str = (oqbVar = (oqb) zm6Var3).g) == null) {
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
        oqbVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(xo6 xo6Var, List list, int i) {
        String str;
        dm5 dm5Var = xo6Var.a;
        ArrayList arrayList = xo6Var.c;
        String str2 = dm5Var.a;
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
            case es7.w1 /* 112 */:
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
                    Map map = dm5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof xo6;
                        if (z) {
                            xo6 xo6Var2 = (xo6) obj;
                            if ("summary".equalsIgnoreCase(xo6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, xo6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : cp6.l(trim);
                            }
                        }
                        if (obj instanceof wo6) {
                            arrayList2.add(((wo6) obj).a);
                        } else if (z) {
                            C((xo6) obj, arrayList2, i + 1);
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
            if (obj instanceof wo6) {
                TL_iv.PageBlock pageBlock = ((wo6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(cp6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(cp6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(cp6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof xo6) {
                w(sb, ((xo6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            dm5 dm5Var = (dm5) it.next();
            arrayList.add(dm5Var);
            ArrayList arrayList2 = dm5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // axd
    public final void a(hl0 hl0Var) {
        for (TL_iv.RichText richText : cp6.p(cp6.n(hl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // axd
    public final void b(f21 f21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (zm6 zm6Var = (zm6) f21Var.c; zm6Var != null; zm6Var = (zm6) zm6Var.f) {
            if (zm6Var instanceof ib6) {
                int B = B(zm6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = cp6.b(cp6.n(zm6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // axd
    public final void f(hd4 hd4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = cp6.b(cp6.l(hd4Var.k));
        String str = hd4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // axd
    public final void g(jj5 jj5Var) {
        TL_iv.RichText b = cp6.b(cp6.n(jj5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (jj5Var.g) {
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
    public final void h(am5 am5Var) {
        StringBuilder sb = this.d;
        String str = am5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            ve4.g(th, true);
            sb.append(str);
        }
    }

    @Override // axd
    public final void j(ft5 ft5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = cp6.b(cp6.l(ft5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // axd
    public final void k(bb6 bb6Var) {
        if (!(bb6Var instanceof wnb)) {
            if (!(bb6Var instanceof ry5)) {
                v(bb6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = cp6.h(((ry5) bb6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (zm6 zm6Var = (zm6) ((wnb) bb6Var).c; zm6Var != null; zm6Var = (zm6) zm6Var.f) {
            boolean z = zm6Var instanceof hob;
            if (z || (zm6Var instanceof ynb)) {
                for (zm6 zm6Var2 = (zm6) zm6Var.c; zm6Var2 != null; zm6Var2 = (zm6) zm6Var2.f) {
                    if (zm6Var2 instanceof yob) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (zm6 zm6Var3 = (zm6) ((yob) zm6Var2).c; zm6Var3 != null; zm6Var3 = (zm6) zm6Var3.f) {
                            if (zm6Var3 instanceof fob) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                fob fobVar = (fob) zm6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || fobVar.g;
                                dob dobVar = fobVar.h;
                                if (dobVar == dob.b) {
                                    pagetablecell.align_center = true;
                                } else if (dobVar == dob.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = cp6.b(cp6.n(fobVar, null));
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
    public final void m(bz7 bz7Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((fl0) ((zm6) bz7Var.b)) instanceof kr3;
        int i = bz7Var.g;
        for (zm6 zm6Var = (zm6) bz7Var.c; zm6Var != null; zm6Var = (zm6) zm6Var.f) {
            if (zm6Var instanceof ib6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(zm6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = cp6.b(cp6.n(zm6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(zm6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = cp6.b(cp6.n(zm6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // axd
    public final void n(z28 z28Var) {
        for (TL_iv.RichText richText : cp6.p(cp6.n(z28Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // axd
    public final void p(gtb gtbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new wo6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            fp6 fp6Var = this.e;
            int length = sb.length();
            dm5 dm5Var = fp6Var.b;
            while (true) {
                dm5 dm5Var2 = dm5Var.e;
                if (dm5Var2 == null) {
                    break;
                } else {
                    dm5Var = dm5Var2;
                }
            }
            if (length > -1) {
                dm5Var.b(length);
            }
            ArrayList arrayList2 = dm5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            fp6Var.b = new dm5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            ve4.g(th, true);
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
            wo6 wo6Var = (wo6) obj;
            hashMap.put(Integer.valueOf(wo6Var.b), wo6Var);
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
            dm5 dm5Var3 = (dm5) obj2;
            treeSet.add(Integer.valueOf(dm5Var3.b));
            treeSet.add(Integer.valueOf(dm5Var3.d));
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
                    arrayList5.add((wo6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = cp6.b(cp6.l(trim));
                        arrayList5.add(new wo6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new ed6((byte) 2));
        xo6 xo6Var = new xo6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(xo6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            wo6 wo6Var2 = (wo6) obj3;
            while (i3 < arrayList3.size() && ((dm5) arrayList3.get(i3)).b <= wo6Var2.b) {
                int i5 = i3 + 1;
                dm5 dm5Var4 = (dm5) arrayList3.get(i3);
                int i6 = dm5Var4.d;
                int i7 = dm5Var4.b;
                if (i6 >= wo6Var2.b) {
                    while (arrayDeque.peek() != xo6Var && ((xo6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    xo6 xo6Var2 = new xo6(dm5Var4, dm5Var4.d);
                    ((xo6) arrayDeque.peek()).c.add(xo6Var2);
                    arrayDeque.push(xo6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != xo6Var && ((xo6) arrayDeque.peek()).b <= wo6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = wo6Var2.a;
            ((xo6) arrayDeque.peek()).c.add(wo6Var2);
        }
        A(xo6Var.c, this.a, 0);
    }
}
