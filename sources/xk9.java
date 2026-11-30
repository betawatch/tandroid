// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.MimeTypeMap;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.io.File;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xk9 extends hcc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public s72 G3;
    public boolean H3;
    public boolean I3;
    public boolean J3;
    public boolean K3;
    public TL_iv.pageTableCell L3;
    public TL_iv.pageTableCell M3;
    public long N3;
    public float O3;
    public float P3;
    public boolean Q3;
    public kj9 R3;
    public int S3;
    public mi9 T3;
    public final u72 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public mk0 a4;
    public boolean b4;
    public final pk9 c4;
    public final vj9 d4;
    public final qk9 e4;
    public final rk9 f4;
    public final sk9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public mk0 j4;
    public mk0 k4;
    public final tk9 l4;
    public final dk9 m4;
    public final int n3;
    public final ek9 n4;
    public final kqb o3;
    public final fk9 o4;
    public final vk9 p3;
    public final gk9 p4;
    public y57 q3;
    public fo9 q4;
    public boolean r3;
    public gv5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final wj9 u4;
    public final lk9 v3;
    public final hk9 v4;
    public final bpb w3;
    public final t29 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public id9 y4;
    public int z3;
    public int z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xk9(Context context, int i, kqb kqbVar, vk9 vk9Var) {
        super(context, i, 0, false, new jl8(r2, (byte) 12), new ud9(r2, r12), null, kqbVar);
        byte b = 4;
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new u72(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new pk9(this);
        this.d4 = new vj9(this);
        this.e4 = new qk9(this);
        this.f4 = new rk9(this);
        this.g4 = new sk9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new tk9(this);
        this.m4 = new dk9(this);
        this.n4 = new ek9(this);
        this.o4 = new fk9(this);
        this.p4 = new gk9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new wj9(this);
        this.v4 = new hk9(this);
        t29 t29Var = new t29(this, b);
        this.w4 = t29Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        xk9[] xk9VarArr = {this};
        this.n3 = i;
        this.o3 = kqbVar;
        this.p3 = vk9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        H1(new jl8(this, (byte) 13), false);
        setReorderLongPressEnabled(false);
        C1(true);
        lk9 lk9Var = new lk9(this, vk9Var);
        this.v3 = lk9Var;
        lk9Var.Q(this);
        lk9Var.z0 = this.f3;
        bpb m = lk9Var.m(context);
        this.w3 = m;
        gl.C2(m);
        lk9Var.D = new nk9(this, vk9Var);
        j(new dj1(this, vk9Var, (byte) 11));
        this.R3 = new kj9(t29Var);
    }

    public static boolean A3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow);
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || A3(pageBlock);
    }

    public static boolean D3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockDivider) || (pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockCollage) || (pageBlock instanceof TL_iv.pageBlockSlideshow) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || (pageBlock instanceof TL_iv.pageBlockMath) || (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockTable) || (pageBlock instanceof TL_iv.pageBlockButtonRow) || (pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList);
    }

    public static boolean E3(mk0 mk0Var) {
        return mk0Var != null && !mk0Var.i && !w3(mk0Var) && (mk0Var.b instanceof TL_iv.pageBlockParagraph) && mk0Var.c == 0 && mk0Var.d == 0 && !mk0Var.e && mk0Var.k.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void I2(mk0 mk0Var, ArrayList arrayList) {
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            t17 t17Var = mk0Var.g;
            if (t17Var == null || !t17Var.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock2 = mk0Var.b;
            if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                if (pageBlock2.caption == null) {
                    pageBlock2.caption = new TL_iv.PageCaption();
                    mk0Var.b.caption.text = new TL_iv.textEmpty();
                    mk0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mk0Var.b);
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockVideo) {
            t17 t17Var2 = mk0Var.g;
            if (t17Var2 == null || !t17Var2.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock3 = mk0Var.b;
            if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                if (pageBlock3.caption == null) {
                    pageBlock3.caption = new TL_iv.PageCaption();
                    mk0Var.b.caption.text = new TL_iv.textEmpty();
                    mk0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mk0Var.b);
                return;
            }
            return;
        }
        boolean A3 = A3(pageBlock);
        TL_iv.PageBlock pageBlock4 = mk0Var.b;
        if (A3) {
            ArrayList f3 = f3(pageBlock4);
            List Q3 = Q3(mk0Var);
            ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
            for (int i = 0; f3 != null && i < f3.size() && i < Q3.size(); i++) {
                TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) f3.get(i);
                if (((t17) Q3.get(i)).b()) {
                    if ((pageBlock5 instanceof TL_iv.pageBlockPhoto ? ((TL_iv.pageBlockPhoto) pageBlock5).photo_id : pageBlock5 instanceof TL_iv.pageBlockVideo ? ((TL_iv.pageBlockVideo) pageBlock5).video_id : 0L) != 0) {
                        sh9.d(pageBlock5);
                        arrayList2.add(pageBlock5);
                    }
                }
            }
            if (arrayList2.size() < 2) {
                if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                    return;
                }
                return;
            }
            if (mk0Var.b instanceof TL_iv.pageBlockSlideshow) {
                TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                pageblockslideshow.items = arrayList2;
                pageblockslideshow.caption = mk0Var.b.caption;
                pageblockcollage = pageblockslideshow;
            } else {
                TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                pageblockcollage2.items = arrayList2;
                pageblockcollage2.caption = mk0Var.b.caption;
                pageblockcollage = pageblockcollage2;
            }
            sh9.d(pageblockcollage);
            arrayList.add(pageblockcollage);
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
            t17 t17Var3 = mk0Var.g;
            if (t17Var3 == null || !t17Var3.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock6 = mk0Var.b;
            if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                if (pageBlock6.caption == null) {
                    pageBlock6.caption = new TL_iv.PageCaption();
                    mk0Var.b.caption.text = new TL_iv.textEmpty();
                    mk0Var.b.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(mk0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
            t17 t17Var4 = mk0Var.g;
            if (t17Var4 != null && (document = t17Var4.h) != null) {
                ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
            }
            if (t17Var4 == null || !t17Var4.b()) {
                return;
            }
            TL_iv.PageBlock pageBlock7 = mk0Var.b;
            if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                sh9.d(pageBlock7);
                arrayList.add(mk0Var.b);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMap) {
            TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
            int i2 = ol9.N;
            if (pageblockmap.geo instanceof TLRPC.TL_geoPoint) {
                if (pageblockmap.caption == null) {
                    TL_iv.PageCaption pageCaption = new TL_iv.PageCaption();
                    pageblockmap.caption = pageCaption;
                    pageCaption.text = new TL_iv.textEmpty();
                    pageblockmap.caption.credit = new TL_iv.textEmpty();
                }
                arrayList.add(pageblockmap);
                return;
            }
            return;
        }
        if (pageBlock4 instanceof TL_iv.pageBlockMath) {
            if (TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock4).source)) {
                return;
            }
            arrayList.add(mk0Var.b);
            return;
        }
        if (!(pageBlock4 instanceof TL_iv.pageBlockTable)) {
            if (!(pageBlock4 instanceof TL_iv.pageBlockButtonRow)) {
                arrayList.add(pageBlock4);
                return;
            }
            TL_iv.pageBlockButtonRow pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock4;
            ArrayList<TL_keyboard.PageButton> arrayList3 = pageblockbuttonrow.buttons;
            if (arrayList3 == null || arrayList3.isEmpty()) {
                return;
            }
            arrayList.add(pageblockbuttonrow);
            return;
        }
        TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
        if (pageblocktable.title == null) {
            pageblocktable.title = new TL_iv.textEmpty();
        }
        if (pageblocktable.rows != null) {
            for (int i3 = 0; i3 < pageblocktable.rows.size(); i3++) {
                TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i3);
                if (pagetablerow.cells != null) {
                    for (int i4 = 0; i4 < pagetablerow.cells.size(); i4++) {
                        TL_iv.pageTableCell pagetablecell = pagetablerow.cells.get(i4);
                        if (pagetablecell.text == null) {
                            plb.c(pagetablecell, "");
                        } else {
                            pagetablecell.flags |= 128;
                        }
                        int i5 = pagetablecell.colspan;
                        int i6 = pagetablecell.flags;
                        int i7 = i5 > 1 ? i6 | 2 : i6 & (-3);
                        pagetablecell.flags = i7;
                        pagetablecell.flags = pagetablecell.rowspan > 1 ? i7 | 4 : i7 & (-5);
                    }
                }
            }
        }
        if (U4(pageblocktable)) {
            arrayList.add(pageblocktable);
        }
    }

    public static boolean J2(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
    }

    public static void K2(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            if (pageBlock.text == null) {
                pageBlock.text = new TL_iv.textEmpty();
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (pageblockpreformatted.language == null) {
                    pageblockpreformatted.language = "";
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
                if (pageblockblockquote.caption == null) {
                    pageblockblockquote.caption = new TL_iv.textEmpty();
                    return;
                }
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
                if (pageblockpullquote.caption == null) {
                    pageblockpullquote.caption = new TL_iv.textEmpty();
                }
            }
        }
    }

    public static void M2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        R1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    N2(arrayList, pageBlock, i + 1);
                } else if (z4) {
                    arrayList.add(new mk0(pageBlock, i, z ? 1 : 0));
                } else {
                    if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                        R1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                    } else {
                        mk0 mk0Var = new mk0(pageBlock, i, i2);
                        mk0Var.e = z2;
                        mk0Var.f = z3;
                        arrayList.add(mk0Var);
                    }
                    z4 = true;
                }
            }
        }
        if (z4) {
            return;
        }
        R1(arrayList, null, i, i2, z2, z3);
    }

    public static TL_iv.PageBlock M3(mk0 mk0Var, t17 t17Var) {
        boolean A3 = A3(mk0Var.b);
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (!A3) {
            return pageBlock;
        }
        ArrayList f3 = f3(pageBlock);
        ArrayList arrayList = mk0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(t17Var) : -1;
        if (indexOf < 0 || f3 == null || indexOf >= f3.size()) {
            return null;
        }
        return (TL_iv.PageBlock) f3.get(indexOf);
    }

    public static void N2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
        int i2 = 0;
        if (!(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            ArrayList<TL_iv.PageListItem> arrayList2 = ((TL_iv.pageBlockList) pageBlock).items;
            int size = arrayList2.size();
            while (i2 < size) {
                TL_iv.PageListItem pageListItem = arrayList2.get(i2);
                i2++;
                TL_iv.PageListItem pageListItem2 = pageListItem;
                if (pageListItem2 instanceof TL_iv.TL_pageListItemText) {
                    R1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
                } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                    M2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
                }
            }
            return;
        }
        ArrayList<TL_iv.PageListOrderedItem> arrayList3 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
        int size2 = arrayList3.size();
        int i3 = 1;
        while (i2 < size2) {
            TL_iv.PageListOrderedItem pageListOrderedItem = arrayList3.get(i2);
            i2++;
            TL_iv.PageListOrderedItem pageListOrderedItem2 = pageListOrderedItem;
            if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemText) {
                R1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
            } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                int i4 = i3;
                M2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                i3 = i4;
            }
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:149:0x0126, code lost:
    
        r18 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0152, code lost:
    
        r22.L();
        r12 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void N3(xk9[] xk9VarArr, ArrayList arrayList, ccc cccVar) {
        int i;
        boolean z;
        ArrayList arrayList2;
        int i2;
        boolean z2;
        int i3;
        xk9 xk9Var = xk9VarArr[0];
        if (xk9Var != null) {
            ArrayList arrayList3 = xk9Var.t3;
            xk9Var.Y1();
            ArrayList arrayList4 = xk9Var.x4;
            arrayList4.clear();
            HashMap hashMap = new HashMap();
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i = 1;
                if (i4 >= arrayList3.size()) {
                    break;
                }
                mk0 mk0Var = (mk0) arrayList3.get(i4);
                boolean z3 = mk0Var.i;
                ArrayList arrayList5 = mk0Var.k;
                if (!z3) {
                    for (int i6 = 0; i6 < arrayList5.size(); i6++) {
                        Map.-EL.merge(hashMap, (Long) arrayList5.get(i6), 1, new zz0((byte) 1));
                    }
                    if (mk0Var.b instanceof TL_iv.pageBlockParagraph) {
                        i5++;
                    }
                }
                i4++;
            }
            boolean z4 = i5 == 1;
            ArrayList arrayList6 = new ArrayList();
            int i7 = -1;
            int i8 = 0;
            int i9 = 0;
            int i10 = -1;
            mk0 mk0Var2 = null;
            while (i8 < arrayList3.size()) {
                mk0 mk0Var3 = (mk0) arrayList3.get(i8);
                boolean z5 = mk0Var3.i;
                ArrayList arrayList7 = mk0Var3.k;
                if (z5) {
                    int i11 = i10 != i7 ? i : 0;
                    if (!arrayList6.isEmpty()) {
                        me4.v(i, arrayList6);
                    }
                    if (i10 == i7 || arrayList6.size() >= i10) {
                        if (i11 == 0) {
                            if (i9 != 0) {
                                cccVar.L();
                                i9 = 0;
                            }
                            int i12 = bi9.b;
                            tac K = tac.K(bi9.class);
                            K.H = mk0Var3;
                            arrayList.add(K);
                            arrayList4.add(mk0Var3);
                        }
                        z = z4;
                        arrayList2 = arrayList6;
                        i2 = i;
                    } else {
                        z = z4;
                        arrayList2 = arrayList6;
                        i2 = i;
                        i10 = i7;
                    }
                } else {
                    int i13 = i10 != i7 ? i : 0;
                    if (w3(mk0Var3)) {
                        if (i13 == 0) {
                            boolean z6 = ((TL_iv.pageBlockDetails) mk0Var3.b).open;
                            if (!arrayList6.isEmpty() || z6) {
                                if (i9 != 0) {
                                    cccVar.L();
                                    i9 = 0;
                                }
                            } else if (i9 == 0) {
                                cccVar.M();
                                i9 = i;
                            }
                            gk9 gk9Var = xk9Var.p4;
                            int i14 = zh9.b;
                            tac K2 = tac.K(zh9.class);
                            K2.H = mk0Var3;
                            K2.I = gk9Var;
                            arrayList.add(K2);
                            arrayList4.add(mk0Var3);
                            if (!z6) {
                                i10 = arrayList6.size() + 1;
                            }
                        }
                        arrayList6.add(mk0Var3);
                    } else if (i13 == 0) {
                        if (mk0Var2 != null) {
                            ArrayList arrayList8 = mk0Var2.k;
                            int size = arrayList8.size();
                            int i15 = 0;
                            while (true) {
                                z = z4;
                                if (i15 >= size || i15 >= arrayList7.size()) {
                                    break;
                                }
                                arrayList2 = arrayList6;
                                if (!((Long) arrayList8.get(i15)).equals(arrayList7.get(i15))) {
                                    break;
                                }
                                i15++;
                                z4 = z;
                                arrayList6 = arrayList2;
                            }
                            int i16 = size - 1;
                            while (i16 >= i15) {
                                Long l = (Long) arrayList8.get(i16);
                                l.getClass();
                                Integer num = (Integer) hashMap.get(l);
                                if (num != null) {
                                    i3 = i15;
                                    if (num.intValue() >= 2 || i16 > 0 || xk9Var.u3.containsKey(l)) {
                                    }
                                } else {
                                    i3 = i15;
                                }
                                i16--;
                                i15 = i3;
                            }
                        } else {
                            z = z4;
                            arrayList2 = arrayList6;
                        }
                        if (mk0Var2 != null) {
                            xk9Var.r3(mk0Var2, arrayList7, hashMap, arrayList);
                        }
                        if (arrayList2.isEmpty()) {
                            if (i9 == 0) {
                                cccVar.M();
                                i9 = 1;
                            }
                        } else if (i9 != 0) {
                            cccVar.L();
                            i9 = 0;
                        }
                        TL_iv.PageBlock pageBlock = mk0Var3.b;
                        if (pageBlock instanceof TL_iv.pageBlockDivider) {
                            vj9 vj9Var = xk9Var.d4;
                            int i17 = di9.b;
                            tac K3 = tac.K(di9.class);
                            K3.H = mk0Var3;
                            K3.I = vj9Var;
                            arrayList.add(K3);
                        } else if (C3(pageBlock)) {
                            qk9 qk9Var = xk9Var.e4;
                            int i18 = tl9.b;
                            tac K4 = tac.K(tl9.class);
                            K4.d = (int) mk0Var3.a;
                            K4.H = mk0Var3;
                            K4.I = qk9Var;
                            arrayList.add(K4);
                        } else {
                            TL_iv.PageBlock pageBlock2 = mk0Var3.b;
                            if (pageBlock2 instanceof TL_iv.pageBlockAudio) {
                                rk9 rk9Var = xk9Var.f4;
                                int i19 = hh9.b;
                                tac K5 = tac.K(hh9.class);
                                K5.H = mk0Var3;
                                K5.I = rk9Var;
                                arrayList.add(K5);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockDocument) {
                                sk9 sk9Var = xk9Var.g4;
                                int i20 = fi9.b;
                                tac K6 = tac.K(fi9.class);
                                K6.H = mk0Var3;
                                K6.I = sk9Var;
                                arrayList.add(K6);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMap) {
                                tk9 tk9Var = xk9Var.l4;
                                int i21 = nl9.b;
                                tac K7 = tac.K(nl9.class);
                                K7.H = mk0Var3;
                                K7.I = tk9Var;
                                arrayList.add(K7);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockMath) {
                                dk9 dk9Var = xk9Var.m4;
                                int i22 = pl9.b;
                                tac K8 = tac.K(pl9.class);
                                K8.H = mk0Var3;
                                K8.I = dk9Var;
                                arrayList.add(K8);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                fk9 fk9Var = xk9Var.o4;
                                int i23 = do9.b;
                                tac K9 = tac.K(do9.class);
                                K9.H = mk0Var3;
                                K9.I = fk9Var;
                                arrayList.add(K9);
                            } else if (pageBlock2 instanceof TL_iv.pageBlockButtonRow) {
                                pk9 pk9Var = xk9Var.c4;
                                int i24 = oh9.b;
                                tac K10 = tac.K(oh9.class);
                                K10.H = mk0Var3;
                                K10.I = pk9Var;
                                arrayList.add(K10);
                            } else {
                                mk0Var3.p = i8 == 0;
                                mk0Var3.q = z && (pageBlock2 instanceof TL_iv.pageBlockParagraph);
                                if (arrayList3.size() == 2) {
                                    i2 = 1;
                                    if (i8 == 1 && (mk0Var3.b instanceof TL_iv.pageBlockParagraph) && (((mk0) arrayList3.get(0)).b instanceof TL_iv.pageBlockHeading1)) {
                                        z2 = true;
                                        hk9 hk9Var = xk9Var.v4;
                                        int i25 = qo9.b;
                                        tac K11 = tac.K(qo9.class);
                                        K11.H = mk0Var3;
                                        K11.I = hk9Var;
                                        K11.s = z2;
                                        arrayList.add(K11);
                                        arrayList4.add(mk0Var3);
                                        mk0Var2 = mk0Var3;
                                    }
                                } else {
                                    i2 = 1;
                                }
                                z2 = false;
                                hk9 hk9Var2 = xk9Var.v4;
                                int i252 = qo9.b;
                                tac K112 = tac.K(qo9.class);
                                K112.H = mk0Var3;
                                K112.I = hk9Var2;
                                K112.s = z2;
                                arrayList.add(K112);
                                arrayList4.add(mk0Var3);
                                mk0Var2 = mk0Var3;
                            }
                        }
                        i2 = 1;
                        arrayList4.add(mk0Var3);
                        mk0Var2 = mk0Var3;
                    }
                    z = z4;
                    arrayList2 = arrayList6;
                    i2 = i;
                }
                i8++;
                i = i2;
                z4 = z;
                arrayList6 = arrayList2;
                i7 = -1;
            }
            int i26 = i;
            if (i9 != 0) {
                cccVar.L();
            }
            if (mk0Var2 != null) {
                xk9Var.r3(mk0Var2, A4, hashMap, arrayList);
            }
            int i27 = 0;
            while (i27 < arrayList4.size()) {
                mk0 mk0Var4 = (mk0) arrayList4.get(i27);
                mk0Var4.n = false;
                mk0Var4.o = false;
                mk0Var4.l = 0;
                mk0Var4.m = 0;
                int size2 = mk0Var4.k.size();
                if (size2 != 0) {
                    mk0 mk0Var5 = i27 > 0 ? (mk0) arrayList4.get(i27 - 1) : null;
                    int i28 = i27 + 1;
                    mk0 mk0Var6 = i28 < arrayList4.size() ? (mk0) arrayList4.get(i28) : null;
                    mk0Var4.l = size2 - p4(mk0Var4, mk0Var5);
                    int p4 = size2 - p4(mk0Var4, mk0Var6);
                    mk0Var4.m = p4;
                    mk0Var4.n = mk0Var4.l > 0 ? i26 : 0;
                    mk0Var4.o = p4 > 0 ? i26 : 0;
                }
                i27++;
            }
        }
    }

    public static List Q3(mk0 mk0Var) {
        if (mk0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (A3(mk0Var.b)) {
            ArrayList arrayList = mk0Var.h;
            return arrayList != null ? arrayList : Collections.EMPTY_LIST;
        }
        t17 t17Var = mk0Var.g;
        return t17Var != null ? Collections.singletonList(t17Var) : Collections.EMPTY_LIST;
    }

    public static void R1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        mk0 mk0Var = new mk0(pageblockparagraph, i, i2);
        mk0Var.e = z;
        mk0Var.f = z2;
        arrayList.add(mk0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static mi9 R3(View view) {
        if (view instanceof so9) {
            return ((so9) view).getEditText();
        }
        if (view instanceof th9) {
            return ((th9) view).getCaptionEditText();
        }
        if (view instanceof ai9) {
            return ((ai9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock S3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockHeading1) {
            return new TL_iv.pageBlockHeading1();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading2) {
            return new TL_iv.pageBlockHeading2();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading3) {
            return new TL_iv.pageBlockHeading3();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading4) {
            return new TL_iv.pageBlockHeading4();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading5) {
            return new TL_iv.pageBlockHeading5();
        }
        if (pageBlock instanceof TL_iv.pageBlockHeading6) {
            return new TL_iv.pageBlockHeading6();
        }
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return new TL_iv.pageBlockBlockquote();
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return new TL_iv.pageBlockPullquote();
        }
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
            return pageBlock instanceof TL_iv.pageBlockFooter ? new TL_iv.pageBlockFooter() : new TL_iv.pageBlockParagraph();
        }
        TL_iv.pageBlockPreformatted pageblockpreformatted = new TL_iv.pageBlockPreformatted();
        pageblockpreformatted.language = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        return pageblockpreformatted;
    }

    public static fo9 T2(mi9 mi9Var) {
        for (ViewParent parent = mi9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof fo9) {
                return (fo9) parent;
            }
        }
        return null;
    }

    public static t17 T3(rp6 rp6Var, String str) {
        t17 t17Var = new t17();
        t17Var.b = rp6Var.b;
        t17Var.e = str;
        t17Var.j = rp6Var.F;
        t17Var.k = rp6Var.G;
        String str2 = rp6Var.h;
        boolean z = (str2 == null || str == null || !str.equals(str2)) ? false : true;
        t17Var.l = z ? 0 : rp6Var.J;
        t17Var.m = z ? 0 : rp6Var.K;
        t17Var.a = (byte) 1;
        t17Var.f = 0.0f;
        return t17Var;
    }

    public static boolean U4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(uo9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!plb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void V2(ArrayList arrayList, ArrayList arrayList2, java.util.Map map) {
        TL_iv.RichText richText;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) obj;
                if ((pageBlock instanceof TL_iv.pageBlockList) || (pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    N2(arrayList, pageBlock, 1);
                } else if (pageBlock instanceof TL_iv.pageBlockDetails) {
                    TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) pageBlock;
                    if (pageblockdetails.title == null) {
                        pageblockdetails.title = new TL_iv.textEmpty();
                    }
                    arrayList.add(new mk0(pageblockdetails, 0, 0));
                    int size2 = arrayList.size();
                    V2(arrayList, pageblockdetails.blocks, map);
                    if (arrayList.size() == size2) {
                        arrayList.add(new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
                    }
                    mk0 mk0Var = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    mk0Var.i = true;
                    arrayList.add(mk0Var);
                } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                    TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                    long a = wh9.a();
                    V2(arrayList, pageblockblockquoteblocks.blocks, map);
                    for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                        ((mk0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                    }
                    if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                        map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                    }
                } else {
                    arrayList.add(new mk0(pageBlock, 0, 0));
                }
            }
        }
    }

    public static FrameLayout V4(fo9 fo9Var, boolean z) {
        io9 m;
        plb model = fo9Var.getModel();
        if (model != null) {
            int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i2 = z ? -1 : Integer.MAX_VALUE;
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : fo9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (plb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i2 || (o == i2 && a < i) : o > i2 || (o == i2 && a < i)) {
                    pagetablecell = pagetablecell2;
                    i = a;
                    i2 = o;
                }
            }
            if (pagetablecell != null && (m = fo9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return fo9Var;
    }

    public static ArrayList W2(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        V2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList f3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] h5(fo9 fo9Var) {
        plb plbVar = fo9Var.G;
        for (int size = plbVar != null ? plbVar.g.size() : 0; size >= 0; size--) {
            mi9 n = fo9Var.n(size);
            int length = n != null ? n.length() : 0;
            if (length > 0) {
                return new int[]{size, length};
            }
        }
        return null;
    }

    public static boolean k3(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockMap) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument) || C3(pageBlock);
    }

    public static boolean k4(mi9 mi9Var, float f, float f2) {
        if (mi9Var != null && mi9Var.getVisibility() == 0) {
            mi9Var.getLocationOnScreen(new int[2]);
            float f3 = f - r1[0];
            float f4 = f2 - r1[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= mi9Var.getWidth() && f4 <= mi9Var.getHeight()) {
                int offsetForPosition = mi9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                mi9Var.P();
                mi9Var.setSelection(Math.max(0, Math.min(offsetForPosition, mi9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int o4(int i, mk0 mk0Var, boolean z) {
        if (mk0Var == null) {
            return gl.M(2.0f);
        }
        return ck9.y(16.0f, Math.max(0, i - (mk0Var.k.size() - (z ? mk0Var.l : mk0Var.m))), gl.M(2.0f));
    }

    public static int p4(mk0 mk0Var, mk0 mk0Var2) {
        ArrayList arrayList = mk0Var.k;
        int i = 0;
        if (mk0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = mk0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                ((so9) childAt).setLocked(z);
            } else if (childAt instanceof fo9) {
                ((fo9) childAt).setLocked(z);
            } else if (childAt instanceof th9) {
                ((th9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof ai9) {
                ((ai9) childAt).setLocked(z);
            } else if (childAt instanceof ei9) {
                childAt.invalidate();
            }
        }
    }

    public static boolean u3(int i) {
        return i == 21 || i == 22 || i == 19 || i == 20;
    }

    public static int v2(int i) {
        if (i == 4) {
            return 114971;
        }
        if (i == 16384) {
            return 32772;
        }
        return i == 32768 ? 16388 : 4;
    }

    public static boolean w3(mk0 mk0Var) {
        return mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockDetails);
    }

    public static boolean y3(TL_iv.PageBlock pageBlock) {
        return ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || D3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !so9.y(pageBlock).isEmpty()) ? false : true;
    }

    public static boolean z3(TL_iv.PageBlock pageBlock) {
        return (D3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails)) ? false : true;
    }

    public final ArrayList A2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            for (t17 t17Var : Q3((mk0) arrayList2.get(i))) {
                if (t17Var.b() && (photo = t17Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(t17Var.g);
                }
            }
            i++;
        }
    }

    public final ArrayList A4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            mk0 mk0Var = (mk0) obj;
            boolean A3 = A3(mk0Var.b);
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (A3) {
                ArrayList f3 = f3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (f3 != null) {
                    int size2 = f3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = f3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        t17 y4 = y4(pageBlock2);
                        if (y4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(y4);
                        }
                    }
                    f3.clear();
                    f3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    mk0Var.h = arrayList4;
                    arrayList2.add(mk0Var);
                }
            } else if ((pageBlock instanceof TL_iv.pageBlockPhoto) || (pageBlock instanceof TL_iv.pageBlockVideo) || (pageBlock instanceof TL_iv.pageBlockAudio) || (pageBlock instanceof TL_iv.pageBlockDocument)) {
                t17 y42 = y4(pageBlock);
                if (y42 != null) {
                    mk0Var.g = y42;
                    arrayList2.add(mk0Var);
                }
            } else {
                arrayList2.add(mk0Var);
            }
        }
        return arrayList2;
    }

    public final void B2() {
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = cm9.g(arrayList);
        F2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        V2(arrayList, cm9.b(g), hashMap);
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.onContentChanged();
            vk9Var.R();
        }
    }

    public final void B4(int i, int i2, int i3) {
        if (i >= 0) {
            KeyEvent.Callback m = this.f3.m(i);
            if (m instanceof so9) {
                so9 so9Var = (so9) m;
                mi9 authorEditText = (i2 == 1 && so9Var.l()) ? so9Var.getAuthorEditText() : so9Var.getEditText();
                authorEditText.P();
                authorEditText.setSelection(Math.max(0, Math.min(i3, authorEditText.length())));
                return;
            }
            if (!(m instanceof fo9)) {
                if (m instanceof th9) {
                    mi9 captionEditText = ((th9) m).getCaptionEditText();
                    captionEditText.P();
                    captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
                    return;
                }
                return;
            }
            fo9 fo9Var = (fo9) m;
            mi9 n = fo9Var.n(i2);
            if (n == null) {
                n = fo9Var.n(0);
            }
            if (n != null) {
                n.P();
                n.setSelection(Math.max(0, Math.min(i3, n.length())));
            }
        }
    }

    public final mk0 C2() {
        int i;
        mk0 D4;
        mk0 P2 = P2();
        if (P2 != null) {
            return P2;
        }
        lk9 lk9Var = this.v3;
        if (lk9Var == null || (i = lk9Var.p0) < 0 || (D4 = D4(i)) == null) {
            return null;
        }
        return D4;
    }

    public final void C4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof jh9) {
                jh9 jh9Var = (jh9) childAt;
                jh9Var.b.a(jh9Var.a, new ud9(jh9Var, (byte) 1));
            }
        }
        invalidate();
    }

    public final void D2() {
        ArrayList arrayList;
        lk9 lk9Var = this.v3;
        int i = lk9Var.p0;
        int i2 = lk9Var.r0;
        int i3 = lk9Var.s0;
        if (V1(i, i2, i3, lk9Var.u0, new String[]{""})) {
            return;
        }
        if (i > i3) {
            i3 = i;
            i = i3;
        }
        ArrayList arrayList2 = new ArrayList();
        byte b = 0;
        int max = Math.max(0, i);
        while (true) {
            arrayList = this.t3;
            if (max > i3) {
                break;
            }
            ArrayList arrayList3 = this.x4;
            if (max >= arrayList3.size()) {
                break;
            }
            mk0 mk0Var = (mk0) arrayList3.get(max);
            if (mk0Var.t == 0 && arrayList.indexOf(mk0Var) >= 0) {
                arrayList2.add(mk0Var);
            }
            max++;
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        int indexOf = arrayList.indexOf(arrayList2.get(0));
        arrayList.removeAll(arrayList2);
        if (arrayList.isEmpty()) {
            arrayList.add(new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
        }
        HashMap hashMap = this.u3;
        if (!hashMap.isEmpty()) {
            HashSet hashSet = new HashSet();
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                hashSet.addAll(((mk0) arrayList.get(i4)).k);
            }
            hashMap.keySet().retainAll(hashSet);
        }
        w2();
        V3();
        w4();
        lk9Var.e(false);
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        post(new rj9(this, (mk0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), b));
    }

    public final mk0 D4(int i) {
        if (i < 0) {
            return null;
        }
        ArrayList arrayList = this.x4;
        if (i < arrayList.size()) {
            return (mk0) arrayList.get(i);
        }
        return null;
    }

    public final boolean E2() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            lk9Var.e(false);
            return true;
        }
        if (this.q4 == null) {
            return false;
        }
        L2();
        return true;
    }

    public final void E4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new mk0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void F2() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null) {
            lk9Var.e(true);
        }
        L2();
        m3();
        IdentityHashMap identityHashMap = this.h4;
        Iterator it = identityHashMap.values().iterator();
        while (it.hasNext()) {
            ((am9) it.next()).b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        Iterator it2 = identityHashMap2.values().iterator();
        while (it2.hasNext()) {
            ((wl9) it2.next()).a();
        }
        identityHashMap2.clear();
    }

    public final boolean F3() {
        int i;
        mk0 D4;
        lk9 lk9Var = this.v3;
        return lk9Var != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0 && i >= 0 && i < this.x4.size() && lk9Var.q0 == 1 && lk9Var.t0 == 1 && (D4 = D4(i)) != null && so9.n(D4.b);
    }

    public final View F4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override // hcc
    public final boolean G1() {
        return this.b4;
    }

    public final int G2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (w3((mk0) arrayList.get(i3))) {
                i2++;
            } else if (((mk0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean G3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    mk0 mk0Var = (mk0) arrayList.get(i);
                    if (!mk0Var.i && !w3(mk0Var)) {
                        if (!mk0Var.k.isEmpty() || so9.n(mk0Var.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final int[] G4() {
        ArrayList arrayList = this.t3;
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w()) {
            mk0 P2 = P2();
            int indexOf = P2 != null ? arrayList.indexOf(P2) : -1;
            if (indexOf >= 0) {
                return new int[]{indexOf, indexOf};
            }
            return null;
        }
        int indexOf2 = arrayList.indexOf(D4(lk9Var.p0));
        int indexOf3 = arrayList.indexOf(D4(lk9Var.s0));
        if (indexOf2 < 0 || indexOf3 < 0) {
            return null;
        }
        return new int[]{Math.min(indexOf2, indexOf3), Math.max(indexOf2, indexOf3)};
    }

    public final mi9 H2(int i) {
        if (!w3(D4(i))) {
            return null;
        }
        View F4 = F4(i);
        if (F4 instanceof ai9) {
            return ((ai9) F4).getEditText();
        }
        return null;
    }

    public final boolean H3() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            int i = lk9Var.p0;
            int i2 = lk9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    mk0 D4 = D4(i);
                    if (D4 != null) {
                        if (B3(D4.b)) {
                            z = true;
                        }
                    }
                    i++;
                }
                return z;
            }
        }
        return false;
    }

    public final boolean H4() {
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            if (K3()) {
                int i = lk9Var.p0;
                int i2 = lk9Var.q0;
                int i3 = lk9Var.t0;
                int i4 = lk9Var.r0;
                int i5 = lk9Var.u0;
                int i6 = i2;
                while (i6 <= i3) {
                    mi9 T4 = T4(i, i6);
                    if (T4 != null) {
                        int length = T4.length();
                        int i7 = i6 == i2 ? i4 : 0;
                        int i8 = i6 == i3 ? i5 : length;
                        if (i2 == i3) {
                            i7 = Math.min(i4, i5);
                            i8 = Math.max(i4, i5);
                        }
                        if (Math.max(0, Math.min(i7, length)) < Math.max(0, Math.min(i8, length))) {
                            return true;
                        }
                    }
                    i6++;
                }
            } else if (x3()) {
                mi9 H2 = H2(lk9Var.p0);
                if (H2 != null && Math.max(0, Math.min(Math.min(lk9Var.r0, lk9Var.u0), H2.length())) < Math.max(0, Math.min(Math.max(lk9Var.r0, lk9Var.u0), H2.length()))) {
                    return true;
                }
            } else if (v3()) {
                mi9 r2 = r2(lk9Var.p0);
                if (r2 != null) {
                    int i9 = lk9Var.r0;
                    int i10 = lk9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i9, i10), r2.length())) < Math.max(0, Math.min(Math.max(i9, i10), r2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean F3 = F3();
                int i11 = lk9Var.p0;
                if (F3) {
                    mi9 n4 = n4(i11);
                    if (n4 != null) {
                        int i12 = lk9Var.r0;
                        int i13 = lk9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i12, i13), n4.length())) < Math.max(0, Math.min(Math.max(i12, i13), n4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i14 = lk9Var.s0;
                    int i15 = lk9Var.r0;
                    int i16 = lk9Var.u0;
                    if (i11 >= 0 && i14 >= 0 && i14 >= i11 && i14 < this.x4.size()) {
                        int i17 = i11;
                        while (i17 <= i14) {
                            mk0 D4 = D4(i17);
                            if (D4 != null) {
                                if (D4.t == 0) {
                                    TL_iv.PageBlock pageBlock = D4.b;
                                    if (!z3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int g2 = g2(i17);
                                if (Math.max(0, Math.min(i17 == i11 ? i15 : 0, g2)) < Math.max(0, Math.min(i17 == i14 ? i16 : g2, g2))) {
                                    return true;
                                }
                            }
                            i17++;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // hcc
    public final void I1() {
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean I3(int i, int i2, int i3, int i4, int i5) {
        int length;
        int g;
        int A;
        int max;
        int max2;
        if (x3()) {
            mi9 H2 = H2(i2);
            return (H2 == null || (max = Math.max(0, Math.min(Math.min(i3, i5), H2.length()))) >= (max2 = Math.max(0, Math.min(Math.max(i3, i5), H2.length()))) || (H2.c(max, max2) & i) == 0) ? false : true;
        }
        if (!F3()) {
            int i6 = i2;
            boolean z = false;
            while (i6 <= i4) {
                mk0 D4 = D4(i6);
                if (D4 != null) {
                    TL_iv.PageBlock pageBlock = D4.b;
                    if (z3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                        int g2 = g2(i6);
                        int i7 = i6 == i2 ? i3 : 0;
                        int i8 = i6 == i4 ? i5 : g2;
                        int max3 = Math.max(0, Math.min(i7, g2));
                        int max4 = Math.max(0, Math.min(i8, g2));
                        if (max3 >= max4) {
                            continue;
                        } else {
                            so9 t2 = t2(i6);
                            if (t2 != null ? (t2.getStyleDelegate().c(max3, max4) & i) != 0 : uo9.i(max3, max4, i, so9.z(D4(i6).b))) {
                                z = true;
                            }
                        }
                    }
                }
                i6++;
            }
            return z;
        }
        mi9 n4 = n4(i2);
        if (n4 == null || (g = ck9.g(i3, i5, (length = n4.length()), 0)) >= (A = uv6.A(i3, i5, length, 0)) || (n4.c(g, A) & i) == 0) {
        }
    }

    public final int[] I4() {
        lk9 lk9Var = this.v3;
        if (lk9Var == null) {
            return null;
        }
        int i = lk9Var.p0;
        int i2 = lk9Var.s0;
        if (i < 0 || i2 < 0) {
            return null;
        }
        mk0 D4 = D4(i);
        mk0 D42 = D4(i2);
        if (D4 == null || D42 == null) {
            return null;
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(D4);
        int indexOf2 = arrayList.indexOf(D42);
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            indexOf = indexOf2;
            indexOf2 = indexOf;
        }
        return new int[]{indexOf, indexOf2};
    }

    @Override // hcc
    public final void J1() {
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.L();
        }
        C4();
    }

    public final boolean J3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i3;
        boolean z = false;
        while (i7 <= i5) {
            mi9 T4 = T4(i2, i7);
            if (T4 != null) {
                int length = T4.length();
                int i8 = i7 == i3 ? i4 : 0;
                int i9 = i7 == i5 ? i6 : length;
                if (i3 == i5) {
                    i8 = Math.min(i4, i6);
                    i9 = Math.max(i4, i6);
                }
                int max = Math.max(0, Math.min(i8, length));
                int max2 = Math.max(0, Math.min(i9, length));
                if (max >= max2) {
                    continue;
                } else {
                    if ((T4.c(max, max2) & i) == 0) {
                        return false;
                    }
                    z = true;
                }
            }
            i7++;
        }
        return z;
    }

    public final void J4(mi9 mi9Var) {
        mi9Var.d2 = this.r3;
        mi9Var.D(new s72(this, (byte) 4));
    }

    @Override // hcc
    public final void K1(na9 na9Var) {
        vk9 vk9Var = this.p3;
        if (vk9Var == null || na9Var == null) {
            return;
        }
        View view = na9Var.a;
        view.getLocationOnScreen(new int[2]);
        view.getWidth();
        this.b4 = vk9Var.a(view.getHeight() + r1[1]);
    }

    public final boolean K3() {
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w()) {
            return false;
        }
        int i = lk9Var.p0;
        int i2 = lk9Var.s0;
        mk0 D4 = D4(i);
        return i == i2 && D4 != null && (D4.b instanceof TL_iv.pageBlockTable);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        if (r8 > 1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0203 A[LOOP:12: B:134:0x01fd->B:136:0x0203, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0223 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x023d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0462 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x048b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04b4 A[LOOP:17: B:216:0x04b2->B:217:0x04b4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04c5 A[LOOP:18: B:220:0x04c3->B:221:0x04c5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04fb  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05c1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05d4  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0556  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0531  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x048f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0460 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0465 A[EDGE_INSN: B:294:0x0465->B:181:0x0465 BREAK  A[LOOP:13: B:168:0x0441->B:286:0x0441], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0 A[LOOP:3: B:41:0x00ba->B:43:0x00c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120 A[LOOP:6: B:70:0x011a->B:72:0x0120, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138  */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K4(fo9 fo9Var) {
        int i;
        int i2;
        HashSet hashSet;
        Iterator<TL_iv.pageTableCell> it;
        boolean z;
        HashSet hashSet2;
        Iterator<TL_iv.pageTableCell> it2;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        gv5 gv5Var;
        int i8;
        int M;
        int i9;
        int[] iArr;
        FrameLayout V4;
        ?? r1;
        int i10;
        int i11;
        boolean z5;
        Iterator it3;
        Iterator it4;
        int i12;
        int i13;
        int i14;
        int i15;
        final int i16;
        final int i17;
        boolean z6;
        String M0;
        String str;
        int i18;
        String str2;
        final ?? r9;
        int i19;
        int i20;
        HashSet hashSet3;
        Iterator<TL_iv.pageTableCell> it5;
        boolean equals;
        final fo9 fo9Var2 = fo9Var;
        final plb model = fo9Var2.getModel();
        LinkedHashSet linkedHashSet = fo9Var2.I;
        if (model != null) {
            TL_iv.pageBlockTable pageblocktable = model.a;
            Set<TL_iv.pageTableCell> selectedCells = fo9Var2.getSelectedCells();
            if (selectedCells.isEmpty()) {
                return;
            }
            int size = selectedCells.size();
            int i21 = 1;
            if (size >= 2) {
                int i22 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                int i23 = Integer.MAX_VALUE;
                int i24 = -1;
                int i25 = -1;
                for (TL_iv.pageTableCell pagetablecell : selectedCells) {
                    int b = model.b(pagetablecell);
                    int a = model.a(pagetablecell);
                    int o = plb.o(pagetablecell);
                    int i26 = pagetablecell.colspan;
                    if (i26 == 0) {
                        i26 = 1;
                    }
                    i22 = Math.min(i22, b);
                    i23 = Math.min(i23, a);
                    i24 = Math.max(i24, (b + o) - 1);
                    i25 = Math.max(i25, (a + i26) - 1);
                }
                HashSet hashSet4 = new HashSet();
                loop1: while (i22 <= i24) {
                    for (int i27 = i23; i27 <= i25; i27++) {
                        if (i22 < 0 || i27 < 0 || i22 >= model.b || i27 >= model.c) {
                            equals = false;
                            break loop1;
                        }
                        hashSet4.add(model.d[i22][i27]);
                    }
                    i22++;
                }
                equals = hashSet4.equals(new HashSet(selectedCells));
                if (equals) {
                    i = 1;
                    if (size == 1) {
                        TL_iv.pageTableCell next = selectedCells.iterator().next();
                        if (plb.n(next) <= 1) {
                            int i28 = next.rowspan;
                            if (i28 == 0) {
                                i28 = 1;
                            }
                        }
                        i2 = 1;
                        hashSet = new HashSet();
                        it = selectedCells.iterator();
                        while (it.hasNext()) {
                            hashSet.add(Integer.valueOf(model.b(it.next())));
                        }
                        if (!hashSet.isEmpty()) {
                            Iterator it6 = hashSet.iterator();
                            loop4: while (it6.hasNext()) {
                                int intValue = ((Integer) it6.next()).intValue();
                                if (intValue >= 0 && intValue < model.b) {
                                    for (int i29 = 0; i29 < model.c; i29++) {
                                        if (model.e[intValue][i29] == intValue && selectedCells.contains(model.d[intValue][i29])) {
                                        }
                                    }
                                }
                            }
                            z = true;
                            hashSet2 = new HashSet();
                            it2 = selectedCells.iterator();
                            while (it2.hasNext()) {
                                hashSet2.add(Integer.valueOf(model.a(it2.next())));
                            }
                            if (!hashSet2.isEmpty()) {
                                Iterator it7 = hashSet2.iterator();
                                loop7: while (it7.hasNext()) {
                                    int intValue2 = ((Integer) it7.next()).intValue();
                                    if (intValue2 >= 0 && intValue2 < model.c) {
                                        for (int i30 = 0; i30 < model.b; i30++) {
                                            if (model.f[i30][intValue2] == intValue2 && selectedCells.contains(model.d[i30][intValue2])) {
                                            }
                                        }
                                    }
                                }
                                z2 = true;
                                if (!selectedCells.isEmpty() || model.b <= 0 || model.c <= 0) {
                                    z3 = false;
                                } else {
                                    HashSet hashSet5 = new HashSet();
                                    for (int i31 = 0; i31 < model.b; i31++) {
                                        for (int i32 = 0; i32 < model.c; i32++) {
                                            hashSet5.add(model.d[i31][i32]);
                                        }
                                    }
                                    z3 = hashSet5.equals(new HashSet(selectedCells));
                                }
                                z4 = z3 || (model.b == 1 && model.c == 1);
                                if (z || z3) {
                                    i3 = 1;
                                } else {
                                    HashSet hashSet6 = new HashSet();
                                    Iterator<TL_iv.pageTableCell> it8 = selectedCells.iterator();
                                    while (it8.hasNext()) {
                                        hashSet6.add(Integer.valueOf(model.b(it8.next())));
                                        i21 = i21;
                                    }
                                    i3 = i21;
                                    if (hashSet6.size() < model.b) {
                                        i4 = i3;
                                        if (z2 && !z3) {
                                            hashSet3 = new HashSet();
                                            it5 = selectedCells.iterator();
                                            while (it5.hasNext()) {
                                                hashSet3.add(Integer.valueOf(model.a(it5.next())));
                                            }
                                            if (hashSet3.size() < model.c) {
                                                i5 = i3;
                                                i6 = (z4 || !z2 || model.c >= ce7.s1(this.n3).l4.k0.f()) ? 0 : i3;
                                                i7 = (z4 || !z) ? 0 : i3;
                                                gv5Var = this.r4;
                                                i8 = i;
                                                if (gv5Var != null) {
                                                    this.r4 = null;
                                                    gv5Var.v();
                                                }
                                                M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                                FrameLayout V42 = V4(fo9Var2, false);
                                                i9 = i5;
                                                iArr = new int[2];
                                                V42.getLocationOnScreen(iArr);
                                                if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                                                    V4 = V42;
                                                    r1 = i3;
                                                } else {
                                                    boolean z7 = i3;
                                                    V4 = V4(fo9Var2, z7);
                                                    r1 = z7;
                                                }
                                                final gv5 O = this.p3.O(V4);
                                                O.s = (short) 0;
                                                O.t = false;
                                                O.k0 = r1;
                                                LinearLayout linearLayout = new LinearLayout(getContext());
                                                linearLayout.setMinimumWidth(gl.M(208.0f));
                                                linearLayout.setOrientation(r1);
                                                TextView textView = new TextView(getContext());
                                                i10 = i2;
                                                i11 = i4;
                                                me4.u(12.0f, 2131754042, 1, textView, null);
                                                textView.setGravity(17);
                                                int i33 = pqb.y6;
                                                kqb kqbVar = this.o3;
                                                nrb.X(textView, i33, kqbVar);
                                                linearLayout.addView(textView, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                                LinearLayout linearLayout2 = new LinearLayout(getContext());
                                                boolean z8 = z;
                                                linearLayout2.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                                linearLayout2.setOrientation(0);
                                                linearLayout.addView(linearLayout2, que.r(-2, -2, 17));
                                                cj9 cj9Var = new cj9(R.drawable.iv_align_horiz_left, kqbVar, getContext());
                                                cj9Var.e = (byte) 4;
                                                cj9Var.updateColors();
                                                cj9Var.b();
                                                int i34 = pqb.G8;
                                                cj9Var.c(i34);
                                                linearLayout2.addView(cj9Var, que.o(32, 32));
                                                cj9 cj9Var2 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar, getContext());
                                                cj9Var2.e = (byte) 4;
                                                cj9Var2.updateColors();
                                                cj9Var2.b();
                                                cj9Var2.c(i34);
                                                linearLayout2.addView(cj9Var2, que.o(32, 32));
                                                cj9 cj9Var3 = new cj9(R.drawable.iv_align_horiz_right, kqbVar, getContext());
                                                cj9Var3.e = (byte) 4;
                                                cj9Var3.updateColors();
                                                cj9Var3.b();
                                                cj9Var3.c(i34);
                                                final cj9[] cj9VarArr = {cj9Var, cj9Var2, cj9Var3};
                                                boolean z9 = z2;
                                                linearLayout2.addView(cj9Var3, que.o(32, 32));
                                                z5 = z3;
                                                linearLayout2.addView(new Space(getContext()), que.o(8, 0));
                                                cj9 cj9Var4 = new cj9(R.drawable.iv_align_vert_top, kqbVar, getContext());
                                                cj9Var4.e = (byte) 4;
                                                cj9Var4.updateColors();
                                                cj9Var4.b();
                                                cj9Var4.c(i34);
                                                linearLayout2.addView(cj9Var4, que.o(32, 32));
                                                cj9 cj9Var5 = new cj9(R.drawable.iv_align_vert_middle, kqbVar, getContext());
                                                cj9Var5.e = (byte) 4;
                                                cj9Var5.updateColors();
                                                cj9Var5.b();
                                                cj9Var5.c(i34);
                                                linearLayout2.addView(cj9Var5, que.o(32, 32));
                                                cj9 cj9Var6 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar, getContext());
                                                cj9Var6.e = (byte) 4;
                                                cj9Var6.updateColors();
                                                cj9Var6.b();
                                                cj9Var6.c(i34);
                                                final cj9[] cj9VarArr2 = {cj9Var4, cj9Var5, cj9Var6};
                                                linearLayout2.addView(cj9Var6, que.o(32, 32));
                                                O.q(linearLayout);
                                                it3 = linkedHashSet.iterator();
                                                int i35 = -1;
                                                while (true) {
                                                    if (!it3.hasNext()) {
                                                        break;
                                                    }
                                                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) it3.next();
                                                    if (pagetablecell2 != null) {
                                                        if (pagetablecell2.align_right) {
                                                            i20 = 2;
                                                        } else if (pagetablecell2.align_center) {
                                                            i20 = 1;
                                                        }
                                                        if (i35 == -1) {
                                                            if (i35 != i20) {
                                                                i35 = -1;
                                                                break;
                                                            }
                                                        } else {
                                                            i35 = i20;
                                                        }
                                                    }
                                                    i20 = 0;
                                                    if (i35 == -1) {
                                                    }
                                                }
                                                it4 = linkedHashSet.iterator();
                                                int i36 = -1;
                                                while (true) {
                                                    if (!it4.hasNext()) {
                                                        i12 = i36;
                                                        break;
                                                    }
                                                    TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) it4.next();
                                                    if (pagetablecell3 != null) {
                                                        if (pagetablecell3.valign_bottom) {
                                                            i19 = 2;
                                                        } else if (pagetablecell3.valign_middle) {
                                                            i19 = 1;
                                                        }
                                                        if (i36 == -1) {
                                                            if (i36 != i19) {
                                                                i12 = -1;
                                                                break;
                                                            }
                                                        } else {
                                                            i36 = i19;
                                                        }
                                                    }
                                                    i19 = 0;
                                                    if (i36 == -1) {
                                                    }
                                                }
                                                i13 = 0;
                                                while (i13 < 3) {
                                                    cj9VarArr[i13].setSelected(i13 == i35);
                                                    i13++;
                                                }
                                                i15 = 0;
                                                while (i15 < 3) {
                                                    cj9VarArr2[i15].setSelected(i15 == i12);
                                                    i15++;
                                                }
                                                for (i16 = 0; i16 < 3; i16++) {
                                                    final byte b2 = 0;
                                                    cj9VarArr[i16].setOnClickListener(new View.OnClickListener() { // from class: oj9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b3 = b2;
                                                            cj9[] cj9VarArr3 = cj9VarArr;
                                                            int i37 = i16;
                                                            fo9 fo9Var3 = fo9Var2;
                                                            switch (b3) {
                                                                case 0:
                                                                    ho9 ho9Var = fo9Var3.w;
                                                                    Iterator it9 = fo9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        plb.k(pagetablecell4, i37);
                                                                        io9 m = ho9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    ho9Var.invalidate();
                                                                    fk9 fk9Var = fo9Var3.F;
                                                                    if (fk9Var != null && fo9Var3.a != null) {
                                                                        fk9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        cj9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    ho9 ho9Var2 = fo9Var3.w;
                                                                    Iterator it10 = fo9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        plb.m(pagetablecell5, i37);
                                                                        io9 m2 = ho9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    ho9Var2.invalidate();
                                                                    fk9 fk9Var2 = fo9Var3.F;
                                                                    if (fk9Var2 != null && fo9Var3.a != null) {
                                                                        fk9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        cj9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                }
                                                i17 = 0;
                                                for (i14 = 3; i17 < i14; i14 = 3) {
                                                    final byte b3 = 1;
                                                    cj9VarArr2[i17].setOnClickListener(new View.OnClickListener() { // from class: oj9
                                                        @Override // android.view.View.OnClickListener
                                                        public final void onClick(View view) {
                                                            byte b32 = b3;
                                                            cj9[] cj9VarArr3 = cj9VarArr2;
                                                            int i37 = i17;
                                                            fo9 fo9Var3 = fo9Var2;
                                                            switch (b32) {
                                                                case 0:
                                                                    ho9 ho9Var = fo9Var3.w;
                                                                    Iterator it9 = fo9Var3.I.iterator();
                                                                    while (it9.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) it9.next();
                                                                        plb.k(pagetablecell4, i37);
                                                                        io9 m = ho9Var.m(pagetablecell4);
                                                                        if (m != null && m.b != null) {
                                                                            m.a();
                                                                            m.invalidate();
                                                                        }
                                                                    }
                                                                    ho9Var.invalidate();
                                                                    fk9 fk9Var = fo9Var3.F;
                                                                    if (fk9Var != null && fo9Var3.a != null) {
                                                                        fk9Var.a();
                                                                    }
                                                                    int i38 = 0;
                                                                    while (i38 < 3) {
                                                                        cj9VarArr3[i38].setSelected(i38 == i37);
                                                                        i38++;
                                                                    }
                                                                    break;
                                                                default:
                                                                    ho9 ho9Var2 = fo9Var3.w;
                                                                    Iterator it10 = fo9Var3.I.iterator();
                                                                    while (it10.hasNext()) {
                                                                        TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it10.next();
                                                                        plb.m(pagetablecell5, i37);
                                                                        io9 m2 = ho9Var2.m(pagetablecell5);
                                                                        if (m2 != null && m2.b != null) {
                                                                            m2.a();
                                                                            m2.invalidate();
                                                                        }
                                                                    }
                                                                    ho9Var2.invalidate();
                                                                    fk9 fk9Var2 = fo9Var3.F;
                                                                    if (fk9Var2 != null && fo9Var3.a != null) {
                                                                        fk9Var2.a();
                                                                    }
                                                                    int i39 = 0;
                                                                    while (i39 < 3) {
                                                                        cj9VarArr3[i39].setSelected(i39 == i37);
                                                                        i39++;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                    });
                                                    i17++;
                                                }
                                                O.o(true);
                                                O.d0 = ep7.l3;
                                                if (!linkedHashSet.isEmpty()) {
                                                    Iterator it9 = linkedHashSet.iterator();
                                                    while (it9.hasNext()) {
                                                        if (!((TL_iv.pageTableCell) it9.next()).header) {
                                                        }
                                                    }
                                                    z6 = true;
                                                    if (!z6) {
                                                        M0 = sc6.M0(2131753980, null);
                                                    } else if (z5 || !(size <= 1 || z9 || z8)) {
                                                        M0 = sc6.M0(2131754008, null);
                                                    } else {
                                                        if (z9) {
                                                            i18 = 2131754007;
                                                            str = null;
                                                        } else {
                                                            str = null;
                                                            i18 = z8 ? 2131754006 : 2131754009;
                                                        }
                                                        M0 = sc6.M0(i18, str);
                                                    }
                                                    O.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                                                    if (i8 == 0) {
                                                        str2 = null;
                                                        final byte b4 = 2;
                                                        O.b(R.drawable.iv_table_merge, sc6.M0(2131753985, null), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b5;
                                                                ArrayList arrayList;
                                                                byte b6 = b4;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b5 = plbVar2.b(pagetablecell8)) >= 0 && b5 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b5).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b10, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    } else {
                                                        str2 = null;
                                                    }
                                                    if (i10 != 0) {
                                                        final byte b5 = 3;
                                                        O.b(R.drawable.iv_table_unmerge, sc6.M0(2131753977, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b6 = b5;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b6) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b10, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i6 != 0) {
                                                        final byte b6 = 4;
                                                        O.b(R.drawable.iv_table_insert_left, sc6.M0(2131753995, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b6;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b7 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b7));
                                                                                i37 = Math.min(i37, b7);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b10, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b7 = 5;
                                                        O.b(R.drawable.iv_table_insert_right, sc6.M0(2131753994, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b7;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b8 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b8; i44 < b8 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b10, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i7 != 0) {
                                                        final byte b8 = 6;
                                                        O.b(R.drawable.iv_table_insert_top, sc6.M0(2131753997, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b8;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b9 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b9);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b9 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b10, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                        final byte b9 = 7;
                                                        O.b(R.drawable.iv_table_insert_bottom, sc6.M0(2131753996, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b10 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b10, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, false);
                                                    }
                                                    if (i9 == 0) {
                                                        String M02 = sc6.M0(2131754024, str2);
                                                        final byte b10 = 8;
                                                        Runnable runnable = new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b10;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b102, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b11 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b11, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        };
                                                        r9 = 1;
                                                        O.b(R.drawable.iv_table_remove, M02, runnable, true);
                                                    } else {
                                                        r9 = 1;
                                                    }
                                                    if (i11 != 0) {
                                                        final byte b11 = 0;
                                                        O.b(R.drawable.iv_table_remove, sc6.M0(2131754020, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = b11;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b102, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b112, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                    }
                                                    if (z5) {
                                                        O.b(R.drawable.iv_table_remove, sc6.M0(2131754019, str2), new Runnable(this) { // from class: pj9
                                                            public final /* synthetic */ xk9 b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            /* JADX WARN: Code restructure failed: missing block: B:92:0x0141, code lost:
                                                            
                                                                if (r4 > 1) goto L75;
                                                             */
                                                            @Override // java.lang.Runnable
                                                            /*
                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                            */
                                                            public final void run() {
                                                                xk9 xk9Var;
                                                                boolean z10;
                                                                int b52;
                                                                ArrayList arrayList;
                                                                byte b62 = r9;
                                                                int i37 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                                                                boolean z11 = true;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                xk9 xk9Var2 = this.b;
                                                                switch (b62) {
                                                                    case 0:
                                                                        LinkedHashSet linkedHashSet2 = fo9Var3.I;
                                                                        if (fo9Var3.G == null || linkedHashSet2.isEmpty()) {
                                                                            xk9Var = xk9Var2;
                                                                        } else {
                                                                            HashSet hashSet7 = new HashSet();
                                                                            Iterator it10 = linkedHashSet2.iterator();
                                                                            while (it10.hasNext()) {
                                                                                int b72 = fo9Var3.G.b((TL_iv.pageTableCell) it10.next());
                                                                                hashSet7.add(Integer.valueOf(b72));
                                                                                i37 = Math.min(i37, b72);
                                                                            }
                                                                            linkedHashSet2.clear();
                                                                            plb plbVar = fo9Var3.G;
                                                                            plbVar.getClass();
                                                                            if (hashSet7.isEmpty()) {
                                                                                xk9Var = xk9Var2;
                                                                                z10 = false;
                                                                            } else {
                                                                                boolean[] zArr = new boolean[plbVar.b];
                                                                                Iterator it11 = hashSet7.iterator();
                                                                                while (it11.hasNext()) {
                                                                                    int intValue3 = ((Integer) it11.next()).intValue();
                                                                                    if (intValue3 >= 0 && intValue3 < plbVar.b) {
                                                                                        zArr[intValue3] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr2 = new int[plbVar.b];
                                                                                int i38 = 0;
                                                                                for (int i39 = 0; i39 < plbVar.b; i39++) {
                                                                                    iArr2[i39] = i38;
                                                                                    if (!zArr[i39]) {
                                                                                        i38++;
                                                                                    }
                                                                                }
                                                                                if (i38 == 0) {
                                                                                    plbVar.a.rows.clear();
                                                                                    plbVar.i();
                                                                                    xk9Var = xk9Var2;
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap = new IdentityHashMap();
                                                                                    ArrayList arrayList2 = plbVar.g;
                                                                                    int size2 = arrayList2.size();
                                                                                    int i40 = 0;
                                                                                    while (i40 < size2) {
                                                                                        Object obj = arrayList2.get(i40);
                                                                                        i40++;
                                                                                        TL_iv.pageTableCell pagetablecell4 = (TL_iv.pageTableCell) obj;
                                                                                        int b82 = plbVar.b(pagetablecell4);
                                                                                        int a2 = plbVar.a(pagetablecell4);
                                                                                        int o2 = plb.o(pagetablecell4);
                                                                                        int i41 = pagetablecell4.colspan;
                                                                                        if (i41 == 0) {
                                                                                            i41 = 1;
                                                                                        }
                                                                                        xk9 xk9Var3 = xk9Var2;
                                                                                        int[] iArr3 = iArr2;
                                                                                        boolean[] zArr2 = zArr;
                                                                                        int i42 = 0;
                                                                                        int i43 = -1;
                                                                                        for (int i44 = b82; i44 < b82 + o2 && i44 < plbVar.b; i44++) {
                                                                                            if (!zArr2[i44]) {
                                                                                                if (i43 < 0) {
                                                                                                    i43 = i44;
                                                                                                }
                                                                                                i42++;
                                                                                            }
                                                                                        }
                                                                                        if (i43 >= 0) {
                                                                                            identityHashMap.put(pagetablecell4, new int[]{iArr3[i43], a2, i42, i41});
                                                                                        }
                                                                                        zArr = zArr2;
                                                                                        xk9Var2 = xk9Var3;
                                                                                        iArr2 = iArr3;
                                                                                    }
                                                                                    xk9Var = xk9Var2;
                                                                                    plbVar.j(identityHashMap, i38);
                                                                                    plbVar.i();
                                                                                }
                                                                                z10 = true;
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z10) {
                                                                                fo9Var3.s(i37, 0);
                                                                            }
                                                                        }
                                                                        xk9Var.L2();
                                                                        break;
                                                                    case 1:
                                                                        mk0 row = fo9Var3.getRow();
                                                                        xk9Var2.L2();
                                                                        if (row != null) {
                                                                            kj9 kj9Var = xk9Var2.R3;
                                                                            if (kj9Var != null) {
                                                                                kj9Var.d();
                                                                            }
                                                                            xk9Var2.v4(row);
                                                                            kj9 kj9Var2 = xk9Var2.R3;
                                                                            if (kj9Var2 != null) {
                                                                                kj9Var2.h();
                                                                            }
                                                                            vk9 vk9Var = xk9Var2.p3;
                                                                            if (vk9Var != null) {
                                                                                vk9Var.onContentChanged();
                                                                                break;
                                                                            }
                                                                        }
                                                                        break;
                                                                    case 2:
                                                                        LinkedHashSet linkedHashSet3 = fo9Var3.I;
                                                                        if (fo9Var3.G != null) {
                                                                            char c = 2;
                                                                            if (linkedHashSet3.size() >= 2) {
                                                                                HashSet hashSet8 = new HashSet(linkedHashSet3);
                                                                                Iterator it12 = hashSet8.iterator();
                                                                                int i45 = Integer.MAX_VALUE;
                                                                                int i46 = Integer.MAX_VALUE;
                                                                                while (it12.hasNext()) {
                                                                                    TL_iv.pageTableCell pagetablecell5 = (TL_iv.pageTableCell) it12.next();
                                                                                    i45 = Math.min(i45, fo9Var3.G.b(pagetablecell5));
                                                                                    i46 = Math.min(i46, fo9Var3.G.a(pagetablecell5));
                                                                                }
                                                                                linkedHashSet3.clear();
                                                                                plb plbVar2 = fo9Var3.G;
                                                                                TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                                if (hashSet8.size() >= 2) {
                                                                                    Iterator it13 = hashSet8.iterator();
                                                                                    int i47 = Integer.MAX_VALUE;
                                                                                    int i48 = Integer.MAX_VALUE;
                                                                                    int i49 = -1;
                                                                                    int i50 = -1;
                                                                                    while (it13.hasNext()) {
                                                                                        TL_iv.pageTableCell pagetablecell6 = (TL_iv.pageTableCell) it13.next();
                                                                                        int b92 = plbVar2.b(pagetablecell6);
                                                                                        char c2 = c;
                                                                                        int a3 = plbVar2.a(pagetablecell6);
                                                                                        int o3 = plb.o(pagetablecell6);
                                                                                        int i51 = pagetablecell6.colspan;
                                                                                        if (i51 == 0) {
                                                                                            i51 = 1;
                                                                                        }
                                                                                        i47 = Math.min(i47, b92);
                                                                                        i48 = Math.min(i48, a3);
                                                                                        i49 = Math.max(i49, (b92 + o3) - 1);
                                                                                        i50 = Math.max(i50, (a3 + i51) - 1);
                                                                                        c = c2;
                                                                                    }
                                                                                    HashSet hashSet9 = new HashSet();
                                                                                    int i52 = i47;
                                                                                    while (true) {
                                                                                        if (i52 <= i49) {
                                                                                            for (int i53 = i48; i53 <= i50; i53++) {
                                                                                                if (i52 >= 0 && i53 >= 0 && i52 < plbVar2.b && i53 < plbVar2.c) {
                                                                                                    hashSet9.add(plbVar2.d[i52][i53]);
                                                                                                }
                                                                                            }
                                                                                            i52++;
                                                                                        } else if (hashSet9.equals(new HashSet(hashSet8))) {
                                                                                            StringBuilder sb = new StringBuilder();
                                                                                            ArrayList arrayList3 = new ArrayList(hashSet9);
                                                                                            Collections.sort(arrayList3, new kz0(plbVar2, (byte) 9));
                                                                                            int size3 = arrayList3.size();
                                                                                            int i54 = 0;
                                                                                            while (i54 < size3) {
                                                                                                Object obj2 = arrayList3.get(i54);
                                                                                                i54++;
                                                                                                String g = plb.g((TL_iv.pageTableCell) obj2);
                                                                                                if (g.isEmpty()) {
                                                                                                    arrayList = arrayList3;
                                                                                                } else {
                                                                                                    if (sb.length() > 0) {
                                                                                                        arrayList = arrayList3;
                                                                                                        sb.append("\n");
                                                                                                    } else {
                                                                                                        arrayList = arrayList3;
                                                                                                    }
                                                                                                    sb.append(g);
                                                                                                }
                                                                                                arrayList3 = arrayList;
                                                                                            }
                                                                                            TL_iv.pageTableCell pagetablecell7 = plbVar2.d[i47][i48];
                                                                                            int i55 = (i50 - i48) + 1;
                                                                                            int i56 = (i49 - i47) + 1;
                                                                                            if (i55 <= 1) {
                                                                                                i55 = 0;
                                                                                            }
                                                                                            pagetablecell7.colspan = i55;
                                                                                            if (i56 <= 1) {
                                                                                                i56 = 0;
                                                                                            }
                                                                                            pagetablecell7.rowspan = i56;
                                                                                            int i57 = pagetablecell7.flags;
                                                                                            int i58 = i55 > 0 ? i57 | 2 : i57 & (-3);
                                                                                            pagetablecell7.flags = i58;
                                                                                            pagetablecell7.flags = i56 > 0 ? i58 | 4 : i58 & (-5);
                                                                                            plb.c(pagetablecell7, sb.toString());
                                                                                            Iterator it14 = hashSet9.iterator();
                                                                                            while (it14.hasNext()) {
                                                                                                TL_iv.pageTableCell pagetablecell8 = (TL_iv.pageTableCell) it14.next();
                                                                                                if (pagetablecell8 != pagetablecell7 && (b52 = plbVar2.b(pagetablecell8)) >= 0 && b52 < pageblocktable2.rows.size()) {
                                                                                                    pageblocktable2.rows.get(b52).cells.remove(pagetablecell8);
                                                                                                }
                                                                                            }
                                                                                            plbVar2.i();
                                                                                            fo9Var3.x();
                                                                                            fo9Var3.w.invalidate();
                                                                                            fo9Var3.s(i45, i46);
                                                                                            fo9Var3.v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                linkedHashSet3.addAll(hashSet8);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 3:
                                                                        LinkedHashSet linkedHashSet4 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && linkedHashSet4.size() == 1) {
                                                                            TL_iv.pageTableCell pagetablecell9 = (TL_iv.pageTableCell) linkedHashSet4.iterator().next();
                                                                            if (plb.n(pagetablecell9) <= 1) {
                                                                                int i59 = pagetablecell9.rowspan;
                                                                                if (i59 == 0) {
                                                                                    i59 = 1;
                                                                                    break;
                                                                                }
                                                                            }
                                                                            int b102 = fo9Var3.G.b(pagetablecell9);
                                                                            int a4 = fo9Var3.G.a(pagetablecell9);
                                                                            linkedHashSet4.clear();
                                                                            if (fo9Var3.G.p(pagetablecell9)) {
                                                                                fo9Var3.x();
                                                                                fo9Var3.w.invalidate();
                                                                                fo9Var3.s(b102, a4);
                                                                                fo9Var3.v();
                                                                            } else {
                                                                                linkedHashSet4.add(pagetablecell9);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 4:
                                                                        fo9Var3.h(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 5:
                                                                        fo9Var3.h(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 6:
                                                                        fo9Var3.j(true);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    case 7:
                                                                        fo9Var3.j(false);
                                                                        xk9Var2.L2();
                                                                        break;
                                                                    default:
                                                                        LinkedHashSet linkedHashSet5 = fo9Var3.I;
                                                                        if (fo9Var3.G != null && !linkedHashSet5.isEmpty()) {
                                                                            HashSet hashSet10 = new HashSet();
                                                                            Iterator it15 = linkedHashSet5.iterator();
                                                                            while (it15.hasNext()) {
                                                                                int a5 = fo9Var3.G.a((TL_iv.pageTableCell) it15.next());
                                                                                hashSet10.add(Integer.valueOf(a5));
                                                                                i37 = Math.min(i37, a5);
                                                                            }
                                                                            linkedHashSet5.clear();
                                                                            plb plbVar3 = fo9Var3.G;
                                                                            plbVar3.getClass();
                                                                            if (hashSet10.isEmpty()) {
                                                                                z11 = false;
                                                                            } else {
                                                                                boolean[] zArr3 = new boolean[plbVar3.c];
                                                                                Iterator it16 = hashSet10.iterator();
                                                                                while (it16.hasNext()) {
                                                                                    int intValue4 = ((Integer) it16.next()).intValue();
                                                                                    if (intValue4 >= 0 && intValue4 < plbVar3.c) {
                                                                                        zArr3[intValue4] = true;
                                                                                    }
                                                                                }
                                                                                int[] iArr4 = new int[plbVar3.c];
                                                                                int i60 = 0;
                                                                                for (int i61 = 0; i61 < plbVar3.c; i61++) {
                                                                                    iArr4[i61] = i60;
                                                                                    if (!zArr3[i61]) {
                                                                                        i60++;
                                                                                    }
                                                                                }
                                                                                if (i60 == 0) {
                                                                                    plbVar3.a.rows.clear();
                                                                                    plbVar3.i();
                                                                                } else {
                                                                                    IdentityHashMap identityHashMap2 = new IdentityHashMap();
                                                                                    ArrayList arrayList4 = plbVar3.g;
                                                                                    int size4 = arrayList4.size();
                                                                                    int i62 = 0;
                                                                                    while (i62 < size4) {
                                                                                        Object obj3 = arrayList4.get(i62);
                                                                                        i62++;
                                                                                        TL_iv.pageTableCell pagetablecell10 = (TL_iv.pageTableCell) obj3;
                                                                                        int b112 = plbVar3.b(pagetablecell10);
                                                                                        int a6 = plbVar3.a(pagetablecell10);
                                                                                        int o4 = plb.o(pagetablecell10);
                                                                                        int i63 = pagetablecell10.colspan;
                                                                                        if (i63 == 0) {
                                                                                            i63 = 1;
                                                                                        }
                                                                                        int i64 = i63;
                                                                                        int[] iArr5 = iArr4;
                                                                                        int i65 = 0;
                                                                                        int i66 = -1;
                                                                                        for (int i67 = a6; i67 < a6 + i64 && i67 < plbVar3.c; i67++) {
                                                                                            if (!zArr3[i67]) {
                                                                                                if (i66 < 0) {
                                                                                                    i66 = i67;
                                                                                                }
                                                                                                i65++;
                                                                                            }
                                                                                        }
                                                                                        if (i66 >= 0) {
                                                                                            identityHashMap2.put(pagetablecell10, new int[]{b112, iArr5[i66], o4, i65});
                                                                                        }
                                                                                        iArr4 = iArr5;
                                                                                    }
                                                                                    plbVar3.j(identityHashMap2, plbVar3.b);
                                                                                    plbVar3.i();
                                                                                    z11 = true;
                                                                                }
                                                                            }
                                                                            fo9Var3.x();
                                                                            if (z11) {
                                                                                fo9Var3.s(0, i37);
                                                                            }
                                                                        }
                                                                        xk9Var2.L2();
                                                                        break;
                                                                }
                                                            }
                                                        }, r9);
                                                        O.o(r9);
                                                        final byte b12 = 0;
                                                        O.h(new Runnable() { // from class: qj9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b13 = b12;
                                                                a8[] a8VarArr = r4;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                plb plbVar = model;
                                                                gv5 gv5Var2 = O;
                                                                switch (b13) {
                                                                    case 0:
                                                                        gv5Var2.y0 = true;
                                                                        boolean z10 = !plbVar.a.bordered;
                                                                        plb plbVar2 = fo9Var3.G;
                                                                        if (plbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                fo9Var3.w.invalidate();
                                                                                fk9 fk9Var = fo9Var3.F;
                                                                                if (fk9Var != null && fo9Var3.a != null) {
                                                                                    fk9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        gv5Var2.y0 = true;
                                                                        boolean z11 = !plbVar.a.compact;
                                                                        plb plbVar3 = fo9Var3.G;
                                                                        if (plbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = plbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                ho9 ho9Var = fo9Var3.w;
                                                                                if (ho9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < ho9Var.getChildCount(); i37++) {
                                                                                        View childAt = ho9Var.getChildAt(i37);
                                                                                        if (childAt instanceof io9) {
                                                                                            ((io9) childAt).setCompact(ho9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    ho9Var.requestLayout();
                                                                                    ho9Var.invalidate();
                                                                                }
                                                                                fo9Var3.x.requestLayout();
                                                                                fo9Var3.requestLayout();
                                                                                fk9 fk9Var2 = fo9Var3.F;
                                                                                if (fk9Var2 != null && fo9Var3.a != null) {
                                                                                    fk9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, sc6.M0(2131753976, str2), pageblocktable.bordered);
                                                        final byte b13 = 1;
                                                        fo9Var2 = fo9Var;
                                                        O.h(new Runnable() { // from class: qj9
                                                            @Override // java.lang.Runnable
                                                            public final void run() {
                                                                byte b132 = b13;
                                                                a8[] a8VarArr = r4;
                                                                fo9 fo9Var3 = fo9Var2;
                                                                plb plbVar = model;
                                                                gv5 gv5Var2 = O;
                                                                switch (b132) {
                                                                    case 0:
                                                                        gv5Var2.y0 = true;
                                                                        boolean z10 = !plbVar.a.bordered;
                                                                        plb plbVar2 = fo9Var3.G;
                                                                        if (plbVar2 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable2 = plbVar2.a;
                                                                            if (pageblocktable2.bordered != z10) {
                                                                                pageblocktable2.bordered = z10;
                                                                                fo9Var3.w.invalidate();
                                                                                fk9 fk9Var = fo9Var3.F;
                                                                                if (fk9Var != null && fo9Var3.a != null) {
                                                                                    fk9Var.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[0].setChecked(z10);
                                                                        break;
                                                                    default:
                                                                        gv5Var2.y0 = true;
                                                                        boolean z11 = !plbVar.a.compact;
                                                                        plb plbVar3 = fo9Var3.G;
                                                                        if (plbVar3 != null) {
                                                                            TL_iv.pageBlockTable pageblocktable3 = plbVar3.a;
                                                                            if (pageblocktable3.compact != z11) {
                                                                                pageblocktable3.compact = z11;
                                                                                ho9 ho9Var = fo9Var3.w;
                                                                                if (ho9Var.a != null) {
                                                                                    for (int i37 = 0; i37 < ho9Var.getChildCount(); i37++) {
                                                                                        View childAt = ho9Var.getChildAt(i37);
                                                                                        if (childAt instanceof io9) {
                                                                                            ((io9) childAt).setCompact(ho9Var.a.a.compact);
                                                                                        }
                                                                                    }
                                                                                    ho9Var.requestLayout();
                                                                                    ho9Var.invalidate();
                                                                                }
                                                                                fo9Var3.x.requestLayout();
                                                                                fo9Var3.requestLayout();
                                                                                fk9 fk9Var2 = fo9Var3.F;
                                                                                if (fk9Var2 != null && fo9Var3.a != null) {
                                                                                    fk9Var2.a();
                                                                                }
                                                                            }
                                                                        }
                                                                        a8VarArr[1].setChecked(z11);
                                                                        break;
                                                                }
                                                            }
                                                        }, sc6.M0(2131753975, str2), pageblocktable.compact);
                                                        final a8[] a8VarArr = {O.B(), O.B()};
                                                    }
                                                    O.p = new a88((Object) this, (Object) O, (Object) fo9Var2, (byte) 26);
                                                    this.r4 = O;
                                                    O.c0();
                                                }
                                                z6 = false;
                                                if (!z6) {
                                                }
                                                O.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                                                if (i8 == 0) {
                                                }
                                                if (i10 != 0) {
                                                }
                                                if (i6 != 0) {
                                                }
                                                if (i7 != 0) {
                                                }
                                                if (i9 == 0) {
                                                }
                                                if (i11 != 0) {
                                                }
                                                if (z5) {
                                                }
                                                O.p = new a88((Object) this, (Object) O, (Object) fo9Var2, (byte) 26);
                                                this.r4 = O;
                                                O.c0();
                                            }
                                        }
                                        i5 = 0;
                                        if (z4) {
                                        }
                                        if (z4) {
                                        }
                                        gv5Var = this.r4;
                                        i8 = i;
                                        if (gv5Var != null) {
                                        }
                                        M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                        FrameLayout V422 = V4(fo9Var2, false);
                                        i9 = i5;
                                        iArr = new int[2];
                                        V422.getLocationOnScreen(iArr);
                                        if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                                        }
                                        final gv5 O2 = this.p3.O(V4);
                                        O2.s = (short) 0;
                                        O2.t = false;
                                        O2.k0 = r1;
                                        LinearLayout linearLayout3 = new LinearLayout(getContext());
                                        linearLayout3.setMinimumWidth(gl.M(208.0f));
                                        linearLayout3.setOrientation(r1);
                                        TextView textView2 = new TextView(getContext());
                                        i10 = i2;
                                        i11 = i4;
                                        me4.u(12.0f, 2131754042, 1, textView2, null);
                                        textView2.setGravity(17);
                                        int i332 = pqb.y6;
                                        kqb kqbVar2 = this.o3;
                                        nrb.X(textView2, i332, kqbVar2);
                                        linearLayout3.addView(textView2, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                        LinearLayout linearLayout22 = new LinearLayout(getContext());
                                        boolean z82 = z;
                                        linearLayout22.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                        linearLayout22.setOrientation(0);
                                        linearLayout3.addView(linearLayout22, que.r(-2, -2, 17));
                                        cj9 cj9Var7 = new cj9(R.drawable.iv_align_horiz_left, kqbVar2, getContext());
                                        cj9Var7.e = (byte) 4;
                                        cj9Var7.updateColors();
                                        cj9Var7.b();
                                        int i342 = pqb.G8;
                                        cj9Var7.c(i342);
                                        linearLayout22.addView(cj9Var7, que.o(32, 32));
                                        cj9 cj9Var22 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar2, getContext());
                                        cj9Var22.e = (byte) 4;
                                        cj9Var22.updateColors();
                                        cj9Var22.b();
                                        cj9Var22.c(i342);
                                        linearLayout22.addView(cj9Var22, que.o(32, 32));
                                        cj9 cj9Var32 = new cj9(R.drawable.iv_align_horiz_right, kqbVar2, getContext());
                                        cj9Var32.e = (byte) 4;
                                        cj9Var32.updateColors();
                                        cj9Var32.b();
                                        cj9Var32.c(i342);
                                        final cj9[] cj9VarArr3 = {cj9Var7, cj9Var22, cj9Var32};
                                        boolean z92 = z2;
                                        linearLayout22.addView(cj9Var32, que.o(32, 32));
                                        z5 = z3;
                                        linearLayout22.addView(new Space(getContext()), que.o(8, 0));
                                        cj9 cj9Var42 = new cj9(R.drawable.iv_align_vert_top, kqbVar2, getContext());
                                        cj9Var42.e = (byte) 4;
                                        cj9Var42.updateColors();
                                        cj9Var42.b();
                                        cj9Var42.c(i342);
                                        linearLayout22.addView(cj9Var42, que.o(32, 32));
                                        cj9 cj9Var52 = new cj9(R.drawable.iv_align_vert_middle, kqbVar2, getContext());
                                        cj9Var52.e = (byte) 4;
                                        cj9Var52.updateColors();
                                        cj9Var52.b();
                                        cj9Var52.c(i342);
                                        linearLayout22.addView(cj9Var52, que.o(32, 32));
                                        cj9 cj9Var62 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar2, getContext());
                                        cj9Var62.e = (byte) 4;
                                        cj9Var62.updateColors();
                                        cj9Var62.b();
                                        cj9Var62.c(i342);
                                        final cj9[] cj9VarArr22 = {cj9Var42, cj9Var52, cj9Var62};
                                        linearLayout22.addView(cj9Var62, que.o(32, 32));
                                        O2.q(linearLayout3);
                                        it3 = linkedHashSet.iterator();
                                        int i352 = -1;
                                        while (true) {
                                            if (!it3.hasNext()) {
                                            }
                                        }
                                        it4 = linkedHashSet.iterator();
                                        int i362 = -1;
                                        while (true) {
                                            if (!it4.hasNext()) {
                                            }
                                        }
                                        i13 = 0;
                                        while (i13 < 3) {
                                        }
                                        i15 = 0;
                                        while (i15 < 3) {
                                        }
                                        while (i16 < 3) {
                                        }
                                        i17 = 0;
                                        while (i17 < i14) {
                                        }
                                        O2.o(true);
                                        O2.d0 = ep7.l3;
                                        if (!linkedHashSet.isEmpty()) {
                                        }
                                        z6 = false;
                                        if (!z6) {
                                        }
                                        O2.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                                        if (i8 == 0) {
                                        }
                                        if (i10 != 0) {
                                        }
                                        if (i6 != 0) {
                                        }
                                        if (i7 != 0) {
                                        }
                                        if (i9 == 0) {
                                        }
                                        if (i11 != 0) {
                                        }
                                        if (z5) {
                                        }
                                        O2.p = new a88((Object) this, (Object) O2, (Object) fo9Var2, (byte) 26);
                                        this.r4 = O2;
                                        O2.c0();
                                    }
                                }
                                i4 = 0;
                                if (z2) {
                                    hashSet3 = new HashSet();
                                    it5 = selectedCells.iterator();
                                    while (it5.hasNext()) {
                                    }
                                    if (hashSet3.size() < model.c) {
                                    }
                                }
                                i5 = 0;
                                if (z4) {
                                }
                                if (z4) {
                                }
                                gv5Var = this.r4;
                                i8 = i;
                                if (gv5Var != null) {
                                }
                                M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                                FrameLayout V4222 = V4(fo9Var2, false);
                                i9 = i5;
                                iArr = new int[2];
                                V4222.getLocationOnScreen(iArr);
                                if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                                }
                                final gv5 O22 = this.p3.O(V4);
                                O22.s = (short) 0;
                                O22.t = false;
                                O22.k0 = r1;
                                LinearLayout linearLayout32 = new LinearLayout(getContext());
                                linearLayout32.setMinimumWidth(gl.M(208.0f));
                                linearLayout32.setOrientation(r1);
                                TextView textView22 = new TextView(getContext());
                                i10 = i2;
                                i11 = i4;
                                me4.u(12.0f, 2131754042, 1, textView22, null);
                                textView22.setGravity(17);
                                int i3322 = pqb.y6;
                                kqb kqbVar22 = this.o3;
                                nrb.X(textView22, i3322, kqbVar22);
                                linearLayout32.addView(textView22, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                                LinearLayout linearLayout222 = new LinearLayout(getContext());
                                boolean z822 = z;
                                linearLayout222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                                linearLayout222.setOrientation(0);
                                linearLayout32.addView(linearLayout222, que.r(-2, -2, 17));
                                cj9 cj9Var72 = new cj9(R.drawable.iv_align_horiz_left, kqbVar22, getContext());
                                cj9Var72.e = (byte) 4;
                                cj9Var72.updateColors();
                                cj9Var72.b();
                                int i3422 = pqb.G8;
                                cj9Var72.c(i3422);
                                linearLayout222.addView(cj9Var72, que.o(32, 32));
                                cj9 cj9Var222 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar22, getContext());
                                cj9Var222.e = (byte) 4;
                                cj9Var222.updateColors();
                                cj9Var222.b();
                                cj9Var222.c(i3422);
                                linearLayout222.addView(cj9Var222, que.o(32, 32));
                                cj9 cj9Var322 = new cj9(R.drawable.iv_align_horiz_right, kqbVar22, getContext());
                                cj9Var322.e = (byte) 4;
                                cj9Var322.updateColors();
                                cj9Var322.b();
                                cj9Var322.c(i3422);
                                final cj9[] cj9VarArr32 = {cj9Var72, cj9Var222, cj9Var322};
                                boolean z922 = z2;
                                linearLayout222.addView(cj9Var322, que.o(32, 32));
                                z5 = z3;
                                linearLayout222.addView(new Space(getContext()), que.o(8, 0));
                                cj9 cj9Var422 = new cj9(R.drawable.iv_align_vert_top, kqbVar22, getContext());
                                cj9Var422.e = (byte) 4;
                                cj9Var422.updateColors();
                                cj9Var422.b();
                                cj9Var422.c(i3422);
                                linearLayout222.addView(cj9Var422, que.o(32, 32));
                                cj9 cj9Var522 = new cj9(R.drawable.iv_align_vert_middle, kqbVar22, getContext());
                                cj9Var522.e = (byte) 4;
                                cj9Var522.updateColors();
                                cj9Var522.b();
                                cj9Var522.c(i3422);
                                linearLayout222.addView(cj9Var522, que.o(32, 32));
                                cj9 cj9Var622 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar22, getContext());
                                cj9Var622.e = (byte) 4;
                                cj9Var622.updateColors();
                                cj9Var622.b();
                                cj9Var622.c(i3422);
                                final cj9[] cj9VarArr222 = {cj9Var422, cj9Var522, cj9Var622};
                                linearLayout222.addView(cj9Var622, que.o(32, 32));
                                O22.q(linearLayout32);
                                it3 = linkedHashSet.iterator();
                                int i3522 = -1;
                                while (true) {
                                    if (!it3.hasNext()) {
                                    }
                                }
                                it4 = linkedHashSet.iterator();
                                int i3622 = -1;
                                while (true) {
                                    if (!it4.hasNext()) {
                                    }
                                }
                                i13 = 0;
                                while (i13 < 3) {
                                }
                                i15 = 0;
                                while (i15 < 3) {
                                }
                                while (i16 < 3) {
                                }
                                i17 = 0;
                                while (i17 < i14) {
                                }
                                O22.o(true);
                                O22.d0 = ep7.l3;
                                if (!linkedHashSet.isEmpty()) {
                                }
                                z6 = false;
                                if (!z6) {
                                }
                                O22.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                                if (i8 == 0) {
                                }
                                if (i10 != 0) {
                                }
                                if (i6 != 0) {
                                }
                                if (i7 != 0) {
                                }
                                if (i9 == 0) {
                                }
                                if (i11 != 0) {
                                }
                                if (z5) {
                                }
                                O22.p = new a88((Object) this, (Object) O22, (Object) fo9Var2, (byte) 26);
                                this.r4 = O22;
                                O22.c0();
                            }
                            z2 = false;
                            if (selectedCells.isEmpty()) {
                            }
                            z3 = false;
                            if (z3) {
                            }
                            if (z) {
                            }
                            i3 = 1;
                            i4 = 0;
                            if (z2) {
                            }
                            i5 = 0;
                            if (z4) {
                            }
                            if (z4) {
                            }
                            gv5Var = this.r4;
                            i8 = i;
                            if (gv5Var != null) {
                            }
                            M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                            FrameLayout V42222 = V4(fo9Var2, false);
                            i9 = i5;
                            iArr = new int[2];
                            V42222.getLocationOnScreen(iArr);
                            if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                            }
                            final gv5 O222 = this.p3.O(V4);
                            O222.s = (short) 0;
                            O222.t = false;
                            O222.k0 = r1;
                            LinearLayout linearLayout322 = new LinearLayout(getContext());
                            linearLayout322.setMinimumWidth(gl.M(208.0f));
                            linearLayout322.setOrientation(r1);
                            TextView textView222 = new TextView(getContext());
                            i10 = i2;
                            i11 = i4;
                            me4.u(12.0f, 2131754042, 1, textView222, null);
                            textView222.setGravity(17);
                            int i33222 = pqb.y6;
                            kqb kqbVar222 = this.o3;
                            nrb.X(textView222, i33222, kqbVar222);
                            linearLayout322.addView(textView222, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                            LinearLayout linearLayout2222 = new LinearLayout(getContext());
                            boolean z8222 = z;
                            linearLayout2222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                            linearLayout2222.setOrientation(0);
                            linearLayout322.addView(linearLayout2222, que.r(-2, -2, 17));
                            cj9 cj9Var722 = new cj9(R.drawable.iv_align_horiz_left, kqbVar222, getContext());
                            cj9Var722.e = (byte) 4;
                            cj9Var722.updateColors();
                            cj9Var722.b();
                            int i34222 = pqb.G8;
                            cj9Var722.c(i34222);
                            linearLayout2222.addView(cj9Var722, que.o(32, 32));
                            cj9 cj9Var2222 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar222, getContext());
                            cj9Var2222.e = (byte) 4;
                            cj9Var2222.updateColors();
                            cj9Var2222.b();
                            cj9Var2222.c(i34222);
                            linearLayout2222.addView(cj9Var2222, que.o(32, 32));
                            cj9 cj9Var3222 = new cj9(R.drawable.iv_align_horiz_right, kqbVar222, getContext());
                            cj9Var3222.e = (byte) 4;
                            cj9Var3222.updateColors();
                            cj9Var3222.b();
                            cj9Var3222.c(i34222);
                            final cj9[] cj9VarArr322 = {cj9Var722, cj9Var2222, cj9Var3222};
                            boolean z9222 = z2;
                            linearLayout2222.addView(cj9Var3222, que.o(32, 32));
                            z5 = z3;
                            linearLayout2222.addView(new Space(getContext()), que.o(8, 0));
                            cj9 cj9Var4222 = new cj9(R.drawable.iv_align_vert_top, kqbVar222, getContext());
                            cj9Var4222.e = (byte) 4;
                            cj9Var4222.updateColors();
                            cj9Var4222.b();
                            cj9Var4222.c(i34222);
                            linearLayout2222.addView(cj9Var4222, que.o(32, 32));
                            cj9 cj9Var5222 = new cj9(R.drawable.iv_align_vert_middle, kqbVar222, getContext());
                            cj9Var5222.e = (byte) 4;
                            cj9Var5222.updateColors();
                            cj9Var5222.b();
                            cj9Var5222.c(i34222);
                            linearLayout2222.addView(cj9Var5222, que.o(32, 32));
                            cj9 cj9Var6222 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar222, getContext());
                            cj9Var6222.e = (byte) 4;
                            cj9Var6222.updateColors();
                            cj9Var6222.b();
                            cj9Var6222.c(i34222);
                            final cj9[] cj9VarArr2222 = {cj9Var4222, cj9Var5222, cj9Var6222};
                            linearLayout2222.addView(cj9Var6222, que.o(32, 32));
                            O222.q(linearLayout322);
                            it3 = linkedHashSet.iterator();
                            int i35222 = -1;
                            while (true) {
                                if (!it3.hasNext()) {
                                }
                            }
                            it4 = linkedHashSet.iterator();
                            int i36222 = -1;
                            while (true) {
                                if (!it4.hasNext()) {
                                }
                            }
                            i13 = 0;
                            while (i13 < 3) {
                            }
                            i15 = 0;
                            while (i15 < 3) {
                            }
                            while (i16 < 3) {
                            }
                            i17 = 0;
                            while (i17 < i14) {
                            }
                            O222.o(true);
                            O222.d0 = ep7.l3;
                            if (!linkedHashSet.isEmpty()) {
                            }
                            z6 = false;
                            if (!z6) {
                            }
                            O222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                            if (i8 == 0) {
                            }
                            if (i10 != 0) {
                            }
                            if (i6 != 0) {
                            }
                            if (i7 != 0) {
                            }
                            if (i9 == 0) {
                            }
                            if (i11 != 0) {
                            }
                            if (z5) {
                            }
                            O222.p = new a88((Object) this, (Object) O222, (Object) fo9Var2, (byte) 26);
                            this.r4 = O222;
                            O222.c0();
                        }
                        z = false;
                        hashSet2 = new HashSet();
                        it2 = selectedCells.iterator();
                        while (it2.hasNext()) {
                        }
                        if (!hashSet2.isEmpty()) {
                        }
                        z2 = false;
                        if (selectedCells.isEmpty()) {
                        }
                        z3 = false;
                        if (z3) {
                        }
                        if (z) {
                        }
                        i3 = 1;
                        i4 = 0;
                        if (z2) {
                        }
                        i5 = 0;
                        if (z4) {
                        }
                        if (z4) {
                        }
                        gv5Var = this.r4;
                        i8 = i;
                        if (gv5Var != null) {
                        }
                        M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                        FrameLayout V422222 = V4(fo9Var2, false);
                        i9 = i5;
                        iArr = new int[2];
                        V422222.getLocationOnScreen(iArr);
                        if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                        }
                        final gv5 O2222 = this.p3.O(V4);
                        O2222.s = (short) 0;
                        O2222.t = false;
                        O2222.k0 = r1;
                        LinearLayout linearLayout3222 = new LinearLayout(getContext());
                        linearLayout3222.setMinimumWidth(gl.M(208.0f));
                        linearLayout3222.setOrientation(r1);
                        TextView textView2222 = new TextView(getContext());
                        i10 = i2;
                        i11 = i4;
                        me4.u(12.0f, 2131754042, 1, textView2222, null);
                        textView2222.setGravity(17);
                        int i332222 = pqb.y6;
                        kqb kqbVar2222 = this.o3;
                        nrb.X(textView2222, i332222, kqbVar2222);
                        linearLayout3222.addView(textView2222, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                        LinearLayout linearLayout22222 = new LinearLayout(getContext());
                        boolean z82222 = z;
                        linearLayout22222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                        linearLayout22222.setOrientation(0);
                        linearLayout3222.addView(linearLayout22222, que.r(-2, -2, 17));
                        cj9 cj9Var7222 = new cj9(R.drawable.iv_align_horiz_left, kqbVar2222, getContext());
                        cj9Var7222.e = (byte) 4;
                        cj9Var7222.updateColors();
                        cj9Var7222.b();
                        int i342222 = pqb.G8;
                        cj9Var7222.c(i342222);
                        linearLayout22222.addView(cj9Var7222, que.o(32, 32));
                        cj9 cj9Var22222 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar2222, getContext());
                        cj9Var22222.e = (byte) 4;
                        cj9Var22222.updateColors();
                        cj9Var22222.b();
                        cj9Var22222.c(i342222);
                        linearLayout22222.addView(cj9Var22222, que.o(32, 32));
                        cj9 cj9Var32222 = new cj9(R.drawable.iv_align_horiz_right, kqbVar2222, getContext());
                        cj9Var32222.e = (byte) 4;
                        cj9Var32222.updateColors();
                        cj9Var32222.b();
                        cj9Var32222.c(i342222);
                        final cj9[] cj9VarArr3222 = {cj9Var7222, cj9Var22222, cj9Var32222};
                        boolean z92222 = z2;
                        linearLayout22222.addView(cj9Var32222, que.o(32, 32));
                        z5 = z3;
                        linearLayout22222.addView(new Space(getContext()), que.o(8, 0));
                        cj9 cj9Var42222 = new cj9(R.drawable.iv_align_vert_top, kqbVar2222, getContext());
                        cj9Var42222.e = (byte) 4;
                        cj9Var42222.updateColors();
                        cj9Var42222.b();
                        cj9Var42222.c(i342222);
                        linearLayout22222.addView(cj9Var42222, que.o(32, 32));
                        cj9 cj9Var52222 = new cj9(R.drawable.iv_align_vert_middle, kqbVar2222, getContext());
                        cj9Var52222.e = (byte) 4;
                        cj9Var52222.updateColors();
                        cj9Var52222.b();
                        cj9Var52222.c(i342222);
                        linearLayout22222.addView(cj9Var52222, que.o(32, 32));
                        cj9 cj9Var62222 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar2222, getContext());
                        cj9Var62222.e = (byte) 4;
                        cj9Var62222.updateColors();
                        cj9Var62222.b();
                        cj9Var62222.c(i342222);
                        final cj9[] cj9VarArr22222 = {cj9Var42222, cj9Var52222, cj9Var62222};
                        linearLayout22222.addView(cj9Var62222, que.o(32, 32));
                        O2222.q(linearLayout3222);
                        it3 = linkedHashSet.iterator();
                        int i352222 = -1;
                        while (true) {
                            if (!it3.hasNext()) {
                            }
                        }
                        it4 = linkedHashSet.iterator();
                        int i362222 = -1;
                        while (true) {
                            if (!it4.hasNext()) {
                            }
                        }
                        i13 = 0;
                        while (i13 < 3) {
                        }
                        i15 = 0;
                        while (i15 < 3) {
                        }
                        while (i16 < 3) {
                        }
                        i17 = 0;
                        while (i17 < i14) {
                        }
                        O2222.o(true);
                        O2222.d0 = ep7.l3;
                        if (!linkedHashSet.isEmpty()) {
                        }
                        z6 = false;
                        if (!z6) {
                        }
                        O2222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                        if (i8 == 0) {
                        }
                        if (i10 != 0) {
                        }
                        if (i6 != 0) {
                        }
                        if (i7 != 0) {
                        }
                        if (i9 == 0) {
                        }
                        if (i11 != 0) {
                        }
                        if (z5) {
                        }
                        O2222.p = new a88((Object) this, (Object) O2222, (Object) fo9Var2, (byte) 26);
                        this.r4 = O2222;
                        O2222.c0();
                    }
                    i2 = 0;
                    hashSet = new HashSet();
                    it = selectedCells.iterator();
                    while (it.hasNext()) {
                    }
                    if (!hashSet.isEmpty()) {
                    }
                    z = false;
                    hashSet2 = new HashSet();
                    it2 = selectedCells.iterator();
                    while (it2.hasNext()) {
                    }
                    if (!hashSet2.isEmpty()) {
                    }
                    z2 = false;
                    if (selectedCells.isEmpty()) {
                    }
                    z3 = false;
                    if (z3) {
                    }
                    if (z) {
                    }
                    i3 = 1;
                    i4 = 0;
                    if (z2) {
                    }
                    i5 = 0;
                    if (z4) {
                    }
                    if (z4) {
                    }
                    gv5Var = this.r4;
                    i8 = i;
                    if (gv5Var != null) {
                    }
                    M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
                    FrameLayout V4222222 = V4(fo9Var2, false);
                    i9 = i5;
                    iArr = new int[2];
                    V4222222.getLocationOnScreen(iArr);
                    if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
                    }
                    final gv5 O22222 = this.p3.O(V4);
                    O22222.s = (short) 0;
                    O22222.t = false;
                    O22222.k0 = r1;
                    LinearLayout linearLayout32222 = new LinearLayout(getContext());
                    linearLayout32222.setMinimumWidth(gl.M(208.0f));
                    linearLayout32222.setOrientation(r1);
                    TextView textView22222 = new TextView(getContext());
                    i10 = i2;
                    i11 = i4;
                    me4.u(12.0f, 2131754042, 1, textView22222, null);
                    textView22222.setGravity(17);
                    int i3322222 = pqb.y6;
                    kqb kqbVar22222 = this.o3;
                    nrb.X(textView22222, i3322222, kqbVar22222);
                    linearLayout32222.addView(textView22222, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
                    LinearLayout linearLayout222222 = new LinearLayout(getContext());
                    boolean z822222 = z;
                    linearLayout222222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
                    linearLayout222222.setOrientation(0);
                    linearLayout32222.addView(linearLayout222222, que.r(-2, -2, 17));
                    cj9 cj9Var72222 = new cj9(R.drawable.iv_align_horiz_left, kqbVar22222, getContext());
                    cj9Var72222.e = (byte) 4;
                    cj9Var72222.updateColors();
                    cj9Var72222.b();
                    int i3422222 = pqb.G8;
                    cj9Var72222.c(i3422222);
                    linearLayout222222.addView(cj9Var72222, que.o(32, 32));
                    cj9 cj9Var222222 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar22222, getContext());
                    cj9Var222222.e = (byte) 4;
                    cj9Var222222.updateColors();
                    cj9Var222222.b();
                    cj9Var222222.c(i3422222);
                    linearLayout222222.addView(cj9Var222222, que.o(32, 32));
                    cj9 cj9Var322222 = new cj9(R.drawable.iv_align_horiz_right, kqbVar22222, getContext());
                    cj9Var322222.e = (byte) 4;
                    cj9Var322222.updateColors();
                    cj9Var322222.b();
                    cj9Var322222.c(i3422222);
                    final cj9[] cj9VarArr32222 = {cj9Var72222, cj9Var222222, cj9Var322222};
                    boolean z922222 = z2;
                    linearLayout222222.addView(cj9Var322222, que.o(32, 32));
                    z5 = z3;
                    linearLayout222222.addView(new Space(getContext()), que.o(8, 0));
                    cj9 cj9Var422222 = new cj9(R.drawable.iv_align_vert_top, kqbVar22222, getContext());
                    cj9Var422222.e = (byte) 4;
                    cj9Var422222.updateColors();
                    cj9Var422222.b();
                    cj9Var422222.c(i3422222);
                    linearLayout222222.addView(cj9Var422222, que.o(32, 32));
                    cj9 cj9Var522222 = new cj9(R.drawable.iv_align_vert_middle, kqbVar22222, getContext());
                    cj9Var522222.e = (byte) 4;
                    cj9Var522222.updateColors();
                    cj9Var522222.b();
                    cj9Var522222.c(i3422222);
                    linearLayout222222.addView(cj9Var522222, que.o(32, 32));
                    cj9 cj9Var622222 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar22222, getContext());
                    cj9Var622222.e = (byte) 4;
                    cj9Var622222.updateColors();
                    cj9Var622222.b();
                    cj9Var622222.c(i3422222);
                    final cj9[] cj9VarArr222222 = {cj9Var422222, cj9Var522222, cj9Var622222};
                    linearLayout222222.addView(cj9Var622222, que.o(32, 32));
                    O22222.q(linearLayout32222);
                    it3 = linkedHashSet.iterator();
                    int i3522222 = -1;
                    while (true) {
                        if (!it3.hasNext()) {
                        }
                    }
                    it4 = linkedHashSet.iterator();
                    int i3622222 = -1;
                    while (true) {
                        if (!it4.hasNext()) {
                        }
                    }
                    i13 = 0;
                    while (i13 < 3) {
                    }
                    i15 = 0;
                    while (i15 < 3) {
                    }
                    while (i16 < 3) {
                    }
                    i17 = 0;
                    while (i17 < i14) {
                    }
                    O22222.o(true);
                    O22222.d0 = ep7.l3;
                    if (!linkedHashSet.isEmpty()) {
                    }
                    z6 = false;
                    if (!z6) {
                    }
                    O22222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
                    if (i8 == 0) {
                    }
                    if (i10 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (i7 != 0) {
                    }
                    if (i9 == 0) {
                    }
                    if (i11 != 0) {
                    }
                    if (z5) {
                    }
                    O22222.p = new a88((Object) this, (Object) O22222, (Object) fo9Var2, (byte) 26);
                    this.r4 = O22222;
                    O22222.c0();
                }
            }
            i = 0;
            if (size == 1) {
            }
            i2 = 0;
            hashSet = new HashSet();
            it = selectedCells.iterator();
            while (it.hasNext()) {
            }
            if (!hashSet.isEmpty()) {
            }
            z = false;
            hashSet2 = new HashSet();
            it2 = selectedCells.iterator();
            while (it2.hasNext()) {
            }
            if (!hashSet2.isEmpty()) {
            }
            z2 = false;
            if (selectedCells.isEmpty()) {
            }
            z3 = false;
            if (z3) {
            }
            if (z) {
            }
            i3 = 1;
            i4 = 0;
            if (z2) {
            }
            i5 = 0;
            if (z4) {
            }
            if (z4) {
            }
            gv5Var = this.r4;
            i8 = i;
            if (gv5Var != null) {
            }
            M = gl.M(((i8 + 1 + i2 + (i6 != 0 ? 2 : 0) + (i7 != 0 ? 2 : 0) + i5 + i4 + (z3 ? 3 : 0)) * 48) + 68 + (z3 ? 8 : 0));
            FrameLayout V42222222 = V4(fo9Var2, false);
            i9 = i5;
            iArr = new int[2];
            V42222222.getLocationOnScreen(iArr);
            if ((iArr[i3] - M) - gl.M(8.0f) >= gl.M(8.0f) + gl.m) {
            }
            final gv5 O222222 = this.p3.O(V4);
            O222222.s = (short) 0;
            O222222.t = false;
            O222222.k0 = r1;
            LinearLayout linearLayout322222 = new LinearLayout(getContext());
            linearLayout322222.setMinimumWidth(gl.M(208.0f));
            linearLayout322222.setOrientation(r1);
            TextView textView222222 = new TextView(getContext());
            i10 = i2;
            i11 = i4;
            me4.u(12.0f, 2131754042, 1, textView222222, null);
            textView222222.setGravity(17);
            int i33222222 = pqb.y6;
            kqb kqbVar222222 = this.o3;
            nrb.X(textView222222, i33222222, kqbVar222222);
            linearLayout322222.addView(textView222222, que.k(0.0f, 5.0f, 0.0f, 4.0f, -1, -2));
            LinearLayout linearLayout2222222 = new LinearLayout(getContext());
            boolean z8222222 = z;
            linearLayout2222222.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
            linearLayout2222222.setOrientation(0);
            linearLayout322222.addView(linearLayout2222222, que.r(-2, -2, 17));
            cj9 cj9Var722222 = new cj9(R.drawable.iv_align_horiz_left, kqbVar222222, getContext());
            cj9Var722222.e = (byte) 4;
            cj9Var722222.updateColors();
            cj9Var722222.b();
            int i34222222 = pqb.G8;
            cj9Var722222.c(i34222222);
            linearLayout2222222.addView(cj9Var722222, que.o(32, 32));
            cj9 cj9Var2222222 = new cj9(R.drawable.iv_align_horiz_middle, kqbVar222222, getContext());
            cj9Var2222222.e = (byte) 4;
            cj9Var2222222.updateColors();
            cj9Var2222222.b();
            cj9Var2222222.c(i34222222);
            linearLayout2222222.addView(cj9Var2222222, que.o(32, 32));
            cj9 cj9Var3222222 = new cj9(R.drawable.iv_align_horiz_right, kqbVar222222, getContext());
            cj9Var3222222.e = (byte) 4;
            cj9Var3222222.updateColors();
            cj9Var3222222.b();
            cj9Var3222222.c(i34222222);
            final cj9[] cj9VarArr322222 = {cj9Var722222, cj9Var2222222, cj9Var3222222};
            boolean z9222222 = z2;
            linearLayout2222222.addView(cj9Var3222222, que.o(32, 32));
            z5 = z3;
            linearLayout2222222.addView(new Space(getContext()), que.o(8, 0));
            cj9 cj9Var4222222 = new cj9(R.drawable.iv_align_vert_top, kqbVar222222, getContext());
            cj9Var4222222.e = (byte) 4;
            cj9Var4222222.updateColors();
            cj9Var4222222.b();
            cj9Var4222222.c(i34222222);
            linearLayout2222222.addView(cj9Var4222222, que.o(32, 32));
            cj9 cj9Var5222222 = new cj9(R.drawable.iv_align_vert_middle, kqbVar222222, getContext());
            cj9Var5222222.e = (byte) 4;
            cj9Var5222222.updateColors();
            cj9Var5222222.b();
            cj9Var5222222.c(i34222222);
            linearLayout2222222.addView(cj9Var5222222, que.o(32, 32));
            cj9 cj9Var6222222 = new cj9(R.drawable.iv_align_vert_bottom, kqbVar222222, getContext());
            cj9Var6222222.e = (byte) 4;
            cj9Var6222222.updateColors();
            cj9Var6222222.b();
            cj9Var6222222.c(i34222222);
            final cj9[] cj9VarArr2222222 = {cj9Var4222222, cj9Var5222222, cj9Var6222222};
            linearLayout2222222.addView(cj9Var6222222, que.o(32, 32));
            O222222.q(linearLayout322222);
            it3 = linkedHashSet.iterator();
            int i35222222 = -1;
            while (true) {
                if (!it3.hasNext()) {
                }
            }
            it4 = linkedHashSet.iterator();
            int i36222222 = -1;
            while (true) {
                if (!it4.hasNext()) {
                }
            }
            i13 = 0;
            while (i13 < 3) {
            }
            i15 = 0;
            while (i15 < 3) {
            }
            while (i16 < 3) {
            }
            i17 = 0;
            while (i17 < i14) {
            }
            O222222.o(true);
            O222222.d0 = ep7.l3;
            if (!linkedHashSet.isEmpty()) {
            }
            z6 = false;
            if (!z6) {
            }
            O222222.b(!z6 ? R.drawable.iv_table_highlight_remove : R.drawable.iv_table_highlight, M0, new zs6((Object) this, (Object) fo9Var2, z6, (byte) 17), false);
            if (i8 == 0) {
            }
            if (i10 != 0) {
            }
            if (i6 != 0) {
            }
            if (i7 != 0) {
            }
            if (i9 == 0) {
            }
            if (i11 != 0) {
            }
            if (z5) {
            }
            O222222.p = new a88((Object) this, (Object) O222222, (Object) fo9Var2, (byte) 26);
            this.r4 = O222222;
            O222222.c0();
        }
    }

    @Override // hcc
    public final void L1(na9 na9Var) {
        mk0 mk0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (mk0Var == null) {
            if (na9Var != null) {
                View view = na9Var.a;
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                return;
            }
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        v4(mk0Var);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.onContentChanged();
        }
    }

    public final void L2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        gv5 gv5Var = this.r4;
        if (gv5Var != null) {
            this.r4 = null;
            gv5Var.v();
        }
        fo9 fo9Var = this.q4;
        if (fo9Var != null) {
            LinkedHashSet linkedHashSet = fo9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                fo9Var.w.invalidate();
                fo9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean L3() {
        gr grVar = ce7.s1(this.n3).l4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += Q3((mk0) arrayList.get(i)).size();
            i++;
        }
        ArrayList Y2 = Y2();
        lj9 lj9Var = new lj9();
        lj9Var.d = i2;
        lj9Var.b = Y2.size() + lj9Var.b;
        for (int i3 = 0; i3 < Y2.size(); i3++) {
            lj9.b((TL_iv.PageBlock) Y2.get(i3), 1, lj9Var);
        }
        return lj9Var.a <= grVar.g0.f() && lj9Var.b <= grVar.h0.f() && lj9Var.c <= grVar.i0.f() && lj9Var.d <= grVar.j0.f() && lj9Var.e <= grVar.k0.f();
    }

    public final so9 L4() {
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w()) {
            return null;
        }
        int i = lk9Var.p0;
        int i2 = lk9Var.s0;
        mk0 D4 = D4(i);
        if (i == i2 && D4 != null && z3(D4.b)) {
            return t2(i);
        }
        return null;
    }

    @Override // hcc
    public final void M1(na9 na9Var) {
        int b;
        tac G;
        mk0 mk0Var = null;
        if (na9Var != null && (b = na9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof mk0) {
                mk0Var = (mk0) obj;
            }
        }
        this.a4 = mk0Var;
        this.b4 = false;
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.h();
        }
    }

    public final Editable M4(int i, int i2, int i3, int i4) {
        if (i != i3) {
            return null;
        }
        if (w3(D4(i))) {
            mi9 H2 = H2(i);
            if (H2 != null) {
                return H2.getText();
            }
            return null;
        }
        if (F3()) {
            mi9 n4 = n4(i);
            if (n4 != null) {
                return n4.getText();
            }
            return null;
        }
        mk0 D4 = D4(i);
        if (D4 == null || !z3(D4.b)) {
            return null;
        }
        int g2 = g2(i);
        if (ck9.g(i2, i4, g2, 0) >= uv6.A(i2, i4, g2, 0)) {
            return null;
        }
        so9 t2 = t2(i);
        return t2 != null ? t2.getEditText().getText() : so9.z(D4.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0061, code lost:
    
        if (r0 != null) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final TL_iv.PageBlock N4(mk0 mk0Var, int i, int i2) {
        TL_iv.PageBlock pageblockparagraph;
        if (!z3(mk0Var.b)) {
            return null;
        }
        Editable S4 = S4(mk0Var);
        int length = S4.length();
        int max = Math.max(0, Math.min(i, length));
        if (i2 >= 0) {
            length = Math.max(0, Math.min(i2, length));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(S4.subSequence(Math.min(max, length), Math.max(max, length)));
        TL_iv.PageBlock pageBlock = mk0Var.b;
        if (pageBlock != null) {
            try {
                K2(pageBlock);
                SerializedData serializedData = new SerializedData(pageBlock.getObjectSize());
                pageBlock.serializeToStream(serializedData);
                SerializedData serializedData2 = new SerializedData(serializedData.toByteArray());
                pageblockparagraph = TL_iv.PageBlock.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
                serializedData.cleanup();
                serializedData2.cleanup();
            } catch (Throwable th) {
                yc4.g(th, true);
            }
        }
        pageblockparagraph = new TL_iv.pageBlockParagraph();
        pageblockparagraph.text = new TL_iv.textEmpty();
        so9.b(pageblockparagraph, spannableStringBuilder);
        return pageblockparagraph;
    }

    public final mi9 O2() {
        View findFocus = findFocus();
        if (findFocus instanceof mi9) {
            return (mi9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                return ((so9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] O3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 >= size) {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, so9.y(((mk0) this.V3.get(size2)).b).length()};
            }
            int length = so9.y(((mk0) arrayList.get(i2)).b).length();
            if (i <= i3 + length) {
                return new int[]{i2, i - i3};
            }
            i3 += length + 1;
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x001e, code lost:
    
        if (r12 > r13) goto L11;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0159 A[LOOP:2: B:70:0x0157->B:71:0x0159, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0166 A[LOOP:3: B:74:0x0160->B:76:0x0166, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean O4(int i, int i2, int i3, int i4, ArrayList arrayList) {
        int i5;
        mk0 mk0Var;
        CharSequence z;
        CharSequence z2;
        CharSequence subSequence;
        CharSequence subSequence2;
        kj9 kj9Var;
        ArrayList arrayList2;
        int i6;
        int i7;
        SpannableStringBuilder z3;
        kj9 kj9Var2;
        if (i >= 0 && i2 >= 0) {
            ArrayList arrayList3 = this.t3;
            if (i < arrayList3.size() && i2 < arrayList3.size()) {
                if (i <= i2) {
                    if (i == i2) {
                    }
                    for (i5 = i; i5 <= i2; i5++) {
                        mk0 mk0Var2 = (mk0) arrayList3.get(i5);
                        if (!mk0Var2.i && !w3(mk0Var2) && !D3(mk0Var2.b) && !k3(mk0Var2.b) && !(mk0Var2.b instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    mk0Var = (mk0) arrayList3.get(i);
                    mk0 mk0Var3 = (mk0) arrayList3.get(i2);
                    z = so9.z(mk0Var.b);
                    z2 = i != i2 ? z : so9.z(mk0Var3.b);
                    if (z == null) {
                        z = "";
                    }
                    if (z2 == null) {
                        z2 = "";
                    }
                    int max = Math.max(0, Math.min(i3, z.length()));
                    int max2 = Math.max(0, Math.min(i4, z2.length()));
                    subSequence = z.subSequence(0, max);
                    subSequence2 = z2.subSequence(max2, z2.length());
                    kj9Var = this.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    byte b = 1;
                    if (arrayList.size() == 1 || !E3((mk0) arrayList.get(0))) {
                        arrayList2 = new ArrayList(arrayList);
                        if (subSequence.length() > 0) {
                            TL_iv.PageBlock S3 = S3(mk0Var.b);
                            so9.b(S3, subSequence);
                            arrayList2.add(0, new mk0(S3, mk0Var.c, mk0Var.d));
                        }
                        mk0Var = (mk0) b00.g(1, arrayList);
                        if (mk0Var != null) {
                            boolean w3 = w3(mk0Var);
                            TL_iv.PageBlock pageBlock = mk0Var.b;
                            if (w3) {
                                i6 = uo9.r(((TL_iv.pageBlockDetails) pageBlock).title, null, true).length();
                            } else if (((pageBlock instanceof TL_iv.pageBlockParagraph) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote) || B3(pageBlock)) && (z3 = so9.z(mk0Var.b)) != null) {
                                i6 = z3.length();
                            }
                            if (subSequence2.length() > 0) {
                                TL_iv.PageBlock S32 = S3(mk0Var3.b);
                                so9.b(S32, subSequence2);
                                arrayList2.add(new mk0(S32, mk0Var3.c, mk0Var3.d));
                            }
                            while (i2 >= i) {
                                arrayList3.remove(i2);
                                i2--;
                            }
                            for (i7 = 0; i7 < arrayList2.size(); i7++) {
                                arrayList3.add(i + i7, (mk0) arrayList2.get(i7));
                            }
                        }
                        i6 = 0;
                        if (subSequence2.length() > 0) {
                        }
                        while (i2 >= i) {
                        }
                        while (i7 < arrayList2.size()) {
                        }
                    } else {
                        CharSequence z4 = so9.z(((mk0) arrayList.get(0)).b);
                        CharSequence charSequence = z4 != null ? z4 : "";
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(subSequence);
                        spannableStringBuilder.append(charSequence);
                        i6 = spannableStringBuilder.length();
                        spannableStringBuilder.append(subSequence2);
                        so9.b(mk0Var.b, spannableStringBuilder);
                        while (i2 > i) {
                            arrayList3.remove(i2);
                            i2--;
                        }
                    }
                    w4();
                    this.v3.e(false);
                    this.g3.O(false);
                    kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                    post(new tj9(this, mk0Var, i6, b));
                    return true;
                }
                i2 = i;
                i = i2;
                i4 = i3;
                i3 = i4;
                while (i5 <= i2) {
                }
                mk0Var = (mk0) arrayList3.get(i);
                mk0 mk0Var32 = (mk0) arrayList3.get(i2);
                z = so9.z(mk0Var.b);
                if (i != i2) {
                }
                if (z == null) {
                }
                if (z2 == null) {
                }
                int max3 = Math.max(0, Math.min(i3, z.length()));
                int max22 = Math.max(0, Math.min(i4, z2.length()));
                subSequence = z.subSequence(0, max3);
                subSequence2 = z2.subSequence(max22, z2.length());
                kj9Var = this.R3;
                if (kj9Var != null) {
                }
                byte b2 = 1;
                if (arrayList.size() == 1) {
                }
                arrayList2 = new ArrayList(arrayList);
                if (subSequence.length() > 0) {
                }
                mk0Var = (mk0) b00.g(1, arrayList);
                if (mk0Var != null) {
                }
                i6 = 0;
                if (subSequence2.length() > 0) {
                }
                while (i2 >= i) {
                }
                while (i7 < arrayList2.size()) {
                }
                w4();
                this.v3.e(false);
                this.g3.O(false);
                kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                }
                post(new tj9(this, mk0Var, i6, b2));
                return true;
            }
        }
        return false;
    }

    public final boolean P1(mk0 mk0Var, mk0 mk0Var2, int i) {
        if (z3(mk0Var.b)) {
            TL_iv.PageBlock pageBlock = mk0Var2.b;
            ArrayList arrayList = mk0Var2.k;
            if (z3(pageBlock)) {
                View F1 = F1(mk0Var2);
                if (F1 instanceof so9) {
                    mi9 editText = ((so9) F1).getEditText();
                    if (editText.isFocused()) {
                        CharSequence n = yv3.n(so9.z(mk0Var.b), editText.getPaint().getFontMetricsInt(), false, null, 0, B3(mk0Var.b) ? 0.85f : 1.0f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        so9.b(mk0Var.b, editText.getText());
                        mk0Var2.b = mk0Var.b;
                        mk0Var2.c = mk0Var.c;
                        mk0Var2.d = mk0Var.d;
                        mk0Var2.e = mk0Var.e;
                        mk0Var2.f = mk0Var.f;
                        arrayList.clear();
                        arrayList.addAll(mk0Var.k);
                        this.t3.remove(i - 1);
                        w2();
                        w4();
                        f5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final mk0 P2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                if (so9Var.getEditText().isFocused() || (so9Var.l() && so9Var.h.isFocused())) {
                    return so9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int P3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                return arrayList.size();
            }
            mk0 mk0Var = (mk0) arrayList.get(i3);
            if (w3(mk0Var)) {
                i2++;
            } else if (mk0Var.i && i2 - 1 == 0) {
                return i3;
            }
            i3++;
        }
    }

    public final void P4(View view) {
        na9 U;
        int b;
        if (view == null || this.h3 == null || !this.k3 || (U = U(view)) == null || (b = U.b()) < 0 || this.g3.H(b) < 0) {
            return;
        }
        this.I3 = true;
        lk9 lk9Var = this.v3;
        if (lk9Var.w()) {
            lk9Var.e(false);
        }
        try {
            view.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        this.h3.s(U);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q1(TL_iv.PageBlock pageBlock) {
        kj9 kj9Var;
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.d();
        }
        mk0 P2 = P2();
        if (P2 == null) {
            P2 = this.k4;
        }
        ArrayList arrayList = this.t3;
        int indexOf = P2 != null ? arrayList.indexOf(P2) : -1;
        if (indexOf >= 0 && (P2.b instanceof TL_iv.pageBlockBlockquote)) {
            long a = wh9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) P2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            P2.k.add(Long.valueOf(a));
            P2.b = new TL_iv.pageBlockParagraph();
        }
        byte b = 1;
        boolean z = indexOf >= 0 && !P2.k.isEmpty();
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock2 = P2.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockParagraph) && P2.g == null && so9.y(pageBlock2).isEmpty()) {
                P2.b = pageBlock;
                this.k4 = P2;
                if (k3(pageBlock)) {
                    int indexOf2 = arrayList.indexOf(P2) + 1;
                    if (indexOf2 >= arrayList.size() || D3(((mk0) arrayList.get(indexOf2)).b)) {
                        mk0 mk0Var = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                        if (z) {
                            mk0Var.k.addAll(P2.k);
                        }
                        arrayList.add(indexOf2, mk0Var);
                        P2 = mk0Var;
                    } else {
                        P2 = (mk0) arrayList.get(indexOf2);
                    }
                }
                this.g3.O(false);
                kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.h();
                }
                post(new rj9(this, P2, b));
            }
        }
        mk0 mk0Var2 = new mk0(pageBlock, 0, 0);
        if (z) {
            mk0Var2.k.addAll(P2.k);
        }
        if (indexOf >= 0) {
            arrayList.add(indexOf + 1, mk0Var2);
        } else {
            arrayList.add(mk0Var2);
        }
        P2 = mk0Var2;
        this.k4 = P2;
        if (k3(pageBlock)) {
        }
        this.g3.O(false);
        kj9Var = this.R3;
        if (kj9Var != null) {
        }
        post(new rj9(this, P2, b));
    }

    public final fo9 Q2() {
        View findFocus = findFocus();
        if (findFocus instanceof mi9) {
            return T2((mi9) findFocus);
        }
        return null;
    }

    public final void Q4(mk0 mk0Var, t17 t17Var, rp6 rp6Var) {
        am9 am9Var = (am9) this.h4.remove(t17Var);
        if (am9Var != null) {
            am9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        wl9 wl9Var = (wl9) identityHashMap.remove(t17Var);
        if (wl9Var != null) {
            wl9Var.a();
        }
        t17Var.a = (byte) 1;
        t17Var.f = 0.0f;
        wl9 wl9Var2 = new wl9(this.n3, rp6Var, new zm3((ViewGroup) this, (Object) t17Var, (Object) mk0Var, (byte) 28));
        identityHashMap.put(t17Var, wl9Var2);
        if (wl9Var2.f || wl9Var2.h || wl9Var2.n) {
            return;
        }
        wl9Var2.f = true;
        int i = rp6Var.F;
        String str = rp6Var.I;
        int i2 = rp6Var.G;
        if (i <= 0 || i2 <= 0) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(str, options);
                i = options.outWidth;
                i2 = options.outHeight;
            } catch (Exception unused) {
            }
        }
        fhc fhcVar = null;
        r9 = null;
        ArrayList arrayList = null;
        fhcVar = null;
        if (i > 0 && i2 > 0) {
            int i3 = rp6Var.J;
            if (i3 == 90 || i3 == 270) {
                int i4 = i2;
                i2 = i;
                i = i4;
            }
            fhc fhcVar2 = new fhc();
            fhcVar2.a = 0L;
            fhcVar2.d = 0.0f;
            long j = 3000;
            fhcVar2.b = Math.min(3000L, rp6Var.t);
            while (true) {
                long j2 = fhcVar2.b;
                if (j2 <= 0) {
                    fhcVar2.b = 3000L;
                    break;
                } else {
                    if (j2 >= 1000) {
                        j = j2;
                        break;
                    }
                    fhcVar2.b = j2 << 1;
                }
            }
            fhcVar2.e = j;
            fhcVar2.f = 1;
            fhcVar2.g = 0;
            fhcVar2.o = str;
            fhcVar2.q = (int) ((r13 / 1000.0f) * 115200.0f);
            fhcVar2.r = j;
            fhcVar2.n = 30;
            fhcVar2.v = j;
            fhcVar2.A = rp6Var.o;
            String str2 = rp6Var.k;
            if (str2 != null) {
                fhcVar2.B = str2;
                ArrayList arrayList2 = rp6Var.q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    arrayList = rp6Var.q;
                }
                fhcVar2.G = arrayList;
            } else {
                fhcVar2.B = rp6Var.j;
                fhcVar2.G = rp6Var.p;
            }
            fhcVar2.I = true;
            jp6 jp6Var = rp6Var.A;
            if (jp6Var != null) {
                int i5 = jp6Var.k;
                if (i5 == 90 || i5 == 270) {
                    int i6 = i2;
                    i2 = i;
                    i = i6;
                }
                i = (int) (i * jp6Var.e);
                i2 = (int) (i2 * jp6Var.f);
            }
            float f = i;
            float f2 = i2;
            float max = Math.max(f / 854.0f, f2 / 854.0f);
            if (max < 1.0f) {
                max = 1.0f;
            }
            int i7 = (int) (f / max);
            int i8 = (int) (f2 / max);
            if (i7 % 16 != 0) {
                i7 = Math.max(1, Math.round(i7 / 16.0f)) << 4;
            }
            if (i8 % 16 != 0) {
                i8 = Math.max(1, Math.round(i8 / 16.0f)) << 4;
            }
            fhcVar2.k = i7;
            fhcVar2.h = i7;
            fhcVar2.l = i8;
            fhcVar2.i = i8;
            fhcVar2.m = -1;
            fhcVar2.t = true;
            fhcVar2.c = 0L;
            fhcVar = fhcVar2;
        }
        wl9Var2.d = fhcVar;
        if (fhcVar == null || !fhcVar.b()) {
            wl9Var2.b();
            return;
        }
        TLRPC.TL_message tL_message = new TLRPC.TL_message();
        tL_message.id = 1;
        String absolutePath = new File(tc4.A(4), "rich_anim_" + kha.p() + ".mp4").getAbsolutePath();
        wl9Var2.e = absolutePath;
        tL_message.attachPath = absolutePath;
        y57 y57Var = new y57(wl9Var2.a, tL_message, null, false, false);
        wl9Var2.c = y57Var;
        y57Var.r0 = wl9Var2.d;
        ep7 f3 = ep7.f(wl9Var2.a);
        f3.a(wl9Var2, ep7.a2);
        f3.a(wl9Var2, ep7.b2);
        f3.a(wl9Var2, ep7.c2);
        MediaController.z().k0(wl9Var2.c, false, false, false);
    }

    public final TLRPC.Document R2(long j) {
        TLRPC.Document document;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document2;
        if (j == 0) {
            return null;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.t3.size(); i2++) {
            for (t17 t17Var : Q3((mk0) this.t3.get(i2))) {
                if (t17Var != null && (document2 = t17Var.h) != null && document2.id == j) {
                    return document2;
                }
            }
        }
        TL_iv.RichMessage richMessage = this.s3;
        if (richMessage != null && (arrayList = richMessage.documents) != null) {
            int size = arrayList.size();
            while (i < size) {
                TLRPC.Document document3 = arrayList.get(i);
                i++;
                TLRPC.Document document4 = document3;
                if (document4 != null && document4.id == j) {
                    return document4;
                }
            }
        }
        HashMap hashMap = vl9.a;
        synchronized (vl9.class) {
            document = j != 0 ? (TLRPC.Document) vl9.b.get(Long.valueOf(j)) : null;
        }
        return document;
    }

    public final void R4(mk0 mk0Var, t17 t17Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        am9 am9Var = (am9) identityHashMap.remove(t17Var);
        if (am9Var != null) {
            am9Var.b();
        }
        am9 am9Var2 = new am9(this.n3, str, z, i, i2, i3, new kk9(this, t17Var, mk0Var));
        identityHashMap.put(t17Var, am9Var2);
        am9Var2.d();
    }

    public final void S1(mk0 mk0Var, rp6 rp6Var) {
        xk9 xk9Var;
        if (mk0Var == null || !C3(mk0Var.b)) {
            return;
        }
        String str = rp6Var.h;
        if (str == null) {
            str = rp6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        t17 T3 = T3(rp6Var, str2);
        boolean c = wl9.c(rp6Var);
        TL_iv.PageBlock pageblockvideo = (rp6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto();
        if (A3(mk0Var.b)) {
            f3(mk0Var.b).add(pageblockvideo);
            ArrayList arrayList = mk0Var.h;
            if (arrayList == null) {
                arrayList = new ArrayList();
                mk0Var.h = arrayList;
            }
            arrayList.add(T3);
        } else {
            t17 t17Var = mk0Var.g;
            if (t17Var == null || t17Var.a == 0) {
                mk0Var.b = pageblockvideo;
                mk0Var.g = T3;
            } else {
                TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                pageblockcollage.caption = mk0Var.b.caption;
                sh9.d(pageblockcollage);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                pageblockcollage.items = arrayList2;
                arrayList2.add(mk0Var.b);
                pageblockcollage.items.add(pageblockvideo);
                ArrayList arrayList3 = new ArrayList();
                mk0Var.h = arrayList3;
                arrayList3.add(mk0Var.g);
                mk0Var.h.add(T3);
                mk0Var.g = null;
                mk0Var.b = pageblockcollage;
            }
        }
        this.g3.O(false);
        r4(mk0Var);
        if (c) {
            Q4(mk0Var, T3, rp6Var);
            xk9Var = this;
        } else {
            xk9Var = this;
            xk9Var.R4(mk0Var, T3, str2, rp6Var.b, rp6Var.F, rp6Var.G, rp6Var.E);
        }
        kj9 kj9Var2 = xk9Var.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        xk9Var.p3.onContentChanged();
    }

    public final int S2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            if (!mk0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    mk0 mk0Var2 = (mk0) arrayList.get(i5);
                    if (w3(mk0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) mk0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (mk0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (!D3(pageBlock) || k3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
                        return i;
                    }
                } else {
                    continue;
                }
            }
            i += i2;
        }
        return -1;
    }

    public final Editable S4(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        return F1 instanceof so9 ? ((so9) F1).getEditText().getText() : so9.z(mk0Var.b);
    }

    public final void T1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage == null || (arrayList = richMessage.blocks) == null || arrayList.isEmpty()) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        TL_iv.RichMessage richMessage2 = this.s3;
        if (richMessage2 == null) {
            this.s3 = richMessage;
        } else {
            ArrayList<TLRPC.Photo> arrayList2 = richMessage.photos;
            if (arrayList2 != null) {
                richMessage2.photos.addAll(arrayList2);
            }
            ArrayList<TLRPC.Document> arrayList3 = richMessage.documents;
            if (arrayList3 != null) {
                this.s3.documents.addAll(arrayList3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        V2(arrayList4, richMessage.blocks, this.u3);
        if (arrayList4.isEmpty()) {
            return;
        }
        for (int i = 0; i < arrayList4.size(); i++) {
            z4((mk0) arrayList4.get(i));
        }
        ArrayList arrayList5 = this.t3;
        int size = arrayList5.size();
        mk0 P2 = P2();
        if (P2 != null && (indexOf = arrayList5.indexOf(P2)) >= 0) {
            TL_iv.PageBlock pageBlock = P2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && so9.y(pageBlock).isEmpty()) {
                arrayList5.remove(indexOf);
                size = indexOf;
            } else {
                size = indexOf + 1;
            }
        }
        arrayList5.addAll(size, arrayList4);
        V3();
        w4();
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.onContentChanged();
        }
    }

    public final mi9 T4(int i, int i2) {
        View F4 = F4(i);
        if (F4 instanceof fo9) {
            return ((fo9) F4).n(i2);
        }
        return null;
    }

    public final mk0 U1(mk0 mk0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf < 0 || (i2 = indexOf + i) < 0 || i2 >= arrayList.size()) {
            return null;
        }
        mk0 mk0Var2 = (mk0) arrayList.get(i2);
        if (mk0Var2.t != 0) {
            return mk0Var2;
        }
        return null;
    }

    public final void U2() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                so9Var.f.K();
                so9Var.h.K();
            } else if (childAt instanceof th9) {
                ((th9) childAt).getCaptionEditText().K();
            } else if (childAt instanceof ai9) {
                ((ai9) childAt).getEditText().K();
            }
        }
    }

    public final mk0 U3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i >= arrayList.size()) {
                return null;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            if (!mk0Var.i) {
                if (mk0Var.t == 0) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    if (D3(pageBlock) && !k3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                    }
                }
                return mk0Var;
            }
            i += i2;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0223  */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean V1(int i, int i2, int i3, int i4, String[] strArr) {
        ccc cccVar;
        boolean z;
        String str;
        fo9 fo9Var;
        plb model;
        int max;
        int length;
        int length2;
        int i5;
        ?? r6;
        int length3;
        int i6;
        kj9 kj9Var;
        int i7 = i2;
        int i8 = i4;
        mk0 D4 = D4(i);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(D4);
        int indexOf2 = arrayList.indexOf(D4(i3));
        byte b = 0;
        if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
            return false;
        }
        mk0 mk0Var = (mk0) arrayList.get(indexOf);
        mk0 mk0Var2 = (mk0) arrayList.get(indexOf2);
        lk9 lk9Var = this.v3;
        boolean z2 = true;
        if (indexOf == indexOf2 && w3(mk0Var)) {
            View F1 = F1(mk0Var);
            if (!(F1 instanceof ai9) || !(mk0Var.b instanceof TL_iv.pageBlockDetails)) {
                return true;
            }
            mi9 editText = ((ai9) F1).getEditText();
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.d();
            }
            StringBuilder sb = new StringBuilder();
            for (int i9 = 0; i9 < strArr.length; i9++) {
                if (i9 > 0) {
                    sb.append(' ');
                }
                sb.append(strArr[i9]);
            }
            String sb2 = sb.toString();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(editText.getText());
            int length4 = spannableStringBuilder.length();
            int g = ck9.g(i7, i8, length4, 0);
            spannableStringBuilder.replace(g, uv6.A(i7, i8, length4, 0), (CharSequence) sb2);
            editText.setTextSilently(spannableStringBuilder);
            editText.f();
            ((TL_iv.pageBlockDetails) mk0Var.b).title = uo9.f(spannableStringBuilder);
            int length5 = sb2.length() + g;
            lk9Var.e(false);
            kj9 kj9Var3 = this.R3;
            if (kj9Var3 != null) {
                kj9Var3.h();
            }
            post(new yj9(editText, length5, b));
            return true;
        }
        int i10 = indexOf;
        while (true) {
            cccVar = this.g3;
            z = z2;
            str = "";
            if (i10 > indexOf2) {
                kj9 kj9Var4 = this.R3;
                if (kj9Var4 != null) {
                    kj9Var4.d();
                }
                TL_iv.PageBlock pageBlock = mk0Var.b;
                boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
                boolean z4 = mk0Var2.b instanceof TL_iv.pageBlockTable;
                vk9 vk9Var = this.p3;
                if (z3) {
                    if (z4 && indexOf == indexOf2) {
                        int i11 = lk9Var.q0;
                        int i12 = lk9Var.t0;
                        View F12 = F1(mk0Var);
                        if ((F12 instanceof fo9) && (model = (fo9Var = (fo9) F12).getModel()) != null) {
                            ArrayList arrayList2 = model.g;
                            if (i11 == 0 && i12 == 0) {
                                TL_iv.PageBlock pageBlock2 = mk0Var.b;
                                if (pageBlock2 instanceof TL_iv.pageBlockTable) {
                                    TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock2;
                                    kj9 kj9Var5 = this.R3;
                                    if (kj9Var5 != null) {
                                        kj9Var5.d();
                                    }
                                    String l = uo9.l(pageblocktable.title);
                                    int max2 = Math.max(0, Math.min(Math.min(i7, i8), l.length()));
                                    int max3 = Math.max(0, Math.min(Math.max(i7, i8), l.length()));
                                    StringBuilder sb3 = new StringBuilder();
                                    for (int i13 = 0; i13 < strArr.length; i13++) {
                                        if (i13 > 0) {
                                            sb3.append(' ');
                                        }
                                        sb3.append(strArr[i13]);
                                    }
                                    String sb4 = sb3.toString();
                                    String str2 = l.substring(0, max2) + sb4 + l.substring(max3);
                                    TL_iv.textPlain textplain = new TL_iv.textPlain();
                                    textplain.text = str2;
                                    pageblocktable.title = textplain;
                                    mi9 titleEditText = fo9Var.getTitleEditText();
                                    titleEditText.setTextSilently(str2);
                                    titleEditText.f();
                                    int length6 = sb4.length() + max2;
                                    lk9Var.e(false);
                                    kj9 kj9Var6 = this.R3;
                                    if (kj9Var6 != null) {
                                        kj9Var6.h();
                                    }
                                    vk9Var.onContentChanged();
                                    post(new yj9(titleEditText, length6, (byte) 4));
                                    return true;
                                }
                            } else {
                                int i14 = i11 - 1;
                                int i15 = i12 - 1;
                                int size = arrayList2.size();
                                if (i14 >= 0 && i14 < size && i15 >= 0 && i15 < size) {
                                    kj9 kj9Var7 = this.R3;
                                    if (kj9Var7 != null) {
                                        kj9Var7.d();
                                    }
                                    if (i14 > i15 || (i14 == i15 && i7 > i8)) {
                                        i8 = i7;
                                        i7 = i8;
                                        i15 = i14;
                                        i14 = i15;
                                    }
                                    StringBuilder sb5 = new StringBuilder();
                                    for (int i16 = 0; i16 < strArr.length; i16++) {
                                        if (i16 > 0) {
                                            sb5.append('\n');
                                        }
                                        sb5.append(strArr[i16]);
                                    }
                                    String sb6 = sb5.toString();
                                    TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) arrayList2.get(i14);
                                    TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) arrayList2.get(i15);
                                    if (i14 == i15) {
                                        String g2 = plb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i7, g2.length()));
                                        String str3 = g2.substring(0, max) + sb6 + g2.substring(Math.max(0, Math.min(i8, g2.length())));
                                        plb.c(pagetablecell, str3);
                                        io9 m = fo9Var.getGrid().m(pagetablecell);
                                        if (m != null) {
                                            m.a.setTextSilently(str3);
                                        }
                                        length = sb6.length();
                                    } else {
                                        String g3 = plb.g(pagetablecell);
                                        max = Math.max(0, Math.min(i7, g3.length()));
                                        String concat = g3.substring(0, max).concat(sb6);
                                        plb.c(pagetablecell, concat);
                                        io9 m2 = fo9Var.getGrid().m(pagetablecell);
                                        if (m2 != null) {
                                            m2.a.setTextSilently(concat);
                                        }
                                        for (int i17 = i14 + 1; i17 < i15; i17++) {
                                            TL_iv.pageTableCell pagetablecell3 = (TL_iv.pageTableCell) arrayList2.get(i17);
                                            plb.c(pagetablecell3, "");
                                            io9 m3 = fo9Var.getGrid().m(pagetablecell3);
                                            if (m3 != null) {
                                                m3.a.setTextSilently("");
                                            }
                                        }
                                        String g4 = plb.g(pagetablecell2);
                                        String substring = g4.substring(Math.max(0, Math.min(i8, g4.length())));
                                        plb.c(pagetablecell2, substring);
                                        io9 m4 = fo9Var.getGrid().m(pagetablecell2);
                                        if (m4 != null) {
                                            m4.a.setTextSilently(substring);
                                        }
                                        length = sb6.length();
                                    }
                                    int i18 = length + max;
                                    lk9Var.e(false);
                                    kj9 kj9Var8 = this.R3;
                                    if (kj9Var8 != null) {
                                        kj9Var8.h();
                                    }
                                    post(new i59((Object) fo9Var, (Object) pagetablecell, i18, (byte) 3));
                                    return true;
                                }
                            }
                        }
                        return true;
                    }
                    return false;
                }
                if (!z4) {
                    boolean k3 = k3(pageBlock);
                    boolean k32 = k3(mk0Var2.b);
                    if (k3) {
                        if (k32 && indexOf == indexOf2) {
                            KeyEvent.Callback F13 = F1(mk0Var);
                            if (F13 instanceof th9) {
                                th9 th9Var = (th9) F13;
                                mi9 captionEditText = th9Var.getCaptionEditText();
                                kj9 kj9Var9 = this.R3;
                                if (kj9Var9 != null) {
                                    kj9Var9.d();
                                }
                                StringBuilder sb7 = new StringBuilder();
                                for (int i19 = 0; i19 < strArr.length; i19++) {
                                    if (i19 > 0) {
                                        sb7.append(' ');
                                    }
                                    sb7.append(strArr[i19]);
                                }
                                String sb8 = sb7.toString();
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(captionEditText.getText());
                                int length7 = spannableStringBuilder2.length();
                                int g5 = ck9.g(i7, i8, length7, 0);
                                spannableStringBuilder2.replace(g5, uv6.A(i7, i8, length7, 0), (CharSequence) sb8);
                                captionEditText.setTextSilently(spannableStringBuilder2);
                                captionEditText.f();
                                th9Var.b();
                                int length8 = sb8.length() + g5;
                                lk9Var.e(false);
                                kj9 kj9Var10 = this.R3;
                                if (kj9Var10 != null) {
                                    kj9Var10.h();
                                }
                                post(new yj9(captionEditText, length8, (byte) 2));
                                return true;
                            }
                            return true;
                        }
                    } else if (!k32) {
                        if (indexOf == indexOf2 && so9.n(mk0Var.b) && lk9Var.q0 == z && lk9Var.t0 == z) {
                            View F14 = F1(mk0Var);
                            if (F14 instanceof so9) {
                                so9 so9Var = (so9) F14;
                                mi9 authorEditText = so9Var.getAuthorEditText();
                                kj9 kj9Var11 = this.R3;
                                if (kj9Var11 != null) {
                                    kj9Var11.d();
                                }
                                StringBuilder sb9 = new StringBuilder();
                                for (int i20 = 0; i20 < strArr.length; i20++) {
                                    if (i20 > 0) {
                                        sb9.append(' ');
                                    }
                                    sb9.append(strArr[i20]);
                                }
                                String sb10 = sb9.toString();
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder(authorEditText.getText());
                                int length9 = spannableStringBuilder3.length();
                                int g6 = ck9.g(i7, i8, length9, 0);
                                spannableStringBuilder3.replace(g6, uv6.A(i7, i8, length9, 0), (CharSequence) sb10);
                                authorEditText.setTextSilently(spannableStringBuilder3);
                                authorEditText.f();
                                so9Var.v();
                                int length10 = sb10.length() + g6;
                                lk9Var.e(false);
                                kj9 kj9Var12 = this.R3;
                                if (kj9Var12 != null) {
                                    kj9Var12.h();
                                }
                                vk9Var.onContentChanged();
                                post(new yj9(authorEditText, length10, (byte) 1));
                                return true;
                            }
                            return true;
                        }
                        CharSequence z5 = so9.z(mk0Var.b);
                        CharSequence z6 = indexOf == indexOf2 ? z5 : so9.z(mk0Var2.b);
                        if (z5 == null) {
                            z5 = "";
                        }
                        if (z6 == null) {
                            z6 = "";
                        }
                        int max4 = Math.max(0, Math.min(i7, z5.length()));
                        int max5 = Math.max(0, Math.min(i8, z6.length()));
                        CharSequence subSequence = z5.subSequence(0, max4);
                        CharSequence subSequence2 = z6.subSequence(max5, z6.length());
                        if (strArr.length <= 1) {
                            str = strArr.length != 0 ? strArr[0] : "";
                            so9.b(mk0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) str).append(subSequence2));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            length2 = str.length() + subSequence.length();
                        } else {
                            so9.b(mk0Var.b, new SpannableStringBuilder(subSequence).append((CharSequence) strArr[0]));
                            if (indexOf2 > indexOf) {
                                while (indexOf2 > indexOf) {
                                    arrayList.remove(indexOf2);
                                    indexOf2--;
                                }
                            }
                            for (int i21 = 1; i21 < strArr.length - 1; i21++) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                String str4 = strArr[i21];
                                TL_iv.textPlain textplain2 = new TL_iv.textPlain();
                                textplain2.text = str4;
                                pageblockparagraph.text = textplain2;
                                int i22 = indexOf + i21;
                                int i23 = mk0Var.c;
                                int i24 = mk0Var.d;
                                if (i24 > 0) {
                                    i24 += i21;
                                }
                                arrayList.add(i22, new mk0(pageblockparagraph, i23, i24));
                            }
                            String str5 = strArr[strArr.length - 1];
                            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                            so9.b(pageblockparagraph2, new SpannableStringBuilder(str5).append(subSequence2));
                            int length11 = (strArr.length + indexOf) - 1;
                            int i25 = mk0Var.c;
                            int i26 = mk0Var.d;
                            if (i26 > 0) {
                                i26 = (i26 + strArr.length) - 1;
                            }
                            arrayList.add(length11, new mk0(pageblockparagraph2, i25, i26));
                            indexOf = (indexOf + strArr.length) - 1;
                            length2 = str5.length();
                        }
                        w4();
                        mk0 mk0Var3 = (indexOf < 0 || indexOf >= arrayList.size()) ? null : (mk0) arrayList.get(indexOf);
                        byte b2 = 0;
                        lk9Var.e(false);
                        cccVar.O(false);
                        kj9 kj9Var13 = this.R3;
                        if (kj9Var13 != null) {
                            kj9Var13.h();
                        }
                        post(new tj9(this, mk0Var3, length2, b2));
                        return true;
                    }
                }
                return false;
            }
            if (((mk0) arrayList.get(i10)).i || w3((mk0) arrayList.get(i10))) {
                break;
            }
            i10++;
            z2 = z;
        }
        int i27 = indexOf;
        while (i27 > 0 && G2(i27) > 0) {
            i27--;
        }
        int i28 = indexOf2;
        while (true) {
            i5 = i28 + 1;
            if (i5 >= arrayList.size() || G2(i5) <= 0) {
                break;
            }
            i28 = i5;
        }
        mk0 mk0Var4 = (mk0) arrayList.get(indexOf);
        mk0 mk0Var5 = (mk0) arrayList.get(indexOf2);
        boolean z7 = (i27 != indexOf || w3(mk0Var4) || mk0Var4.i) ? z : false;
        boolean z8 = (i28 != indexOf2 || w3(mk0Var5) || mk0Var5.i) ? z : false;
        StringBuilder sb11 = new StringBuilder();
        boolean z9 = z7;
        boolean z10 = z8;
        for (int i29 = 0; i29 < strArr.length; i29++) {
            if (i29 > 0) {
                sb11.append(' ');
            }
            sb11.append(strArr[i29]);
        }
        String sb12 = sb11.toString();
        kj9 kj9Var14 = this.R3;
        if (kj9Var14 != null) {
            kj9Var14.d();
        }
        if (!z9) {
            String y = so9.y(mk0Var4.b);
            String substring2 = y.substring(0, Math.max(0, Math.min(i7, y.length())));
            if (!z10) {
                String y2 = so9.y(mk0Var5.b);
                str = y2.substring(Math.max(0, Math.min(i8, y2.length())));
            }
            so9.c(mk0Var4.b, substring2 + sb12 + str);
            arrayList.subList(i27 + 1, i5).clear();
            length3 = sb12.length() + substring2.length();
        } else {
            if (z10) {
                arrayList.subList(i27, i5).clear();
                TL_iv.pageBlockParagraph pageblockparagraph3 = new TL_iv.pageBlockParagraph();
                TL_iv.textPlain textplain3 = new TL_iv.textPlain();
                textplain3.text = sb12;
                pageblockparagraph3.text = textplain3;
                r6 = 0;
                mk0Var4 = new mk0(pageblockparagraph3, 0, 0);
                arrayList.add(Math.min(i27, arrayList.size()), mk0Var4);
                length3 = sb12.length();
                if (arrayList.isEmpty()) {
                    i6 = length3;
                } else {
                    mk0Var4 = new mk0(new TL_iv.pageBlockParagraph(), r6, r6);
                    arrayList.add(mk0Var4);
                    i6 = r6;
                }
                w4();
                lk9Var.e(r6);
                cccVar.O(r6);
                kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.h();
                }
                post(new tj9(this, mk0Var4, i6, (byte) 3));
                return z;
            }
            String y3 = so9.y(mk0Var5.b);
            so9.c(mk0Var5.b, sb12.concat(y3.substring(Math.max(0, Math.min(i8, y3.length())))));
            arrayList.subList(i27, i28).clear();
            length3 = sb12.length();
            mk0Var4 = mk0Var5;
        }
        r6 = 0;
        if (arrayList.isEmpty()) {
        }
        w4();
        lk9Var.e(r6);
        cccVar.O(r6);
        kj9Var = this.R3;
        if (kj9Var != null) {
        }
        post(new tj9(this, mk0Var4, i6, (byte) 3));
        return z;
    }

    public final void V3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            if (!mk0Var.k.isEmpty() && so9.n(mk0Var.b)) {
                long a = wh9.a();
                TL_iv.RichText h = so9.h(mk0Var.b);
                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                    this.u3.put(Long.valueOf(a), h);
                }
                mk0Var.k.add(Long.valueOf(a));
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                pageblockparagraph.text = mk0Var.b.text;
                mk0Var.b = pageblockparagraph;
            }
            i++;
        }
    }

    public final void W1() {
        so9 so9Var;
        mk0 mk0Var;
        po9 po9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof so9) && (mk0Var = (so9Var = (so9) childAt).y) != null && (po9Var = so9Var.E) != null) {
                so9Var.d(mk0Var, po9Var, so9Var.F);
            }
        }
    }

    public final void W3(mk0 mk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf < 0) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        mk0Var2.k.addAll(mk0Var.k);
        arrayList.add(indexOf + 1, mk0Var2);
        w4();
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        post(new rj9(this, mk0Var2, (byte) 24));
    }

    public final void W4() {
        int[] G4 = G4();
        if (G4 != null) {
            int i = G4[0];
            int i2 = G4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 >= arrayList.size() || i > i2) {
                    return;
                }
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                if (G3(i, i2)) {
                    for (int i3 = i; i3 <= i2; i3++) {
                        mk0 mk0Var = (mk0) arrayList.get(i3);
                        boolean z = mk0Var.i;
                        ArrayList arrayList2 = mk0Var.k;
                        if (!z && !w3(mk0Var)) {
                            if (so9.n(mk0Var.b)) {
                                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                pageblockparagraph.text = mk0Var.b.text;
                                mk0Var.b = pageblockparagraph;
                            } else if (!arrayList2.isEmpty()) {
                                me4.v(1, arrayList2);
                            }
                        }
                    }
                } else {
                    long a = wh9.a();
                    for (int i4 = i; i4 <= i2; i4++) {
                        mk0 mk0Var2 = (mk0) arrayList.get(i4);
                        boolean z2 = mk0Var2.i;
                        ArrayList arrayList3 = mk0Var2.k;
                        if (!z2 && !w3(mk0Var2)) {
                            if (so9.n(mk0Var2.b)) {
                                long a2 = wh9.a();
                                TL_iv.RichText h = so9.h(mk0Var2.b);
                                if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                    this.u3.put(Long.valueOf(a2), h);
                                }
                                arrayList3.add(Long.valueOf(a2));
                                TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                pageblockparagraph2.text = mk0Var2.b.text;
                                mk0Var2.b = pageblockparagraph2;
                            }
                            arrayList3.add(0, Long.valueOf(a));
                        }
                    }
                }
                w2();
                V3();
                w4();
                lk9 lk9Var = this.v3;
                boolean z3 = lk9Var != null && lk9Var.w();
                mk0 mk0Var3 = (mk0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                mk0 mk0Var4 = (mk0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                this.g3.O(false);
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                if (z3) {
                    post(new a88((Object) this, (Object) mk0Var3, (Object) mk0Var4, (byte) 27));
                } else {
                    post(new rj9(this, mk0Var3, (byte) 16));
                }
            }
        }
    }

    public final boolean X1(int i, int i2) {
        lk9 lk9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] O3 = O3(max);
            int[] O32 = O3(max2);
            mk0 mk0Var = (mk0) this.V3.get(O3[0]);
            if (O3[0] == O32[0] || max == max2) {
                View F1 = F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    mi9 editText = so9Var.getEditText();
                    int length = editText.length();
                    editText.setSelection(Math.min(O3[1], length), Math.min(O32[1], length));
                }
            } else {
                View F12 = F1(mk0Var);
                View F13 = F1(this.V3.get(O32[0]));
                if ((F12 instanceof so9) && (F13 instanceof so9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        lk9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        lk9Var.W(i3, so9.y(((mk0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    so9 so9Var2 = (so9) F12;
                    int length2 = so9Var2.getEditText().length();
                    if (O3[1] >= length2) {
                        length2 = Math.max(0, length2 - 1);
                    }
                    if (!lk9Var.i0(so9Var2, 0, O3[1], length2)) {
                        so9Var2.A();
                        return true;
                    }
                    lk9Var.a0(0, O32[1], (so9) F13);
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ArrayList X2(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        boolean z2;
        xk9 xk9Var;
        int i4;
        int i5;
        xk9 xk9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            mk0 mk0Var = (mk0) arrayList2.get(i6);
            boolean z3 = mk0Var.i;
            ArrayList arrayList3 = mk0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    mk0 mk0Var2 = (mk0) arrayList2.get(i7);
                    if (mk0Var2.k.size() <= i3 || ((Long) mk0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> X2 = this.X2(i6, i7, i3 + 1, true);
                if (X2.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (X2.size() == 1 && (X2.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        pageblockblockquote.text = X2.get(0).text != null ? X2.get(0).text : new TL_iv.textEmpty();
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = X2;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (w3(mk0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) mk0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int P3 = this.P3(i6);
                pageblockdetails.blocks = this.X2(i6 + 1, Math.min(P3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = P3 + 1;
            } else {
                int i8 = mk0Var.c;
                if (i8 <= 0) {
                    I2(mk0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    xk9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (mk0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        xk9Var = this;
                    } else {
                        z2 = false;
                        xk9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock i22 = xk9Var.i2(i6, i8, i4, i5, z2, iArr);
                    xk9Var2 = xk9Var;
                    if (i22 != null) {
                        arrayList.add(i22);
                    }
                    int i9 = iArr[0];
                    i6 = i9 <= 0 ? i4 : i9;
                }
                this = xk9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && y3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && y3((TL_iv.PageBlock) b00.g(1, arrayList))) {
                me4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (((java.lang.Long) r5.k.get(r11)).longValue() == r12) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0109, code lost:
    
        if (((java.lang.Long) r5.k.get(r11)).longValue() == r12) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean X3(mk0 mk0Var, boolean z) {
        int i;
        boolean z2;
        mi9 editText;
        Editable text;
        int i2;
        kj9 kj9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            ArrayList arrayList2 = mk0Var.k;
            byte b = 1;
            if (B3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockBlockquote)) {
                a5(mk0Var, new TL_iv.pageBlockParagraph(), 0, 0, false, false);
                return true;
            }
            int i3 = mk0Var.c;
            byte b2 = 2;
            int i4 = -1;
            ccc cccVar = this.g3;
            if (i3 > 0) {
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.d();
                }
                View F1 = F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    if (so9Var.getEditText().isFocused()) {
                        i4 = so9Var.getEditText().getSelectionEnd();
                    }
                }
                s2(indexOf);
                w4();
                if (!(findFocus() instanceof mi9)) {
                    cccVar.O(false);
                    kj9 kj9Var3 = this.R3;
                    if (kj9Var3 != null) {
                        kj9Var3.h();
                    }
                    post(new bk9(this, mk0Var, b));
                    return true;
                }
                W1();
                kj9 kj9Var4 = this.R3;
                if (kj9Var4 != null) {
                    kj9Var4.h();
                }
                if (i4 >= 0) {
                    post(new tj9(this, mk0Var, i4, b2));
                    return true;
                }
            } else {
                if (!arrayList2.isEmpty() && z) {
                    ArrayList arrayList3 = ((mk0) arrayList.get(indexOf)).k;
                    if (!arrayList3.isEmpty()) {
                        int size = arrayList3.size() - 1;
                        long longValue = ((Long) arrayList3.get(size)).longValue();
                        if (indexOf != 0) {
                            mk0 mk0Var2 = (mk0) arrayList.get(indexOf - 1);
                            if (mk0Var2.k.size() > size) {
                            }
                        }
                        kj9Var = this.R3;
                        if (kj9Var != null) {
                            kj9Var.d();
                        }
                        arrayList2.remove(arrayList2.size() - 1);
                        w2();
                        w4();
                        if (findFocus() instanceof mi9) {
                            cccVar.O(false);
                            kj9 kj9Var5 = this.R3;
                            if (kj9Var5 != null) {
                                kj9Var5.h();
                            }
                            post(new bk9(this, mk0Var, b2));
                            return true;
                        }
                        f5();
                        kj9 kj9Var6 = this.R3;
                        if (kj9Var6 != null) {
                            kj9Var6.h();
                            return true;
                        }
                    }
                    ArrayList arrayList4 = ((mk0) arrayList.get(indexOf)).k;
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size() - 1;
                        long longValue2 = ((Long) arrayList4.get(size2)).longValue();
                        int i5 = indexOf + 1;
                        if (i5 < arrayList.size()) {
                            mk0 mk0Var3 = (mk0) arrayList.get(i5);
                            if (mk0Var3.k.size() > size2) {
                            }
                        }
                    }
                    kj9Var = this.R3;
                    if (kj9Var != null) {
                    }
                    arrayList2.remove(arrayList2.size() - 1);
                    w2();
                    w4();
                    if (findFocus() instanceof mi9) {
                    }
                }
                if (indexOf > 0) {
                    int i6 = indexOf - 1;
                    mk0 mk0Var4 = (mk0) arrayList.get(i6);
                    if (mk0Var4.i && z3(mk0Var.b)) {
                        View F12 = F1(mk0Var);
                        if ((F12 instanceof so9) && ((so9) F12).getEditText().isFocused()) {
                            int i7 = 0;
                            int i8 = i6;
                            while (true) {
                                if (i8 < 0) {
                                    break;
                                }
                                mk0 mk0Var5 = (mk0) arrayList.get(i8);
                                if (!mk0Var5.i) {
                                    if (w3(mk0Var5) && i7 - 1 == 0) {
                                        i4 = i8;
                                        break;
                                    }
                                } else {
                                    i7++;
                                }
                                i8--;
                            }
                            if (i4 >= 0) {
                                kj9 kj9Var7 = this.R3;
                                if (kj9Var7 != null) {
                                    kj9Var7.d();
                                }
                                ((TL_iv.pageBlockDetails) ((mk0) arrayList.get(i4)).b).open = true;
                                arrayList.remove(indexOf);
                                arrayList.add(i6, mk0Var);
                                mk0 mk0Var6 = (mk0) arrayList.get(indexOf - 2);
                                if (w3(mk0Var6) || mk0Var6.i || !P1(mk0Var6, mk0Var, i6)) {
                                    w4();
                                    f5();
                                }
                                kj9 kj9Var8 = this.R3;
                                if (kj9Var8 != null) {
                                    kj9Var8.h();
                                    return true;
                                }
                            }
                        }
                    }
                    if (w3(mk0Var4) && (i2 = indexOf + 1) < arrayList.size() && ((mk0) arrayList.get(i2)).i && z3(mk0Var.b)) {
                        View F13 = F1(mk0Var);
                        if ((F13 instanceof so9) && ((so9) F13).getEditText().isFocused()) {
                            kj9 kj9Var9 = this.R3;
                            if (kj9Var9 != null) {
                                kj9Var9.d();
                            }
                            mi9 editText2 = ((so9) F1(mk0Var)).getEditText();
                            CharSequence m = yv3.m(uo9.r(((TL_iv.pageBlockDetails) mk0Var4.b).title, null, true), editText2.getPaint().getFontMetricsInt(), false, null, 0);
                            int length = m.length();
                            Editable text2 = editText2.getText();
                            if (text2 != null && m.length() != 0) {
                                editText2.j2 = true;
                                text2.insert(0, m);
                                editText2.j2 = false;
                            }
                            so9.b(mk0Var.b, editText2.getText());
                            arrayList.remove(i2);
                            arrayList.remove(i6);
                            w4();
                            f5();
                            editText2.setSelection(Math.min(length, editText2.length()));
                            kj9 kj9Var10 = this.R3;
                            if (kj9Var10 != null) {
                                kj9Var10.h();
                                return true;
                            }
                        }
                    }
                    if (w3(mk0Var4) || mk0Var4.i) {
                        if (!z) {
                            return true;
                        }
                        if (w3(mk0Var4) && ((i = indexOf + 1) >= arrayList.size() || ((mk0) arrayList.get(i)).i)) {
                            return true;
                        }
                        kj9 kj9Var11 = this.R3;
                        if (kj9Var11 != null) {
                            kj9Var11.d();
                        }
                        arrayList.remove(indexOf);
                        w4();
                        cccVar.O(false);
                        kj9 kj9Var12 = this.R3;
                        if (kj9Var12 != null) {
                            kj9Var12.h();
                        }
                        post(new bk9(this, mk0Var4, (byte) 3));
                        return true;
                    }
                    boolean D3 = D3(mk0Var4.b);
                    kj9 kj9Var13 = this.R3;
                    byte b3 = 4;
                    if (D3) {
                        if (kj9Var13 != null) {
                            kj9Var13.d();
                        }
                        arrayList.remove(i6);
                        w4();
                        if (!(findFocus() instanceof mi9)) {
                            cccVar.O(false);
                            kj9 kj9Var14 = this.R3;
                            if (kj9Var14 != null) {
                                kj9Var14.h();
                            }
                            post(new bk9(this, mk0Var, b3));
                            return true;
                        }
                        f5();
                        kj9 kj9Var15 = this.R3;
                        if (kj9Var15 != null) {
                            kj9Var15.h();
                            return true;
                        }
                    } else {
                        if (kj9Var13 != null) {
                            kj9Var13.d();
                        }
                        if (!P1(mk0Var4, mk0Var, indexOf)) {
                            View F14 = F1(mk0Var4);
                            ArrayList arrayList5 = this.x4;
                            int indexOf2 = arrayList5.indexOf(mk0Var);
                            if (!(F14 instanceof so9) || indexOf2 < 0) {
                                SpannableStringBuilder z3 = so9.z(mk0Var4.b);
                                int length2 = z3.length();
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(z3);
                                spannableStringBuilder.append((CharSequence) so9.z(mk0Var.b));
                                so9.b(mk0Var4.b, spannableStringBuilder);
                                arrayList.remove(indexOf);
                                w2();
                                w4();
                                cccVar.O(false);
                                kj9 kj9Var16 = this.R3;
                                if (kj9Var16 != null) {
                                    kj9Var16.h();
                                }
                                post(new tj9(this, mk0Var4, length2, (byte) 5));
                                return true;
                            }
                            so9 so9Var2 = (so9) F14;
                            mi9 editText3 = so9Var2.getEditText();
                            int length3 = editText3.length();
                            SpannableStringBuilder z4 = so9.z(mk0Var.b);
                            Editable text3 = editText3.getText();
                            if (text3 != null && z4 != null && z4.length() != 0) {
                                editText3.j2 = true;
                                text3.append((CharSequence) z4);
                                editText3.j2 = false;
                            }
                            so9.b(mk0Var4.b, editText3.getText());
                            View F15 = F1(mk0Var);
                            if (!(F15 instanceof so9) || (text = (editText = ((so9) F15).getEditText()).getText()) == null || text.length() <= 0) {
                                z2 = true;
                            } else {
                                editText.j2 = true;
                                z2 = true;
                                text.delete(0, text.length());
                                editText.j2 = false;
                            }
                            so9Var2.A();
                            editText3.setSelection(Math.max(0, Math.min(length3, editText3.length())));
                            arrayList.remove(indexOf);
                            boolean w2 = w2();
                            w4();
                            if (w2) {
                                cccVar.O(false);
                                kj9 kj9Var17 = this.R3;
                                if (kj9Var17 != null) {
                                    kj9Var17.h();
                                }
                                post(new tj9(this, mk0Var4, Math.max(0, length3), b3));
                                return z2;
                            }
                            cccVar.T();
                            t4(indexOf);
                            w99 itemAnimator = getItemAnimator();
                            setItemAnimator(null);
                            cccVar.s(indexOf2);
                            if ((mk0Var4.d > 0 || mk0Var.d > 0) && indexOf2 < arrayList5.size()) {
                                cccVar.l(indexOf2, arrayList5.size() - indexOf2);
                            }
                            post(new sj9(this, itemAnimator, (byte) 2));
                            kj9 kj9Var18 = this.R3;
                            if (kj9Var18 == null) {
                                return z2;
                            }
                            kj9Var18.h();
                            return z2;
                        }
                        kj9 kj9Var19 = this.R3;
                        if (kj9Var19 != null) {
                            kj9Var19.h();
                            return true;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X4(mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        mk0 mk0Var2;
        kj9 kj9Var;
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0) {
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.d();
            }
            mk0Var.b = pageBlock;
            mk0Var.c = i;
            mk0Var.d = i2;
            mk0Var.e = z;
            mk0Var.f = z2;
            w4();
            boolean z3 = pageBlock instanceof TL_iv.pageBlockTable;
            if (z3) {
                int i3 = indexOf + 1;
                if (i3 >= arrayList.size() || D3(((mk0) arrayList.get(i3)).b)) {
                    arrayList.add(i3, new mk0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
            } else if (D3(pageBlock)) {
                if (C3(pageBlock) && mk0Var.g == null) {
                    mk0Var.g = new t17();
                }
                int i4 = indexOf + 1;
                if (i4 >= arrayList.size() || D3(((mk0) arrayList.get(i4)).b)) {
                    mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    arrayList.add(i4, mk0Var2);
                } else {
                    mk0Var2 = (mk0) arrayList.get(i4);
                }
                if (mk0Var2 == mk0Var || z3 || D3(pageBlock) || !(findFocus() instanceof mi9)) {
                    this.g3.O(false);
                    kj9Var = this.R3;
                    if (kj9Var != null) {
                        kj9Var.h();
                    }
                    post(new rj9(this, mk0Var2, (byte) 17));
                }
                W1();
                kj9 kj9Var3 = this.R3;
                if (kj9Var3 != null) {
                    kj9Var3.h();
                }
                View F1 = F1(mk0Var);
                if (F1 instanceof so9) {
                    so9 so9Var = (so9) F1;
                    so9Var.A();
                    so9Var.getEditText().setSelection(so9Var.getEditText().length());
                    return;
                }
                return;
            }
            mk0Var2 = mk0Var;
            if (mk0Var2 == mk0Var) {
            }
            this.g3.O(false);
            kj9Var = this.R3;
            if (kj9Var != null) {
            }
            post(new rj9(this, mk0Var2, (byte) 17));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Y1() {
        int i;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            ArrayList arrayList6 = this.t3;
            if (i6 >= arrayList6.size()) {
                return;
            }
            mk0 mk0Var = (mk0) arrayList6.get(i6);
            ArrayList arrayList7 = mk0Var.j;
            ArrayList arrayList8 = mk0Var.k;
            arrayList7.clear();
            int i7 = 1;
            if (mk0Var.i) {
                if (!arrayList.isEmpty()) {
                    me4.v(1, arrayList);
                }
                arrayList2.clear();
                arrayList3.clear();
                arrayList4.clear();
                arrayList5.clear();
                i4 = i5;
            } else {
                for (int i8 = i5; i8 < arrayList8.size(); i8++) {
                    ((Long) arrayList8.get(i8)).getClass();
                    arrayList7.add(new wh9());
                }
                for (int i9 = i5; i9 < arrayList.size(); i9++) {
                    arrayList7.add((wh9) arrayList.get(i9));
                }
                int max = Math.max(i5, mk0Var.c);
                if (max == 0) {
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                } else {
                    int i10 = mk0Var.d > 0 ? 1 : i5;
                    while (arrayList2.size() > max) {
                        arrayList2.remove(arrayList2.size() - 1);
                        arrayList3.remove(arrayList3.size() - 1);
                        arrayList4.remove(arrayList4.size() - 1);
                        arrayList5.remove(arrayList5.size() - 1);
                    }
                    int i11 = 1;
                    while (i11 <= max) {
                        int i12 = i11 - 1;
                        if (i11 == max) {
                            i2 = i5;
                            i = i7;
                        } else {
                            i = i5;
                            i2 = i;
                        }
                        int i13 = i12 < arrayList2.size() ? i7 : i2;
                        if (i13 == 0 || i == 0) {
                            i3 = i7;
                        } else {
                            i3 = i7;
                            if (((Boolean) arrayList3.get(i12)).booleanValue() != i10) {
                                i13 = i2;
                            }
                        }
                        if (i13 == 0) {
                            while (arrayList2.size() > i12) {
                                arrayList2.remove(arrayList2.size() - 1);
                                arrayList3.remove(arrayList3.size() - 1);
                                arrayList4.remove(arrayList4.size() - 1);
                                arrayList5.remove(arrayList5.size() - 1);
                            }
                            arrayList2.add(Long.valueOf(wh9.a()));
                            arrayList3.add(Boolean.valueOf(i != 0 ? i10 : i2));
                            arrayList4.add(Integer.valueOf(i2));
                            arrayList5.add(0L);
                        }
                        ((Long) arrayList2.get(i12)).getClass();
                        if (i != 0) {
                            if (((Long) arrayList5.get(i12)).longValue() == 0 || !D3(mk0Var.b)) {
                                arrayList4.set(i12, Integer.valueOf(((Integer) arrayList4.get(i12)).intValue() + 1));
                                arrayList5.set(i12, Long.valueOf(mk0Var.a));
                            } else {
                                ((Integer) arrayList4.get(i12)).getClass();
                                ((Long) arrayList5.get(i12)).getClass();
                            }
                            arrayList7.add(new wh9());
                        } else {
                            ((Boolean) arrayList3.get(i12)).getClass();
                            arrayList7.add(new wh9());
                        }
                        i11++;
                        i5 = i2;
                        i7 = i3;
                    }
                }
                i4 = i5;
                if (w3(mk0Var)) {
                    boolean z = ((TL_iv.pageBlockDetails) mk0Var.b).open;
                    wh9.a();
                    arrayList.add(new wh9());
                    arrayList2.clear();
                    arrayList3.clear();
                    arrayList4.clear();
                    arrayList5.clear();
                }
                if (so9.n(mk0Var.b)) {
                    wh9.a();
                    arrayList7.add(new wh9());
                }
            }
            i6++;
            i5 = i4;
        }
    }

    public final ArrayList Y2() {
        return X2(0, this.t3.size(), 0, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y3(mk0 mk0Var, boolean z) {
        int i;
        kj9 kj9Var;
        int indexOf = this.t3.indexOf(mk0Var);
        if (indexOf >= 0) {
            View F1 = F1(mk0Var);
            if (F1 instanceof so9) {
                so9 so9Var = (so9) F1;
                if (so9Var.getEditText().isFocused()) {
                    i = so9Var.getEditText().getSelectionEnd();
                    kj9Var = this.R3;
                    if (kj9Var != null) {
                        kj9Var.d();
                    }
                    if (p3(indexOf, z, false)) {
                        w4();
                        if (findFocus() instanceof mi9) {
                            W1();
                        } else {
                            this.g3.O(false);
                        }
                        kj9 kj9Var2 = this.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.h();
                        }
                        if (i < 0) {
                            return true;
                        }
                        post(new tj9(this, mk0Var, i, (byte) 2));
                        return true;
                    }
                }
            }
            i = -1;
            kj9Var = this.R3;
            if (kj9Var != null) {
            }
            if (p3(indexOf, z, false)) {
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b0, code lost:
    
        if (r2 != false) goto L112;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Y4() {
        fo9 fo9Var;
        int[] h5;
        int[] h52;
        ArrayList arrayList;
        boolean z;
        int length;
        th9 th9Var;
        so9 so9Var;
        int m;
        if (this.t3.isEmpty()) {
            return false;
        }
        lk9 lk9Var = this.v3;
        boolean w = lk9Var.w();
        SparseIntArray sparseIntArray = lk9Var.y0;
        ibb ibbVar = lk9Var.m0;
        pob pobVar = null;
        if (w) {
            int i = lk9Var.p0;
            if (i == lk9Var.s0) {
                View F4 = F4(i);
                if ((F4 instanceof fo9) && (((h5 = h5((fo9Var = (fo9) F4))) == null || lk9Var.q0 != 0 || lk9Var.r0 != 0 || lk9Var.t0 != h5[0] || lk9Var.u0 != h5[1]) && (h52 = h5(fo9Var)) != null)) {
                    int i2 = h52[0];
                    int i3 = h52[1];
                    ArrayList arrayList2 = lk9Var.A0;
                    int c0 = lk9Var.c0(fo9Var);
                    if (c0 >= 0 && (i2 != 0 || i3 != 0)) {
                        lk9Var.W = fo9Var;
                        lk9Var.s0 = c0;
                        lk9Var.p0 = c0;
                        lk9Var.q0 = 0;
                        lk9Var.t0 = i2;
                        lk9Var.r0 = 0;
                        lk9Var.u0 = i3;
                        lk9Var.u = 0;
                        lk9Var.v = i3;
                        lk9Var.B0 = c0;
                        lk9Var.D0 = 0;
                        lk9Var.C0 = 0;
                        lk9Var.g0(fo9Var, c0);
                        arrayList2.clear();
                        fo9Var.k(arrayList2);
                        if (!arrayList2.isEmpty() && arrayList2.size() > 0) {
                            lk9Var.a = ((apb) arrayList2.get(0)).getX();
                            lk9Var.b = ((apb) arrayList2.get(0)).getY();
                        } else if (!arrayList2.isEmpty()) {
                            lk9Var.a = ((apb) arrayList2.get(0)).getX();
                            lk9Var.b = ((apb) arrayList2.get(0)).getY();
                        }
                        bpb bpbVar = lk9Var.C;
                        if (bpbVar != null) {
                            bpbVar.setVisibility(0);
                        }
                        lk9Var.S();
                        lk9Var.v();
                        lk9Var.t();
                        gl.r(ibbVar);
                        gl.d3(ibbVar);
                        z2f z2fVar = lk9Var.D;
                        if (z2fVar != null) {
                            z2fVar.a(true);
                        }
                        fo9Var.invalidate();
                        return true;
                    }
                }
            }
        } else {
            mi9 O2 = O2();
            if (O2 != 0 && O2.getText() != null && (length = O2.getText().length()) > 0) {
                fo9 T2 = T2(O2);
                if (T2 != null) {
                    if (O2 == T2.getTitleEditText()) {
                        m = 0;
                    } else {
                        io9 q = T2.q(O2);
                        m = q != null ? T2.m(q.b) : -1;
                    }
                    if (m >= 0) {
                        O2.setSelection(O2.getSelectionEnd());
                        z = lk9Var.i0(T2, m, 0, length);
                    }
                } else {
                    if (!(O2 instanceof th9)) {
                        ViewParent parent = O2.getParent();
                        while (true) {
                            if (parent == null) {
                                th9Var = null;
                                break;
                            }
                            if (parent instanceof th9) {
                                th9Var = (th9) parent;
                                break;
                            }
                            parent = parent.getParent();
                        }
                    } else {
                        th9Var = (th9) O2;
                    }
                    if (th9Var instanceof pob) {
                        O2.setSelection(O2.getSelectionEnd());
                        z = lk9Var.i0((pob) th9Var, 0, 0, length);
                    } else {
                        ViewParent parent2 = O2.getParent();
                        while (true) {
                            if (parent2 == null) {
                                so9Var = null;
                                break;
                            }
                            if (parent2 instanceof so9) {
                                so9Var = (so9) parent2;
                                break;
                            }
                            parent2 = parent2.getParent();
                        }
                        if (so9Var != null) {
                            int i4 = O2 == so9Var.getAuthorEditText() ? 1 : 0;
                            O2.setSelection(O2.getSelectionEnd());
                            z = lk9Var.i0(so9Var, i4, 0, length);
                        }
                    }
                }
            }
            z = false;
        }
        int i5 = 0;
        while (true) {
            arrayList = this.x4;
            if (i5 >= arrayList.size()) {
                break;
            }
            mk0 mk0Var = (mk0) arrayList.get(i5);
            long j = mk0Var.t;
            if (j != 0) {
                lk9Var.W(i5, uo9.l((TL_iv.RichText) this.u3.get(Long.valueOf(j))));
            } else {
                lk9Var.W(i5, so9.y(mk0Var.b));
                if (so9.n(mk0Var.b)) {
                    String l = uo9.l(so9.h(mk0Var.b));
                    if (!l.isEmpty()) {
                        lk9Var.w0.put(65536 + i5, qob.X(l));
                        sparseIntArray.put(i5, Math.max(2, sparseIntArray.get(i5)));
                    }
                }
            }
            i5++;
        }
        int size = arrayList.size() - 1;
        mk0 mk0Var2 = (mk0) arrayList.get(size);
        String l2 = (mk0Var2.t == 0 && so9.n(mk0Var2.b)) ? uo9.l(so9.h(mk0Var2.b)) : "";
        if (l2.isEmpty()) {
            lk9Var.h0(0, size);
            return true;
        }
        int length2 = l2.length();
        if (size >= 0) {
            if (lk9Var.F != null) {
                int i6 = 0;
                while (true) {
                    if (i6 >= lk9Var.F.getChildCount()) {
                        break;
                    }
                    KeyEvent.Callback childAt = lk9Var.F.getChildAt(i6);
                    if (childAt instanceof pob) {
                        pob pobVar2 = (pob) childAt;
                        if (lk9Var.c0(pobVar2) == size) {
                            pobVar = pobVar2;
                            break;
                        }
                    }
                    i6++;
                }
            }
            lk9Var.W = pobVar;
            lk9Var.u = 0;
            lk9Var.v = length2;
            lk9Var.p0 = 0;
            lk9Var.s0 = size;
            lk9Var.q0 = 0;
            lk9Var.t0 = 1;
            lk9Var.r0 = 0;
            lk9Var.u0 = length2;
            sparseIntArray.put(0, Math.max(1, sparseIntArray.get(0)));
            sparseIntArray.put(size, Math.max(2, sparseIntArray.get(size)));
            lk9Var.B0 = 0;
            lk9Var.D0 = 0;
            lk9Var.C0 = 0;
            bpb bpbVar2 = lk9Var.C;
            if (bpbVar2 != null) {
                bpbVar2.setVisibility(0);
            }
            lk9Var.S();
            lk9Var.v();
            lk9Var.t();
            gl.r(ibbVar);
            gl.d3(ibbVar);
            z2f z2fVar2 = lk9Var.D;
            if (z2fVar2 != null) {
                z2fVar2.a(true);
            }
        }
        return true;
    }

    public final void Z1(y57 y57Var) {
        TLRPC.Document F0;
        if (y57Var == null || (F0 = y57Var.F0()) == null) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
        mk0 mk0Var = new mk0(pageblockaudio, 0, 0);
        t17 t17Var = new t17();
        mk0Var.g = t17Var;
        t17Var.c = true;
        long j = F0.id;
        boolean z = j == 0 || F0.dc_id == 0 || F0.access_hash == 0;
        if (z) {
            TLRPC.Message message = y57Var.k;
            String str = message != null ? message.attachPath : null;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            t17 t17Var2 = mk0Var.g;
            t17Var2.i = F0;
            t17Var2.e = str;
            t17Var2.a = (byte) 1;
            t17Var2.f = 0.0f;
        } else {
            t17Var.h = F0;
            t17Var.i = F0;
            t17Var.a = (byte) 2;
            pageblockaudio.audio_id = j;
        }
        t3(mk0Var);
        if (z) {
            t17 t17Var3 = mk0Var.g;
            String str2 = t17Var3.e;
            IdentityHashMap identityHashMap = this.h4;
            am9 am9Var = (am9) identityHashMap.remove(t17Var3);
            if (am9Var != null) {
                am9Var.b();
            }
            am9 am9Var2 = new am9(this.n3, str2, F0, new jk9(this, t17Var3, mk0Var));
            identityHashMap.put(t17Var3, am9Var2);
            am9Var2.d();
        }
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        this.p3.onContentChanged();
    }

    public final boolean Z2() {
        ArrayList arrayList = this.t3;
        mk0 mk0Var = arrayList.isEmpty() ? null : (mk0) b00.g(1, arrayList);
        if (mk0Var != null && !D3(mk0Var.b) && !mk0Var.i && !w3(mk0Var) && !J2(mk0Var.b)) {
            if (!(F1(mk0Var) instanceof so9)) {
                return false;
            }
            d3(mk0Var);
            return true;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(mk0Var2);
        this.g3.O(false);
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        post(new rj9(this, mk0Var2, (byte) 20));
        return true;
    }

    public final void Z3() {
        if (this.Q3) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.h();
        }
        this.p3.f();
        s4();
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00eb, code lost:
    
        if (r3 <= r12) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0130, code lost:
    
        r1.j0(r10, r11, r9);
        r1.k0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0136, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r4 <= r3.getLineRight(r12)) goto L50;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean Z4(View view, float f, float f2) {
        int lineForVertical;
        int lineForVertical2;
        io9 m;
        int lineForVertical3;
        if (view != 0) {
            lk9 lk9Var = this.v3;
            if (!lk9Var.w()) {
                int left = (int) ((f - view.getLeft()) - getLeft());
                int top = (int) ((f2 - view.getTop()) - getTop());
                if (view instanceof so9) {
                    so9 so9Var = (so9) view;
                    mi9 mi9Var = so9Var.h;
                    mi9 mi9Var2 = so9Var.f;
                    LinearLayout linearLayout = so9Var.b;
                    if (so9.x(mi9Var2, mi9Var2.getLeft() + linearLayout.getLeft(), mi9Var2.getTop() + linearLayout.getTop(), left, top) || (mi9Var.getVisibility() == 0 && so9.x(mi9Var, mi9Var.getLeft(), mi9Var.getTop(), left, top))) {
                        lk9Var.j0(so9Var, left, top);
                        lk9Var.k0();
                        return true;
                    }
                } else if (view instanceof fo9) {
                    fo9 fo9Var = (fo9) view;
                    eo9 eo9Var = fo9Var.x;
                    bl9 bl9Var = fo9Var.s;
                    ho9 ho9Var = fo9Var.w;
                    TL_iv.pageTableCell o = fo9Var.o(left, top);
                    if (o != null && (m = ho9Var.m(o)) != null) {
                        mi9 mi9Var3 = m.a;
                        int scrollX = bl9Var.getScrollX() + (((left - bl9Var.getLeft()) - eo9Var.getLeft()) - ho9Var.getLeft());
                        int top2 = ((top - bl9Var.getTop()) - eo9Var.getTop()) - ho9Var.getTop();
                        int left2 = (scrollX - m.getLeft()) - mi9Var3.getLeft();
                        int top3 = (top2 - m.getTop()) - mi9Var3.getTop();
                        Layout layout = mi9Var3.getLayout();
                        if (layout != null) {
                            int paddingTop = top3 - mi9Var3.getPaddingTop();
                            int paddingLeft = left2 - mi9Var3.getPaddingLeft();
                            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical3 = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical3 < layout.getLineCount()) {
                                float lineLeft = layout.getLineLeft(lineForVertical3);
                                float lineRight = layout.getLineRight(lineForVertical3);
                                float f3 = paddingLeft;
                                if (f3 >= lineLeft) {
                                }
                            }
                        }
                    }
                    mi9 mi9Var4 = fo9Var.r;
                    Layout layout2 = mi9Var4.getLayout();
                    if (layout2 != null) {
                        int paddingLeft2 = left - (mi9Var4.getPaddingLeft() + mi9Var4.getLeft());
                        int paddingTop2 = top - (mi9Var4.getPaddingTop() + mi9Var4.getTop());
                        if (paddingTop2 >= 0 && paddingTop2 < layout2.getHeight() && (lineForVertical2 = layout2.getLineForVertical(paddingTop2)) >= 0 && lineForVertical2 < layout2.getLineCount()) {
                            float f4 = paddingLeft2;
                            if (f4 >= layout2.getLineLeft(lineForVertical2)) {
                            }
                        }
                    }
                } else if (view instanceof th9) {
                    if (((th9) view).a(left, top)) {
                        lk9Var.j0(view, left, top);
                        lk9Var.k0();
                        return true;
                    }
                } else if (view instanceof ai9) {
                    ai9 ai9Var = (ai9) view;
                    mi9 mi9Var5 = ai9Var.d;
                    Layout layout3 = mi9Var5.getLayout();
                    if (layout3 != null && mi9Var5.length() != 0) {
                        int paddingLeft3 = left - (mi9Var5.getPaddingLeft() + mi9Var5.getLeft());
                        int paddingTop3 = top - (mi9Var5.getPaddingTop() + mi9Var5.getTop());
                        if (paddingTop3 >= 0 && paddingTop3 < layout3.getHeight() && (lineForVertical = layout3.getLineForVertical(paddingTop3)) >= 0 && lineForVertical < layout3.getLineCount()) {
                            int M = gl.M(24.0f);
                            int max = Math.max(0, (mi9Var5.getWidth() - mi9Var5.getPaddingLeft()) - mi9Var5.getPaddingRight());
                            float f5 = M;
                            float max2 = Math.max(0.0f, layout3.getLineLeft(lineForVertical) - f5);
                            float min = Math.min(max, layout3.getLineRight(lineForVertical) + f5);
                            float f6 = paddingLeft3;
                            if (f6 >= max2 && f6 <= min) {
                                lk9Var.j0(ai9Var, left, top);
                                lk9Var.k0();
                                return true;
                            }
                        }
                    }
                } else if (view instanceof ql9) {
                    ql9 ql9Var = (ql9) view;
                    if (ql9Var.x != null) {
                        int[] iArr = new int[4];
                        ql9Var.h(iArr);
                        if (left >= iArr[0] && left <= iArr[2] && top >= iArr[1] && top <= iArr[3]) {
                            lk9Var.j0(view, left, top);
                            lk9Var.k0();
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a2(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            TLRPC.TL_document tL_document = new TLRPC.TL_document();
            tL_document.id = 0L;
            tL_document.dc_id = 0;
            tL_document.size = file.length();
            String name = file.getName();
            int lastIndexOf = name.lastIndexOf(46);
            String mimeTypeFromExtension = (lastIndexOf < 0 || (i = lastIndexOf + 1) >= name.length()) ? null : MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substring(i).toLowerCase());
            if (TextUtils.isEmpty(mimeTypeFromExtension)) {
                mimeTypeFromExtension = "application/octet-stream";
            }
            tL_document.mime_type = mimeTypeFromExtension;
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = name;
            tL_document.attributes.add(tL_documentAttributeFilename);
            b2(tL_document, str);
        }
    }

    public final void a3(mk0 mk0Var, boolean z) {
        View F1 = F1(mk0Var);
        if (!(F1 instanceof xn9)) {
            b3(mk0Var, z);
            return;
        }
        mi9 mi9Var = ((xn9) F1).r;
        mi9Var.O();
        mi9Var.setSelection(z ? mi9Var.length() : 0);
    }

    public final void a4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A5;
        mi9 T4;
        int length5;
        int g5;
        int A6;
        boolean K3 = K3();
        lk9 lk9Var = this.v3;
        if (K3) {
            int i = lk9Var.p0;
            int i2 = lk9Var.q0;
            if (i2 != lk9Var.t0 || (T4 = T4(i, i2)) == null || (g5 = ck9.g(lk9Var.r0, lk9Var.u0, (length5 = T4.length()), 0)) >= (A6 = uv6.A(lk9Var.r0, lk9Var.u0, length5, 0))) {
                return;
            }
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            if (uo9.h(T4.getText(), g5, A6)) {
                uo9.n(T4.getText(), g5, A6);
                T4.f();
                j4(i, i2);
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                s4();
            }
            T4.V1 = g5;
            T4.W1 = A6;
            T4.C();
            return;
        }
        if (x3()) {
            int i3 = lk9Var.p0;
            mi9 H2 = H2(i3);
            if (H2 == null || (g4 = ck9.g(lk9Var.r0, lk9Var.u0, (length4 = H2.length()), 0)) >= (A5 = uv6.A(lk9Var.r0, lk9Var.u0, length4, 0))) {
                return;
            }
            kj9 kj9Var3 = this.R3;
            if (kj9Var3 != null) {
                kj9Var3.d();
            }
            if (uo9.h(H2.getText(), g4, A5)) {
                uo9.n(H2.getText(), g4, A5);
                H2.f();
                h4(i3);
                kj9 kj9Var4 = this.R3;
                if (kj9Var4 != null) {
                    kj9Var4.h();
                }
                s4();
            }
            H2.V1 = g4;
            H2.W1 = A5;
            H2.C();
            return;
        }
        if (v3()) {
            int i4 = lk9Var.p0;
            mi9 r2 = r2(i4);
            if (r2 == null || (g3 = ck9.g(lk9Var.r0, lk9Var.u0, (length3 = r2.length()), 0)) >= (A3 = uv6.A(lk9Var.r0, lk9Var.u0, length3, 0))) {
                return;
            }
            kj9 kj9Var5 = this.R3;
            if (kj9Var5 != null) {
                kj9Var5.d();
            }
            if (uo9.h(r2.getText(), g3, A3)) {
                uo9.n(r2.getText(), g3, A3);
                r2.f();
                g4(i4);
                kj9 kj9Var6 = this.R3;
                if (kj9Var6 != null) {
                    kj9Var6.h();
                }
                s4();
            }
            r2.V1 = g3;
            r2.W1 = A3;
            r2.C();
            return;
        }
        if (F3()) {
            int i5 = lk9Var.p0;
            mi9 n4 = n4(i5);
            if (n4 == null || (g2 = ck9.g(lk9Var.r0, lk9Var.u0, (length2 = n4.length()), 0)) >= (A2 = uv6.A(lk9Var.r0, lk9Var.u0, length2, 0))) {
                return;
            }
            kj9 kj9Var7 = this.R3;
            if (kj9Var7 != null) {
                kj9Var7.d();
            }
            if (uo9.h(n4.getText(), g2, A2)) {
                uo9.n(n4.getText(), g2, A2);
                n4.f();
                i4(i5);
                kj9 kj9Var8 = this.R3;
                if (kj9Var8 != null) {
                    kj9Var8.h();
                }
                s4();
            }
            n4.V1 = g2;
            n4.W1 = A2;
            n4.C();
            return;
        }
        so9 L4 = L4();
        if (L4 == null || (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = L4.getEditText().length()), 0)) >= (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
            return;
        }
        kj9 kj9Var9 = this.R3;
        if (kj9Var9 != null) {
            kj9Var9.d();
        }
        if (uo9.h(L4.getEditText().getText(), g, A)) {
            uo9.n(L4.getEditText().getText(), g, A);
            L4.getEditText().f();
            L4.w();
            kj9 kj9Var10 = this.R3;
            if (kj9Var10 != null) {
                kj9Var10.h();
            }
            s4();
        }
        mi9 editText = L4.getEditText();
        editText.V1 = g;
        editText.W1 = A;
        L4.getEditText().C();
    }

    public final void a5(mk0 mk0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        if (mk0Var == null) {
            mk0Var = d5();
        }
        mk0 mk0Var2 = mk0Var;
        if (mk0Var2 == null || pageBlock == null) {
            return;
        }
        ArrayList arrayList = this.t3;
        if (arrayList.indexOf(mk0Var2) < 0 || w3(mk0Var2) || mk0Var2.i) {
            return;
        }
        TL_iv.PageBlock pageBlock2 = mk0Var2.b;
        if (pageBlock != pageBlock2 && z3(pageBlock2) && z3(pageBlock)) {
            so9 t2 = t2(arrayList.indexOf(mk0Var2));
            so9.b(pageBlock, t2 != null ? t2.getEditText().getText() : so9.z(mk0Var2.b));
            TL_iv.RichText h = so9.h(mk0Var2.b);
            if (h != null && so9.h(pageBlock) != null) {
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                    ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                }
            }
        }
        X4(mk0Var2, pageBlock, i, i2, z, z2);
    }

    public final void b2(TLRPC.Document document, String str) {
        if (document != null) {
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            mk0 mk0Var = new mk0(pageblockdocument, 0, 0);
            t17 t17Var = new t17();
            mk0Var.g = t17Var;
            t17Var.d = true;
            long j = document.id;
            boolean z = j == 0 || document.dc_id == 0 || document.access_hash == 0;
            if (!z) {
                t17Var.h = document;
                t17Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            } else {
                if (TextUtils.isEmpty(str) || !dp1.t(str)) {
                    return;
                }
                t17 t17Var2 = mk0Var.g;
                t17Var2.h = document;
                t17Var2.e = str;
                t17Var2.a = (byte) 1;
                t17Var2.f = 0.0f;
            }
            t3(mk0Var);
            if (z) {
                t17 t17Var3 = mk0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                am9 am9Var = (am9) identityHashMap.remove(t17Var3);
                if (am9Var != null) {
                    am9Var.b();
                }
                am9 am9Var2 = new am9(this.n3, str, document, new ik9(this, t17Var3, mk0Var, str));
                identityHashMap.put(t17Var3, am9Var2);
                am9Var2.d();
            }
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void b3(mk0 mk0Var, boolean z) {
        View F1 = F1(mk0Var);
        if (!(F1 instanceof fo9)) {
            if (z && (F1 instanceof so9)) {
                so9 so9Var = (so9) F1;
                if (so9Var.l()) {
                    so9Var.f();
                    return;
                }
            }
            mi9 R3 = R3(F1);
            if (R3 == null) {
                c3(mk0Var);
                return;
            }
            R3.O();
            if (z) {
                R3.setSelection(R3.length());
                return;
            }
            return;
        }
        fo9 fo9Var = (fo9) F1;
        mi9 mi9Var = fo9Var.r;
        plb plbVar = fo9Var.G;
        if (plbVar != null) {
            if (!z) {
                mi9Var.O();
                mi9Var.setSelection(0);
            } else {
                if (plbVar.g.isEmpty()) {
                    return;
                }
                io9 m = fo9Var.w.m((TL_iv.pageTableCell) b00.g(1, fo9Var.G.g));
                if (m != null) {
                    mi9 mi9Var2 = m.a;
                    mi9Var2.O();
                    mi9Var2.setSelection(mi9Var2.length());
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b4(int i) {
        kj9 kj9Var;
        int i2;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        int i3;
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        kj9 kj9Var2;
        int i4;
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w()) {
            return;
        }
        boolean K3 = K3();
        vk9 vk9Var = this.p3;
        int i5 = 0;
        if (K3) {
            int i6 = lk9Var.p0;
            int i7 = lk9Var.q0;
            int i8 = lk9Var.t0;
            int i9 = lk9Var.r0;
            int i10 = lk9Var.u0;
            boolean J3 = J3(i, i6, i7, i9, i8, i10);
            int v2 = !J3 ? v2(i) : 0;
            kj9 kj9Var3 = this.R3;
            if (kj9Var3 != null) {
                kj9Var3.d();
            }
            this.Q3 = true;
            int i11 = i7;
            boolean z2 = false;
            while (i11 <= i8) {
                mi9 T4 = T4(i6, i11);
                if (T4 == null) {
                    i4 = i7;
                } else {
                    int length4 = T4.length();
                    int i12 = i11 == i7 ? i9 : 0;
                    int i13 = i11 == i8 ? i10 : length4;
                    if (i7 == i8) {
                        i12 = Math.min(i9, i10);
                        i13 = Math.max(i9, i10);
                    }
                    int i14 = i12;
                    i4 = i7;
                    int max = Math.max(0, Math.min(i14, length4));
                    int max2 = Math.max(0, Math.min(i13, length4));
                    if (max < max2) {
                        if (J3) {
                            T4.b(i, max, max2);
                        } else {
                            if (v2 != 0) {
                                T4.b(v2, max, max2);
                            }
                            T4.a(i, max, max2);
                        }
                        T4.f();
                        T4.requestLayout();
                        j4(i6, i11);
                        z2 = true;
                    }
                }
                i11++;
                i7 = i4;
            }
            this.Q3 = false;
            if (z2 && (kj9Var2 = this.R3) != null) {
                kj9Var2.h();
            }
            vk9Var.f();
            if (z2) {
                s4();
                return;
            }
            return;
        }
        if (x3()) {
            int i15 = lk9Var.p0;
            mi9 H2 = H2(i15);
            if (H2 == null || (g3 = ck9.g(lk9Var.r0, lk9Var.u0, (length3 = H2.length()), 0)) >= (A3 = uv6.A(lk9Var.r0, lk9Var.u0, length3, 0))) {
                return;
            }
            boolean z3 = (H2.c(g3, A3) & i) == 0;
            kj9 kj9Var4 = this.R3;
            if (kj9Var4 != null) {
                kj9Var4.d();
            }
            this.Q3 = true;
            if (z3) {
                int v22 = v2(i);
                if (v22 != 0) {
                    H2.b(v22, g3, A3);
                }
                H2.a(i, g3, A3);
            } else {
                H2.b(i, g3, A3);
            }
            this.Q3 = false;
            h4(i15);
            H2.f();
            H2.requestLayout();
            kj9 kj9Var5 = this.R3;
            if (kj9Var5 != null) {
                kj9Var5.h();
            }
            vk9Var.f();
            s4();
            return;
        }
        if (v3()) {
            int i16 = lk9Var.p0;
            mi9 r2 = r2(i16);
            if (r2 == null || (g2 = ck9.g(lk9Var.r0, lk9Var.u0, (length2 = r2.length()), 0)) >= (A2 = uv6.A(lk9Var.r0, lk9Var.u0, length2, 0))) {
                return;
            }
            boolean z4 = (r2.c(g2, A2) & i) == 0;
            int v23 = z4 ? v2(i) : 0;
            kj9 kj9Var6 = this.R3;
            if (kj9Var6 != null) {
                kj9Var6.d();
            }
            this.Q3 = true;
            if (z4) {
                if (v23 != 0) {
                    r2.b(v23, g2, A2);
                }
                r2.a(i, g2, A2);
            } else {
                r2.b(i, g2, A2);
            }
            r2.f();
            r2.requestLayout();
            g4(i16);
            this.Q3 = false;
            kj9 kj9Var7 = this.R3;
            if (kj9Var7 != null) {
                kj9Var7.h();
            }
            vk9Var.f();
            s4();
            return;
        }
        boolean F3 = F3();
        int i17 = lk9Var.p0;
        if (F3) {
            mi9 n4 = n4(i17);
            if (n4 == null || (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = n4.length()), 0)) >= (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                return;
            }
            boolean z5 = (n4.c(g, A) & i) == 0;
            int v24 = z5 ? v2(i) : 0;
            kj9 kj9Var8 = this.R3;
            if (kj9Var8 != null) {
                kj9Var8.d();
            }
            this.Q3 = true;
            if (z5) {
                if (v24 != 0) {
                    n4.b(v24, g, A);
                }
                n4.a(i, g, A);
            } else {
                n4.b(i, g, A);
            }
            n4.f();
            n4.requestLayout();
            i4(i17);
            this.Q3 = false;
            kj9 kj9Var9 = this.R3;
            if (kj9Var9 != null) {
                kj9Var9.h();
            }
            vk9Var.f();
            s4();
            return;
        }
        int i18 = lk9Var.s0;
        int i19 = lk9Var.r0;
        int i20 = lk9Var.u0;
        if (i17 < 0 || i18 < 0 || i18 < i17 || i18 >= this.x4.size()) {
            return;
        }
        int i21 = i;
        boolean I3 = I3(i21, i17, i19, i18, i20);
        boolean z6 = !I3;
        int v25 = !I3 ? v2(i21) : 0;
        kj9 kj9Var10 = this.R3;
        if (kj9Var10 != null) {
            kj9Var10.d();
        }
        this.Q3 = true;
        boolean z7 = false;
        int i22 = i17;
        while (i22 <= i18) {
            mk0 D4 = D4(i22);
            if (D4 != null) {
                TL_iv.PageBlock pageBlock = D4.b;
                if (z3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                    int g22 = g2(i22);
                    int i23 = i22 == i17 ? i19 : i5;
                    z = z7;
                    int i24 = i22 == i18 ? i20 : g22;
                    int max3 = Math.max(i5, Math.min(i23, g22));
                    int max4 = Math.max(i5, Math.min(i24, g22));
                    if (max3 >= max4) {
                        i2 = v25;
                        z7 = z;
                        i22++;
                        i21 = i;
                        v25 = i2;
                        i5 = 0;
                    } else {
                        so9 t2 = t2(i22);
                        if (t2 != null) {
                            hn4 styleDelegate = t2.getStyleDelegate();
                            if (I3) {
                                styleDelegate.b(i21, max3, max4);
                            } else {
                                if (v25 != 0) {
                                    styleDelegate.b(v25, max3, max4);
                                }
                                styleDelegate.a(i21, max3, max4);
                            }
                            t2.getEditText().f();
                            t2.getEditText().requestLayout();
                            t2.w();
                            i2 = v25;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(so9.z(D4.b));
                            if (I3 || v25 == 0) {
                                i2 = v25;
                                spannableStringBuilder = spannableStringBuilder2;
                                i3 = max3;
                            } else {
                                i2 = v25;
                                i3 = max3;
                                uo9.o(spannableStringBuilder2, i3, max4, i2, false, null);
                                spannableStringBuilder = spannableStringBuilder2;
                            }
                            uo9.o(spannableStringBuilder, i3, max4, i21, z6, null);
                            so9.b(D4.b, spannableStringBuilder);
                        }
                        z7 = true;
                        i22++;
                        i21 = i;
                        v25 = i2;
                        i5 = 0;
                    }
                }
            }
            i2 = v25;
            z = z7;
            z7 = z;
            i22++;
            i21 = i;
            v25 = i2;
            i5 = 0;
        }
        boolean z8 = z7;
        this.Q3 = i5;
        if (z8 && (kj9Var = this.R3) != null) {
            kj9Var.h();
        }
        vk9Var.f();
        if (z8) {
            s4();
        }
    }

    public final void b5(mk0 mk0Var, TL_iv.PageBlock pageBlock) {
        if (mk0Var == null) {
            mk0Var = d5();
        }
        mk0 mk0Var2 = mk0Var;
        if (mk0Var2 == null) {
            return;
        }
        a5(mk0Var2, pageBlock, mk0Var2.c, mk0Var2.d, mk0Var2.e, mk0Var2.f);
    }

    public final void c2(Uri uri) {
        if (uri != null) {
            mk0 mk0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            String str2 = str;
            boolean startsWith = str2 != null ? str2.startsWith(MediaStreamTrack.VIDEO_TRACK_KIND) : uri.toString().contains(MediaStreamTrack.VIDEO_TRACK_KIND);
            int i = this.z4;
            this.z4 = i - 1;
            Utilities.e.c(new n35(this, uri, startsWith, str2, i, mk0Var));
        }
    }

    public final void c3(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            ((so9) F1).A();
        } else if (F1 instanceof ai9) {
            ((ai9) F1).d.O();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c4(View view) {
        xk9 xk9Var;
        mi9 editText;
        mi9 mi9Var;
        wk9 wk9Var = null;
        if (j2()) {
            boolean K3 = K3();
            lk9 lk9Var = this.v3;
            if (K3) {
                int i = lk9Var.p0;
                int i2 = lk9Var.q0;
                if (i2 == lk9Var.t0) {
                    editText = T4(i, i2);
                    mi9Var = editText;
                    if (mi9Var != null) {
                        int length = mi9Var.length();
                        xk9Var = this;
                        wk9Var = new wk9(xk9Var, mi9Var, ck9.g(lk9Var.r0, lk9Var.u0, length, 0), uv6.A(lk9Var.r0, lk9Var.u0, length, 0), null);
                    }
                }
            } else {
                if (x3()) {
                    editText = H2(lk9Var.p0);
                } else if (v3()) {
                    editText = r2(lk9Var.p0);
                } else if (F3()) {
                    editText = n4(lk9Var.p0);
                } else {
                    so9 L4 = L4();
                    if (L4 != null) {
                        editText = L4.getEditText();
                    }
                }
                mi9Var = editText;
                if (mi9Var != null) {
                }
            }
            if (wk9Var == null) {
                xk9Var.n3(false);
                xk9Var.p3.K(wk9Var, view);
                return;
            }
            return;
        }
        xk9Var = this;
        if (wk9Var == null) {
        }
    }

    public final void c5(mk0 mk0Var, int i) {
        if (mk0Var == null) {
            mk0Var = d5();
        }
        mk0 mk0Var2 = mk0Var;
        if (mk0Var2 == null) {
            return;
        }
        if (i == 0) {
            a5(mk0Var2, mk0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, mk0Var2.c);
        int max2 = i == 2 ? Math.max(1, mk0Var2.d) : 0;
        boolean z = i == 3;
        TL_iv.PageBlock pageBlock = mk0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        a5(mk0Var2, pageBlock, max, max2, z, z && mk0Var2.f);
    }

    public final void d2(rp6 rp6Var) {
        xk9 xk9Var;
        String str = rp6Var.h;
        if (str == null) {
            str = rp6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            kj9Var.d();
        }
        boolean c = wl9.c(rp6Var);
        mk0 mk0Var = new mk0((rp6Var.b || c) ? new TL_iv.pageBlockVideo() : new TL_iv.pageBlockPhoto(), 0, 0);
        mk0Var.g = T3(rp6Var, str2);
        t3(mk0Var);
        t17 t17Var = mk0Var.g;
        if (c) {
            Q4(mk0Var, t17Var, rp6Var);
            xk9Var = this;
        } else {
            xk9Var = this;
            xk9Var.R4(mk0Var, t17Var, str2, rp6Var.b, rp6Var.F, rp6Var.G, rp6Var.E);
        }
        kj9 kj9Var2 = xk9Var.R3;
        if (kj9Var2 != null) {
            kj9Var2.h();
        }
        xk9Var.p3.onContentChanged();
    }

    public final void d3(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            so9 so9Var = (so9) F1;
            so9Var.A();
            mi9 editText = so9Var.getEditText();
            editText.setSelection(editText.length());
            return;
        }
        if (F1 instanceof ai9) {
            ai9 ai9Var = (ai9) F1;
            ai9Var.d.O();
            mi9 editText2 = ai9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void d4() {
        int length;
        int g;
        int A;
        int length2;
        int g2;
        int A2;
        int length3;
        int g3;
        int A3;
        int length4;
        int g4;
        int A5;
        mi9 T4;
        int length5;
        int g5;
        int A6;
        boolean K3 = K3();
        vk9 vk9Var = this.p3;
        lk9 lk9Var = this.v3;
        if (K3) {
            int i = lk9Var.p0;
            int i2 = lk9Var.q0;
            if (i2 != lk9Var.t0 || (T4 = T4(i, i2)) == null || (g5 = ck9.g(lk9Var.r0, lk9Var.u0, (length5 = T4.length()), 0)) >= (A6 = uv6.A(lk9Var.r0, lk9Var.u0, length5, 0))) {
                return;
            }
            boolean h = uo9.h(T4.getText(), g5, A6);
            kj9 kj9Var = this.R3;
            if (h) {
                if (kj9Var != null) {
                    kj9Var.d();
                }
                uo9.n(T4.getText(), g5, A6);
                T4.f();
                j4(i, i2);
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                vk9Var.f();
                s4();
                return;
            }
            if (kj9Var != null) {
                kj9Var.d();
            }
            if (uo9.g(T4.getText(), g5, A6)) {
                uo9.m(T4.getText(), g5, A6);
                T4.f();
                j4(i, i2);
                kj9 kj9Var3 = this.R3;
                if (kj9Var3 != null) {
                    kj9Var3.h();
                }
                s4();
            }
            T4.V1 = g5;
            T4.W1 = A6;
            n3(false);
            J4(T4);
            return;
        }
        if (x3()) {
            int i3 = lk9Var.p0;
            mi9 H2 = H2(i3);
            if (H2 == null || (g4 = ck9.g(lk9Var.r0, lk9Var.u0, (length4 = H2.length()), 0)) >= (A5 = uv6.A(lk9Var.r0, lk9Var.u0, length4, 0))) {
                return;
            }
            boolean h2 = uo9.h(H2.getText(), g4, A5);
            kj9 kj9Var4 = this.R3;
            if (h2) {
                if (kj9Var4 != null) {
                    kj9Var4.d();
                }
                uo9.n(H2.getText(), g4, A5);
                H2.f();
                h4(i3);
                kj9 kj9Var5 = this.R3;
                if (kj9Var5 != null) {
                    kj9Var5.h();
                }
                vk9Var.f();
                s4();
                return;
            }
            if (kj9Var4 != null) {
                kj9Var4.d();
            }
            if (uo9.g(H2.getText(), g4, A5)) {
                uo9.m(H2.getText(), g4, A5);
                H2.f();
                h4(i3);
                kj9 kj9Var6 = this.R3;
                if (kj9Var6 != null) {
                    kj9Var6.h();
                }
                s4();
            }
            H2.V1 = g4;
            H2.W1 = A5;
            n3(false);
            J4(H2);
            return;
        }
        if (v3()) {
            int i4 = lk9Var.p0;
            mi9 r2 = r2(i4);
            if (r2 == null || (g3 = ck9.g(lk9Var.r0, lk9Var.u0, (length3 = r2.length()), 0)) >= (A3 = uv6.A(lk9Var.r0, lk9Var.u0, length3, 0))) {
                return;
            }
            boolean h3 = uo9.h(r2.getText(), g3, A3);
            kj9 kj9Var7 = this.R3;
            if (h3) {
                if (kj9Var7 != null) {
                    kj9Var7.d();
                }
                uo9.n(r2.getText(), g3, A3);
                r2.f();
                g4(i4);
                kj9 kj9Var8 = this.R3;
                if (kj9Var8 != null) {
                    kj9Var8.h();
                }
                vk9Var.f();
                s4();
                return;
            }
            if (kj9Var7 != null) {
                kj9Var7.d();
            }
            if (uo9.g(r2.getText(), g3, A3)) {
                uo9.m(r2.getText(), g3, A3);
                r2.f();
                g4(i4);
                kj9 kj9Var9 = this.R3;
                if (kj9Var9 != null) {
                    kj9Var9.h();
                }
                s4();
            }
            r2.V1 = g3;
            r2.W1 = A3;
            n3(false);
            J4(r2);
            return;
        }
        if (F3()) {
            int i5 = lk9Var.p0;
            mi9 n4 = n4(i5);
            if (n4 == null || (g2 = ck9.g(lk9Var.r0, lk9Var.u0, (length2 = n4.length()), 0)) >= (A2 = uv6.A(lk9Var.r0, lk9Var.u0, length2, 0))) {
                return;
            }
            boolean h4 = uo9.h(n4.getText(), g2, A2);
            kj9 kj9Var10 = this.R3;
            if (h4) {
                if (kj9Var10 != null) {
                    kj9Var10.d();
                }
                uo9.n(n4.getText(), g2, A2);
                n4.f();
                i4(i5);
                kj9 kj9Var11 = this.R3;
                if (kj9Var11 != null) {
                    kj9Var11.h();
                }
                vk9Var.f();
                s4();
                return;
            }
            if (kj9Var10 != null) {
                kj9Var10.d();
            }
            if (uo9.g(n4.getText(), g2, A2)) {
                uo9.m(n4.getText(), g2, A2);
                n4.f();
                i4(i5);
                kj9 kj9Var12 = this.R3;
                if (kj9Var12 != null) {
                    kj9Var12.h();
                }
                s4();
            }
            n4.V1 = g2;
            n4.W1 = A2;
            n3(false);
            J4(n4);
            return;
        }
        so9 L4 = L4();
        if (L4 == null || (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = L4.getEditText().length()), 0)) >= (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
            return;
        }
        boolean h5 = uo9.h(L4.getEditText().getText(), g, A);
        kj9 kj9Var13 = this.R3;
        if (h5) {
            if (kj9Var13 != null) {
                kj9Var13.d();
            }
            uo9.n(L4.getEditText().getText(), g, A);
            L4.getEditText().f();
            L4.w();
            kj9 kj9Var14 = this.R3;
            if (kj9Var14 != null) {
                kj9Var14.h();
            }
            vk9Var.f();
            s4();
            return;
        }
        if (kj9Var13 != null) {
            kj9Var13.d();
        }
        if (uo9.g(L4.getEditText().getText(), g, A)) {
            uo9.m(L4.getEditText().getText(), g, A);
            L4.getEditText().f();
            L4.w();
            kj9 kj9Var15 = this.R3;
            if (kj9Var15 != null) {
                kj9Var15.h();
            }
            s4();
        }
        mi9 editText = L4.getEditText();
        editText.V1 = g;
        editText.W1 = A;
        n3(false);
        J4(L4.getEditText());
    }

    public final mk0 d5() {
        lk9 lk9Var;
        int i;
        mk0 P2 = P2();
        return (P2 == null && (lk9Var = this.v3) != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0) ? D4(i) : P2;
    }

    @Override // hcc, l99, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        mk0 mk0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        mk0 mk0Var2;
        mk0 mk0Var3;
        float f;
        mk0 mk0Var4;
        boolean z;
        int childCount = getChildCount();
        if (childCount != 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                arrayList = this.x4;
                if (i4 >= childCount) {
                    break;
                }
                int S = RecyclerView.S(getChildAt(i4));
                mk0 mk0Var5 = (S < 0 || S >= arrayList.size()) ? null : (mk0) arrayList.get(S);
                if (mk0Var5 != null) {
                    ArrayList arrayList3 = mk0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    id9 id9Var = new id9(this);
                    this.y4 = id9Var;
                    id9Var.a(null, null, null, this.o3, 1);
                    l0f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    mk0 mk0Var6 = null;
                    mk0 mk0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            mk0Var = (S2 < 0 || S2 >= arrayList.size()) ? null : (mk0) arrayList.get(S2);
                            if (mk0Var != null) {
                                ArrayList arrayList4 = mk0Var.k;
                                if (i6 < arrayList4.size()) {
                                    l = (Long) arrayList4.get(i6);
                                    i = childCount;
                                    view = childAt;
                                }
                            }
                            i = childCount;
                            view = childAt;
                            l = null;
                        } else {
                            i = childCount;
                            l = null;
                            mk0Var = null;
                            view = null;
                        }
                        if (!z2 || (l != null && l.longValue() == j)) {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            mk0Var2 = mk0Var6;
                            mk0Var3 = mk0Var7;
                            f = f3;
                        } else {
                            int o4 = o4(i6, mk0Var6, true);
                            l2 = l;
                            int o42 = o4(i6, mk0Var7, false);
                            if (f4 - f2 <= gl.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = gl.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = gl.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = uv6.x(16.0f, getWidth(), M);
                                if (x - M2 > gl.M(8.0f)) {
                                    float floor = (float) Math.floor(kha.U0 / 3.0f);
                                    RectF rectF = gl.P;
                                    rectF.set(M2, o4 + f2, x, f4 - o42);
                                    mk0Var2 = mk0Var6;
                                    mk0Var3 = mk0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            mk0Var2 = mk0Var6;
                            mk0Var3 = mk0Var7;
                            f = f3;
                            z2 = false;
                        }
                        if (view == null || l2 == null) {
                            mk0Var7 = mk0Var3;
                            f3 = f;
                            mk0Var4 = mk0Var2;
                        } else {
                            if (z2) {
                                mk0Var4 = mk0Var2;
                                z = z2;
                            } else {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                mk0Var4 = mk0Var;
                                z = true;
                                f = 1.0f;
                            }
                            if (mk0Var == null || mk0Var != this.a4) {
                                float y = view.getY();
                                float height = view.getHeight() + y;
                                if (y < f2) {
                                    f2 = y;
                                }
                                if (height > f4) {
                                    f4 = height;
                                }
                                f3 = Math.min(f, view.getAlpha());
                                z2 = z;
                            } else {
                                z2 = z;
                                f3 = f;
                            }
                            mk0Var7 = mk0Var;
                        }
                        i7++;
                        mk0Var6 = mk0Var4;
                        childCount = i;
                        i6 = i2;
                        i5 = i3;
                        arrayList = arrayList2;
                    }
                    i6++;
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    public final void e2(fo9 fo9Var) {
        fo9 fo9Var2 = this.q4;
        if (fo9Var2 != null && fo9Var2 != fo9Var) {
            LinkedHashSet linkedHashSet = fo9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                fo9Var2.w.invalidate();
                fo9Var2.v();
            }
        }
        this.q4 = fo9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        fo9Var.setCellSelectionListener(this.u4);
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w()) {
            lk9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void e3(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof so9) {
            so9 so9Var = (so9) F1;
            so9Var.A();
            so9Var.getEditText().setSelection(0);
        } else if (F1 instanceof ai9) {
            ai9 ai9Var = (ai9) F1;
            ai9Var.d.O();
            ai9Var.getEditText().setSelection(0);
        }
    }

    public final void e4() {
        mi9 editText;
        Runnable nj9Var;
        int length;
        final int g;
        final int A;
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w()) {
            return;
        }
        byte b = 1;
        byte b2 = 0;
        if (K3()) {
            int i = lk9Var.p0;
            int i2 = lk9Var.q0;
            if (i2 != lk9Var.t0) {
                return;
            }
            editText = T4(i, i2);
            nj9Var = new uj9(this, i, i2, (byte) 1);
        } else if (x3()) {
            int i3 = lk9Var.p0;
            editText = H2(i3);
            nj9Var = new mj9(this, i3, b2);
        } else if (v3()) {
            int i4 = lk9Var.p0;
            editText = r2(i4);
            nj9Var = new mj9(this, i4, b);
        } else if (F3()) {
            int i5 = lk9Var.p0;
            editText = n4(i5);
            nj9Var = new mj9(this, i5, (byte) 2);
        } else {
            so9 L4 = L4();
            if (L4 == null) {
                return;
            }
            editText = L4.getEditText();
            nj9Var = new nj9(L4, b2);
        }
        final mi9 mi9Var = editText;
        final Runnable runnable = nj9Var;
        if (mi9Var == null || (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = mi9Var.length()), 0)) > (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
            return;
        }
        Editable text = mi9Var.getText();
        int i6 = sm6.h;
        String str = null;
        if (text != null) {
            sm6[] sm6VarArr = (sm6[]) text.getSpans(g, A, sm6.class);
            if (sm6VarArr.length > 0) {
                str = sm6VarArr[0].a;
            }
        }
        if (str == null) {
            str = mi9Var.getText().subSequence(g, A).toString();
        }
        final float M = gl.M(kha.S0 + 4);
        int i7 = pqb.G6;
        kqb kqbVar = this.o3;
        final int v0 = pqb.v0(i7, kqbVar);
        b82.W(getContext(), str, new gfc() { // from class: zj9
            @Override // gfc
            public final void a(Object obj) {
                sm6 a;
                String str2 = (String) obj;
                xk9 xk9Var = xk9.this;
                xk9Var.getClass();
                if (TextUtils.isEmpty(str2) || (a = sm6.a(str2, v0, M)) == null) {
                    return;
                }
                kj9 kj9Var = xk9Var.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                lk9 lk9Var2 = xk9Var.v3;
                if (lk9Var2 != null) {
                    lk9Var2.e(false);
                }
                mi9 mi9Var2 = mi9Var;
                mi9Var2.setLocked(false);
                SpannableString spannableString = new SpannableString(" ");
                spannableString.setSpan(a, 0, 1, 33);
                Editable text2 = mi9Var2.getText();
                int max = Math.max(0, Math.min(g, text2.length()));
                text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                runnable.run();
                kj9 kj9Var2 = xk9Var.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
                xk9Var.p3.onContentChanged();
                int min = Math.min(max + 1, mi9Var2.length());
                mi9Var2.O();
                xk9Var.post(new yj9(mi9Var2, min, (byte) 3));
            }
        }, kqbVar);
    }

    public final void e5(float f, float f2) {
        TL_iv.pageTableCell o;
        fo9 fo9Var = this.q4;
        if (!this.J3 || fo9Var == null || this.F3 != fo9Var || (o = fo9Var.o((int) ((f - fo9Var.getLeft()) - getLeft()), (int) ((f2 - fo9Var.getTop()) - getTop()))) == null || o == this.M3) {
            return;
        }
        this.M3 = o;
        fo9Var.y(this.L3, o);
    }

    public final ok9 f2() {
        int i;
        int i2;
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w() || F3()) {
            return null;
        }
        mk0 D4 = D4(lk9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(D4);
        int indexOf2 = arrayList.indexOf(D4(lk9Var.s0));
        if (indexOf < 0 || indexOf2 < 0) {
            return null;
        }
        if (indexOf > indexOf2) {
            i2 = indexOf;
            i = indexOf2;
        } else {
            i = indexOf;
            i2 = indexOf2;
        }
        for (int i3 = i; i3 <= i2; i3++) {
            mk0 mk0Var = (mk0) arrayList.get(i3);
            if (mk0Var.i || w3(mk0Var)) {
                return null;
            }
        }
        return new ok9(this, i, i2, lk9Var.r0, lk9Var.u0);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f4() {
        ClipData primaryClip;
        String str;
        boolean isEmpty;
        xk9 xk9Var;
        HashMap hashMap;
        ArrayList A42;
        CharSequence coerceToText;
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        if (clipboardManager == null || !clipboardManager.hasPrimaryClip() || (primaryClip = clipboardManager.getPrimaryClip()) == null || primaryClip.getItemCount() == 0) {
            return;
        }
        ClipData.Item itemAt = primaryClip.getItemAt(0);
        if (primaryClip.getDescription() != null && primaryClip.getDescription().hasMimeType("text/html")) {
            try {
                str = itemAt.getHtmlText();
            } catch (Exception unused) {
            }
            isEmpty = TextUtils.isEmpty(str);
            lk9 lk9Var = this.v3;
            if (!isEmpty) {
                try {
                    hashMap = new HashMap();
                    A42 = A4(el9.z(str, hashMap));
                } catch (Exception e) {
                    e = e;
                    xk9Var = this;
                }
                if (!A42.isEmpty()) {
                    ArrayList arrayList = this.t3;
                    xk9Var = this;
                    try {
                        if (xk9Var.O4(arrayList.indexOf(D4(lk9Var.p0)), arrayList.indexOf(D4(lk9Var.s0)), lk9Var.r0, lk9Var.u0, A42)) {
                            if (hashMap.isEmpty()) {
                                return;
                            }
                            xk9Var.u3.putAll(hashMap);
                            return;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        yc4.g(e, true);
                        coerceToText = itemAt.coerceToText(xk9Var.getContext());
                        if (coerceToText == null) {
                        }
                        xk9Var.V1(lk9Var.p0, lk9Var.r0, lk9Var.s0, lk9Var.u0, coerceToText.toString().split("\n", -1));
                    }
                    coerceToText = itemAt.coerceToText(xk9Var.getContext());
                    if (coerceToText == null) {
                        coerceToText = "";
                    }
                    xk9Var.V1(lk9Var.p0, lk9Var.r0, lk9Var.s0, lk9Var.u0, coerceToText.toString().split("\n", -1));
                }
            }
            xk9Var = this;
            coerceToText = itemAt.coerceToText(xk9Var.getContext());
            if (coerceToText == null) {
            }
            xk9Var.V1(lk9Var.p0, lk9Var.r0, lk9Var.s0, lk9Var.u0, coerceToText.toString().split("\n", -1));
        }
        str = null;
        isEmpty = TextUtils.isEmpty(str);
        lk9 lk9Var2 = this.v3;
        if (!isEmpty) {
        }
        xk9Var = this;
        coerceToText = itemAt.coerceToText(xk9Var.getContext());
        if (coerceToText == null) {
        }
        xk9Var.V1(lk9Var2.p0, lk9Var2.r0, lk9Var2.s0, lk9Var2.u0, coerceToText.toString().split("\n", -1));
    }

    public final void f5() {
        so9 so9Var;
        mk0 mk0Var;
        po9 po9Var;
        w99 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        byte b = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof so9) && (mk0Var = (so9Var = (so9) childAt).y) != null && (po9Var = so9Var.E) != null) {
                so9Var.d(mk0Var, po9Var, so9Var.F);
            }
        }
        post(new sj9(this, itemAnimator, b));
    }

    public final int g2(int i) {
        mi9 H2 = H2(i);
        if (H2 != null) {
            return H2.length();
        }
        so9 t2 = t2(i);
        if (t2 != null) {
            return t2.getEditText().length();
        }
        mk0 D4 = D4(i);
        if (D4 == null) {
            return 0;
        }
        return so9.y(D4.b).length();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r8 == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r0.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0555, code lost:
    
        if (r0 == false) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003a, code lost:
    
        if (r7 == 53) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0684, code lost:
    
        if (r3 < (r0 - 1)) goto L574;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0778, code lost:
    
        if (r0.getLineForOffset(r6.getEditText().getSelectionEnd()) >= (r0.getLineCount() - 1)) goto L515;
     */
    /* JADX WARN: Code restructure failed: missing block: B:472:0x02af, code lost:
    
        if (r3 < r0.size()) goto L248;
     */
    /* JADX WARN: Code restructure failed: missing block: B:568:0x046e, code lost:
    
        if (r3 < r0.size()) goto L352;
     */
    /* JADX WARN: Code restructure failed: missing block: B:613:0x050e, code lost:
    
        if (r2 < r0.size()) goto L351;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:611:0x0504. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:124:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0167 A[LOOP:0: B:129:0x0161->B:131:0x0167, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0561 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05ac A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05c4  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x088b  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x05db A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:417:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x08bd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:427:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x08f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:517:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:621:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g3(KeyEvent keyEvent) {
        int i;
        boolean z;
        byte b;
        ArrayList arrayList;
        View findFocus;
        fo9 T2;
        int i2;
        fo9 fo9Var;
        xn9 xn9Var;
        mk0 mk0Var;
        int indexOf;
        boolean z2;
        int i3;
        mi9 R3;
        Layout layout;
        Layout layout2;
        final byte b2;
        int i4;
        so9 so9Var;
        mk0 U3;
        int i5;
        boolean z3;
        int i6;
        int m4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        Layout layout3;
        int i14;
        int length;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        mk0 P2;
        int indexOf2;
        boolean z4;
        int i21;
        int i22;
        int unicodeChar;
        int i23;
        boolean z5;
        kj9 kj9Var;
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        boolean isShiftPressed = keyEvent.isShiftPressed();
        boolean isCtrlPressed = keyEvent.isCtrlPressed();
        boolean isAltPressed = keyEvent.isAltPressed();
        lk9 lk9Var = this.v3;
        boolean w = lk9Var.w();
        if (isCtrlPressed && !isAltPressed && (kj9Var = this.R3) != null) {
            if (keyCode == 54) {
                if (!isShiftPressed) {
                    kj9Var.k();
                    return true;
                }
            }
        }
        if (isCtrlPressed && !isAltPressed) {
            if (isShiftPressed) {
                if (keyCode != 41) {
                    if (keyCode != 44) {
                        if (keyCode == 47 || keyCode == 52) {
                            z5 = false;
                            i23 = 8;
                            if (z5) {
                            }
                        }
                        i23 = 0;
                        z5 = false;
                        if (z5) {
                        }
                    } else {
                        i23 = 256;
                        z5 = false;
                        if (z5) {
                        }
                    }
                }
                z5 = false;
                i23 = 4;
                if (z5) {
                }
            } else {
                if (keyCode != 30) {
                    if (keyCode != 33) {
                        if (keyCode == 37) {
                            z5 = false;
                            i23 = 2;
                        } else if (keyCode != 39) {
                            if (keyCode == 49) {
                                i23 = 16;
                                z5 = false;
                            }
                            i23 = 0;
                            z5 = false;
                        } else {
                            i23 = 0;
                            z5 = true;
                        }
                    }
                    z5 = false;
                    i23 = 4;
                } else {
                    z5 = false;
                    i23 = 1;
                }
                if (z5) {
                    d4();
                    return true;
                }
                if (i23 != 0) {
                    b4(i23);
                    return true;
                }
            }
        }
        if (keyCode == 111 && w) {
            lk9Var.e(false);
            return true;
        }
        if (w) {
            if (isCtrlPressed && !isShiftPressed && keyCode == 31) {
                CharSequence q = lk9Var.q();
                if (q == null || q.length() == 0) {
                    return true;
                }
                i5(q);
                return true;
            }
            if (isCtrlPressed && !isShiftPressed && keyCode == 52) {
                CharSequence q2 = lk9Var.q();
                if (q2 != null && q2.length() > 0) {
                    i5(q2);
                }
                D2();
                return true;
            }
            if (isCtrlPressed && keyCode == 50) {
                f4();
                return true;
            }
            if (keyCode == 67 || keyCode == 112) {
                D2();
                return true;
            }
            if (keyCode == 66) {
                x4("\n");
                return true;
            }
            if (!isCtrlPressed && !isAltPressed && (unicodeChar = keyEvent.getUnicodeChar(keyEvent.getMetaState())) >= 32) {
                x4(String.valueOf((char) unicodeChar));
                return true;
            }
        }
        ArrayList arrayList2 = this.t3;
        if (!w && isShiftPressed && u3(keyCode) && (P2 = P2()) != null && (indexOf2 = arrayList2.indexOf(P2)) >= 0) {
            View F1 = F1(P2);
            if (F1 instanceof so9) {
                so9 so9Var2 = (so9) F1;
                mi9 editText = so9Var2.getEditText();
                if (editText.getLayout() != null) {
                    int selectionEnd = editText.getSelectionEnd();
                    int length2 = editText.length();
                    switch (keyCode) {
                        case 19:
                        case 21:
                            if (selectionEnd <= 0) {
                                z4 = false;
                                i21 = !z4 ? indexOf2 + 1 : indexOf2 - 1;
                                if (i21 >= 0 && i21 < arrayList2.size()) {
                                    mk0 mk0Var2 = (mk0) arrayList2.get(i21);
                                    i = 1;
                                    for (i22 = 0; i22 < arrayList2.size(); i22++) {
                                        lk9Var.W(i22, so9.y(((mk0) arrayList2.get(i22)).b));
                                    }
                                    if (length2 != 0) {
                                        int max = Math.max(0, Math.min(editText.getSelectionStart(), length2));
                                        if (z4) {
                                            if (max >= length2) {
                                                length2--;
                                            }
                                            if (lk9Var.i0(so9Var2, 0, max, length2)) {
                                                KeyEvent.Callback F12 = F1(mk0Var2);
                                                if (F12 instanceof pob) {
                                                    lk9Var.a0(0, 0, (pob) F12);
                                                    break;
                                                } else {
                                                    y0(i21);
                                                    post(new rj9(this, mk0Var2, (byte) 13));
                                                    break;
                                                }
                                            }
                                        } else if (lk9Var.i0(so9Var2, 0, max, max > 0 ? 0 : 1)) {
                                            KeyEvent.Callback F13 = F1(mk0Var2);
                                            if (F13 instanceof pob) {
                                                lk9Var.a0(0, F13 instanceof so9 ? ((so9) F13).getEditText().length() : 0, (pob) F13);
                                                break;
                                            } else {
                                                y0(i21);
                                                post(new rj9(this, mk0Var2, (byte) 14));
                                                break;
                                            }
                                        }
                                    }
                                    if (!w && isShiftPressed && u3(keyCode)) {
                                        int i24 = (isCtrlPressed || isAltPressed) ? i : 0;
                                        int i25 = lk9Var.B0;
                                        int i26 = lk9Var.D0;
                                        int i27 = lk9Var.C0;
                                        int i28 = lk9Var.p0;
                                        int i29 = lk9Var.q0;
                                        int i30 = lk9Var.r0;
                                        int i31 = lk9Var.s0;
                                        int i32 = lk9Var.t0;
                                        int i33 = lk9Var.u0;
                                        if (i25 == i28 && i26 == i29 && i27 == i30) {
                                            i28 = i31;
                                            i29 = i32;
                                        } else {
                                            i33 = i30;
                                        }
                                        View F4 = F4(i28);
                                        if (F4 != null) {
                                            if (F4 instanceof fo9) {
                                                fo9 fo9Var2 = (fo9) F4;
                                                plb model = fo9Var2.getModel();
                                                if (model != null) {
                                                    ArrayList arrayList3 = model.g;
                                                    if (!arrayList3.isEmpty()) {
                                                        int size = arrayList3.size() + 1;
                                                        int i34 = (i29 < 0 || i29 >= size) ? 0 : i29;
                                                        mi9 n = fo9Var2.n(i34);
                                                        if (n != null) {
                                                            Layout layout4 = n.getLayout();
                                                            i13 = i24;
                                                            layout3 = layout4;
                                                        } else {
                                                            i13 = i24;
                                                            layout3 = null;
                                                        }
                                                        if (layout3 != null) {
                                                            CharSequence text = layout3.getText();
                                                            z = isCtrlPressed;
                                                            int length3 = text.length();
                                                            switch (keyCode) {
                                                                case 19:
                                                                    int lineForOffset = layout3.getLineForOffset(i33) - i;
                                                                    if (lineForOffset >= 0) {
                                                                        i16 = layout3.getOffsetForHorizontal(lineForOffset, layout3.getPrimaryHorizontal(i33));
                                                                    } else if (i34 == 0) {
                                                                        i17 = i28 - 1;
                                                                        if (i17 >= 0) {
                                                                            i16 = m4(i17);
                                                                            i29 = 0;
                                                                            break;
                                                                        }
                                                                        i17 = i28;
                                                                        i16 = 0;
                                                                        break;
                                                                    } else {
                                                                        int i35 = i34 - 1;
                                                                        if (i35 >= 0 && i35 < arrayList3.size()) {
                                                                            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) arrayList3.get(i35);
                                                                            int b3 = model.b(pagetablecell);
                                                                            int a = model.a(pagetablecell);
                                                                            int i36 = b3 - 1;
                                                                            if (i36 >= 0) {
                                                                                i14 = arrayList3.indexOf(model.d[i36][Math.min(a, model.c - 1)]);
                                                                                if (i14 < 0) {
                                                                                    i15 = i14 + 1;
                                                                                    mi9 n2 = fo9Var2.n(i15);
                                                                                    Layout layout5 = n2 != null ? n2.getLayout() : null;
                                                                                    length = layout5 != null ? layout5.getText().length() : 0;
                                                                                } else {
                                                                                    length = fo9Var2.getTitleEditText().length();
                                                                                    i15 = 0;
                                                                                }
                                                                                i29 = i15;
                                                                                i16 = length;
                                                                            }
                                                                        }
                                                                        i14 = -1;
                                                                        if (i14 < 0) {
                                                                        }
                                                                        i29 = i15;
                                                                        i16 = length;
                                                                    }
                                                                    i17 = i28;
                                                                    break;
                                                                case 20:
                                                                    int lineForOffset2 = layout3.getLineForOffset(i33) + 1;
                                                                    int i37 = length3;
                                                                    if (lineForOffset2 < layout3.getLineCount()) {
                                                                        i16 = layout3.getOffsetForHorizontal(lineForOffset2, layout3.getPrimaryHorizontal(i33));
                                                                        i17 = i28;
                                                                        break;
                                                                    } else {
                                                                        if (i34 == 0) {
                                                                            if (size > i) {
                                                                                i17 = i28;
                                                                                i16 = 0;
                                                                                i29 = 1;
                                                                                break;
                                                                            } else {
                                                                                i17 = i28 + 1;
                                                                                if (i17 >= arrayList2.size()) {
                                                                                    i17 = i28;
                                                                                }
                                                                                i16 = 0;
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            int i38 = i34 - 1;
                                                                            if (i38 < 0 || i38 >= arrayList3.size()) {
                                                                                i18 = 1;
                                                                            } else {
                                                                                TL_iv.pageTableCell pagetablecell2 = (TL_iv.pageTableCell) arrayList3.get(i38);
                                                                                int b4 = model.b(pagetablecell2);
                                                                                int a2 = model.a(pagetablecell2);
                                                                                i18 = 1;
                                                                                int max2 = Math.max(1, plb.o(pagetablecell2)) + b4;
                                                                                if (max2 < model.b) {
                                                                                    i19 = arrayList3.indexOf(model.d[max2][Math.min(a2, model.c - 1)]);
                                                                                    if (i19 < 0) {
                                                                                        i20 = i19 + i18;
                                                                                        i17 = i28;
                                                                                    } else {
                                                                                        int i39 = i28 + 1;
                                                                                        if (i39 < arrayList2.size()) {
                                                                                            i17 = i39;
                                                                                            i20 = 0;
                                                                                        } else {
                                                                                            i17 = i28;
                                                                                            i20 = i29;
                                                                                            i29 = i20;
                                                                                        }
                                                                                    }
                                                                                    i37 = 0;
                                                                                    i29 = i20;
                                                                                }
                                                                            }
                                                                            i19 = -1;
                                                                            if (i19 < 0) {
                                                                            }
                                                                            i37 = 0;
                                                                            i29 = i20;
                                                                        }
                                                                        i16 = i37;
                                                                        break;
                                                                    }
                                                                    break;
                                                                case 21:
                                                                    if (i13 != 0) {
                                                                        BreakIterator wordInstance = BreakIterator.getWordInstance();
                                                                        wordInstance.setText(text.toString());
                                                                        int preceding = wordInstance.preceding(Math.max(0, Math.min(i33, text.length())));
                                                                        i16 = preceding == -1 ? 0 : preceding;
                                                                    } else {
                                                                        i16 = Math.max(0, i33 - 1);
                                                                    }
                                                                    if (i16 == i33 && i33 <= 0) {
                                                                        int i40 = i34 - 1;
                                                                        if (i40 < 0) {
                                                                            i17 = i28 - 1;
                                                                            if (i17 >= 0) {
                                                                                i16 = m4(i17);
                                                                                i29 = 0;
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            mi9 n3 = fo9Var2.n(i40);
                                                                            Layout layout6 = n3 != null ? n3.getLayout() : null;
                                                                            i16 = layout6 != null ? layout6.getText().length() : 0;
                                                                            i29 = i40;
                                                                        }
                                                                    }
                                                                    i17 = i28;
                                                                    break;
                                                                case 22:
                                                                    if (i13 != 0) {
                                                                        BreakIterator wordInstance2 = BreakIterator.getWordInstance();
                                                                        wordInstance2.setText(text.toString());
                                                                        i16 = wordInstance2.following(Math.min(i33, text.length()));
                                                                        if (i16 == -1) {
                                                                            i16 = text.length();
                                                                        }
                                                                    } else {
                                                                        i16 = Math.min(length3, i33 + 1);
                                                                    }
                                                                    if (i16 == i33 && i33 >= length3) {
                                                                        int i41 = i34 + 1;
                                                                        if (i41 < size) {
                                                                            i29 = i41;
                                                                            i17 = i28;
                                                                            i16 = 0;
                                                                            break;
                                                                        } else {
                                                                            i17 = i28 + 1;
                                                                            break;
                                                                        }
                                                                    }
                                                                    i17 = i28;
                                                                    break;
                                                                default:
                                                                    i16 = i33;
                                                                    i17 = i28;
                                                                    break;
                                                            }
                                                            i10 = i16;
                                                            i11 = i17;
                                                            i12 = i29;
                                                            i29 = i34;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i42 = i24;
                                                z = isCtrlPressed;
                                                if (F4 instanceof so9) {
                                                    Layout layout7 = ((so9) F4).getEditText().getLayout();
                                                    if (layout7 != null) {
                                                        CharSequence text2 = layout7.getText();
                                                        int length4 = text2.length();
                                                        switch (keyCode) {
                                                            case 19:
                                                                int lineForOffset3 = layout7.getLineForOffset(i33) - 1;
                                                                if (lineForOffset3 >= 0) {
                                                                    i8 = layout7.getOffsetForHorizontal(lineForOffset3, layout7.getPrimaryHorizontal(i33));
                                                                    i9 = i28;
                                                                    break;
                                                                } else {
                                                                    i6 = i28 - 1;
                                                                    if (i6 >= 0) {
                                                                        m4 = m4(i6);
                                                                        int i43 = m4;
                                                                        i9 = i6;
                                                                        i8 = i43;
                                                                        break;
                                                                    } else {
                                                                        i9 = i28;
                                                                        i8 = 0;
                                                                        break;
                                                                    }
                                                                }
                                                            case 20:
                                                                int lineForOffset4 = layout7.getLineForOffset(i33) + 1;
                                                                if (lineForOffset4 >= layout7.getLineCount()) {
                                                                    i7 = i28 + 1;
                                                                    if (i7 >= arrayList2.size()) {
                                                                        i8 = length4;
                                                                    }
                                                                    i9 = i7;
                                                                    i8 = 0;
                                                                    break;
                                                                } else {
                                                                    i8 = layout7.getOffsetForHorizontal(lineForOffset4, layout7.getPrimaryHorizontal(i33));
                                                                }
                                                                i9 = i28;
                                                                break;
                                                            case 21:
                                                                if (i42 != 0) {
                                                                    BreakIterator wordInstance3 = BreakIterator.getWordInstance();
                                                                    wordInstance3.setText(text2.toString());
                                                                    int preceding2 = wordInstance3.preceding(Math.max(0, Math.min(i33, text2.length())));
                                                                    i8 = preceding2 == -1 ? 0 : preceding2;
                                                                } else {
                                                                    i8 = Math.max(0, i33 - 1);
                                                                }
                                                                if (i8 == i33 && i33 <= 0 && i28 - 1 >= 0) {
                                                                    i8 = m4(i9);
                                                                    break;
                                                                }
                                                                i9 = i28;
                                                                break;
                                                            case 22:
                                                                if (i42 != 0) {
                                                                    BreakIterator wordInstance4 = BreakIterator.getWordInstance();
                                                                    wordInstance4.setText(text2.toString());
                                                                    i8 = wordInstance4.following(Math.min(i33, text2.length()));
                                                                    if (i8 == -1) {
                                                                        i8 = text2.length();
                                                                    }
                                                                } else {
                                                                    i8 = Math.min(length4, i33 + 1);
                                                                }
                                                                if (i8 == i33) {
                                                                    if (i33 >= length4) {
                                                                        i9 = i28 + 1;
                                                                        break;
                                                                    }
                                                                }
                                                                i9 = i28;
                                                                break;
                                                            default:
                                                                i8 = i33;
                                                                i9 = i28;
                                                                break;
                                                        }
                                                        i10 = i8;
                                                        i11 = i9;
                                                        i12 = i29;
                                                    }
                                                    arrayList = arrayList2;
                                                    z3 = false;
                                                    b = 4;
                                                    break;
                                                } else {
                                                    if ((F4 instanceof ei9) || (F4 instanceof ul9) || (F4 instanceof ih9) || (F4 instanceof ol9) || (F4 instanceof ql9)) {
                                                        switch (keyCode) {
                                                            case 19:
                                                            case 21:
                                                                i6 = i28 - 1;
                                                                if (i6 >= 0) {
                                                                    m4 = m4(i6);
                                                                    int i432 = m4;
                                                                    i9 = i6;
                                                                    i8 = i432;
                                                                    break;
                                                                }
                                                                i8 = i33;
                                                                i9 = i28;
                                                                break;
                                                            case 20:
                                                            case 22:
                                                                i7 = i28 + 1;
                                                                break;
                                                        }
                                                        i10 = i8;
                                                        i11 = i9;
                                                        i12 = i29;
                                                    }
                                                    arrayList = arrayList2;
                                                    z3 = false;
                                                    b = 4;
                                                }
                                            }
                                            if (i11 != i28 || i12 != i29 || i10 != i33) {
                                                if (i11 != i28) {
                                                    y0(i11);
                                                }
                                                KeyEvent.Callback F42 = F4(i11);
                                                if (F42 instanceof pob) {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    z3 = lk9Var.a0(i12, i10, (pob) F42);
                                                    break;
                                                } else {
                                                    arrayList = arrayList2;
                                                    b = 4;
                                                    post(new ql2(this, i11, i12, i10, (byte) 2));
                                                    z3 = true;
                                                    break;
                                                }
                                            } else {
                                                arrayList = arrayList2;
                                                z3 = true;
                                                b = 4;
                                            }
                                        }
                                        z = isCtrlPressed;
                                        arrayList = arrayList2;
                                        z3 = false;
                                        b = 4;
                                    } else {
                                        z = isCtrlPressed;
                                        b = 4;
                                        arrayList = arrayList2;
                                    }
                                    if (!w && !isShiftPressed && !z && !isAltPressed && u3(keyCode)) {
                                        boolean z6 = keyCode == 22 || keyCode == 20;
                                        this.x3 = z6 ? lk9Var.s0 : lk9Var.p0;
                                        this.y3 = z6 ? lk9Var.u0 : lk9Var.r0;
                                        this.z3 = z6 ? lk9Var.t0 : lk9Var.q0;
                                        lk9Var.e(false);
                                        break;
                                    } else if (z || keyCode != 29 || (!lk9Var.Z() && !Y4())) {
                                        if (!w && !isShiftPressed && !z && !isAltPressed && (keyCode == 20 || keyCode == 19)) {
                                            boolean z7 = keyCode != 20;
                                            i2 = 0;
                                            while (true) {
                                                if (i2 >= getChildCount()) {
                                                    View childAt = getChildAt(i2);
                                                    if (childAt instanceof fo9) {
                                                        fo9Var = (fo9) childAt;
                                                        if (!fo9Var.getTitleEditText().isFocused()) {
                                                        }
                                                    }
                                                    i2++;
                                                } else {
                                                    fo9Var = null;
                                                }
                                            }
                                            ccc cccVar = this.g3;
                                            if (fo9Var == null) {
                                                int indexOf3 = arrayList.indexOf(fo9Var.getRow());
                                                if (indexOf3 >= 0) {
                                                    if (z7) {
                                                        if (!fo9Var.t()) {
                                                            int S2 = S2(indexOf3 + 1, 1);
                                                            if (S2 < 0) {
                                                                mk0 mk0Var3 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(mk0Var3);
                                                                cccVar.O(false);
                                                                post(new rj9(this, mk0Var3, (byte) 2));
                                                                break;
                                                            } else {
                                                                post(new rj9(this, (mk0) arrayList.get(S2), b));
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        int S22 = S2(indexOf3 - 1, -1);
                                                        if (S22 >= 0) {
                                                            post(new rj9(this, (mk0) arrayList.get(S22), (byte) 5));
                                                            break;
                                                        }
                                                    }
                                                }
                                            } else {
                                                int i44 = 0;
                                                while (true) {
                                                    if (i44 < getChildCount()) {
                                                        View childAt2 = getChildAt(i44);
                                                        if (childAt2 instanceof xn9) {
                                                            xn9Var = (xn9) childAt2;
                                                            if (!xn9Var.r.isFocused()) {
                                                            }
                                                        }
                                                        i44++;
                                                    } else {
                                                        xn9Var = null;
                                                    }
                                                }
                                                if (xn9Var != null) {
                                                    mi9 mi9Var = xn9Var.r;
                                                    int indexOf4 = this.x4.indexOf(xn9Var.getRow());
                                                    if (indexOf4 >= 0) {
                                                        Layout layout8 = mi9Var.getLayout();
                                                        int lineForOffset5 = layout8 != null ? layout8.getLineForOffset(mi9Var.getSelectionEnd()) : 0;
                                                        if (z7) {
                                                            if (layout8 != null) {
                                                                int lineCount = layout8.getLineCount();
                                                                i5 = 1;
                                                                break;
                                                            } else {
                                                                i5 = 1;
                                                            }
                                                            mk0 U32 = U3(indexOf4 + i5, i5);
                                                            if (U32 == null) {
                                                                mk0 mk0Var4 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                arrayList.add(mk0Var4);
                                                                cccVar.O(false);
                                                                post(new rj9(this, mk0Var4, (byte) 6));
                                                                break;
                                                            } else {
                                                                post(new rj9(this, U32, (byte) 7));
                                                                break;
                                                            }
                                                        } else if ((layout8 == null || lineForOffset5 <= 0) && (U3 = U3(indexOf4 - 1, -1)) != null) {
                                                            post(new rj9(this, U3, (byte) 8));
                                                            break;
                                                        }
                                                    }
                                                } else {
                                                    int i45 = 0;
                                                    while (true) {
                                                        if (i45 < getChildCount()) {
                                                            KeyEvent.Callback childAt3 = getChildAt(i45);
                                                            if (childAt3 instanceof so9) {
                                                                so9Var = (so9) childAt3;
                                                                if (so9Var.getEditText().isFocused() || (so9Var.l() && so9Var.h.isFocused())) {
                                                                }
                                                                i45++;
                                                            } else if (childAt3 instanceof th9) {
                                                                th9 th9Var = (th9) childAt3;
                                                                if (th9Var.getCaptionEditText().isFocused()) {
                                                                    mk0Var = th9Var.getRow();
                                                                } else {
                                                                    i45++;
                                                                }
                                                            } else {
                                                                if (childAt3 instanceof ai9) {
                                                                    ai9 ai9Var = (ai9) childAt3;
                                                                    if (ai9Var.getEditText().isFocused()) {
                                                                        mk0Var = ai9Var.getRow();
                                                                    }
                                                                } else {
                                                                    continue;
                                                                }
                                                                i45++;
                                                            }
                                                        } else {
                                                            mk0Var = null;
                                                        }
                                                    }
                                                    mk0Var = so9Var.getRow();
                                                    if (mk0Var != null && (indexOf = arrayList.indexOf(mk0Var)) >= 0) {
                                                        View F14 = F1(mk0Var);
                                                        boolean z8 = F14 instanceof so9;
                                                        if (z8) {
                                                            final so9 so9Var3 = (so9) F14;
                                                            mi9 mi9Var2 = so9Var3.f;
                                                            mi9 mi9Var3 = so9Var3.h;
                                                            if (so9Var3.l()) {
                                                                float f = 0.0f;
                                                                if (z7) {
                                                                    if (!mi9Var3.isFocused()) {
                                                                        z2 = z7;
                                                                        Layout layout9 = so9Var3.getEditText().getLayout();
                                                                        if (layout9 != null) {
                                                                            i3 = indexOf;
                                                                            break;
                                                                        }
                                                                        Layout layout10 = mi9Var2.getLayout();
                                                                        if (layout10 == null) {
                                                                            i4 = 0;
                                                                        } else {
                                                                            i4 = 0;
                                                                            f = layout10.getPrimaryHorizontal(Math.max(0, Math.min(mi9Var2.getSelectionEnd(), mi9Var2.length())));
                                                                        }
                                                                        final float f2 = f;
                                                                        if (mi9Var3.getVisibility() != 0) {
                                                                            mi9Var3.setVisibility(i4);
                                                                            so9Var3.requestLayout();
                                                                        }
                                                                        mi9Var3.O();
                                                                        final byte b5 = 1;
                                                                        mi9Var3.post(new Runnable() { // from class: jo9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b5;
                                                                                float f3 = f2;
                                                                                so9 so9Var4 = so9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        mi9 mi9Var4 = so9Var4.f;
                                                                                        Layout layout11 = mi9Var4.getLayout();
                                                                                        int length5 = mi9Var4.length();
                                                                                        if (layout11 != null) {
                                                                                            length5 = layout11.getOffsetForHorizontal(Math.max(0, layout11.getLineCount() - 1), f3);
                                                                                        }
                                                                                        mi9Var4.setSelection(Math.max(0, Math.min(length5, mi9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        mi9 mi9Var5 = so9Var4.h;
                                                                                        Layout layout12 = mi9Var5.getLayout();
                                                                                        int length6 = mi9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f3);
                                                                                        }
                                                                                        mi9Var5.setSelection(Math.max(0, Math.min(length6, mi9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                } else {
                                                                    z2 = z7;
                                                                    i3 = indexOf;
                                                                    if (mi9Var3.isFocused() && ((layout2 = so9Var3.getAuthorEditText().getLayout()) == null || layout2.getLineForOffset(so9Var3.getAuthorEditText().getSelectionEnd()) <= 0)) {
                                                                        Layout layout11 = mi9Var3.getLayout();
                                                                        if (layout11 == null) {
                                                                            b2 = 0;
                                                                        } else {
                                                                            b2 = 0;
                                                                            f = layout11.getPrimaryHorizontal(Math.max(0, Math.min(mi9Var3.getSelectionEnd(), mi9Var3.length())));
                                                                        }
                                                                        final float f3 = f;
                                                                        mi9Var2.O();
                                                                        mi9Var2.post(new Runnable() { // from class: jo9
                                                                            @Override // java.lang.Runnable
                                                                            public final void run() {
                                                                                byte b6 = b2;
                                                                                float f32 = f3;
                                                                                so9 so9Var4 = so9Var3;
                                                                                switch (b6) {
                                                                                    case 0:
                                                                                        mi9 mi9Var4 = so9Var4.f;
                                                                                        Layout layout112 = mi9Var4.getLayout();
                                                                                        int length5 = mi9Var4.length();
                                                                                        if (layout112 != null) {
                                                                                            length5 = layout112.getOffsetForHorizontal(Math.max(0, layout112.getLineCount() - 1), f32);
                                                                                        }
                                                                                        mi9Var4.setSelection(Math.max(0, Math.min(length5, mi9Var4.length())));
                                                                                        break;
                                                                                    default:
                                                                                        mi9 mi9Var5 = so9Var4.h;
                                                                                        Layout layout12 = mi9Var5.getLayout();
                                                                                        int length6 = mi9Var5.length();
                                                                                        if (layout12 != null) {
                                                                                            length6 = layout12.getOffsetForHorizontal(0, f32);
                                                                                        }
                                                                                        mi9Var5.setSelection(Math.max(0, Math.min(length6, mi9Var5.length())));
                                                                                        break;
                                                                                }
                                                                            }
                                                                        });
                                                                        break;
                                                                    }
                                                                }
                                                                if (z8) {
                                                                    R3 = R3(F14);
                                                                } else {
                                                                    so9 so9Var4 = (so9) F14;
                                                                    R3 = (so9Var4.l() && so9Var4.h.isFocused()) ? so9Var4.getAuthorEditText() : so9Var4.getEditText();
                                                                }
                                                                if (R3 != null && (layout = R3.getLayout()) != null) {
                                                                    int lineForOffset6 = layout.getLineForOffset(R3.getSelectionEnd());
                                                                    if (z2) {
                                                                        if (lineForOffset6 <= 0) {
                                                                            mk0 U1 = U1(mk0Var, -1);
                                                                            if (U1 != null) {
                                                                                post(new rj9(this, U1, (byte) 12));
                                                                                break;
                                                                            } else {
                                                                                int S23 = S2(i3 - 1, -1);
                                                                                if (S23 >= 0) {
                                                                                    post(new rj9(this, (mk0) arrayList.get(S23), (byte) 3));
                                                                                    break;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (lineForOffset6 >= layout.getLineCount() - 1) {
                                                                        mk0 U12 = U1(mk0Var, 1);
                                                                        if (U12 != null) {
                                                                            post(new rj9(this, U12, (byte) 9));
                                                                            break;
                                                                        } else {
                                                                            int S24 = S2(i3 + 1, 1);
                                                                            if (S24 < 0) {
                                                                                mk0 mk0Var5 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                                                                arrayList.add(mk0Var5);
                                                                                cccVar.O(false);
                                                                                post(new rj9(this, mk0Var5, (byte) 10));
                                                                                break;
                                                                            } else {
                                                                                post(new rj9(this, (mk0) arrayList.get(S24), (byte) 11));
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        z2 = z7;
                                                        i3 = indexOf;
                                                        if (z8) {
                                                        }
                                                        if (R3 != null) {
                                                            int lineForOffset62 = layout.getLineForOffset(R3.getSelectionEnd());
                                                            if (z2) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (!w && !z && !isAltPressed && keyCode == 61) {
                                            findFocus = findFocus();
                                            if (findFocus instanceof mi9) {
                                                if ((T2 = T2((r3 = (mi9) findFocus))) != null) {
                                                    if (findFocus != T2.getTitleEditText()) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        if (keyCode != 61 && w) {
                                            int i46 = lk9Var.p0;
                                            int i47 = lk9Var.s0;
                                            if (i46 >= 0 && i47 >= i46) {
                                                if (i46 == i47) {
                                                    mk0 D4 = D4(i46);
                                                    if (D4 != null) {
                                                        Y3(D4, isShiftPressed);
                                                        break;
                                                    }
                                                } else {
                                                    int indexOf5 = arrayList.indexOf(D4(i46));
                                                    int indexOf6 = arrayList.indexOf(D4(i47));
                                                    if (indexOf5 >= 0 && indexOf6 >= indexOf5) {
                                                        q4(indexOf5, indexOf6, isShiftPressed);
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            break;
                        case 20:
                        case 22:
                            if (selectionEnd >= length2) {
                                z4 = true;
                                if (!z4) {
                                }
                                if (i21 >= 0) {
                                    mk0 mk0Var22 = (mk0) arrayList2.get(i21);
                                    i = 1;
                                    while (i22 < arrayList2.size()) {
                                    }
                                    if (length2 != 0) {
                                    }
                                    if (!w) {
                                    }
                                    z = isCtrlPressed;
                                    b = 4;
                                    arrayList = arrayList2;
                                    if (!w) {
                                    }
                                    if (z) {
                                        break;
                                    }
                                    if (!w) {
                                        if (keyCode != 20) {
                                        }
                                        i2 = 0;
                                        while (true) {
                                            if (i2 >= getChildCount()) {
                                            }
                                            i2++;
                                        }
                                        ccc cccVar2 = this.g3;
                                        if (fo9Var == null) {
                                        }
                                    }
                                    if (!w) {
                                        findFocus = findFocus();
                                        if ((findFocus instanceof mi9) && (T2 = T2((r3 = (mi9) findFocus))) != null) {
                                        }
                                    }
                                    if (keyCode != 61) {
                                    }
                                    break;
                                }
                            }
                            break;
                    }
                    return true;
                }
            }
        }
        i = 1;
        if (!w) {
        }
        z = isCtrlPressed;
        b = 4;
        arrayList = arrayList2;
        if (!w) {
        }
        if (z) {
        }
        if (!w) {
        }
        if (!w) {
        }
        if (keyCode != 61) {
        }
        return false;
    }

    public final void g4(int i) {
        KeyEvent.Callback F4 = F4(i);
        if (F4 instanceof th9) {
            ((th9) F4).b();
        }
    }

    public final void g5(mk0 mk0Var, String str) {
        mk0 mk0Var2;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (TextUtils.equals(pageblockpreformatted.language, str)) {
                    return;
                }
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                pageblockpreformatted.language = str;
                so9 t2 = t2(this.t3.indexOf(mk0Var));
                if (t2 != null && (mk0Var2 = t2.y) != null) {
                    t2.J(mk0Var2.b, true);
                    t2.I = null;
                    t2.B();
                }
                kj9 kj9Var2 = this.R3;
                if (kj9Var2 != null) {
                    kj9Var2.h();
                }
            }
        }
    }

    public mi9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof mi9) {
            return (mi9) findFocus;
        }
        return null;
    }

    public ml9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public qob getTextSelectionHelper() {
        return this.v3;
    }

    public final TL_iv.RichMessage h2() {
        if (!j3()) {
            return null;
        }
        ArrayList<TL_iv.PageBlock> Y2 = Y2();
        if (Y2.isEmpty()) {
            return null;
        }
        TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
        richMessage.blocks = Y2;
        richMessage.photos = A2();
        richMessage.documents = x2();
        return richMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:236:0x0428  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h3(MotionEvent motionEvent) {
        boolean z;
        mk0 row;
        int i;
        fo9 fo9Var;
        int action = motionEvent.getAction();
        byte b = 2;
        lk9 lk9Var = this.v3;
        View view = null;
        if (action == 0) {
            this.D3 = motionEvent.getX();
            float y = motionEvent.getY();
            this.E3 = y;
            this.H3 = false;
            this.I3 = false;
            int i2 = (int) this.D3;
            int top = ((int) y) - getTop();
            fo9 fo9Var2 = this.q4;
            if (fo9Var2 == null) {
                fo9Var2 = Q2();
            }
            if (fo9Var2 != null && fo9Var2.getParent() == this) {
                int left = i2 - fo9Var2.getLeft();
                int top2 = top - fo9Var2.getTop();
                if (fo9Var2.r(left, top2) >= 0 || fo9Var2.p(left, top2) >= 0) {
                    view = fo9Var2;
                    this.F3 = view;
                    long eventTime = motionEvent.getEventTime();
                    z = lk9Var.w() && eventTime - this.N3 <= ((long) ViewConfiguration.getDoubleTapTimeout()) && Math.abs(this.D3 - this.O3) <= ((float) gl.M(24.0f)) && Math.abs(this.E3 - this.P3) <= ((float) gl.M(24.0f));
                    this.N3 = eventTime;
                    float f = this.D3;
                    this.O3 = f;
                    float f2 = this.E3;
                    this.P3 = f2;
                    if (!z && Z4(this.F3, f, f2)) {
                        this.I3 = true;
                        this.N3 = 0L;
                        ibb ibbVar = lk9Var.m0;
                        if (!lk9Var.w()) {
                            return true;
                        }
                        lk9Var.i = false;
                        lk9Var.R = false;
                        lk9Var.k = false;
                        bpb bpbVar = lk9Var.C;
                        if (bpbVar != null) {
                            bpbVar.invalidate();
                        }
                        gl.r(ibbVar);
                        gl.d3(ibbVar);
                        return true;
                    }
                    if (this.F3 != null) {
                        Runnable runnable = this.G3;
                        if (runnable != null) {
                            removeCallbacks(runnable);
                        }
                        s72 s72Var = new s72(this, b);
                        this.G3 = s72Var;
                        postDelayed(s72Var, ViewConfiguration.getLongPressTimeout());
                    }
                }
            }
            int i3 = 0;
            while (true) {
                if (i3 >= getChildCount()) {
                    break;
                }
                View childAt = getChildAt(i3);
                if (top >= childAt.getTop() && top < childAt.getBottom() && i2 >= childAt.getLeft() && i2 < childAt.getRight()) {
                    view = childAt;
                    break;
                }
                i3++;
            }
            this.F3 = view;
            long eventTime2 = motionEvent.getEventTime();
            if (lk9Var.w()) {
            }
            this.N3 = eventTime2;
            float f3 = this.D3;
            this.O3 = f3;
            float f22 = this.E3;
            this.P3 = f22;
            if (!z) {
            }
            if (this.F3 != null) {
            }
        } else {
            if (action == 1) {
                Runnable runnable2 = this.G3;
                if (runnable2 != null) {
                    removeCallbacks(runnable2);
                    this.G3 = null;
                }
                if (this.J3) {
                    e5(motionEvent.getX(), motionEvent.getY());
                    fo9 fo9Var3 = this.q4;
                    if (this.J3) {
                        requestDisallowInterceptTouchEvent(false);
                    }
                    this.J3 = false;
                    this.L3 = null;
                    this.M3 = null;
                    this.K3 = fo9Var3 != null && fo9Var3.getSelectedCells().size() > 1;
                    if (fo9Var3 != null && !fo9Var3.I.isEmpty()) {
                        K4(fo9Var3);
                    }
                    this.F3 = null;
                    this.I3 = false;
                    return true;
                }
                if (!this.H3 && !this.I3) {
                    View view2 = this.F3;
                    if (view2 instanceof fo9) {
                        if (i3((fo9) view2, (int) ((motionEvent.getX() - r0.getLeft()) - getLeft()), (int) ((motionEvent.getY() - r0.getTop()) - getTop()))) {
                            this.F3 = null;
                            this.I3 = false;
                            return false;
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (fo9Var = this.q4) != null) {
                    View view3 = this.F3;
                    if (view3 == fo9Var) {
                        fo9 fo9Var4 = (fo9) view3;
                        TL_iv.pageTableCell o = fo9Var4.o((int) ((motionEvent.getX() - fo9Var4.getLeft()) - getLeft()), (int) ((motionEvent.getY() - fo9Var4.getTop()) - getTop()));
                        if (o != null) {
                            if (this.s4 >= 0 || this.t4 >= 0) {
                                L2();
                            } else {
                                LinkedHashSet linkedHashSet = fo9Var4.I;
                                if (!linkedHashSet.remove(o)) {
                                    linkedHashSet.add(o);
                                }
                                fo9Var4.w.invalidate();
                                fo9Var4.v();
                            }
                        }
                    } else if (view3 != null) {
                        L2();
                    }
                }
                boolean z2 = this.H3;
                ccc cccVar = this.g3;
                ArrayList arrayList = this.t3;
                if (!z2 && !this.I3 && this.F3 == null && !lk9Var.w() && this.q4 == null) {
                    float x = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    View view4 = (View) getParent();
                    if (view4 != null && x >= getLeft() && x <= getRight()) {
                        int paddingTop = getPaddingTop() + getTop();
                        for (int i4 = 0; i4 < getChildCount(); i4++) {
                            paddingTop = Math.max(paddingTop, getChildAt(i4).getBottom() + getTop());
                        }
                        int x2 = uv6.x(60.0f, view4.getHeight(), Math.max(Math.max(this.Y3, this.W3), this.X3));
                        if (y2 >= paddingTop && y2 <= x2) {
                            mk0 mk0Var = arrayList.isEmpty() ? null : (mk0) b00.g(1, arrayList);
                            if (mk0Var == null || !mk0Var.k.isEmpty() || D3(mk0Var.b) || mk0Var.i || w3(mk0Var) || J2(mk0Var.b)) {
                                kj9 kj9Var = this.R3;
                                if (kj9Var != null) {
                                    kj9Var.d();
                                }
                                mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                arrayList.add(mk0Var2);
                                cccVar.O(false);
                                kj9 kj9Var2 = this.R3;
                                if (kj9Var2 != null) {
                                    kj9Var2.h();
                                }
                                post(new rj9(this, mk0Var2, (byte) 18));
                            } else {
                                d3(mk0Var);
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && this.F3 == null && !lk9Var.w() && this.q4 == null) {
                    float x3 = motionEvent.getX();
                    float y3 = motionEvent.getY();
                    if (this.Z3 && x3 >= getLeft() && x3 <= getRight()) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= getChildCount()) {
                                i = Integer.MAX_VALUE;
                                break;
                            }
                            View childAt2 = getChildAt(i5);
                            if (RecyclerView.S(childAt2) == 0) {
                                i = childAt2.getTop() + getTop();
                                break;
                            }
                            i5++;
                        }
                        if (i != Integer.MAX_VALUE) {
                            if (y3 >= gl.M(60.0f) + getTop() && y3 <= i) {
                                mk0 mk0Var3 = arrayList.isEmpty() ? null : (mk0) arrayList.get(0);
                                if (mk0Var3 == null || D3(mk0Var3.b) || mk0Var3.i || w3(mk0Var3) || J2(mk0Var3.b)) {
                                    kj9 kj9Var3 = this.R3;
                                    if (kj9Var3 != null) {
                                        kj9Var3.d();
                                    }
                                    mk0 mk0Var4 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                                    arrayList.add(0, mk0Var4);
                                    cccVar.O(false);
                                    kj9 kj9Var4 = this.R3;
                                    if (kj9Var4 != null) {
                                        kj9Var4.h();
                                    }
                                    post(new rj9(this, mk0Var4, (byte) 15));
                                } else {
                                    e3(mk0Var3);
                                }
                            }
                        }
                    }
                }
                if (!this.H3 && !this.I3 && (this.F3 instanceof ql9) && !lk9Var.w() && this.q4 == null && (row = ((ql9) this.F3).getRow()) != null) {
                    TL_iv.PageBlock pageBlock = row.b;
                    if (pageBlock instanceof TL_iv.pageBlockMath) {
                        TL_iv.pageBlockMath pageblockmath = (TL_iv.pageBlockMath) pageBlock;
                        b82.W(getContext(), TextUtils.isEmpty(pageblockmath.source) ? "" : pageblockmath.source, new s45(this, pageblockmath, (byte) 28), this.o3);
                    }
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
            if (action == 2) {
                if (this.J3 && this.F3 == this.q4) {
                    e5(motionEvent.getX(), motionEvent.getY());
                    this.H3 = true;
                    return true;
                }
                float x4 = motionEvent.getX() - this.D3;
                float y4 = motionEvent.getY() - this.E3;
                if ((y4 * y4) + (x4 * x4) > gl.M(8.0f) * gl.M(8.0f)) {
                    this.H3 = true;
                    Runnable runnable3 = this.G3;
                    if (runnable3 != null) {
                        removeCallbacks(runnable3);
                        this.G3 = null;
                        return false;
                    }
                }
            } else if (action == 3) {
                Runnable runnable4 = this.G3;
                if (runnable4 != null) {
                    removeCallbacks(runnable4);
                    this.G3 = null;
                }
                if (this.J3) {
                    L2();
                }
                this.F3 = null;
                this.I3 = false;
                return false;
            }
        }
        return false;
    }

    public final void h4(int i) {
        mk0 D4 = D4(i);
        mi9 H2 = H2(i);
        if (!w3(D4) || H2 == null) {
            return;
        }
        ((TL_iv.pageBlockDetails) D4.b).title = uo9.f(H2.getText());
    }

    public final TL_iv.PageBlock i2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        mk0 mk0Var;
        TL_iv.RichText richText2;
        ArrayList arrayList;
        boolean z2;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            pageblockorderedlist = new TL_iv.pageBlockOrderedList();
            pageblocklist = null;
        } else {
            pageblocklist = new TL_iv.pageBlockList();
            pageblockorderedlist = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            xk9 xk9Var = this;
            ArrayList arrayList2 = xk9Var.t3;
            mk0 mk0Var2 = (mk0) arrayList2.get(i9);
            if (mk0Var2.k.size() > i8 || (i5 = mk0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if ((mk0Var2.d > 0) != z) {
                    break;
                }
            }
            if (i5 > i2) {
                break;
            }
            boolean D3 = D3(mk0Var2.b);
            if (D3) {
                richText = null;
            } else {
                TL_iv.PageBlock pageBlock = mk0Var2.b;
                richText = pageBlock == null ? null : pageBlock.text;
                if (richText == null) {
                    richText = new TL_iv.textEmpty();
                }
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (D3) {
                I2(mk0Var2, arrayList3);
            }
            while (i11 < i7) {
                mk0 mk0Var3 = (mk0) arrayList2.get(i11);
                if (mk0Var3.k.size() > i8) {
                    break;
                }
                mk0Var = mk0Var2;
                int i12 = mk0Var3.c;
                if (i12 >= i2) {
                    if (i12 != i2) {
                        if (mk0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        xk9 xk9Var2 = xk9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock i22 = xk9Var2.i2(i6, i12, i7, i8, z2, iArr2);
                        if (i22 != null) {
                            arrayList.add(i22);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        xk9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        mk0Var2 = mk0Var;
                        arrayList3 = arrayList;
                    } else if (D3(mk0Var3.b)) {
                        I2(mk0Var3, arrayList3);
                        i11++;
                        mk0Var2 = mk0Var;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            mk0Var = mk0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (D3 || !arrayList.isEmpty()) {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!D3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (arrayList5.isEmpty()) {
                    i7 = i3;
                    i8 = i4;
                    i9 = i6;
                } else if (z) {
                    TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                    tL_pageListOrderedItemBlocks.num = dp1.n(i10, ".");
                    tL_pageListOrderedItemBlocks.blocks = arrayList5;
                    tL_pageListOrderedItemBlocks.checkbox = mk0Var.e;
                    tL_pageListOrderedItemBlocks.checked = mk0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                } else {
                    TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                    tL_pageListItemBlocks.blocks = arrayList5;
                    tL_pageListItemBlocks.checkbox = mk0Var.e;
                    tL_pageListItemBlocks.checked = mk0Var.f;
                    pageblocklist.items.add(tL_pageListItemBlocks);
                }
            } else if (z) {
                TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                tL_pageListOrderedItemText.num = dp1.n(i10, ".");
                tL_pageListOrderedItemText.text = richText2;
                tL_pageListOrderedItemText.checkbox = mk0Var.e;
                tL_pageListOrderedItemText.checked = mk0Var.f;
                pageblockorderedlist.items.add(tL_pageListOrderedItemText);
            } else {
                TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                tL_pageListItemText.text = richText2;
                tL_pageListItemText.checkbox = mk0Var.e;
                tL_pageListItemText.checked = mk0Var.f;
                pageblocklist.items.add(tL_pageListItemText);
            }
            i10++;
            i7 = i3;
            i8 = i4;
            i9 = i6;
        }
        iArr[0] = i9;
        if (z) {
            if (!pageblockorderedlist.items.isEmpty()) {
                return pageblockorderedlist;
            }
        } else if (!pageblocklist.items.isEmpty()) {
            return pageblocklist;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004d, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00d1, code lost:
    
        r0 = r0 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i3(fo9 fo9Var, int i, int i2) {
        plb plbVar;
        plb plbVar2;
        int r = fo9Var.r(i, i2);
        LinkedHashSet linkedHashSet = fo9Var.I;
        ho9 ho9Var = fo9Var.w;
        if (r >= 0) {
            int r2 = (ho9Var.v() && r == ho9Var.k()) ? ho9Var.r() : r;
            if (fo9Var == this.q4 && (plbVar2 = fo9Var.G) != null && r >= 0 && r2 >= r && r2 < plbVar2.b && !linkedHashSet.isEmpty()) {
                int i3 = r;
                loop0: while (i3 <= r2) {
                    int i4 = 0;
                    while (true) {
                        plb plbVar3 = fo9Var.G;
                        if (i4 < plbVar3.c) {
                            if (!linkedHashSet.contains(plbVar3.d[i3][i4])) {
                                break loop0;
                            }
                            i4++;
                        }
                    }
                }
                K4(fo9Var);
                return true;
            }
            e2(fo9Var);
            plb plbVar4 = fo9Var.G;
            if (plbVar4 != null && r >= 0 && r2 >= r && r2 < plbVar4.b) {
                linkedHashSet.clear();
                for (int i5 = r; i5 <= r2; i5++) {
                    int i6 = 0;
                    while (true) {
                        plb plbVar5 = fo9Var.G;
                        if (i6 < plbVar5.c) {
                            TL_iv.pageTableCell pagetablecell = plbVar5.d[i5][i6];
                            if (pagetablecell != null) {
                                linkedHashSet.add(pagetablecell);
                            }
                            i6++;
                        }
                    }
                }
                ho9Var.invalidate();
                fo9Var.v();
            }
            this.s4 = r;
            return true;
        }
        int p = fo9Var.p(i, i2);
        if (p < 0) {
            return false;
        }
        int q = (ho9Var.u() && p == ho9Var.j()) ? ho9Var.q() : p;
        if (fo9Var == this.q4 && (plbVar = fo9Var.G) != null && p >= 0 && q >= p && q < plbVar.c && !linkedHashSet.isEmpty()) {
            int i7 = p;
            loop4: while (i7 <= q) {
                int i8 = 0;
                while (true) {
                    plb plbVar6 = fo9Var.G;
                    if (i8 < plbVar6.b) {
                        if (!linkedHashSet.contains(plbVar6.d[i8][i7])) {
                            break loop4;
                        }
                        i8++;
                    }
                }
            }
            K4(fo9Var);
            return true;
        }
        e2(fo9Var);
        plb plbVar7 = fo9Var.G;
        if (plbVar7 != null && p >= 0 && q >= p && q < plbVar7.c) {
            linkedHashSet.clear();
            for (int i9 = p; i9 <= q; i9++) {
                int i10 = 0;
                while (true) {
                    plb plbVar8 = fo9Var.G;
                    if (i10 < plbVar8.b) {
                        TL_iv.pageTableCell pagetablecell2 = plbVar8.d[i10][i9];
                        if (pagetablecell2 != null) {
                            linkedHashSet.add(pagetablecell2);
                        }
                        i10++;
                    }
                }
            }
            ho9Var.invalidate();
            fo9Var.v();
        }
        this.t4 = p;
        return true;
    }

    public final void i4(int i) {
        View F4 = F4(i);
        if (F4 instanceof so9) {
            ((so9) F4).v();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(1:9)(1:(7:43|11|12|13|14|15|(4:17|19|20|(4:22|(1:24)(1:29)|25|27)(1:30)))(1:42))|10|11|12|13|14|15|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        yc4.g(r0, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007e, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006f A[Catch: Exception -> 0x007b, TRY_LEAVE, TryCatch #1 {Exception -> 0x007b, blocks: (B:15:0x005f, B:17:0x006f), top: B:14:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i5(CharSequence charSequence) {
        boolean z;
        String str;
        ClipboardManager clipboardManager;
        int i;
        int i2;
        int i3;
        lk9 lk9Var = this.v3;
        mk0 D4 = D4(lk9Var.p0);
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(D4);
        int indexOf2 = arrayList.indexOf(D4(lk9Var.s0));
        int i4 = lk9Var.r0;
        int i5 = lk9Var.u0;
        try {
            if (indexOf < 0 || indexOf2 < 0 || indexOf >= arrayList.size() || indexOf2 >= arrayList.size()) {
                z = true;
            } else {
                if (indexOf > indexOf2) {
                    i3 = i5;
                    i2 = indexOf2;
                } else if (indexOf != indexOf2 || i4 <= i5) {
                    i = i5;
                    i2 = indexOf;
                    indexOf = indexOf2;
                    i3 = i4;
                    HashMap hashMap = this.u3;
                    StringBuilder sb = new StringBuilder();
                    us8 us8Var = new us8((byte) 8);
                    int i6 = indexOf;
                    int i7 = indexOf;
                    z = true;
                    el9.F(sb, arrayList, new int[]{i2}, i7, i2, i6, i3, i, us8Var, false, 0, hashMap);
                    us8Var.l(sb);
                    str = sb.toString();
                    if (!TextUtils.isEmpty(str)) {
                        vl9.a(z2(i2, i7), y2(i2, i7));
                        clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(str != null ? ClipData.newHtmlText("label", charSequence, str) : ClipData.newPlainText("label", charSequence));
                            return;
                        }
                        return;
                    }
                } else {
                    i3 = i5;
                    i2 = indexOf;
                    indexOf = indexOf2;
                }
                i = i4;
                HashMap hashMap2 = this.u3;
                StringBuilder sb2 = new StringBuilder();
                us8 us8Var2 = new us8((byte) 8);
                int i62 = indexOf;
                int i72 = indexOf;
                z = true;
                el9.F(sb2, arrayList, new int[]{i2}, i72, i2, i62, i3, i, us8Var2, false, 0, hashMap2);
                us8Var2.l(sb2);
                str = sb2.toString();
                if (!TextUtils.isEmpty(str)) {
                }
            }
            clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
            if (clipboardManager != null) {
            }
        } catch (Exception e) {
            yc4.g(e, z);
            return;
        }
        str = null;
    }

    public final boolean j2() {
        mi9 editText;
        int length;
        int g;
        int A;
        Editable text;
        lk9 lk9Var = this.v3;
        if (lk9Var != null && lk9Var.w() && lk9Var.p0 == lk9Var.s0) {
            if (K3()) {
                int i = lk9Var.p0;
                int i2 = lk9Var.q0;
                if (i2 == lk9Var.t0) {
                    editText = T4(i, i2);
                    if (editText != null && (g = ck9.g(lk9Var.r0, lk9Var.u0, (length = editText.length()), 0)) < (A = uv6.A(lk9Var.r0, lk9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && g < A) {
                            for (ll9 ll9Var : (ll9[]) text.getSpans(g, A, ll9.class)) {
                                if (text.getSpanStart(ll9Var) >= A || text.getSpanEnd(ll9Var) <= g) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (x3()) {
                    editText = H2(lk9Var.p0);
                } else if (v3()) {
                    editText = r2(lk9Var.p0);
                } else if (F3()) {
                    editText = n4(lk9Var.p0);
                } else {
                    so9 L4 = L4();
                    if (L4 != null) {
                        editText = L4.getEditText();
                    }
                }
                if (editText != null) {
                    text = editText.getText();
                    return text == null ? true : true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002d, code lost:
    
        if ((r3 instanceof org.telegram.tgnet.tl.TL_iv.pageBlockDocument) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j3() {
        int i = 0;
        loop0: while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            if (!so9.y(mk0Var.b).isEmpty()) {
                break;
            }
            if (!C3(mk0Var.b)) {
                TL_iv.PageBlock pageBlock = mk0Var.b;
                if (!(pageBlock instanceof TL_iv.pageBlockAudio)) {
                }
            }
            for (t17 t17Var : Q3(mk0Var)) {
                if (t17Var.b() || t17Var.a()) {
                    break loop0;
                }
            }
            TL_iv.PageBlock pageBlock2 = mk0Var.b;
            if ((pageBlock2 instanceof TL_iv.pageBlockMath) && !TextUtils.isEmpty(((TL_iv.pageBlockMath) pageBlock2).source)) {
                break;
            }
            TL_iv.PageBlock pageBlock3 = mk0Var.b;
            if (pageBlock3 instanceof TL_iv.pageBlockMap) {
                int i2 = ol9.N;
                if (((TL_iv.pageBlockMap) pageBlock3).geo instanceof TLRPC.TL_geoPoint) {
                    return true;
                }
            }
            if ((pageBlock3 instanceof TL_iv.pageBlockTable) && U4((TL_iv.pageBlockTable) pageBlock3)) {
                break;
            }
            TL_iv.PageBlock pageBlock4 = mk0Var.b;
            if ((pageBlock4 instanceof TL_iv.pageBlockButtonRow) && !((TL_iv.pageBlockButtonRow) pageBlock4).buttons.isEmpty()) {
                break;
            }
            i++;
        }
        return true;
    }

    public final void j4(int i, int i2) {
        io9 m;
        View F4 = F4(i);
        if (F4 instanceof fo9) {
            fo9 fo9Var = (fo9) F4;
            if (i2 == 0) {
                fo9Var.w();
                return;
            }
            TL_iv.pageTableCell g = fo9Var.g(i2);
            if (g == null || (m = fo9Var.getGrid().m(g)) == null) {
                return;
            }
            plb.d(g, m.a.getText());
        }
    }

    public final boolean k2() {
        int[] I4 = I4();
        if (I4 == null) {
            return l2(C2());
        }
        for (int i = I4[0]; i <= I4[1]; i++) {
            if (l2((mk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean l2(mk0 mk0Var) {
        ArrayList arrayList;
        int indexOf;
        if (mk0Var == null || (indexOf = (arrayList = this.t3).indexOf(mk0Var)) < 0 || indexOf < 0 || indexOf >= arrayList.size()) {
            return false;
        }
        mk0 mk0Var2 = (mk0) arrayList.get(indexOf);
        if (mk0Var2.c == 0) {
            TL_iv.PageBlock pageBlock = mk0Var2.b;
            if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !B3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !m2(indexOf)) {
                return false;
            }
        } else if (indexOf <= 0 || ((mk0) arrayList.get(indexOf - 1)).c < mk0Var2.c) {
            return false;
        }
        return o3(indexOf);
    }

    public final boolean l3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            Iterator it = Q3((mk0) arrayList.get(i)).iterator();
            while (it.hasNext()) {
                if (((t17) it.next()).a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void l4(mi9 mi9Var) {
        if (mi9Var == null) {
            return;
        }
        mi9Var.d2 = this.r3;
        mi9Var.setInlineButtonContext(this.n3);
        mi9Var.setInlineButtonClickListener(new wj9(this));
    }

    public final boolean m2(int i) {
        if (i <= 0) {
            return false;
        }
        ArrayList arrayList = this.t3;
        return i < arrayList.size() && D3(((mk0) arrayList.get(i)).b) && ((mk0) arrayList.get(i - 1)).c >= 1;
    }

    public final void m3() {
        for (int i = 0; i < getChildCount(); i++) {
            KeyEvent.Callback childAt = getChildAt(i);
            if (childAt instanceof so9) {
                so9 so9Var = (so9) childAt;
                so9Var.f.m();
                so9Var.h.m();
            } else if (childAt instanceof fo9) {
                fo9 fo9Var = (fo9) childAt;
                ho9 ho9Var = fo9Var.w;
                fo9Var.r.m();
                for (int i2 = 0; i2 < ho9Var.getChildCount(); i2++) {
                    View childAt2 = ho9Var.getChildAt(i2);
                    if (childAt2 instanceof io9) {
                        ((io9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof th9) {
                ((th9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof ai9) {
                ((ai9) childAt).getEditText().m();
            }
        }
    }

    public final int m4(int i) {
        Layout layout;
        View F4 = F4(i);
        if (!(F4 instanceof so9) || (layout = ((so9) F4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean n2() {
        int[] I4 = I4();
        if (I4 == null) {
            return o2(C2());
        }
        for (int i = I4[0]; i <= I4[1]; i++) {
            if (o2((mk0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void n3(boolean z) {
        lk9 lk9Var = this.v3;
        if (lk9Var != null) {
            if (z) {
                lk9Var.e(false);
            } else {
                gl.r(lk9Var.m0);
                lk9Var.t();
            }
        }
        if (z) {
            U2();
        } else {
            m3();
        }
    }

    public final mi9 n4(int i) {
        View F4 = F4(i);
        if (F4 instanceof so9) {
            return ((so9) F4).getAuthorEditText();
        }
        return null;
    }

    public final boolean o2(mk0 mk0Var) {
        ArrayList arrayList;
        int indexOf;
        return mk0Var != null && (indexOf = (arrayList = this.t3).indexOf(mk0Var)) >= 0 && mk0Var.c > 0 && indexOf >= 0 && indexOf < arrayList.size() && ((mk0) arrayList.get(indexOf)).c > 0;
    }

    public final boolean o3(int i) {
        return ((mk0) this.t3.get(i)).c + 1 <= ce7.s1(this.n3).l4.i0.f() + (-6);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalFocusChangeListener(this.U3);
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalFocusChangeListener(this.U3);
        this.i3 = false;
    }

    @Override // l99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i4 - i2;
        int i6 = this.S3;
        boolean z2 = i6 > 0 && i5 < i6;
        super.onLayout(z, i, i2, i3, i4);
        if (z2) {
            View findFocus = findFocus();
            View G = findFocus == null ? null : G(findFocus);
            if (G != null) {
                int M = (gl.M(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new mj9(this, M, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final boolean p2() {
        kj9 kj9Var = this.R3;
        if (kj9Var != null) {
            return kj9Var.e || !kj9Var.b.isEmpty();
        }
        return false;
    }

    public final boolean p3(int i, boolean z, boolean z2) {
        int i2 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                mk0 mk0Var = (mk0) arrayList.get(i);
                if (z) {
                    if (mk0Var.c > 0) {
                        s2(i);
                        return true;
                    }
                } else if (mk0Var.c == 0) {
                    TL_iv.PageBlock pageBlock = mk0Var.b;
                    boolean z3 = (pageBlock instanceof TL_iv.pageBlockParagraph) || B3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockPreformatted) || (pageBlock instanceof TL_iv.pageBlockFooter);
                    if ((z3 || m2(i)) && o3(i)) {
                        mk0 mk0Var2 = i > 0 ? (mk0) arrayList.get(i - 1) : null;
                        if (!z3) {
                            mk0Var.c = mk0Var2.c;
                            mk0Var.d = mk0Var2.d > 0 ? 1 : 0;
                            mk0Var.e = false;
                            mk0Var.f = false;
                            return true;
                        }
                        mk0Var.c = 1;
                        if (mk0Var2 != null && mk0Var2.d > 0) {
                            i2 = 1;
                        }
                        mk0Var.d = i2;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((mk0) arrayList.get(i - 1)).c >= mk0Var.c)) && o3(i)) {
                    mk0Var.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void q2(mk0 mk0Var, t17 t17Var) {
        vk9 vk9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (t17Var != null) {
            am9 am9Var = (am9) identityHashMap2.remove(t17Var);
            if (am9Var != null) {
                am9Var.b();
            }
            wl9 wl9Var = (wl9) identityHashMap.remove(t17Var);
            if (wl9Var != null) {
                wl9Var.a();
            }
            kj9 kj9Var = this.R3;
            if (kj9Var != null) {
                kj9Var.d();
            }
            u4(mk0Var, t17Var);
            kj9 kj9Var2 = this.R3;
            if (kj9Var2 != null) {
                kj9Var2.h();
            }
            vk9Var.onContentChanged();
            return;
        }
        for (t17 t17Var2 : Q3(mk0Var)) {
            am9 am9Var2 = (am9) identityHashMap2.remove(t17Var2);
            if (am9Var2 != null) {
                am9Var2.b();
            }
            wl9 wl9Var2 = (wl9) identityHashMap.remove(t17Var2);
            if (wl9Var2 != null) {
                wl9Var2.a();
            }
        }
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0) {
            kj9 kj9Var3 = this.R3;
            if (kj9Var3 != null) {
                kj9Var3.d();
            }
            arrayList.remove(indexOf);
            this.g3.O(true);
            kj9 kj9Var4 = this.R3;
            if (kj9Var4 != null) {
                kj9Var4.h();
            }
        }
        vk9Var.onContentChanged();
    }

    public final void q3(boolean z) {
        mk0 C2;
        int[] I4 = I4();
        if (I4 != null) {
            int i = I4[0];
            int i2 = I4[1];
            if (i != i2) {
                q4(i, i2, z);
                return;
            }
            C2 = (mk0) this.t3.get(i);
        } else {
            C2 = C2();
        }
        if (C2 != null) {
            Y3(C2, z);
        }
    }

    public final boolean q4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                kj9 kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (p3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    mk0 mk0Var = (mk0) arrayList.get(i);
                    if (mk0Var.c >= 1 && (i == 0 || ((mk0) arrayList.get(i - 1)).c < mk0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (p3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    w4();
                    if (findFocus() instanceof mi9) {
                        W1();
                    } else {
                        this.g3.O(false);
                    }
                    kj9 kj9Var2 = this.R3;
                    if (kj9Var2 != null) {
                        kj9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final mi9 r2(int i) {
        KeyEvent.Callback F4 = F4(i);
        if (F4 instanceof th9) {
            return ((th9) F4).getCaptionEditText();
        }
        return null;
    }

    public final void r3(mk0 mk0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = mk0Var.k;
        int size = arrayList3.size();
        int i = 0;
        while (i < size && i < arrayList.size() && ((Long) arrayList3.get(i)).equals(arrayList.get(i))) {
            i++;
        }
        for (int i2 = size - 1; i2 >= i; i2--) {
            Long l = (Long) arrayList3.get(i2);
            long longValue = l.longValue();
            Integer num = (Integer) hashMap.get(l);
            if (num != null && (num.intValue() >= 2 || i2 != 0 || this.u3.containsKey(l))) {
                mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                mk0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    mk0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = wn9.b;
                tac K = tac.K(wn9.class);
                K.H = mk0Var2;
                K.I = this.n4;
                arrayList2.add(K);
                this.x4.add(mk0Var2);
            }
        }
    }

    public final void r4(mk0 mk0Var) {
        View F1 = F1(mk0Var);
        if (F1 instanceof ul9) {
            ul9 ul9Var = (ul9) F1;
            ArrayList arrayList = ul9Var.E;
            if (ul9Var.a != null) {
                ul9Var.p();
                if (ul9Var.a0 >= arrayList.size()) {
                    ul9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                ul9Var.q(false);
                ul9Var.requestLayout();
                ul9Var.invalidate();
            }
        }
    }

    public final void s2(int i) {
        mk0 mk0Var;
        int i2;
        ArrayList arrayList = this.t3;
        mk0 mk0Var2 = (mk0) arrayList.get(i);
        int i3 = mk0Var2.c;
        if (i3 <= 0) {
            return;
        }
        int i4 = i3 - 1;
        mk0Var2.c = i4;
        if (i4 == 0) {
            mk0Var2.d = 0;
            mk0Var2.e = false;
            mk0Var2.f = false;
        }
        while (true) {
            i++;
            if (i >= arrayList.size() || (i2 = (mk0Var = (mk0) arrayList.get(i)).c) <= i3) {
                return;
            } else {
                mk0Var.c = i2 - 1;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s3() {
        kj9 kj9Var;
        kj9 kj9Var2 = this.R3;
        if (kj9Var2 != null) {
            kj9Var2.d();
        }
        TL_iv.pageBlockDetails pageblockdetails = new TL_iv.pageBlockDetails();
        pageblockdetails.open = true;
        pageblockdetails.title = new TL_iv.textEmpty();
        mk0 mk0Var = new mk0(pageblockdetails, 0, 0);
        mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        mk0 mk0Var3 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        mk0Var3.i = true;
        mk0 P2 = P2();
        ArrayList arrayList = this.t3;
        int indexOf = P2 != null ? arrayList.indexOf(P2) : -1;
        if (P2 != null) {
            TL_iv.PageBlock pageBlock = P2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && P2.g == null && !P2.i && so9.y(pageBlock).isEmpty()) {
                arrayList.remove(indexOf);
                arrayList.add(indexOf, mk0Var3);
                arrayList.add(indexOf, mk0Var2);
                arrayList.add(indexOf, mk0Var);
                this.g3.O(false);
                kj9Var = this.R3;
                if (kj9Var != null) {
                    kj9Var.h();
                }
                post(new rj9(this, mk0Var, (byte) 19));
            }
        }
        indexOf = indexOf >= 0 ? indexOf + 1 : arrayList.size();
        arrayList.add(indexOf, mk0Var3);
        arrayList.add(indexOf, mk0Var2);
        arrayList.add(indexOf, mk0Var);
        this.g3.O(false);
        kj9Var = this.R3;
        if (kj9Var != null) {
        }
        post(new rj9(this, mk0Var, (byte) 19));
    }

    public final void s4() {
        post(new s72(this, (byte) 3));
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(y57 y57Var) {
        this.q3 = y57Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        V2(arrayList, cm9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((mk0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final so9 t2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (m instanceof so9) {
            return (so9) m;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t3(mk0 mk0Var) {
        boolean z;
        int indexOf;
        int indexOf2;
        ArrayList arrayList = mk0Var.k;
        mk0 P2 = P2();
        if (P2 == null) {
            P2 = this.k4;
        }
        ArrayList arrayList2 = this.t3;
        int indexOf3 = P2 != null ? arrayList2.indexOf(P2) : -1;
        if (indexOf3 < 0 || !(P2.b instanceof TL_iv.pageBlockBlockquote)) {
            z = false;
        } else {
            long a = wh9.a();
            TL_iv.RichText richText = ((TL_iv.pageBlockBlockquote) P2.b).caption;
            if (richText != null && !(richText instanceof TL_iv.textEmpty)) {
                this.u3.put(Long.valueOf(a), richText);
            }
            P2.k.add(Long.valueOf(a));
            P2.b = new TL_iv.pageBlockParagraph();
            z = true;
        }
        boolean z2 = indexOf3 >= 0 && !P2.k.isEmpty();
        if (z2) {
            arrayList.clear();
            arrayList.addAll(P2.k);
        }
        if (indexOf3 >= 0) {
            TL_iv.PageBlock pageBlock = P2.b;
            if ((pageBlock instanceof TL_iv.pageBlockParagraph) && P2.g == null && so9.y(pageBlock).isEmpty()) {
                arrayList2.set(indexOf3, mk0Var);
                this.k4 = mk0Var;
                indexOf = arrayList2.indexOf(mk0Var);
                if (indexOf < arrayList2.size() - 1 || D3(((mk0) arrayList2.get(indexOf + 1)).b)) {
                    mk0 mk0Var2 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
                    if (z2) {
                        mk0Var2.k.addAll(arrayList);
                    }
                    arrayList2.add(indexOf + 1, mk0Var2);
                }
                this.g3.O(!z);
                indexOf2 = arrayList2.indexOf(mk0Var) + 1;
                if (indexOf2 > 0 || indexOf2 >= arrayList2.size() || D3(((mk0) arrayList2.get(indexOf2)).b)) {
                    return;
                }
                post(new rj9(this, (mk0) arrayList2.get(indexOf2), (byte) 21));
                return;
            }
        }
        if (indexOf3 >= 0) {
            arrayList2.add(indexOf3 + 1, mk0Var);
        } else {
            arrayList2.add(mk0Var);
        }
        this.k4 = mk0Var;
        indexOf = arrayList2.indexOf(mk0Var);
        if (indexOf < arrayList2.size() - 1) {
        }
        mk0 mk0Var22 = new mk0(new TL_iv.pageBlockParagraph(), 0, 0);
        if (z2) {
        }
        arrayList2.add(indexOf + 1, mk0Var22);
        this.g3.O(!z);
        indexOf2 = arrayList2.indexOf(mk0Var) + 1;
        if (indexOf2 > 0) {
        }
    }

    public final void t4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            mk0 mk0Var = (mk0) arrayList.get(max);
            if (mk0Var.c > 0) {
                View F1 = F1(mk0Var);
                if (F1 instanceof so9) {
                    ((so9) F1).F();
                }
            }
        }
    }

    public final void u2() {
        F2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new kj9(this.w4);
        E4();
        this.R3.j();
        vk9 vk9Var = this.p3;
        if (vk9Var != null) {
            vk9Var.R();
        }
    }

    public final void u4(mk0 mk0Var, t17 t17Var) {
        if (mk0Var == null) {
            return;
        }
        if (!A3(mk0Var.b)) {
            v4(mk0Var);
            return;
        }
        ArrayList f3 = f3(mk0Var.b);
        ArrayList arrayList = mk0Var.h;
        int indexOf = arrayList != null ? arrayList.indexOf(t17Var) : -1;
        if (indexOf >= 0) {
            mk0Var.h.remove(indexOf);
            if (f3 != null && indexOf < f3.size()) {
                f3.remove(indexOf);
            }
        }
        if (mk0Var.h.isEmpty()) {
            v4(mk0Var);
            return;
        }
        int size = mk0Var.h.size();
        ccc cccVar = this.g3;
        if (size != 1) {
            cccVar.O(true);
            r4(mk0Var);
            return;
        }
        TL_iv.PageCaption pageCaption = mk0Var.b.caption;
        TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) f3.get(0);
        mk0Var.b = pageBlock;
        pageBlock.caption = pageCaption;
        mk0Var.g = (t17) mk0Var.h.get(0);
        mk0Var.h = null;
        cccVar.O(true);
        r4(mk0Var);
    }

    public final boolean v3() {
        int i;
        lk9 lk9Var = this.v3;
        if (lk9Var == null || !lk9Var.w() || (i = lk9Var.p0) != lk9Var.s0 || i < 0 || i >= this.x4.size()) {
            return false;
        }
        return F4(i) instanceof th9;
    }

    public final void v4(mk0 mk0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(mk0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean w2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            boolean z = mk0Var.i;
            ArrayList arrayList2 = mk0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.-EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new zz0((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            mk0 mk0Var2 = (mk0) arrayList.get(i3);
            ArrayList arrayList3 = mk0Var2.k;
            if (arrayList3.size() == 1 && (mk0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = mk0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    mk0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void w4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return;
            }
            mk0 mk0Var = (mk0) arrayList.get(i);
            if (mk0Var.c > 0 && mk0Var.d > 0 && !D3(mk0Var.b)) {
                int i2 = mk0Var.c;
                int i3 = 1;
                for (int i4 = i - 1; i4 >= 0; i4--) {
                    mk0 mk0Var2 = (mk0) arrayList.get(i4);
                    int i5 = mk0Var2.c;
                    if (i5 < i2) {
                        break;
                    }
                    if (i5 == i2 && !D3(mk0Var2.b)) {
                        if (mk0Var2.d <= 0) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                mk0Var.d = i3;
            }
            i++;
        }
    }

    public final ArrayList x2() {
        TLRPC.Document document;
        t17 t17Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                return arrayList;
            }
            mk0 mk0Var = (mk0) arrayList2.get(i);
            if ((mk0Var.b instanceof TL_iv.pageBlockDocument) && (t17Var = mk0Var.g) != null && t17Var.b() && (document2 = mk0Var.g.h) != null) {
                ((TL_iv.pageBlockDocument) mk0Var.b).document_id = document2.id;
            }
            for (t17 t17Var2 : Q3(mk0Var)) {
                if (t17Var2.b() && (document = t17Var2.h) != null) {
                    long j = document.id;
                    if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                        arrayList.add(t17Var2.h);
                    }
                }
            }
            i++;
        }
    }

    public final boolean x3() {
        int i;
        lk9 lk9Var = this.v3;
        return lk9Var != null && lk9Var.w() && (i = lk9Var.p0) == lk9Var.s0 && w3(D4(i));
    }

    public final void x4(String str) {
        lk9 lk9Var = this.v3;
        V1(lk9Var.p0, lk9Var.r0, lk9Var.s0, lk9Var.u0, str.split("\n", -1));
    }

    public final ArrayList y2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t17 t17Var : Q3((mk0) arrayList2.get(i))) {
                if (t17Var.b() && (document = t17Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(t17Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final t17 y4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document R2 = R2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (R2 != null) {
                t17 t17Var = new t17();
                t17Var.c = true;
                t17Var.a = (byte) 2;
                t17Var.h = R2;
                t17Var.i = R2;
                return t17Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document R22 = R2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (R22 != null) {
                t17 t17Var2 = new t17();
                t17Var2.d = true;
                t17Var2.a = (byte) 2;
                t17Var2.h = R22;
                return t17Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document R23 = R2(pageblockvideo.video_id);
                if (R23 != null) {
                    t17 t17Var3 = new t17();
                    t17Var3.b = true;
                    t17Var3.a = (byte) 2;
                    t17Var3.h = R23;
                    t17Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < R23.attributes.size(); i++) {
                        if (R23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) R23.attributes.get(i);
                            t17Var3.j = tL_documentAttributeVideo.w;
                            t17Var3.k = tL_documentAttributeVideo.h;
                            return t17Var3;
                        }
                    }
                    return t17Var3;
                }
            } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
                TL_iv.pageBlockPhoto pageblockphoto = (TL_iv.pageBlockPhoto) pageBlock;
                long j = pageblockphoto.photo_id;
                if (j == 0) {
                    photo = null;
                } else {
                    int i2 = 0;
                    loop1: while (true) {
                        if (i2 < this.t3.size()) {
                            for (t17 t17Var4 : Q3((mk0) this.t3.get(i2))) {
                                if (t17Var4 != null && (photo = t17Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i2++;
                        } else {
                            TL_iv.RichMessage richMessage = this.s3;
                            if (richMessage != null && (arrayList = richMessage.photos) != null) {
                                int size = arrayList.size();
                                int i3 = 0;
                                while (i3 < size) {
                                    TLRPC.Photo photo2 = arrayList.get(i3);
                                    i3++;
                                    photo = photo2;
                                    if (photo != null && photo.id == j) {
                                        break;
                                    }
                                }
                            }
                            HashMap hashMap = vl9.a;
                            synchronized (vl9.class) {
                                photo = j == 0 ? null : (TLRPC.Photo) vl9.a.get(Long.valueOf(j));
                            }
                        }
                    }
                }
                if (photo != null) {
                    t17 t17Var5 = new t17();
                    t17Var5.a = (byte) 2;
                    t17Var5.g = photo;
                    t17Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize x = tc4.x(photo.sizes, gl.Z0(false), false, null, false);
                    if (x != null) {
                        t17Var5.j = x.w;
                        t17Var5.k = x.h;
                    }
                    return t17Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList z2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (t17 t17Var : Q3((mk0) arrayList2.get(i))) {
                if (t17Var.b() && (photo = t17Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(t17Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void z4(mk0 mk0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 == null || mk0Var == null || (pageBlock = mk0Var.b) == null) {
            return;
        }
        boolean A3 = A3(pageBlock);
        TL_iv.PageBlock pageBlock2 = mk0Var.b;
        if (!A3) {
            t17 y4 = y4(pageBlock2);
            if (y4 != null) {
                mk0Var.g = y4;
                return;
            }
            return;
        }
        ArrayList f3 = f3(pageBlock2);
        mk0Var.h = new ArrayList();
        if (f3 != null) {
            for (int i = 0; i < f3.size(); i++) {
                t17 y42 = y4((TL_iv.PageBlock) f3.get(i));
                ArrayList arrayList = mk0Var.h;
                if (y42 == null) {
                    y42 = new t17();
                }
                arrayList.add(y42);
            }
        }
    }
}
