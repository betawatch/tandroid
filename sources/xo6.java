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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xo6 extends bxd {
    public final ArrayList a;
    public TL_iv.RichText b;
    public final ArrayList c = new ArrayList();
    public final StringBuilder d = new StringBuilder();
    public final ep6 e = new ep6(new xgf((byte) 20), new gl2((byte) 28));
    public final ArrayDeque f;

    public xo6(ArrayList arrayList, ArrayDeque arrayDeque) {
        this.a = arrayList;
        this.f = arrayDeque;
    }

    public static void A(ArrayList arrayList, List list, int i) {
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (obj instanceof vo6) {
                list.add(((vo6) obj).a);
            } else if (obj instanceof wo6) {
                C((wo6) obj, list, i);
            }
        }
    }

    public static int B(ym6 ym6Var) {
        oqb oqbVar;
        String str;
        ym6 ym6Var2 = (ym6) ym6Var.c;
        if (!(ym6Var2 instanceof z28)) {
            return -1;
        }
        ym6 ym6Var3 = (ym6) ym6Var2.c;
        if (!(ym6Var3 instanceof oqb) || (str = (oqbVar = (oqb) ym6Var3).g) == null) {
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
    public static void C(wo6 wo6Var, List list, int i) {
        String str;
        cm5 cm5Var = wo6Var.a;
        ArrayList arrayList = wo6Var.c;
        String str2 = cm5Var.a;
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
                    Map map = cm5Var.c;
                    int i2 = 0;
                    pageblockdetails.open = map != null && map.containsKey("open");
                    pageblockdetails.title = new TL_iv.textEmpty();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        boolean z = obj instanceof wo6;
                        if (z) {
                            wo6 wo6Var2 = (wo6) obj;
                            if ("summary".equalsIgnoreCase(wo6Var2.a.a)) {
                                StringBuilder sb = new StringBuilder();
                                w(sb, wo6Var2.c);
                                String trim = sb.toString().trim();
                                pageblockdetails.title = trim.isEmpty() ? new TL_iv.textEmpty() : bp6.l(trim);
                            }
                        }
                        if (obj instanceof vo6) {
                            arrayList2.add(((vo6) obj).a);
                        } else if (z) {
                            C((wo6) obj, arrayList2, i + 1);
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
            if (obj instanceof vo6) {
                TL_iv.PageBlock pageBlock = ((vo6) obj).a;
                if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bp6.o(((TL_iv.pageBlockParagraph) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockHeader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bp6.o(((TL_iv.pageBlockHeader) pageBlock).text));
                } else if (pageBlock instanceof TL_iv.pageBlockSubheader) {
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append(bp6.o(((TL_iv.pageBlockSubheader) pageBlock).text));
                }
            } else if (obj instanceof wo6) {
                w(sb, ((wo6) obj).c);
            }
        }
    }

    public static void z(ArrayList arrayList, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cm5 cm5Var = (cm5) it.next();
            arrayList.add(cm5Var);
            ArrayList arrayList2 = cm5Var.f;
            z(arrayList, arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2));
        }
    }

    @Override // bxd
    public final void a(gl0 gl0Var) {
        for (TL_iv.RichText richText : bp6.p(bp6.n(gl0Var, null))) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.text = richText;
            pageblockblockquote.caption = new TL_iv.textEmpty();
            x(pageblockblockquote);
        }
    }

    @Override // bxd
    public final void b(e21 e21Var) {
        TL_iv.pageBlockList pageblocklist = new TL_iv.pageBlockList();
        for (ym6 ym6Var = (ym6) e21Var.c; ym6Var != null; ym6Var = (ym6) ym6Var.f) {
            if (ym6Var instanceof hb6) {
                int B = B(ym6Var);
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                if (B >= 0) {
                    tL_pageListItemText.checkbox = true;
                    tL_pageListItemText.checked = B == 1;
                }
                tL_pageListItemText.text = bp6.b(bp6.n(ym6Var, pageblocklist));
                pageblocklist.items.add(tL_pageListItemText);
            }
        }
        x(pageblocklist);
    }

    @Override // bxd
    public final void f(hd4 hd4Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = bp6.b(bp6.l(hd4Var.k));
        String str = hd4Var.j;
        if (str == null) {
            str = "";
        }
        pageblockpreformatted.language = str;
        x(pageblockpreformatted);
    }

    @Override // bxd
    public final void g(ij5 ij5Var) {
        TL_iv.RichText b = bp6.b(bp6.n(ij5Var, null));
        if (this.c.isEmpty()) {
            this.b = b;
        }
        switch (ij5Var.g) {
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

    @Override // bxd
    public final void h(zl5 zl5Var) {
        StringBuilder sb = this.d;
        String str = zl5Var.g;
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

    @Override // bxd
    public final void j(et5 et5Var) {
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.text = bp6.b(bp6.l(et5Var.g));
        pageblockpreformatted.language = "";
        x(pageblockpreformatted);
    }

    @Override // bxd
    public final void k(ab6 ab6Var) {
        if (!(ab6Var instanceof wnb)) {
            if (!(ab6Var instanceof qy5)) {
                v(ab6Var);
                return;
            }
            TL_iv.PageBlock pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = bp6.h(((qy5) ab6Var).g);
            x(pageblockparagraph);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.title = new TL_iv.textEmpty();
        for (ym6 ym6Var = (ym6) ((wnb) ab6Var).c; ym6Var != null; ym6Var = (ym6) ym6Var.f) {
            boolean z = ym6Var instanceof hob;
            if (z || (ym6Var instanceof ynb)) {
                for (ym6 ym6Var2 = (ym6) ym6Var.c; ym6Var2 != null; ym6Var2 = (ym6) ym6Var2.f) {
                    if (ym6Var2 instanceof yob) {
                        ArrayList<TL_iv.pageTableRow> arrayList = pageblocktable.rows;
                        TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                        for (ym6 ym6Var3 = (ym6) ((yob) ym6Var2).c; ym6Var3 != null; ym6Var3 = (ym6) ym6Var3.f) {
                            if (ym6Var3 instanceof fob) {
                                ArrayList<TL_iv.pageTableCell> arrayList2 = pagetablerow.cells;
                                fob fobVar = (fob) ym6Var3;
                                TL_iv.pageTableCell pagetablecell = new TL_iv.pageTableCell();
                                pagetablecell.header = z || fobVar.g;
                                dob dobVar = fobVar.h;
                                if (dobVar == dob.b) {
                                    pagetablecell.align_center = true;
                                } else if (dobVar == dob.c) {
                                    pagetablecell.align_right = true;
                                }
                                pagetablecell.text = bp6.b(bp6.n(fobVar, null));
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
    @Override // bxd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(bz7 bz7Var) {
        String valueOf;
        int B;
        TL_iv.pageBlockOrderedList pageblockorderedlist = new TL_iv.pageBlockOrderedList();
        boolean z = ((el0) ((ym6) bz7Var.b)) instanceof jr3;
        int i = bz7Var.g;
        for (ym6 ym6Var = (ym6) bz7Var.c; ym6Var != null; ym6Var = (ym6) ym6Var.f) {
            if (ym6Var instanceof hb6) {
                if (z) {
                    ArrayDeque arrayDeque = this.f;
                    if (!arrayDeque.isEmpty()) {
                        valueOf = (String) arrayDeque.poll();
                        B = B(ym6Var);
                        TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                        if (B >= 0) {
                            tL_pageListOrderedItemText.checkbox = true;
                            tL_pageListOrderedItemText.checked = B == 1;
                        }
                        tL_pageListOrderedItemText.num = valueOf;
                        tL_pageListOrderedItemText.text = bp6.b(bp6.n(ym6Var, pageblockorderedlist));
                        pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                    }
                }
                valueOf = String.valueOf(i);
                i++;
                B = B(ym6Var);
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText2 = new TL_iv.TL_pageListOrderedItemText();
                if (B >= 0) {
                }
                tL_pageListOrderedItemText2.num = valueOf;
                tL_pageListOrderedItemText2.text = bp6.b(bp6.n(ym6Var, pageblockorderedlist));
                pageblockorderedlist.items.add(tL_pageListOrderedItemText2);
            }
        }
        x(pageblockorderedlist);
    }

    @Override // bxd
    public final void n(z28 z28Var) {
        for (TL_iv.RichText richText : bp6.p(bp6.n(z28Var, null))) {
            TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
            pageblockparagraph.text = richText;
            x(pageblockparagraph);
        }
    }

    @Override // bxd
    public final void p(gtb gtbVar) {
        x(new TL_iv.pageBlockDivider());
    }

    public final void x(TL_iv.PageBlock pageBlock) {
        StringBuilder sb = this.d;
        int length = sb.length();
        sb.append((char) 1);
        sb.length();
        this.c.add(new vo6(length, pageBlock));
    }

    public final void y() {
        StringBuilder sb = this.d;
        ArrayList arrayList = new ArrayList();
        try {
            ep6 ep6Var = this.e;
            int length = sb.length();
            cm5 cm5Var = ep6Var.b;
            while (true) {
                cm5 cm5Var2 = cm5Var.e;
                if (cm5Var2 == null) {
                    break;
                } else {
                    cm5Var = cm5Var2;
                }
            }
            if (length > -1) {
                cm5Var.b(length);
            }
            ArrayList arrayList2 = cm5Var.f;
            List unmodifiableList = arrayList2 == null ? Collections.EMPTY_LIST : DesugarCollections.unmodifiableList(arrayList2);
            if (unmodifiableList.size() > 0) {
                arrayList.addAll(unmodifiableList);
            } else {
                arrayList.addAll(Collections.EMPTY_LIST);
            }
            ep6Var.b = new cm5("", 0, Collections.EMPTY_MAP, null);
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
            vo6 vo6Var = (vo6) obj;
            hashMap.put(Integer.valueOf(vo6Var.b), vo6Var);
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
            cm5 cm5Var3 = (cm5) obj2;
            treeSet.add(Integer.valueOf(cm5Var3.b));
            treeSet.add(Integer.valueOf(cm5Var3.d));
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
                    arrayList5.add((vo6) hashMap.get(num2));
                } else {
                    String trim = sb.substring(intValue, intValue2).trim();
                    if (!trim.isEmpty()) {
                        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                        pageblockparagraph.text = bp6.b(bp6.l(trim));
                        arrayList5.add(new vo6(intValue, pageblockparagraph));
                    }
                }
            }
            num2 = num3;
        }
        Collections.sort(arrayList3, new dd6((byte) 2));
        wo6 wo6Var = new wo6(null, ConnectionsManager.DEFAULT_DATACENTER_ID);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(wo6Var);
        int size3 = arrayList5.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayList5.get(i4);
            i4++;
            vo6 vo6Var2 = (vo6) obj3;
            while (i3 < arrayList3.size() && ((cm5) arrayList3.get(i3)).b <= vo6Var2.b) {
                int i5 = i3 + 1;
                cm5 cm5Var4 = (cm5) arrayList3.get(i3);
                int i6 = cm5Var4.d;
                int i7 = cm5Var4.b;
                if (i6 >= vo6Var2.b) {
                    while (arrayDeque.peek() != wo6Var && ((wo6) arrayDeque.peek()).b <= i7) {
                        arrayDeque.pop();
                    }
                    wo6 wo6Var2 = new wo6(cm5Var4, cm5Var4.d);
                    ((wo6) arrayDeque.peek()).c.add(wo6Var2);
                    arrayDeque.push(wo6Var2);
                }
                i3 = i5;
            }
            while (arrayDeque.peek() != wo6Var && ((wo6) arrayDeque.peek()).b <= vo6Var2.b) {
                arrayDeque.pop();
            }
            TL_iv.PageBlock pageBlock = vo6Var2.a;
            ((wo6) arrayDeque.peek()).c.add(vo6Var2);
        }
        A(wo6Var.c, this.a, 0);
    }
}
