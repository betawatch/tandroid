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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class y34 extends ai9 {
    public int E;
    public int F;
    public final /* synthetic */ n54 G;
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

    public y34(n54 n54Var) {
        this.G = n54Var;
    }

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        int i = cj9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        n54 n54Var = this.G;
        ArrayList arrayList = n54Var.r1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        b44 b44Var = (b44) arrayList.get(i2);
        if (b44Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        n54Var.p1.add(Long.valueOf(b44Var.b.id));
        boolean z2 = znc.h(n54Var.d1).p() || n54Var.V0;
        int i3 = n54Var.R.J * 3;
        int size = ((b44Var.f && !b44Var.g && (b44Var.e || z2)) || b44Var.h) ? b44Var.c.size() : Math.min(i3, b44Var.c.size());
        Integer num = null;
        Integer valueOf = b44Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        b44Var.h = true;
        int size2 = b44Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        n54Var.r2 = view;
        n54Var.s2 = valueOf.intValue();
        n54Var.t2 = num.intValue() + valueOf.intValue();
        n54Var.u2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            n54Var.post(new x34(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        n54 n54Var = this.G;
        ArrayList arrayList = n54Var.o1;
        if (n54Var.S2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        uz6 e0 = uz6.e0(n54Var.d1);
        ArrayList arrayList3 = e0.t0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!e0.E0(stickerSetCovered.set.id, true) || n54Var.q1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        l54 l54Var = n54Var.U;
        if (l54Var != null) {
            l54Var.f();
        }
        kw7.a(new u62(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        n54 n54Var = this.G;
        ArrayList arrayList2 = n54Var.o1;
        ArrayList arrayList3 = n54Var.p1;
        int i = n54Var.d1;
        ArrayList arrayList4 = n54Var.r1;
        arrayList4.clear();
        if (n54Var.d2) {
            uz6 e0 = uz6.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            boolean z3 = znc.h(i).p() || n54Var.V0;
            TLRPC.ChatFull chatFull = n54Var.K1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                b44 b44Var = new b44();
                b44Var.b = n54Var.K1.emojiset;
                b44Var.c = new ArrayList(b0.documents);
                b44Var.e = true;
                b44Var.f = true;
                b44Var.g = false;
                b44Var.h = true;
                b44Var.i = true;
                arrayList4.add(b44Var);
                TLRPC.StickerSet stickerSet2 = b44Var.b;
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
                    if (tL_messages_stickerSet2 != null && !fc7.e4(tL_messages_stickerSet2)) {
                        b44 b44Var2 = new b44();
                        b44Var2.b = tL_messages_stickerSet2.set;
                        b44Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        b44Var2.e = true;
                        b44Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        b44Var2.g = false;
                        b44Var2.h = true;
                        arrayList4.add(b44Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    b44 b44Var3 = new b44();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    b44Var3.b = stickerSet3;
                    b44Var3.c = tL_messages_stickerSet3.documents;
                    b44Var3.e = false;
                    b44Var3.f = e0.E0(stickerSet3.id, true);
                    b44Var3.g = false;
                    b44Var3.h = true;
                    arrayList4.add(b44Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean w3 = fc7.w3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (w3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        b44 b44Var4 = new b44();
                        b44Var4.b = tL_messages_stickerSet3.set;
                        b44Var4.c = new ArrayList(arrayList5);
                        b44Var4.e = true;
                        b44Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        b44Var4.g = false;
                        b44Var4.h = true;
                        arrayList4.add(b44Var4);
                    }
                    if (arrayList6.size() > 0) {
                        b44 b44Var5 = new b44();
                        b44Var5.b = tL_messages_stickerSet3.set;
                        b44Var5.c = new ArrayList(arrayList6);
                        b44Var5.e = false;
                        b44Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        b44Var5.g = false;
                        b44Var5.h = arrayList3.contains(Long.valueOf(b44Var5.b.id));
                        arrayList4.add(b44Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                b44 b44Var6 = new b44();
                b44Var6.f = e0.E0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                b44Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    b44Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(uz6.c0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (n0 != null) {
                        b44Var6.c = n0.documents;
                    } else {
                        b44Var6.d = uz6.c0(stickerSetCovered.set);
                    }
                } else {
                    b44Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = b44Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= b44Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!fc7.w3((TLRPC.Document) b44Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    b44Var6.e = !z2;
                    b44Var6.h = arrayList3.contains(Long.valueOf(b44Var6.b.id));
                    b44Var6.g = true;
                    arrayList4.add(b44Var6);
                }
            }
            t34 t34Var = n54Var.J;
            if (t34Var != null) {
                t34Var.p(n54Var.getEmojipacks());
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

    @Override // gi9
    public final int b() {
        return this.E;
    }

    @Override // gi9
    public final long c(int i) {
        return i;
    }

    @Override // gi9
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

    @Override // gi9
    public final void f() {
        F(false);
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        n54 n54Var = this.G;
        String[] strArr = n54Var.b1;
        p34 p34Var = n54Var.R;
        int i4 = n54Var.d1;
        ArrayList arrayList = n54Var.r1;
        int i5 = cj9Var.f;
        View view = cj9Var.a;
        boolean z = true;
        b44 b44Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                pfb pfbVar = (pfb) view;
                pfbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    pfbVar.b(wi6.M0(2131750791, null), R.drawable.msg_close, wi6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    pfbVar.a(0, wi6.M0(2131745953, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        pfbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        pfbVar.a(0, ((b44) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        pfbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    d44 d44Var = (d44) view;
                    int i7 = this.x.get(i3);
                    int i8 = p34Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        b44Var = (b44) arrayList.get(i7);
                    }
                    if (b44Var != null) {
                        d44Var.a.setText("+" + ((b44Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            f44 f44Var = (f44) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            b44 b44Var2 = (b44) arrayList.get(length);
            int i9 = length - 1;
            b44 b44Var3 = i9 >= 0 ? (b44) arrayList.get(i9) : null;
            if (b44Var2 == null || !b44Var2.g || (b44Var3 != null && !b44Var3.e && b44Var3.f && !znc.h(i4).p())) {
                z = false;
            }
            if (b44Var2 != null && b44Var2.d != null) {
                uz6.e0(i4).o0(b44Var2.d, false);
                b44Var2.d = null;
            }
            cv8 cv8Var = f44Var.r;
            if (b44Var2 != null) {
                f44Var.x = b44Var2;
                f44Var.y = z;
                f44Var.d.l(b44Var2.b.title, false);
                f44Var.e.setVisibility(b44Var2.i ? 0 : 8);
                if (!b44Var2.f || b44Var2.b.official) {
                    cv8Var.b(wi6.M0(2131743353, null), new e44(f44Var, b), false);
                } else {
                    cv8Var.b(wi6.M0(2131745671, null), new e44(f44Var, b2), false);
                }
                f44Var.a(false);
                return;
            }
            return;
        }
        w44 w44Var = (w44) view;
        w44Var.a = i3;
        w44Var.e = null;
        if (n54Var.e0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = n54Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = n54Var.getRecentEmoji().get(i3);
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
                if (i10 >= r9) {
                    str = null;
                    break;
                }
                String[] strArr3 = strArr2[i10];
                int length2 = strArr3.length + 1;
                int i11 = (i3 - size) - 1;
                if (i11 < 0 || i3 >= size + length2) {
                    size += length2;
                    i10++;
                    r9 = 8;
                } else {
                    str = strArr3[i11];
                    String str4 = (String) sy3.j.get(str);
                    if (str4 != null) {
                        String a = n54.a(str, str4);
                        str2 = str;
                        str = a;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = znc.h(i4).p();
                int i12 = p34Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    b44 b44Var4 = (b44) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((b44Var4.f && !b44Var4.g && (b44Var4.e || p)) || b44Var4.h) ? b44Var4.c.size() : Math.min(i12, b44Var4.c.size());
                    int i14 = w44Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        w44Var.e = b44Var4;
                        TLRPC.Document document2 = (TLRPC.Document) b44Var4.c.get(i2);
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
            w44Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
            w44Var.a(null, z);
            if (w44Var.getSpan() == null || w44Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    w44Var.b(new bn(document, (Paint.FontMetricsInt) null), n54Var.c);
                } else {
                    w44Var.b(new bn(l.longValue(), (Paint.FontMetricsInt) null), n54Var.c);
                }
            }
        } else {
            w44Var.setPadding(0, 0, 0, 0);
            w44Var.a(sy3.f(str), z);
            w44Var.b(null, n54Var.c);
        }
        w44Var.setTag(str2);
        w44Var.setContentDescription(str);
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View view;
        n54 n54Var = this.G;
        if (i != 0) {
            byte b = 1;
            if (i == 1) {
                pfb pfbVar = new pfb(n54Var.getContext(), true, false, n54Var.a2, n54Var.i2);
                pfbVar.setOnIconClickListener(new th3(this, (byte) 8));
                view = pfbVar;
            } else if (i == 3) {
                view = new c44(n54Var, n54Var.getContext());
            } else if (i == 4) {
                Context context = n54Var.getContext();
                l54 l54Var = new l54(n54Var, true);
                n54Var.U = l54Var;
                cv cvVar = new cv(n54Var, context, l54Var);
                cvVar.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
                cvVar.setClipToPadding(false);
                cvVar.i(new ej3(b));
                cvVar.setOnItemClickListener(new u(this, (byte) 24));
                view = cvVar;
            } else if (i == 5) {
                view = new f44(n54Var, n54Var.getContext());
            } else if (i != 6) {
                View view2 = new View(n54Var.getContext());
                view2.setLayoutParams(new oi9(-1, n54Var.c1));
                view = view2;
            } else {
                Context context2 = n54Var.getContext();
                k0c k0cVar = n54Var.a2;
                d44 d44Var = new d44(context2);
                TextView textView = new TextView(context2);
                d44Var.a = textView;
                textView.setTextSize(1, 13.0f);
                r1c.X(textView, p0c.X5, k0cVar);
                int M = bm.M(11.0f);
                int i2 = p0c.Ff;
                ShapeDrawable Z = p0c.Z(M, fp2.p(p0c.u0(i2, k0cVar), 99));
                n1c g = r1c.g(i2, 99);
                textView.setBackground(Z);
                r1c.j(textView, Z, g, null, k0cVar);
                textView.setTypeface(bm.o());
                textView.setPadding(bm.M(6.0f), bm.M(1.66f), bm.M(6.0f), bm.M(2.0f));
                d44Var.addView(textView, n6f.e(-2, -2, 17));
                view = d44Var;
            }
        } else {
            view = new w44(n54Var.getContext());
        }
        return new lh9(view);
    }
}
