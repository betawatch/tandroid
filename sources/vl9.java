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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class vl9 {
    public final ru8 a;
    public boolean e;
    public boolean f;
    public final ArrayDeque b = new ArrayDeque();
    public final ArrayDeque c = new ArrayDeque();
    public final v89 g = new v89(this, 13);
    public ul9 d = b();

    public vl9(ru8 ru8Var) {
        this.a = ru8Var;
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
    public final void a(ul9 ul9Var) {
        tl9 tl9Var;
        ArrayList arrayList;
        TL_iv.PageBlock pageBlock;
        this.e = false;
        boolean z = true;
        this.f = true;
        ArrayList arrayList2 = new ArrayList(ul9Var.a.length);
        tl9[] tl9VarArr = ul9Var.a;
        int length = tl9VarArr.length;
        int i = 0;
        while (i < length) {
            tl9Var = tl9VarArr[i];
            byte[] bArr = tl9Var.b;
            arrayList = tl9Var.i;
            try {
                SerializedData serializedData = new SerializedData(bArr);
                pageBlock = TL_iv.PageBlock.TLdeserialize(serializedData, serializedData.readInt32(z), z);
                serializedData.cleanup();
            } catch (Throwable th) {
                zd4.g(th, z);
            }
        }
        sl9 sl9Var = ul9Var.b;
        ru8 ru8Var = this.a;
        in9 in9Var = (in9) ru8Var.b;
        in9Var.v3.e(false);
        ArrayList arrayList3 = in9Var.t3;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        in9Var.z4();
        in9Var.g3.O(false);
        if (sl9Var.a >= 0) {
            in9Var.post(new b49(in9Var, sl9Var, (byte) 27));
        }
        in9Var.p3.onContentChanged();
        this.f = false;
        ((in9) ru8Var.b).p3.E();
        return;
        pageBlock = new TL_iv.pageBlockParagraph();
        pageBlock.text = new TL_iv.textEmpty();
        xk0 xk0Var = new xk0(pageBlock, tl9Var.c, tl9Var.d, tl9Var.a);
        xk0Var.e = tl9Var.e;
        xk0Var.f = tl9Var.f;
        xk0Var.i = tl9Var.g;
        xk0Var.g = tl9Var.h;
        xk0Var.h = arrayList != null ? new ArrayList(arrayList) : null;
        xk0Var.k.addAll(tl9Var.j);
        arrayList2.add(xk0Var);
        i++;
        z = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.view.View, android.widget.TextView, xk9] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r1v9, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [rq9] */
    public final ul9 b() {
        sl9 sl9Var;
        ek9 ek9Var;
        ArrayList arrayList;
        ru8 ru8Var = this.a;
        ArrayList arrayList2 = ((in9) ru8Var.b).t3;
        HashMap hashMap = new HashMap();
        ul9 ul9Var = this.d;
        if (ul9Var != null) {
            for (tl9 tl9Var : ul9Var.a) {
                hashMap.put(Long.valueOf(tl9Var.a), tl9Var);
            }
        }
        tl9[] tl9VarArr = new tl9[arrayList2.size()];
        int i = 0;
        while (i < arrayList2.size()) {
            xk0 xk0Var = (xk0) arrayList2.get(i);
            TL_iv.PageBlock pageBlock = xk0Var.b;
            ArrayList arrayList3 = xk0Var.k;
            e(pageBlock);
            SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
            pageBlock.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            tl9 tl9Var2 = (tl9) hashMap.get(Long.valueOf(xk0Var.a));
            if (tl9Var2 != null && tl9Var2.c == xk0Var.c && tl9Var2.d == xk0Var.d && tl9Var2.e == xk0Var.e && tl9Var2.f == xk0Var.f && tl9Var2.g == xk0Var.i && tl9Var2.h == xk0Var.g) {
                ArrayList arrayList4 = tl9Var2.i;
                ArrayList arrayList5 = xk0Var.h;
                if (arrayList4 != arrayList5) {
                    if (arrayList4 != null && arrayList5 != null && arrayList4.size() == arrayList5.size()) {
                        for (int i2 = 0; i2 < arrayList4.size(); i2++) {
                            if (arrayList4.get(i2) != arrayList5.get(i2)) {
                                break;
                            }
                        }
                    }
                }
                if (tl9Var2.j.equals(arrayList3) && Arrays.equals(tl9Var2.b, byteArray)) {
                    tl9VarArr[i] = tl9Var2;
                    arrayList = arrayList2;
                    i++;
                    arrayList2 = arrayList;
                }
            }
            arrayList = arrayList2;
            tl9VarArr[i] = new tl9(xk0Var.a, byteArray, xk0Var.c, xk0Var.d, xk0Var.e, xk0Var.f, xk0Var.i, xk0Var.g, xk0Var.h != null ? new ArrayList(xk0Var.h) : null, new ArrayList(arrayList3));
            i++;
            arrayList2 = arrayList;
        }
        View findFocus = ((in9) ru8Var.b).findFocus();
        if (findFocus instanceof xk9) {
            ?? r1 = (xk9) findFocus;
            int selectionStart = r1.getSelectionStart();
            int selectionEnd = r1.getSelectionEnd();
            ?? W2 = in9.W2(r1);
            if (W2 == 0 || W2.getRow() == null) {
                if (!(r1 instanceof ek9)) {
                    ViewParent parent = r1.getParent();
                    while (true) {
                        if (parent == null) {
                            ek9Var = null;
                            break;
                        }
                        if (parent instanceof ek9) {
                            ek9Var = (ek9) parent;
                            break;
                        }
                        parent = parent.getParent();
                    }
                } else {
                    ek9Var = (ek9) r1;
                }
                if (ek9Var == null || ek9Var.getRow() == null) {
                    while (r1 != 0 && !(r1 instanceof er9)) {
                        Object parent2 = r1.getParent();
                        r1 = parent2 instanceof View ? (View) parent2 : 0;
                    }
                    if (r1 instanceof er9) {
                        er9 er9Var = (er9) r1;
                        if (er9Var.getRow() != null) {
                            sl9Var = new sl9(-1, selectionStart, selectionEnd, er9Var.getRow().a);
                        }
                    }
                } else {
                    sl9Var = new sl9(-1, selectionStart, selectionEnd, ek9Var.getRow().a);
                }
            } else if (r1 == W2.getTitleEditText()) {
                sl9Var = new sl9(0, selectionStart, selectionEnd, W2.getRow().a);
            } else {
                uq9 q = W2.q(r1);
                sl9Var = new sl9(q != null ? W2.m(q.b) : -1, selectionStart, selectionEnd, W2.getRow().a);
            }
            return new ul9(tl9VarArr, sl9Var);
        }
        sl9Var = sl9.e;
        return new ul9(tl9VarArr, sl9Var);
    }

    public final void c() {
        gl.r(this.g);
        if (!this.e || this.f) {
            return;
        }
        ul9 b = b();
        this.e = false;
        ul9 ul9Var = this.d;
        if (ul9Var != null) {
            tl9[] tl9VarArr = ul9Var.a;
            tl9[] tl9VarArr2 = b.a;
            if (tl9VarArr.length == tl9VarArr2.length) {
                for (int i = 0; i < tl9VarArr.length; i++) {
                    if (tl9VarArr[i] == tl9VarArr2[i]) {
                    }
                }
                return;
            }
        }
        ul9 ul9Var2 = this.d;
        ArrayDeque arrayDeque = this.b;
        arrayDeque.addLast(ul9Var2);
        while (arrayDeque.size() > 150) {
            arrayDeque.removeFirst();
        }
        this.c.clear();
        this.d = b;
        ((in9) this.a.b).p3.E();
    }

    public final void d() {
        gl.r(this.g);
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
        v89 v89Var = this.g;
        gl.r(v89Var);
        gl.e3(v89Var, 800L);
        ((in9) this.a.b).p3.E();
    }

    public final void h() {
        if (this.f) {
            return;
        }
        gl.r(this.g);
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
        ul9 ul9Var = (ul9) arrayDeque.removeLast();
        this.d = ul9Var;
        a(ul9Var);
    }

    public final void j() {
        gl.r(this.g);
        this.b.clear();
        this.c.clear();
        this.d = b();
        this.e = false;
        ((in9) this.a.b).p3.E();
    }

    public final void k() {
        d();
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return;
        }
        this.c.addLast(this.d);
        ul9 ul9Var = (ul9) arrayDeque.removeLast();
        this.d = ul9Var;
        a(ul9Var);
    }
}
