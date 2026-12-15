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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class y34 extends cg9 {
    public int E;
    public int F;
    public final /* synthetic */ o54 G;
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

    public y34(o54 o54Var) {
        this.G = o54Var;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        int i = eh9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        o54 o54Var = this.G;
        ArrayList arrayList = o54Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        c44 c44Var = (c44) arrayList.get(i2);
        if (c44Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        o54Var.p1.add(Long.valueOf(c44Var.b.id));
        boolean z2 = dlc.h(o54Var.d1).p() || o54Var.V0;
        int i3 = o54Var.R.J * 3;
        int size = ((c44Var.f && !c44Var.g && (c44Var.e || z2)) || c44Var.h) ? c44Var.c.size() : Math.min(i3, c44Var.c.size());
        Integer num = null;
        Integer valueOf = c44Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        c44Var.h = true;
        int size2 = c44Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        o54Var.s2 = view;
        o54Var.t2 = valueOf.intValue();
        o54Var.u2 = num.intValue() + valueOf.intValue();
        o54Var.v2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            o54Var.post(new x34(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        o54 o54Var = this.G;
        ArrayList arrayList = o54Var.o1;
        if (o54Var.T2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        py6 d0 = py6.d0(o54Var.d1);
        ArrayList arrayList3 = d0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!d0.D0(stickerSetCovered.set.id, true) || o54Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        m54 m54Var = o54Var.U;
        if (m54Var != null) {
            m54Var.f();
        }
        q68.a(new z62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet a0;
        o54 o54Var = this.G;
        ArrayList arrayList2 = o54Var.o1;
        ArrayList arrayList3 = o54Var.p1;
        int i = o54Var.d1;
        ArrayList arrayList4 = o54Var.r1;
        arrayList4.clear();
        if (o54Var.d2) {
            py6 d0 = py6.d0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(d0.t0(5));
                this.h = arrayList;
            }
            boolean z3 = dlc.h(i).p() || o54Var.V0;
            TLRPC.ChatFull chatFull = o54Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (a0 = d0.a0(stickerSet)) != null) {
                c44 c44Var = new c44();
                c44Var.b = o54Var.K1.emojiset;
                c44Var.c = new ArrayList(a0.documents);
                c44Var.e = true;
                c44Var.f = true;
                c44Var.g = false;
                c44Var.h = true;
                c44Var.i = true;
                arrayList4.add(c44Var);
                TLRPC.StickerSet stickerSet2 = c44Var.b;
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
                    if (tL_messages_stickerSet2 != null && !ab7.W3(tL_messages_stickerSet2)) {
                        c44 c44Var2 = new c44();
                        c44Var2.b = tL_messages_stickerSet2.set;
                        c44Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        c44Var2.e = true;
                        c44Var2.f = d0.D0(tL_messages_stickerSet2.set.id, true);
                        c44Var2.g = false;
                        c44Var2.h = true;
                        arrayList4.add(c44Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    c44 c44Var3 = new c44();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    c44Var3.b = stickerSet3;
                    c44Var3.c = tL_messages_stickerSet3.documents;
                    c44Var3.e = false;
                    c44Var3.f = d0.D0(stickerSet3.id, true);
                    c44Var3.g = false;
                    c44Var3.h = true;
                    arrayList4.add(c44Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean o3 = ab7.o3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (o3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        c44 c44Var4 = new c44();
                        c44Var4.b = tL_messages_stickerSet3.set;
                        c44Var4.c = new ArrayList(arrayList5);
                        c44Var4.e = true;
                        c44Var4.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        c44Var4.g = false;
                        c44Var4.h = true;
                        arrayList4.add(c44Var4);
                    }
                    if (arrayList6.size() > 0) {
                        c44 c44Var5 = new c44();
                        c44Var5.b = tL_messages_stickerSet3.set;
                        c44Var5.c = new ArrayList(arrayList6);
                        c44Var5.e = false;
                        c44Var5.f = d0.D0(tL_messages_stickerSet3.set.id, true);
                        c44Var5.g = false;
                        c44Var5.h = arrayList3.contains(Long.valueOf(c44Var5.b.id));
                        arrayList4.add(c44Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                c44 c44Var6 = new c44();
                c44Var6.f = d0.D0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                c44Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    c44Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet m0 = d0.m0(py6.b0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (m0 != null) {
                        c44Var6.c = m0.documents;
                    } else {
                        c44Var6.d = py6.b0(stickerSetCovered.set);
                    }
                } else {
                    c44Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = c44Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= c44Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!ab7.o3((TLRPC.Document) c44Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    c44Var6.e = !z2;
                    c44Var6.h = arrayList3.contains(Long.valueOf(c44Var6.b.id));
                    c44Var6.g = true;
                    arrayList4.add(c44Var6);
                }
            }
            t34 t34Var = o54Var.J;
            if (t34Var != null) {
                t34Var.p(o54Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: y34.H():void");
    }

    @Override // ig9
    public final int b() {
        return this.E;
    }

    @Override // ig9
    public final long c(int i) {
        return i;
    }

    @Override // ig9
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
            char[] cArr = k04.a;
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

    @Override // ig9
    public final void f() {
        F(false);
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        o54 o54Var = this.G;
        String[] strArr = o54Var.b1;
        p34 p34Var = o54Var.R;
        int i4 = o54Var.d1;
        ArrayList arrayList = o54Var.r1;
        int i5 = eh9Var.f;
        View view = eh9Var.a;
        boolean z = true;
        c44 c44Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                rdb rdbVar = (rdb) view;
                rdbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    rdbVar.b(hi6.M0(2131750794, null), R.drawable.msg_close, hi6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    rdbVar.a(0, hi6.M0(2131746003, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        rdbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        rdbVar.a(0, ((c44) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        rdbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    e44 e44Var = (e44) view;
                    int i7 = this.x.get(i3);
                    int i8 = p34Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        c44Var = (c44) arrayList.get(i7);
                    }
                    if (c44Var != null) {
                        e44Var.a.setText("+" + ((c44Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            g44 g44Var = (g44) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            c44 c44Var2 = (c44) arrayList.get(length);
            int i9 = length - 1;
            c44 c44Var3 = i9 >= 0 ? (c44) arrayList.get(i9) : null;
            if (c44Var2 == null || !c44Var2.g || (c44Var3 != null && !c44Var3.e && c44Var3.f && !dlc.h(i4).p())) {
                z = false;
            }
            if (c44Var2 != null && c44Var2.d != null) {
                py6.d0(i4).n0(c44Var2.d, false);
                c44Var2.d = null;
            }
            it8 it8Var = g44Var.r;
            if (c44Var2 != null) {
                g44Var.x = c44Var2;
                g44Var.y = z;
                g44Var.d.l(c44Var2.b.title, false);
                g44Var.e.setVisibility(c44Var2.i ? 0 : 8);
                if (!c44Var2.f || c44Var2.b.official) {
                    it8Var.b(hi6.M0(2131743434, null), new f44(g44Var, b), false);
                } else {
                    it8Var.b(hi6.M0(2131745721, null), new f44(g44Var, b2), false);
                }
                g44Var.a(false);
                return;
            }
            return;
        }
        x44 x44Var = (x44) view;
        x44Var.a = i3;
        x44Var.e = null;
        if (o54Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = o54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = o54Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = k04.e;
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
                    String str4 = (String) qy3.j.get(str);
                    if (str4 != null) {
                        String c = o54.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = dlc.h(i4).p();
                int i12 = p34Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    c44 c44Var4 = (c44) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((c44Var4.f && !c44Var4.g && (c44Var4.e || p)) || c44Var4.h) ? c44Var4.c.size() : Math.min(i12, c44Var4.c.size());
                    int i14 = x44Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        x44Var.e = c44Var4;
                        TLRPC.Document document2 = (TLRPC.Document) c44Var4.c.get(i2);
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
            x44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            x44Var.a(null, z);
            if (x44Var.getSpan() == null || x44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    x44Var.setSpan(new bn(document, (Paint.FontMetricsInt) null));
                } else {
                    x44Var.setSpan(new bn(l.longValue(), (Paint.FontMetricsInt) null));
                }
            }
        } else {
            x44Var.setPadding(0, 0, 0, 0);
            x44Var.a(qy3.f(str), z);
            x44Var.setSpan(null);
        }
        x44Var.setTag(str2);
        x44Var.setContentDescription(str);
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View view;
        o54 o54Var = this.G;
        if (i == 0) {
            view = new x44(o54Var.getContext());
        } else if (i == 1) {
            rdb rdbVar = new rdb(o54Var.getContext(), true, false, o54Var.a2, o54Var.j2);
            rdbVar.setOnIconClickListener(new vh3(this, (byte) 8));
            view = rdbVar;
        } else if (i == 3) {
            view = new d44(o54Var, o54Var.getContext());
        } else if (i == 4) {
            Context context = o54Var.getContext();
            m54 m54Var = new m54(o54Var, true);
            o54Var.U = m54Var;
            cv cvVar = new cv(o54Var, context, m54Var);
            cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            cvVar.setClipToPadding(false);
            cvVar.i(new js1((byte) 2));
            cvVar.setOnItemClickListener(new u(this, (byte) 24));
            view = cvVar;
        } else if (i == 5) {
            view = new g44(o54Var, o54Var.getContext());
        } else if (i != 6) {
            View view2 = new View(o54Var.getContext());
            view2.setLayoutParams(new qg9(-1, o54Var.c1));
            view = view2;
        } else {
            Context context2 = o54Var.getContext();
            yxb yxbVar = o54Var.a2;
            e44 e44Var = new e44(context2);
            TextView textView = new TextView(context2);
            e44Var.a = textView;
            textView.setTextSize(1, 13.0f);
            ezb.X(textView, cyb.X5, yxbVar);
            int M = bm.M(11.0f);
            int i2 = cyb.Ff;
            ShapeDrawable Y = cyb.Y(M, hp2.o(cyb.u0(i2, yxbVar), 99));
            azb g = ezb.g(i2, 99);
            textView.setBackground(Y);
            ezb.j(textView, Y, g, null, yxbVar);
            textView.setTypeface(bm.o());
            textView.setPadding(bm.M(6.0f), bm.M(1.66f), bm.M(6.0f), bm.M(2.0f));
            e44Var.addView(textView, h3f.e(-2, -2, 17));
            view = e44Var;
        }
        return new nf9(view);
    }
}
