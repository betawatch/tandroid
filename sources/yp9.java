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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class yp9 {
    public final a09 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final j49 g = new j49(this, 24);
    public xp9 d = b();

    public yp9(a09 a09Var) {
        this.a = a09Var;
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
    public final void a(xp9 xp9Var) {
        wp9 wp9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(xp9Var.a.length);
        wp9[] wp9VarArr = xp9Var.a;
        int length = wp9VarArr.length;
        int i = 0;
        while (i < length) {
            wp9Var = wp9VarArr[i];
            byte[] bArr = wp9Var.b;
            arrayList = wp9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                cg4.g(th, z);
            }
        }
        vp9 vp9Var = xp9Var.b;
        a09 a09Var = this.a;
        kr9 kr9Var = (kr9) a09Var.b;
        kr9Var.w3.e(false);
        ArrayList arrayList3 = kr9Var.u3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        kr9Var.A4();
        kr9Var.h3.O(false);
        if (vp9Var.a >= 0) {
            kr9Var.post(new ek9(kr9Var, vp9Var, (byte) 16));
        }
        kr9Var.q3.onContentChanged();
        this.f = false;
        ((kr9) a09Var.b).q3.H();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        wl0 wl0Var = new wl0(pageBlock, wp9Var.c, wp9Var.d, wp9Var.a);
        wl0Var.e = wp9Var.e;
        wl0Var.f = wp9Var.f;
        wl0Var.i = wp9Var.g;
        wl0Var.g = wp9Var.h;
        wl0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        wl0Var.k.addAll(wp9Var.j);
        arrayList2.add(wl0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, zo9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [tu9] */
    public final xp9 b() {
        vp9 vp9Var;
        fo9 fo9Var;
        ArrayList arrayList;
        a09 a09Var = this.a;
        ArrayList arrayList2 = ((kr9) a09Var.b).u3;
        HashMap hashMap = new HashMap();
        xp9 xp9Var = this.d;
        if (xp9Var != null) {
            for (wp9 wp9Var : xp9Var.a) {
                hashMap.put(Long.valueOf(wp9Var.a), wp9Var);
            }
        }
        wp9[] wp9VarArr = new wp9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            wl0 wl0Var = (wl0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = wl0Var.b;
            ArrayList arrayList3 = wl0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            wp9 wp9Var2 = (wp9) hashMap.get(Long.valueOf(wl0Var.a));
            if (wp9Var2 != null && wp9Var2.c == wl0Var.c && wp9Var2.d == wl0Var.d && wp9Var2.e == wl0Var.e && wp9Var2.f == wl0Var.f && wp9Var2.g == wl0Var.i && wp9Var2.h == wl0Var.g) {
                ArrayList arrayList4 = wp9Var2.i;
                ArrayList arrayList5 = wl0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (wp9Var2.j.equals(arrayList3) && Arrays.equals(wp9Var2.b, byteArray)) {
                    wp9VarArr[i] = wp9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            wp9VarArr[i] = new wp9(wl0Var.a, byteArray, wl0Var.c, wl0Var.d, wl0Var.e, wl0Var.f, wl0Var.i, wl0Var.g, wl0Var.h != null ? new ArrayList(wl0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((kr9) a09Var.b).findFocus();
        if (findFocus instanceof zo9) {
            ?? r1 = (zo9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? X2 = kr9.X2(r1);
            if (X2 == 0 || X2.getRow() == null) {
                if (!(r1 instanceof fo9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            fo9Var = null;
                            break;
                        }
                        if (parent instanceof fo9) {
                            fo9Var = (fo9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    fo9Var = (fo9) r1;
                }
                if (fo9Var == null || fo9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof gv9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof gv9) {
                        gv9 gv9Var = (gv9) r1;
                        if (gv9Var.getRow() != null) {
                            vp9Var = new vp9(-1, selectionStart, selectionEnd, gv9Var.getRow().a);
                        }
                    }
                } else {
                    vp9Var = new vp9(-1, selectionStart, selectionEnd, fo9Var.getRow().a);
                }
            } else if (r1 == X2.getTitleEditText()) {
                vp9Var = new vp9(0, selectionStart, selectionEnd, X2.getRow().a);
            } else {
                wu9 q = X2.q(r1);
                vp9Var = new vp9(q != null ? X2.l(q.b) : -1, selectionStart, selectionEnd, X2.getRow().a);
            }
            return new xp9(wp9VarArr, vp9Var);
        }
        vp9Var = vp9.e;
        return new xp9(wp9VarArr, vp9Var);
    }

    public final void c() {
        bm.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        xp9 b = b();
        this.e = false;
        xp9 xp9Var = this.d;
        if (xp9Var != null) {
            wp9[] wp9VarArr = xp9Var.a;
            wp9[] wp9VarArr2 = b.a;
            if (wp9VarArr.length == wp9VarArr2.length) {
                for (int i = 0; i < wp9VarArr.length; i++) {
                    if (wp9VarArr[i] == wp9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        xp9 xp9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(xp9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((kr9) this.a.b).q3.H();
    }

    public final void d() {
        bm.r(this.g);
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
        j49 j49Var = this.g;
        bm.r(j49Var);
        bm.g3(j49Var, 800L);
        ((kr9) this.a.b).q3.H();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        bm.r(this.g);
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
        xp9 xp9Var = (xp9) arrayDeque.removeLast();
        this.d = xp9Var;
        a(xp9Var);
    }

    public final void j() {
        bm.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((kr9) this.a.b).q3.H();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        xp9 xp9Var = (xp9) arrayDeque.removeLast();
        this.d = xp9Var;
        a(xp9Var);
    }
}
