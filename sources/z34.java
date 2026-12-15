// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z34 extends fg9 {
    public int E;
    public int F;
    public final /* synthetic */ p54 G;
    public ArrayList h;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = -1;
    public final ArrayList n = new ArrayList();
    public final SparseIntArray r = new SparseIntArray();
    public final SparseIntArray s = new SparseIntArray();
    public final SparseIntArray w = new SparseIntArray();
    public final SparseIntArray x = new SparseIntArray();
    public final ArrayList y = new ArrayList();

    public z34(p54 p54Var) {
        this.G = p54Var;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        p54 p54Var = this.G;
        ArrayList arrayList = p54Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        d44 d44Var = (d44) arrayList.get(i2);
        if (d44Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        p54Var.p1.add(Long.valueOf(d44Var.b.id));
        boolean z2 = ilc.h(p54Var.d1).p() || p54Var.V0;
        int i3 = p54Var.R.J * 3;
        int size = ((d44Var.f && !d44Var.g && (d44Var.e || z2)) || d44Var.h) ? d44Var.c.size() : Math.min(i3, d44Var.c.size());
        Integer num = null;
        Integer valueOf = d44Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        d44Var.h = true;
        int size2 = d44Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        p54Var.s2 = view;
        p54Var.t2 = valueOf.intValue();
        p54Var.u2 = num.intValue() + valueOf.intValue();
        p54Var.v2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            p54Var.post(new y34(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        p54 p54Var = this.G;
        ArrayList arrayList = p54Var.o1;
        if (p54Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        sy6 d0 = sy6.d0(p54Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || p54Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        n54 n54Var = p54Var.U;
        if (n54Var != null) {
            n54Var.f();
        }
        t68.a(new z62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        p54 p54Var = this.G;
        ArrayList arrayList2 = p54Var.o1;
        ArrayList arrayList3 = p54Var.p1;
        int i = p54Var.d1;
        ArrayList arrayList4 = p54Var.r1;
        arrayList4.clear();
        if (p54Var.d2) {
            sy6 d0 = sy6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = ilc.h(i).p() || p54Var.V0;
            TLRPC.ChatFull chatFull = p54Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                d44 d44Var = new d44();
                d44Var.b = p54Var.K1.emojiset;
                d44Var.c = new ArrayList(a0.documents);
                d44Var.e = true;
                d44Var.f = true;
                d44Var.g = false;
                d44Var.h = true;
                d44Var.i = true;
                arrayList4.add(d44Var);
                TLRPC.StickerSet stickerSet2 = d44Var.b;
                int i2 = 0;
                while (true) {
                    if (i2 >= arrayList.size()) {
                        break;
                    }
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i2);
                    if (tL_messages_stickerSet != null && tL_messages_stickerSet.set.id == stickerSet2.id) {
                        arrayList.remove(i2);
                        break;
                    }
                    i2++;
                }
            }
            if (!z3) {
                int i3 = 0;
                while (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    if (tL_messages_stickerSet2 != null && !db7.W3(tL_messages_stickerSet2)) {
                        d44 d44Var2 = new d44();
                        d44Var2.b = tL_messages_stickerSet2.set;
                        d44Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        d44Var2.e = true;
                        d44Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        d44Var2.g = false;
                        d44Var2.h = true;
                        arrayList4.add(d44Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    d44 d44Var3 = new d44();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    d44Var3.b = stickerSet3;
                    d44Var3.c = tL_messages_stickerSet3.documents;
                    d44Var3.e = false;
                    d44Var3.f = d0.D0(stickerSet3.id, true);
                    d44Var3.g = false;
                    d44Var3.h = true;
                    arrayList4.add(d44Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean o3 = db7.o3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (o3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        d44 d44Var4 = new d44();
                        d44Var4.b = tL_messages_stickerSet3.set;
                        d44Var4.c = new ArrayList(arrayList5);
                        d44Var4.e = true;
                        d44Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        d44Var4.g = false;
                        d44Var4.h = true;
                        arrayList4.add(d44Var4);
                    }
                    if (arrayList6.size() > 0) {
                        d44 d44Var5 = new d44();
                        d44Var5.b = tL_messages_stickerSet3.set;
                        d44Var5.c = new ArrayList(arrayList6);
                        d44Var5.e = false;
                        d44Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        d44Var5.g = false;
                        d44Var5.h = arrayList3.contains(Long.valueOf(d44Var5.b.id));
                        arrayList4.add(d44Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                d44 d44Var6 = new d44();
                d44Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                d44Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    d44Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(sy6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        d44Var6.c = m0.documents;
                    } else {
                        d44Var6.d = sy6.b0(stickerSetCovered.set);
                    }
                } else {
                    d44Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = d44Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= d44Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!db7.o3((TLRPC.Document) d44Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    d44Var6.e = !z2;
                    d44Var6.h = arrayList3.contains(Long.valueOf(d44Var6.b.id));
                    d44Var6.g = true;
                    arrayList4.add(d44Var6);
                }
            }
            u34 u34Var = p54Var.J;
            if (u34Var != null) {
                u34Var.p(p54Var.getEmojipacks());
            }
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v28 boolean, still in use, count: 3, list:
          (r11v28 boolean) from 0x00d9: IF  (r11v28 boolean) == true  -> B:29:0x00dd A[HIDDEN] (LINE:218)
          (r11v28 boolean) from 0x00e5: IF  (r11v28 boolean) == true  -> B:41:0x00e9 A[HIDDEN] (LINE:230)
          (r11v28 boolean) from 0x00fe: IF  (r11v28 boolean) == true  -> B:32:0x0100 A[HIDDEN] (LINE:255)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02e3 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0125 A[LOOP:0: B:43:0x011e->B:45:0x0125, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0146 A[EDGE_INSN: B:46:0x0146->B:47:0x0146 BREAK  A[LOOP:0: B:43:0x011e->B:45:0x0125], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x019d A[EDGE_INSN: B:56:0x019d->B:57:0x019d BREAK  A[LOOP:1: B:48:0x0148->B:55:0x0198], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H() {
        /*
            Method dump skipped, instructions count: 740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z34.H():void");
    }

    @Override // lg9
    public final int b() {
        return this.E;
    }

    @Override // lg9
    public final long c(int i) {
        return i;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == this.d) {
            return 4;
        }
        if (i == this.c || i == this.f) {
            return 1;
        }
        SparseIntArray sparseIntArray = this.r;
        if (sparseIntArray.indexOfKey(i) >= 0) {
            int i2 = sparseIntArray.get(i);
            char[] cArr = l04.a;
            return i2 >= 8 ? 5 : 1;
        }
        if (this.G.e0 && i == 0) {
            return 2;
        }
        if (this.w.indexOfKey(i) >= 0) {
            return 3;
        }
        return this.x.indexOfKey(i) >= 0 ? 6 : 0;
    }

    @Override // lg9
    public final void f() {
        F(false);
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        p54 p54Var = this.G;
        String[] strArr = p54Var.b1;
        q34 q34Var = p54Var.R;
        int i4 = p54Var.d1;
        ArrayList arrayList = p54Var.r1;
        int i5 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        d44 d44Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                udb udbVar = (udb) view;
                udbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    udbVar.b(ki6.M0(2131750794, null), R.drawable.msg_close, ki6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    udbVar.a(0, ki6.M0(2131746003, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        udbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        udbVar.a(0, ((d44) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        udbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    f44 f44Var = (f44) view;
                    int i7 = this.x.get(i3);
                    int i8 = q34Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        d44Var = (d44) arrayList.get(i7);
                    }
                    if (d44Var != null) {
                        f44Var.a.setText("+" + ((d44Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            h44 h44Var = (h44) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            d44 d44Var2 = (d44) arrayList.get(length);
            int i9 = length - 1;
            d44 d44Var3 = i9 >= 0 ? (d44) arrayList.get(i9) : null;
            if (d44Var2 == null || !d44Var2.g || (d44Var3 != null && !d44Var3.e && d44Var3.f && !ilc.h(i4).p())) {
                z = false;
            }
            if (d44Var2 != null && d44Var2.d != null) {
                sy6.d0(i4).n0(d44Var2.d, false);
                d44Var2.d = null;
            }
            lt8 lt8Var = h44Var.r;
            if (d44Var2 != null) {
                h44Var.x = d44Var2;
                h44Var.y = z;
                h44Var.d.l(d44Var2.b.title, false);
                h44Var.e.setVisibility(d44Var2.i ? 0 : 8);
                if (!d44Var2.f || d44Var2.b.official) {
                    lt8Var.b(ki6.M0(2131743434, null), new g44(h44Var, b), false);
                } else {
                    lt8Var.b(ki6.M0(2131745721, null), new g44(h44Var, b2), false);
                }
                h44Var.a(false);
                return;
            }
            return;
        }
        y44 y44Var = (y44) view;
        y44Var.a = i3;
        y44Var.e = null;
        if (p54Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = p54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = p54Var.getRecentEmoji().get(i3);
            if (str3 != null && str3.startsWith("animated_")) {
                try {
                    l = Long.valueOf(Long.parseLong(str3.substring(9)));
                    str = null;
                } catch (Exception unused2) {
                }
                str2 = str;
                document = null;
            }
            str = str3;
            l = null;
            str2 = str;
            document = null;
        } else {
            int i10 = 0;
            while (true) {
                String[][] strArr2 = l04.e;
                if (i10 >= 8) {
                    str = null;
                    break;
                }
                String[] strArr3 = strArr2[i10];
                int length2 = strArr3.length + 1;
                int i11 = (i3 - size) - 1;
                if (i11 < 0 || i3 >= size + length2) {
                    size += length2;
                    i10++;
                } else {
                    str = strArr3[i11];
                    String str4 = (String) ry3.j.get(str);
                    if (str4 != null) {
                        String c = p54.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = ilc.h(i4).p();
                int i12 = q34Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    d44 d44Var4 = (d44) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((d44Var4.f && !d44Var4.g && (d44Var4.e || p)) || d44Var4.h) ? d44Var4.c.size() : Math.min(i12, d44Var4.c.size());
                    int i14 = y44Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        y44Var.e = d44Var4;
                        TLRPC.Document document2 = (TLRPC.Document) d44Var4.c.get(i2);
                        document = document2;
                        l = document2 == null ? null : Long.valueOf(document2.id);
                    }
                }
            }
            l = null;
            document = null;
            z = false;
        }
        if (l != null) {
            y44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            y44Var.a(null, z);
            if (y44Var.getSpan() == null || y44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    y44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                } else {
                    y44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            y44Var.setPadding(0, 0, 0, 0);
            y44Var.a(ry3.f(str), z);
            y44Var.setSpan(null);
        }
        y44Var.setTag(str2);
        y44Var.setContentDescription(str);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        p54 p54Var = this.G;
        if (i == 0) {
            view = new y44(p54Var.getContext());
        } else if (i == 1) {
            udb udbVar = new udb(p54Var.getContext(), true, false, p54Var.a2, p54Var.j2);
            udbVar.setOnIconClickListener(new vh3(this, (byte) 8));
            view = udbVar;
        } else if (i == 3) {
            view = new e44(p54Var, p54Var.getContext());
        } else if (i == 4) {
            Context context = p54Var.getContext();
            n54 n54Var = new n54(p54Var, true);
            p54Var.U = n54Var;
            cv cvVar = new cv(p54Var, context, n54Var);
            cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            cvVar.setClipToPadding(false);
            cvVar.i(new js1((byte) 2));
            cvVar.setOnItemClickListener(new u(this, (byte) 24));
            view = cvVar;
        } else if (i == 5) {
            view = new h44(p54Var, p54Var.getContext());
        } else if (i != 6) {
            View view2 = new View(p54Var.getContext());
            view2.setLayoutParams(new tg9(-1, p54Var.c1));
            view = view2;
        } else {
            Context context2 = p54Var.getContext();
            cyb cybVar = p54Var.a2;
            f44 f44Var = new f44(context2);
            TextView textView = new TextView(context2);
            f44Var.a = textView;
            textView.setTextSize(1, 13.0f);
            izb.X(textView, gyb.X5, cybVar);
            int M = bm.M(11.0f);
            int i2 = gyb.Ff;
            ShapeDrawable Y = gyb.Y(M, hp2.o(gyb.u0(i2, cybVar), 99));
            ezb g = izb.g(i2, 99);
            textView.setBackground(Y);
            izb.j(textView, Y, g, null, cybVar);
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(6.0f), bm.M(1.66f), bm.M(6.0f), bm.M(2.0f));
            f44Var.addView(textView, l3f.e(-2, -2, 17));
            view = f44Var;
        }
        return new qf9(view);
    }
}
