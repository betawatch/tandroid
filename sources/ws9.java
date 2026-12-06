// default package

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ws9 extends bm9 implements kvb, stb {
    public boolean E;
    public wo9 F;
    public sqb G;
    public boolean H;
    public final LinkedHashSet I;
    public ts9 J;
    public final i92 K;
    public final nvb n;
    public final en9 r;
    public final sp9 s;
    public final ys9 w;
    public final vs9 x;
    public final ArrayList y;

    public ws9(Context context, nvb nvbVar) {
        super(context);
        this.y = new ArrayList();
        this.I = new LinkedHashSet();
        this.K = new i92(this, (byte) 4);
        this.n = nvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        en9 en9Var = new en9(context, nvbVar);
        this.r = en9Var;
        en9Var.setAllowNewlines(false);
        en9Var.setInputType(147457);
        en9Var.setGravity(49);
        byte b = 8;
        en9Var.setTextSize(1, Math.max(8, fma.R0 - 2));
        en9Var.setIncludeFontPadding(false);
        en9Var.setMinHeight(0);
        en9Var.setBackground(null);
        en9Var.setPadding(ul.M(2.0f), ul.M(4.0f), ul.M(2.0f), 0);
        en9Var.setHint(fg6.M0(2131753974, null));
        en9Var.setCenterEmptyHint(true);
        en9Var.setListener(new n59(this, b));
        en9Var.setDelegate(new am9(this, b));
        addView(en9Var);
        sp9 sp9Var = new sp9(this, context, (byte) 1);
        this.s = sp9Var;
        sp9Var.setClipChildren(false);
        sp9Var.setClipToPadding(false);
        sp9Var.setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
        addView(sp9Var, n0f.d(-1, -2.0f, 51, 0.0f, 6.0f, 0.0f, 0.0f));
        ys9 ys9Var = new ys9(context, nvbVar);
        this.w = ys9Var;
        vs9 vs9Var = new vs9(this, context);
        this.x = vs9Var;
        vs9Var.addView(ys9Var);
        sp9Var.addView(vs9Var, new FrameLayout.LayoutParams(-2, -2));
        setWillNotDraw(false);
    }

    public final void A() {
        int i = 0;
        while (true) {
            ys9 ys9Var = this.w;
            if (i >= ys9Var.getChildCount()) {
                return;
            }
            View childAt = ys9Var.getChildAt(i);
            if (childAt instanceof zs9) {
                zs9 zs9Var = (zs9) childAt;
                en9 en9Var = zs9Var.a;
                en9Var.setListener(new qs9(this, zs9Var));
                en9Var.setDelegate(new bf8((Object) this, (Object) zs9Var, (byte) 24));
            }
            i++;
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.d6));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.G != null) {
            wo9 wo9Var = this.F;
            ttb textSelectionHelper = wo9Var != null ? wo9Var.a.getTextSelectionHelper() : null;
            if (textSelectionHelper != null) {
                ArrayList arrayList = this.y;
                arrayList.clear();
                j(arrayList);
                for (int i = 0; i < arrayList.size(); i++) {
                    dub dubVar = (dub) arrayList.get(i);
                    canvas.save();
                    canvas.translate(dubVar.getX(), dubVar.getY());
                    textSelectionHelper.Y(canvas, this, i);
                    canvas.restore();
                }
            }
        }
    }

    @Override // bm9
    public final void e(int i) {
        requestLayout();
    }

    public final TL_iv.pageTableCell g(int i) {
        int i2;
        sqb sqbVar = this.G;
        if (sqbVar == null || i <= 0 || i - 1 >= sqbVar.g.size()) {
            return null;
        }
        return (TL_iv.pageTableCell) this.G.g.get(i2);
    }

    public ys9 getGrid() {
        return this.w;
    }

    public sqb getModel() {
        return this.G;
    }

    public ql0 getRow() {
        return this.a;
    }

    public Set<TL_iv.pageTableCell> getSelectedCells() {
        return this.I;
    }

    public en9 getTitleEditText() {
        return this.r;
    }

    public final void i(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.G.a((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, sqb.n(pagetablecell) + this.G.a(pagetablecell));
                }
            }
            linkedHashSet.clear();
            sqb sqbVar = this.G;
            if (sqbVar.b == 0 || (i2 = sqbVar.c) == 0) {
                TL_iv.pageBlockTable pageblocktable = sqbVar.a;
                if (pageblocktable.rows.isEmpty()) {
                    TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                    ArrayList<TL_iv.pageTableCell> arrayList = new ArrayList<>();
                    pagetablerow.cells = arrayList;
                    arrayList.add(sqb.f());
                    pageblocktable.rows.add(pagetablerow);
                } else {
                    ArrayList<TL_iv.pageTableRow> arrayList2 = pageblocktable.rows;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        TL_iv.pageTableRow pagetablerow2 = arrayList2.get(i5);
                        i5++;
                        TL_iv.pageTableRow pagetablerow3 = pagetablerow2;
                        ArrayList<TL_iv.pageTableCell> arrayList3 = pagetablerow3.cells;
                        if (arrayList3 == null) {
                            arrayList3 = new ArrayList<>();
                            pagetablerow3.cells = arrayList3;
                        }
                        arrayList3.add(sqb.f());
                    }
                }
                sqbVar.i();
            } else {
                int i6 = i < 0 ? 0 : i;
                if (i6 <= i2) {
                    i2 = i6;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[sqbVar.b];
                ArrayList arrayList4 = sqbVar.g;
                int size2 = arrayList4.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList4.get(i7);
                    i7++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = sqbVar.b(pagetablecell2);
                    int a = sqbVar.a(pagetablecell2);
                    int o = sqb.o(pagetablecell2);
                    int i8 = pagetablecell2.colspan;
                    if (i8 == 0) {
                        i8 = 1;
                    }
                    int i9 = a >= i2 ? a + 1 : a;
                    if (a < i2 && a + i8 > i2) {
                        i8++;
                        for (int i10 = b; i10 < b + o && i10 < sqbVar.b; i10++) {
                            zArr[i10] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{b, i9, o, i8});
                }
                int i11 = 1;
                int i12 = 0;
                while (true) {
                    i3 = sqbVar.b;
                    if (i12 >= i3) {
                        break;
                    }
                    if (zArr[i12]) {
                        i4 = i11;
                    } else {
                        i4 = i11;
                        identityHashMap.put(sqb.f(), new int[]{i12, i2, i4, i4});
                    }
                    i12++;
                    i11 = i4;
                }
                sqbVar.j(identityHashMap, i3);
                sqbVar.i();
            }
            x();
            s(0, i);
            v();
        }
    }

    @Override // android.view.View, aub
    public final void invalidate() {
        super.invalidate();
        ys9 ys9Var = this.w;
        if (ys9Var != null) {
            ys9Var.invalidate();
        }
    }

    @Override // stb
    public final void j(ArrayList arrayList) {
        en9 en9Var;
        Layout layout;
        if (this.G != null) {
            en9 en9Var2 = this.r;
            Layout layout2 = en9Var2.getLayout();
            if (layout2 != null) {
                arrayList.add(new rs9(this, layout2, en9Var2.getPaddingLeft() + en9Var2.getLeft(), en9Var2.getPaddingTop() + en9Var2.getTop()));
            }
            int size = this.G.g.size();
            for (int i = 0; i < size; i++) {
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.G.g.get(i);
                ys9 ys9Var = this.w;
                zs9 m = ys9Var.m(pagetablecell);
                if (m != null && (layout = (en9Var = m.a).getLayout()) != null) {
                    sp9 sp9Var = this.s;
                    int left = sp9Var.getLeft();
                    vs9 vs9Var = this.x;
                    arrayList.add(new ss9(layout, en9Var.getPaddingLeft() + en9Var.getLeft() + m.getLeft() + ((ys9Var.getLeft() + (vs9Var.getLeft() + left)) - sp9Var.getScrollX()), en9Var.getPaddingTop() + en9Var.getTop() + m.getTop() + ys9Var.getTop() + vs9Var.getTop() + sp9Var.getTop(), this.G.b(pagetablecell) + 10, pagetablecell));
                }
            }
        }
    }

    public final void k(boolean z) {
        int i;
        int i2;
        if (this.G != null) {
            LinkedHashSet linkedHashSet = this.I;
            if (linkedHashSet.isEmpty()) {
                return;
            }
            if (z) {
                Iterator it = linkedHashSet.iterator();
                i = ConnectionsManager.DEFAULT_DATACENTER_ID;
                while (it.hasNext()) {
                    i = Math.min(i, this.G.b((TL_iv.pageTableCell) it.next()));
                }
            } else {
                Iterator it2 = linkedHashSet.iterator();
                i = 0;
                while (it2.hasNext()) {
                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it2.next();
                    i = Math.max(i, sqb.o(pagetablecell) + this.G.b(pagetablecell));
                }
            }
            linkedHashSet.clear();
            sqb sqbVar = this.G;
            int i3 = sqbVar.b;
            if (i3 == 0 || sqbVar.c == 0) {
                TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
                pagetablerow.cells = new ArrayList<>();
                int max = Math.max(sqbVar.c, 1);
                for (int i4 = 0; i4 < max; i4++) {
                    pagetablerow.cells.add(sqb.f());
                }
                sqbVar.a.rows.add(pagetablerow);
                sqbVar.i();
            } else {
                int i5 = i < 0 ? 0 : i;
                if (i5 <= i3) {
                    i3 = i5;
                }
                IdentityHashMap identityHashMap = new IdentityHashMap();
                boolean[] zArr = new boolean[sqbVar.c];
                ArrayList arrayList = sqbVar.g;
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) obj;
                    int b = sqbVar.b(pagetablecell2);
                    int a = sqbVar.a(pagetablecell2);
                    int o = sqb.o(pagetablecell2);
                    int i7 = pagetablecell2.colspan;
                    if (i7 == 0) {
                        i7 = 1;
                    }
                    int i8 = b >= i3 ? b + 1 : b;
                    if (b < i3 && b + o > i3) {
                        o++;
                        for (int i9 = a; i9 < a + i7 && i9 < sqbVar.c; i9++) {
                            zArr[i9] = true;
                        }
                    }
                    identityHashMap.put(pagetablecell2, new int[]{i8, a, o, i7});
                }
                int i10 = 1;
                int i11 = 0;
                while (i11 < sqbVar.c) {
                    if (zArr[i11]) {
                        i2 = i10;
                    } else {
                        i2 = i10;
                        identityHashMap.put(sqb.f(), new int[]{i3, i11, i2, i2});
                    }
                    i11++;
                    i10 = i2;
                }
                sqbVar.j(identityHashMap, sqbVar.b + i10);
                sqbVar.i();
            }
            x();
            s(i, 0);
            v();
        }
    }

    public final int l(TL_iv.pageTableCell pagetablecell) {
        int indexOf;
        sqb sqbVar = this.G;
        if (sqbVar != null && (indexOf = sqbVar.g.indexOf(pagetablecell)) >= 0) {
            return indexOf + 1;
        }
        return -1;
    }

    public final en9 n(int i) {
        zs9 m;
        if (i == 0) {
            return this.r;
        }
        TL_iv.pageTableCell g = g(i);
        if (g == null || (m = this.w.m(g)) == null) {
            return null;
        }
        return m.a;
    }

    public final TL_iv.pageTableCell o(int i, int i2) {
        if (this.G == null) {
            return null;
        }
        sp9 sp9Var = this.s;
        int left = i - sp9Var.getLeft();
        vs9 vs9Var = this.x;
        int left2 = left - vs9Var.getLeft();
        ys9 ys9Var = this.w;
        int scrollX = sp9Var.getScrollX() + (left2 - ys9Var.getLeft());
        int top = ((i2 - sp9Var.getTop()) - vs9Var.getTop()) - ys9Var.getTop();
        for (int i3 = 0; i3 < ys9Var.getChildCount(); i3++) {
            View childAt = ys9Var.getChildAt(i3);
            if (childAt instanceof zs9) {
                zs9 zs9Var = (zs9) childAt;
                if (scrollX >= zs9Var.getLeft() && scrollX < zs9Var.getRight() && top >= zs9Var.getTop() && top < zs9Var.getBottom()) {
                    return zs9Var.b;
                }
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.K);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.K);
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6 = i3 - i;
        int i7 = this.c;
        int d = l6f.d(this.a);
        if (!this.E) {
            d = i7;
            i7 = d;
        }
        en9 en9Var = this.r;
        int measuredHeight = en9Var.getMeasuredHeight();
        ql0 ql0Var = this.a;
        int i8 = 0;
        if (ql0Var != null && (i5 = ql0Var.l) > 0) {
            i8 = ul.M(((i5 - 1) << 4) + 10);
        }
        int i9 = i6 - i7;
        int i10 = measuredHeight + i8;
        en9Var.layout(ul.M(16.0f) + d, i8, f10.d(16.0f, i9, ul.M(16.0f) + d), i10);
        int M = ul.M(9.0f) + i10;
        sp9 sp9Var = this.s;
        sp9Var.layout(d, M, i9, sp9Var.getMeasuredHeight() + M);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i);
        int i5 = 0;
        int max = Math.max(0, (size - this.c) - l6f.d(this.a));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, max - (ul.M(16.0f) << 1)), TLObject.FLAG_30);
        en9 en9Var = this.r;
        en9Var.measure(makeMeasureSpec, 0);
        int measuredHeight = en9Var.getMeasuredHeight();
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        sp9 sp9Var = this.s;
        sp9Var.measure(makeMeasureSpec2, 0);
        ql0 ql0Var = this.a;
        int M = (ql0Var == null || (i4 = ql0Var.l) <= 0) ? 0 : ul.M(((i4 - 1) << 4) + 10);
        ql0 ql0Var2 = this.a;
        if (ql0Var2 != null && (i3 = ql0Var2.m) > 0) {
            i5 = ul.M(((i3 - 1) << 4) + 10);
        }
        setMeasuredDimension(size, sp9Var.getMeasuredHeight() + ul.M(9.0f) + i5 + M + measuredHeight);
    }

    public final int p(int i, int i2) {
        int i3;
        int a;
        if (this.G == null) {
            return -1;
        }
        sp9 sp9Var = this.s;
        int left = i - sp9Var.getLeft();
        vs9 vs9Var = this.x;
        int left2 = left - vs9Var.getLeft();
        ys9 ys9Var = this.w;
        int scrollX = sp9Var.getScrollX() + (left2 - ys9Var.getLeft());
        int top = ((i2 - sp9Var.getTop()) - vs9Var.getTop()) - ys9Var.getTop();
        sqb sqbVar = ys9Var.a;
        if (sqbVar == null || top < (i3 = ys9Var.f[sqbVar.b])) {
            return -1;
        }
        if (top >= ul.M(4.0f) + ul.M(16.0f) + i3) {
            return -1;
        }
        if (ys9Var.u()) {
            int j = ys9Var.j();
            int q = ys9Var.q();
            if (j < 0) {
                return -1;
            }
            int[] iArr = ys9Var.e;
            if (scrollX < iArr[j] || scrollX >= iArr[q + 1]) {
                return -1;
            }
            return j;
        }
        TL_iv.pageTableCell a2 = ys9Var.a();
        if (a2 == null || (a = ys9Var.a.a(a2)) < 0) {
            return -1;
        }
        int i4 = a2.colspan;
        int i5 = i4 != 0 ? i4 : 1;
        int[] iArr2 = ys9Var.e;
        int i6 = iArr2[a];
        int i7 = iArr2[Math.min(i5 + a, ys9Var.a.c)];
        if (scrollX < i6 || scrollX >= i7) {
            return -1;
        }
        return a;
    }

    public final zs9 q(en9 en9Var) {
        for (ViewParent parent = en9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof zs9) {
                return (zs9) parent;
            }
            if (parent == this) {
                return null;
            }
        }
        return null;
    }

    public final int r(int i, int i2) {
        int b;
        if (this.G == null) {
            return -1;
        }
        sp9 sp9Var = this.s;
        int left = i - sp9Var.getLeft();
        vs9 vs9Var = this.x;
        int left2 = left - vs9Var.getLeft();
        ys9 ys9Var = this.w;
        int scrollX = sp9Var.getScrollX() + (left2 - ys9Var.getLeft());
        int top = ((i2 - sp9Var.getTop()) - vs9Var.getTop()) - ys9Var.getTop();
        if (ys9Var.a == null || scrollX < (ys9Var.e[0] - ul.M(16.0f)) - ul.M(4.0f) || scrollX >= ys9Var.e[0]) {
            return -1;
        }
        if (ys9Var.v()) {
            int k = ys9Var.k();
            int r = ys9Var.r();
            if (k < 0) {
                return -1;
            }
            int[] iArr = ys9Var.f;
            if (top < iArr[k] || top >= iArr[r + 1]) {
                return -1;
            }
            return k;
        }
        TL_iv.pageTableCell a = ys9Var.a();
        if (a == null || (b = ys9Var.a.b(a)) < 0) {
            return -1;
        }
        int i3 = a.rowspan;
        int i4 = i3 != 0 ? i3 : 1;
        int[] iArr2 = ys9Var.f;
        int i5 = iArr2[b];
        int i6 = iArr2[Math.min(i4 + b, ys9Var.a.b)];
        if (top < i5 || top >= i6) {
            return -1;
        }
        return b;
    }

    public final void s(int i, int i2) {
        int i3;
        sqb sqbVar = this.G;
        if (sqbVar == null || (i3 = sqbVar.b) == 0 || sqbVar.c == 0) {
            return;
        }
        TL_iv.pageTableCell pagetablecell = this.G.d[Math.max(0, Math.min(i, i3 - 1))][Math.max(0, Math.min(i2, this.G.c - 1))];
        if (pagetablecell != null) {
            post(new si9(this, pagetablecell, (byte) 11));
        }
    }

    public void setCellSelectionListener(ts9 ts9Var) {
        this.J = ts9Var;
    }

    public void setLocked(boolean z) {
        this.r.setLocked(z);
        int i = 0;
        while (true) {
            ys9 ys9Var = this.w;
            if (i >= ys9Var.getChildCount()) {
                return;
            }
            View childAt = ys9Var.getChildAt(i);
            if (childAt instanceof zs9) {
                ((zs9) childAt).setLocked(z);
            }
            i++;
        }
    }

    public final boolean t() {
        sqb sqbVar = this.G;
        if (sqbVar == null || sqbVar.g.isEmpty()) {
            return false;
        }
        zs9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(0));
        if (m == null) {
            return false;
        }
        en9 en9Var = m.a;
        en9Var.P();
        en9Var.setSelection(0);
        return true;
    }

    public final boolean u(zs9 zs9Var, boolean z) {
        int indexOf;
        sqb sqbVar = this.G;
        if (sqbVar == null || (indexOf = sqbVar.g.indexOf(zs9Var.b)) < 0) {
            return false;
        }
        int i = z ? indexOf - 1 : indexOf + 1;
        if (i < 0 || i >= this.G.g.size()) {
            return false;
        }
        zs9 m = this.w.m((TL_iv.pageTableCell) this.G.g.get(i));
        if (m == null) {
            return false;
        }
        en9 en9Var = m.a;
        en9Var.P();
        en9Var.setSelection(en9Var.length());
        return true;
    }

    @Override // kvb
    public final void updateColors() {
        ys9 ys9Var;
        en9 en9Var = this.r;
        en9Var.updateColors();
        int i = svb.G6;
        nvb nvbVar = this.n;
        int w0 = svb.w0(i, nvbVar);
        en9Var.setTextColor(w0);
        en9Var.setHintTextColor(svb.r1(0.35f, w0));
        int i2 = 0;
        while (true) {
            ys9Var = this.w;
            if (i2 >= ys9Var.getChildCount()) {
                break;
            }
            View childAt = ys9Var.getChildAt(i2);
            if (childAt instanceof zs9) {
                ((zs9) childAt).a.updateColors();
            }
            i2++;
        }
        ys9Var.b();
        try {
            if (getBackground() instanceof vn9) {
                ((vn9) getBackground()).a(svb.w0(svb.d6, nvbVar));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void v() {
        z();
        ts9 ts9Var = this.J;
        if (ts9Var != null) {
            op9 op9Var = ((oo9) ts9Var).a;
            if (this == op9Var.r4) {
                if (this.I.isEmpty()) {
                    op9Var.P2();
                } else {
                    if (op9Var.K3) {
                        return;
                    }
                    op9Var.O4(this);
                }
            }
        }
    }

    public final void w() {
        ql0 ql0Var = this.a;
        if (ql0Var != null) {
            TL_iv.PageBlock pageBlock = ql0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockTable) {
                ((TL_iv.pageBlockTable) pageBlock).title = mt9.f(this.r.getText());
            }
        }
    }

    public final void x() {
        ys9 ys9Var = this.w;
        ys9Var.s();
        ys9Var.requestLayout();
        ys9Var.invalidate();
        A();
        wo9 wo9Var = this.F;
        if (wo9Var == null || this.a == null) {
            return;
        }
        wo9Var.a();
    }

    public final void y(TL_iv.pageTableCell pagetablecell, TL_iv.pageTableCell pagetablecell2) {
        int i;
        sqb sqbVar = this.G;
        if (sqbVar == null || pagetablecell == null) {
            return;
        }
        int b = sqbVar.b(pagetablecell);
        int a = this.G.a(pagetablecell);
        int b2 = this.G.b(pagetablecell2);
        int a2 = this.G.a(pagetablecell2);
        if (b < 0 || a < 0 || b2 < 0 || a2 < 0) {
            return;
        }
        int min = Math.min(b, b2);
        int min2 = Math.min(a, a2);
        int i2 = this.G.b - 1;
        int i3 = pagetablecell.rowspan;
        if (i3 == 0) {
            i3 = 1;
        }
        int i4 = (b + i3) - 1;
        int i5 = pagetablecell2.rowspan;
        if (i5 == 0) {
            i5 = 1;
        }
        int min3 = Math.min(i2, Math.max(i4, (b2 + i5) - 1));
        int i6 = this.G.c - 1;
        int i7 = pagetablecell.colspan;
        if (i7 == 0) {
            i7 = 1;
        }
        int i8 = (a + i7) - 1;
        int i9 = pagetablecell2.colspan;
        if (i9 == 0) {
            i9 = 1;
        }
        int min4 = Math.min(i6, Math.max(i8, (a2 + i9) - 1));
        while (true) {
            boolean z = false;
            i = min;
            while (min <= min3) {
                int i10 = min2;
                while (min2 <= min4) {
                    sqb sqbVar2 = this.G;
                    TL_iv.pageTableCell pagetablecell3 = sqbVar2.d[min][min2];
                    int i11 = sqbVar2.e[min][min2];
                    int i12 = sqbVar2.f[min][min2];
                    int min5 = Math.min(sqbVar2.b - 1, (sqb.o(pagetablecell3) + i11) - 1);
                    int i13 = this.G.c - 1;
                    int i14 = pagetablecell3.colspan;
                    if (i14 == 0) {
                        i14 = 1;
                    }
                    int min6 = Math.min(i13, (i14 + i12) - 1);
                    if (i11 < i) {
                        z = true;
                        i = i11;
                    }
                    if (i12 < i10) {
                        z = true;
                        i10 = i12;
                    }
                    if (min5 > min3) {
                        min3 = min5;
                        z = true;
                    }
                    if (min6 > min4) {
                        min4 = min6;
                        z = true;
                    }
                    min2++;
                }
                min++;
                min2 = i10;
            }
            if (!z) {
                break;
            } else {
                min = i;
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (i <= min3) {
            for (int i15 = min2; i15 <= min4; i15++) {
                linkedHashSet.add(this.G.d[i][i15]);
            }
            i++;
        }
        LinkedHashSet linkedHashSet2 = this.I;
        if (linkedHashSet2.equals(linkedHashSet)) {
            return;
        }
        linkedHashSet2.clear();
        linkedHashSet2.addAll(linkedHashSet);
        this.w.invalidate();
        v();
    }

    public final void z() {
        setTranslationZ((!this.I.isEmpty() || this.w.hasFocus()) ? ul.M(1.0f) : 0.0f);
        invalidate();
        this.s.invalidate();
        Object parent = getParent();
        if (parent instanceof View) {
            ((View) parent).invalidate();
        }
    }
}
