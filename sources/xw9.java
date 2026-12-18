// default package

import android.view.View;
import android.view.ViewParent;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xw9 {
    public final d99 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final bb9 g = new bb9(this, 26);
    public ww9 d = b();

    public xw9(d99 d99Var) {
        this.a = d99Var;
    }

    public static void e(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock.caption == null) {
                TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                pageCaption.text = new TL_iv.textEmpty();
                pageCaption.credit = new TL_iv.textEmpty();
                pageBlock.caption = pageCaption;
            }
            int i = 0;
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList = pageblockblockquoteblocks.blocks;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    pageblockblockquoteblocks.blocks = arrayList;
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    TL_iv.PageBlock pageBlock2 = arrayList.get(i2);
                    i2++;
                    e(pageBlock2);
                }
                if (pageblockblockquoteblocks.caption == null) {
                    pageblockblockquoteblocks.caption = new TL_iv.textEmpty();
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockMath) {
                TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                if (pageblockmath.source == null) {
                    pageblockmath.source = "";
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock;
                if (pageblockmap.geo == null) {
                    pageblockmap.geo = new TLRPC.TL_geoPointEmpty();
                    return;
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                    pageblocktable.rows = arrayList2;
                }
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    TL_iv.pageTableRow pagetablerow = arrayList2.get(i3);
                    i3++;
                    TL_iv.pageTableRow pagetablerow2 = pagetablerow;
                    if (pagetablerow2 != null) {
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow2.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow2.cells = arrayList3;
                        }
                        int size3 = arrayList3.size();
                        int i4 = 0;
                        while (i4 < size3) {
                            TL_iv.pageTableCell pagetablecell = arrayList3.get(i4);
                            i4++;
                            TL_iv.pageTableCell pagetablecell2 = pagetablecell;
                            if (pagetablecell2 != null && pagetablecell2.text == null) {
                                pagetablecell2.text = new TL_iv.textEmpty();
                            }
                        }
                    }
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                ArrayList<TL_keyboard.PageButton> arrayList4 = pageblockbuttonrow.buttons;
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList<>();
                    pageblockbuttonrow.buttons = arrayList4;
                }
                int size4 = arrayList4.size();
                while (i < size4) {
                    TL_keyboard.PageButton pageButton = arrayList4.get(i);
                    i++;
                    TL_keyboard.PageButton pageButton2 = pageButton;
                    if (pageButton2 != null && pageButton2.text == null) {
                        pageButton2.text = new TL_iv.textEmpty();
                    }
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockCollage) {
                TL_iv.pageBlockCollage pageblockcollage = (TL_iv.pageBlockCollage) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList5 = pageblockcollage.items;
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList<>();
                    pageblockcollage.items = arrayList5;
                }
                int size5 = arrayList5.size();
                while (i < size5) {
                    TL_iv.PageBlock pageBlock3 = arrayList5.get(i);
                    i++;
                    e(pageBlock3);
                }
                return;
            }
            if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = (TL_iv.pageBlockSlideshow) pageBlock;
                ArrayList<TL_iv.PageBlock> arrayList6 = pageblockslideshow.items;
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList<>();
                    pageblockslideshow.items = arrayList6;
                }
                int size6 = arrayList6.size();
                while (i < size6) {
                    TL_iv.PageBlock pageBlock4 = arrayList6.get(i);
                    i++;
                    e(pageBlock4);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0030, code lost:
    
        if (r0 != null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ww9 ww9Var) {
        vw9 vw9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(ww9Var.a.length);
        vw9[] vw9VarArr = ww9Var.a;
        int length = vw9VarArr.length;
        int i = 0;
        while (i < length) {
            vw9Var = vw9VarArr[i];
            byte[] bArr = vw9Var.b;
            arrayList = vw9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                pj4.g(th, z);
            }
        }
        uw9 uw9Var = ww9Var.b;
        d99 d99Var = this.a;
        ky9 ky9Var = (ky9) d99Var.b;
        ky9Var.z3.e(false);
        ArrayList arrayList3 = ky9Var.x3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        ky9Var.A4();
        ky9Var.k3.O(false);
        if (uw9Var.a >= 0) {
            ky9Var.post(new of9(ky9Var, uw9Var, (byte) 29));
        }
        ky9Var.t3.onContentChanged();
        this.f = false;
        ((ky9) d99Var.b).t3.R();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        mm0 mm0Var = new mm0(pageBlock, vw9Var.c, vw9Var.d, vw9Var.a);
        mm0Var.e = vw9Var.e;
        mm0Var.f = vw9Var.f;
        mm0Var.i = vw9Var.g;
        mm0Var.g = vw9Var.h;
        mm0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        mm0Var.k.addAll(vw9Var.j);
        arrayList2.add(mm0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, yv9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [t1a] */
    public final ww9 b() {
        uw9 uw9Var;
        ev9 ev9Var;
        ArrayList arrayList;
        d99 d99Var = this.a;
        ArrayList arrayList2 = ((ky9) d99Var.b).x3;
        HashMap hashMap = new HashMap();
        ww9 ww9Var = this.d;
        if (ww9Var != null) {
            for (vw9 vw9Var : ww9Var.a) {
                hashMap.put(Long.valueOf(vw9Var.a), vw9Var);
            }
        }
        vw9[] vw9VarArr = new vw9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            mm0 mm0Var = (mm0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = mm0Var.b;
            ArrayList arrayList3 = mm0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            vw9 vw9Var2 = (vw9) hashMap.get(Long.valueOf(mm0Var.a));
            if (vw9Var2 != null && vw9Var2.c == mm0Var.c && vw9Var2.d == mm0Var.d && vw9Var2.e == mm0Var.e && vw9Var2.f == mm0Var.f && vw9Var2.g == mm0Var.i && vw9Var2.h == mm0Var.g) {
                ArrayList arrayList4 = vw9Var2.i;
                ArrayList arrayList5 = mm0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (vw9Var2.j.equals(arrayList3) && Arrays.equals(vw9Var2.b, byteArray)) {
                    vw9VarArr[i] = vw9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            vw9VarArr[i] = new vw9(mm0Var.a, byteArray, mm0Var.c, mm0Var.d, mm0Var.e, mm0Var.f, mm0Var.i, mm0Var.g, mm0Var.h != null ? new ArrayList(mm0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((ky9) d99Var.b).findFocus();
        if (findFocus instanceof yv9) {
            ?? r1 = (yv9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = ky9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof ev9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            ev9Var = null;
                            break;
                        }
                        if (parent instanceof ev9) {
                            ev9Var = (ev9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    ev9Var = (ev9) r1;
                }
                if (ev9Var == null || ev9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof g2a)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof g2a) {
                        g2a g2aVar = (g2a) r1;
                        if (g2aVar.getRow() != null) {
                            uw9Var = new uw9(-1, selectionStart, selectionEnd, g2aVar.getRow().a);
                        }
                    }
                } else {
                    uw9Var = new uw9(-1, selectionStart, selectionEnd, ev9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                uw9Var = new uw9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                w1a q = X2.q(r1);
                uw9Var = new uw9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new ww9(vw9VarArr, uw9Var);
        }
        uw9Var = uw9.e;
        return new ww9(vw9VarArr, uw9Var);
    }

    public final void c() {
        cm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        ww9 b = b();
        this.e = false;
        ww9 ww9Var = this.d;
        if (ww9Var != null) {
            vw9[] vw9VarArr = ww9Var.a;
            vw9[] vw9VarArr2 = b.a;
            if (vw9VarArr.length == vw9VarArr2.length) {
                for (int i = 0; i < vw9VarArr.length; i++) {
                    if (vw9VarArr[i] == vw9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        ww9 ww9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(ww9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((ky9) this.a.b).t3.R();
    }

    public final void d() {
        cm.r(this.g);
        c();
    }

    public final void f(int i, int i2) {
        if (this.f) {
            return;
        }
        if (i > 16 || i2 > 16) {
            d();
        }
    }

    public final void g() {
        if (this.f) {
            return;
        }
        this.e = true;
        bb9 bb9Var = this.g;
        cm.r(bb9Var);
        cm.g3(bb9Var, 800L);
        ((ky9) this.a.b).t3.R();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        cm.r(this.g);
        this.e = true;
        c();
    }

    public final void i() {
        d();
        ArrayDeque arrayDeque = this.c;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.b.addLast(this.d);
        ww9 ww9Var = (ww9) arrayDeque.removeLast();
        this.d = ww9Var;
        a(ww9Var);
    }

    public final void j() {
        cm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((ky9) this.a.b).t3.R();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        ww9 ww9Var = (ww9) arrayDeque.removeLast();
        this.d = ww9Var;
        a(ww9Var);
    }
}
