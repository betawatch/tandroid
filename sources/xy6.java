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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class xy6 extends lee {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final ez6 e = new ez6(new wuf((byte) 21), new o7g((byte) 28));
    public final ArrayDeque f;

    public xy6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof vy6) {
                list.add(((vy6) obj).a);
            } else if (obj instanceof wy6) {
                C((wy6) obj, list, i);
            }
        }
    }

    public static int B(lw6 lw6Var) {
        a5c a5cVar;
        String str;
        lw6 lw6Var2 = (lw6) lw6Var.c;
        if (!(lw6Var2 instanceof ue8)) {
            return -1;
        }
        lw6 lw6Var3 = (lw6) lw6Var2.c;
        if (!(lw6Var3 instanceof a5c) || (str = (a5cVar = (a5c) lw6Var3).g) == null) {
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
        a5cVar.g = str.substring(i);
        return i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void C(wy6 wy6Var, List list, int i) {
        String str;
        su5 su5Var = wy6Var.a;
        ArrayList arrayList = wy6Var.c;
        String str2 = su5Var.a;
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
            case j38.w1 /* 112 */:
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
                    Map map = su5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof wy6;
                        if (z) {
                            wy6 wy6Var2 = (wy6) obj;
                            if ("summary".equalsIgnoreCase(wy6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, wy6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : bz6.l(trim);
                            }
                        }
                        if (obj instanceof vy6) {
                            arrayList2.add(((vy6) obj).a);
                        } else if (z) {
                            C((wy6) obj, arrayList2, i + 1);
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
            if (obj instanceof vy6) {
                TL_iv.PageBlock pageBlock = ((vy6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bz6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bz6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bz6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof wy6) {
                w(sb, ((wy6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            su5 su5Var = (su5) it.next();
            arrayList.add(su5Var);
            ArrayList arrayList2 = su5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // lee
    public final void a(kn0 kn0Var) {
        for (TL_iv.RichText richText : bz6.p(bz6.n(kn0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // lee
    public final void b(h41 h41Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (lw6 lw6Var = (lw6) h41Var.c; lw6Var != null; lw6Var = (lw6) lw6Var.f) {
            if (lw6Var instanceof pk6) {
                int B = B(lw6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = bz6.b(bz6.n(lw6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // lee
    public final void f(fj4 fj4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = bz6.b(bz6.l(fj4Var.k));
        String str = fj4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // lee
    public final void g(zr5 zr5Var) {
        TL_iv.RichText b = bz6.b(bz6.n(zr5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (zr5Var.g) {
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

    @Override // lee
    public final void h(pu5 pu5Var) {
        StringBuilder sb = this.d;
        String str = pu5Var.g;
        if (str == null) {
            return;
        }
        try {
            this.e.b(sb, str);
        } catch (Throwable th) {
            tk4.g(th, true);
            sb.append(str);
        }
    }

    @Override // lee
    public final void j(y16 y16Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = bz6.b(bz6.l(y16Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // lee
    public final void k(ik6 ik6Var) {
        if (!(ik6Var instanceof k2c)) {
            if (!(ik6Var instanceof w76)) {
                v(ik6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = bz6.h(((w76) ik6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (lw6 lw6Var = (lw6) ((k2c) ik6Var).c; lw6Var != null; lw6Var = (lw6) lw6Var.f) {
            boolean z = lw6Var instanceof v2c;
            if (z || (lw6Var instanceof m2c)) {
                for (lw6 lw6Var2 = (lw6) lw6Var.c; lw6Var2 != null; lw6Var2 = (lw6) lw6Var2.f) {
                    if (lw6Var2 instanceof m3c) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (lw6 lw6Var3 = (lw6) ((m3c) lw6Var2).c; lw6Var3 != null; lw6Var3 = (lw6) lw6Var3.f) {
                            if (lw6Var3 instanceof t2c) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                t2c t2cVar = (t2c) lw6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || t2cVar.g;
                                r2c r2cVar = t2cVar.h;
                                if (r2cVar == r2c.b) {
                                    pagetablecell.align_center = true;
                                } else if (r2cVar == r2c.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = bz6.b(bz6.n(t2cVar, null));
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
    @Override // lee
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(ta8 ta8Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((in0) ((lw6) ta8Var.b)) instanceof ew3;
        int i = ta8Var.g;
        for (lw6 lw6Var = (lw6) ta8Var.c; lw6Var != null; lw6Var = (lw6) lw6Var.f) {
            if (lw6Var instanceof pk6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(lw6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = bz6.b(bz6.n(lw6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(lw6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = bz6.b(bz6.n(lw6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // lee
    public final void n(ue8 ue8Var) {
        for (TL_iv.RichText richText : bz6.p(bz6.n(ue8Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // lee
    public final void p(u7c u7cVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new vy6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            ez6 ez6Var = this.e;
            int length = sb.length();
            su5 su5Var = ez6Var.b;
            while (true) {
                su5 su5Var2 = su5Var.e;
                if (su5Var2 == null) {
                    break;
                } else {
                    su5Var = su5Var2;
                }
            }
            if (length > -1) {
                su5Var.b(length);
            }
            ArrayList arrayList2 = su5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            ez6Var.b = new su5("", 0, Collections.EMPTY_MAP, null);
        } catch (Throwable th) {
            tk4.g(th, true);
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
            vy6 vy6Var = (vy6) obj;
            hashMap.put(Integer.valueOf(vy6Var.b), vy6Var);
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
            su5 su5Var3 = (su5) obj2;
            treeSet.add(Integer.valueOf(su5Var3.b));
            treeSet.add(Integer.valueOf(su5Var3.d));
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
                    arrayList5.add((vy6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = bz6.b(bz6.l(trim));
                        arrayList5.add(new vy6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new jm6((byte) 3));
        wy6 wy6Var = new wy6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(wy6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            vy6 vy6Var2 = (vy6) obj3;
            while (i3 < arrayList3.size() && ((su5) arrayList3.get(i3)).b <= vy6Var2.b) {
                int i5 = i3 + 1;
                su5 su5Var4 = (su5) arrayList3.get(i3);
                int i6 = su5Var4.d;
                int i7 = su5Var4.b;
                if (i6 >= vy6Var2.b) {
                    while (arrayDeque.peek() != wy6Var && ((wy6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    wy6 wy6Var2 = new wy6(su5Var4, su5Var4.d);
                    ((wy6) arrayDeque.peek()).c.add(wy6Var2);
                    arrayDeque.push(wy6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != wy6Var && ((wy6) arrayDeque.peek()).b <= vy6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = vy6Var2.a;
            ((wy6) arrayDeque.peek()).c.add(vy6Var2);
        }
        A(wy6Var.c, this.a, 0);
    }
}
