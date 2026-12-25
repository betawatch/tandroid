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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y74 extends tn9 {
    public int H;
    public int I;
    public final /* synthetic */ n94 J;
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

    public y74(n94 n94Var) {
        this.J = n94Var;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 0 || i == 4 || i == 3 || i == 6;
    }

    public final void E(int i, View view) {
        n94 n94Var = this.J;
        ArrayList arrayList = n94Var.u1;
        int i2 = this.x.get(i);
        if (i2 < 0 || i2 >= arrayList.size()) {
            return;
        }
        b84 b84Var = (b84) arrayList.get(i2);
        if (b84Var.h) {
            return;
        }
        byte b = 0;
        boolean z = i2 + 1 == arrayList.size();
        int intValue = ((Integer) this.y.get(i2)).intValue();
        n94Var.s1.add(Long.valueOf(b84Var.b.id));
        boolean z2 = yuc.h(n94Var.g1).p() || n94Var.Y0;
        int i3 = n94Var.U.J * 3;
        int size = ((b84Var.f && !b84Var.g && (b84Var.e || z2)) || b84Var.h) ? b84Var.c.size() : Math.min(i3, b84Var.c.size());
        Integer num = null;
        Integer valueOf = b84Var.c.size() > i3 ? Integer.valueOf(intValue + 1 + size) : null;
        b84Var.h = true;
        int size2 = b84Var.c.size() - size;
        if (size2 > 0) {
            valueOf = Integer.valueOf(intValue + 1 + size);
            num = Integer.valueOf(size2);
        }
        G(false);
        H();
        if (valueOf == null || num == null) {
            return;
        }
        n94Var.u2 = view;
        n94Var.v2 = valueOf.intValue();
        n94Var.w2 = num.intValue() + valueOf.intValue();
        n94Var.x2 = SystemClock.elapsedRealtime();
        p(valueOf.intValue(), num.intValue());
        g(valueOf.intValue());
        if (z) {
            n94Var.post(new x74(this, num.intValue() > i3 / 2 ? 1.5f : 4.0f, valueOf.intValue(), b));
        }
    }

    public final void F(boolean z) {
        n94 n94Var = this.J;
        ArrayList arrayList = n94Var.r1;
        if (n94Var.V2) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.n);
        i57 e0 = i57.e0(n94Var.g1);
        ArrayList arrayList3 = e0.w0[1];
        arrayList.clear();
        int size = arrayList3.size();
        for (int i = 0; i < size; i++) {
            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList3.get(i);
            if (!e0.E0(stickerSetCovered.set.id, true) || n94Var.t1.contains(Long.valueOf(stickerSetCovered.set.id))) {
                arrayList.add(stickerSetCovered);
            }
        }
        G(z);
        H();
        l94 l94Var = n94Var.a0;
        if (l94Var != null) {
            l94Var.f();
        }
        wd8.a(new x82(this, arrayList2, (byte) 2), false).c(this);
    }

    public final void G(boolean z) {
        ArrayList arrayList;
        boolean z2;
        TLRPC.StickerSet stickerSet;
        TLRPC.TL_messages_stickerSet b0;
        n94 n94Var = this.J;
        ArrayList arrayList2 = n94Var.r1;
        ArrayList arrayList3 = n94Var.s1;
        int i = n94Var.g1;
        ArrayList arrayList4 = n94Var.u1;
        arrayList4.clear();
        if (n94Var.g2) {
            i57 e0 = i57.e0(i);
            if (z || (arrayList = this.h) == null) {
                arrayList = new ArrayList(e0.u0(5));
                this.h = arrayList;
            }
            boolean z3 = yuc.h(i).p() || n94Var.Y0;
            TLRPC.ChatFull chatFull = n94Var.N1;
            if (chatFull != null && (stickerSet = chatFull.emojiset) != null && (b0 = e0.b0(stickerSet)) != null) {
                b84 b84Var = new b84();
                b84Var.b = n94Var.N1.emojiset;
                b84Var.c = new ArrayList(b0.documents);
                b84Var.e = true;
                b84Var.f = true;
                b84Var.g = false;
                b84Var.h = true;
                b84Var.i = true;
                arrayList4.add(b84Var);
                TLRPC.StickerSet stickerSet2 = b84Var.b;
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
                    if (tL_messages_stickerSet2 != null && !qh7.g4(tL_messages_stickerSet2)) {
                        b84 b84Var2 = new b84();
                        b84Var2.b = tL_messages_stickerSet2.set;
                        b84Var2.c = new ArrayList(tL_messages_stickerSet2.documents);
                        b84Var2.e = true;
                        b84Var2.f = e0.E0(tL_messages_stickerSet2.set.id, true);
                        b84Var2.g = false;
                        b84Var2.h = true;
                        arrayList4.add(b84Var2);
                        arrayList.remove(i3);
                        i3--;
                    }
                    i3++;
                }
            }
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) arrayList.get(i4);
                if (z3) {
                    b84 b84Var3 = new b84();
                    TLRPC.StickerSet stickerSet3 = tL_messages_stickerSet3.set;
                    b84Var3.b = stickerSet3;
                    b84Var3.c = tL_messages_stickerSet3.documents;
                    b84Var3.e = false;
                    b84Var3.f = e0.E0(stickerSet3.id, true);
                    b84Var3.g = false;
                    b84Var3.h = true;
                    arrayList4.add(b84Var3);
                } else {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    if (tL_messages_stickerSet3 != null && tL_messages_stickerSet3.documents != null) {
                        for (int i5 = 0; i5 < tL_messages_stickerSet3.documents.size(); i5++) {
                            boolean y3 = qh7.y3(tL_messages_stickerSet3.documents.get(i5));
                            ArrayList<TLRPC.Document> arrayList7 = tL_messages_stickerSet3.documents;
                            if (y3) {
                                arrayList5.add(arrayList7.get(i5));
                            } else {
                                arrayList6.add(arrayList7.get(i5));
                            }
                        }
                    }
                    if (arrayList5.size() > 0) {
                        b84 b84Var4 = new b84();
                        b84Var4.b = tL_messages_stickerSet3.set;
                        b84Var4.c = new ArrayList(arrayList5);
                        b84Var4.e = true;
                        b84Var4.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        b84Var4.g = false;
                        b84Var4.h = true;
                        arrayList4.add(b84Var4);
                    }
                    if (arrayList6.size() > 0) {
                        b84 b84Var5 = new b84();
                        b84Var5.b = tL_messages_stickerSet3.set;
                        b84Var5.c = new ArrayList(arrayList6);
                        b84Var5.e = false;
                        b84Var5.f = e0.E0(tL_messages_stickerSet3.set.id, true);
                        b84Var5.g = false;
                        b84Var5.h = arrayList3.contains(Long.valueOf(b84Var5.b.id));
                        arrayList4.add(b84Var5);
                    }
                }
            }
            for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList2.get(i6);
                b84 b84Var6 = new b84();
                b84Var6.f = e0.E0(stickerSetCovered.set.id, true);
                TLRPC.StickerSet stickerSet4 = stickerSetCovered.set;
                b84Var6.b = stickerSet4;
                if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                    b84Var6.c = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                    TLRPC.TL_messages_stickerSet n0 = e0.n0(i57.c0(stickerSet4), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                    if (n0 != null) {
                        b84Var6.c = n0.documents;
                    } else {
                        b84Var6.d = i57.c0(stickerSetCovered.set);
                    }
                } else {
                    b84Var6.c = stickerSetCovered.covers;
                }
                ArrayList arrayList8 = b84Var6.c;
                if (arrayList8 != null && !arrayList8.isEmpty()) {
                    int i7 = 0;
                    while (true) {
                        if (i7 >= b84Var6.c.size()) {
                            z2 = false;
                            break;
                        } else {
                            if (!qh7.y3((TLRPC.Document) b84Var6.c.get(i7))) {
                                z2 = true;
                                break;
                            }
                            i7++;
                        }
                    }
                    b84Var6.e = !z2;
                    b84Var6.h = arrayList3.contains(Long.valueOf(b84Var6.b.id));
                    b84Var6.g = true;
                    arrayList4.add(b84Var6);
                }
            }
            t74 t74Var = n94Var.M;
            if (t74Var != null) {
                t74Var.p(n94Var.getEmojipacks());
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
        throw new UnsupportedOperationException("Method not decompiled: y74.H():void");
    }

    @Override // zn9
    public final int b() {
        return this.H;
    }

    @Override // zn9
    public final long c(int i) {
        return i;
    }

    @Override // zn9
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
            char[] cArr = l44.a;
            return i2 >= 8 ? 5 : 1;
        }
        if (this.J.h0 && i == 0) {
            return 2;
        }
        if (this.w.indexOfKey(i) >= 0) {
            return 3;
        }
        return this.x.indexOfKey(i) >= 0 ? 6 : 0;
    }

    @Override // zn9
    public final void f() {
        F(false);
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        String str;
        String str2;
        Long l;
        TLRPC.Document document;
        int i2;
        int i3 = i;
        n94 n94Var = this.J;
        String[] strArr = n94Var.e1;
        p74 p74Var = n94Var.U;
        int i4 = n94Var.g1;
        ArrayList arrayList = n94Var.u1;
        int i5 = vo9Var.f;
        View view = vo9Var.a;
        boolean z = true;
        b84 b84Var = null;
        if (i5 != 0) {
            SparseIntArray sparseIntArray = this.r;
            if (i5 == 1) {
                lmb lmbVar = (lmb) view;
                lmbVar.getClass();
                int i6 = sparseIntArray.get(i3);
                if (i3 == this.c) {
                    lmbVar.b(uo6.M0(2131750758, null), R.drawable.msg_close, uo6.M0(2131754895, null), 0, 0);
                    return;
                }
                if (i3 == this.f) {
                    lmbVar.a(0, uo6.M0(2131745925, null));
                    return;
                } else {
                    if (i6 < strArr.length) {
                        lmbVar.a(0, strArr[i6]);
                        return;
                    }
                    try {
                        lmbVar.a(0, ((b84) arrayList.get(i6 - strArr.length)).b.title);
                        return;
                    } catch (Exception unused) {
                        lmbVar.a(0, "");
                        return;
                    }
                }
            }
            byte b = 6;
            byte b2 = 5;
            if (i5 != 5) {
                if (i5 == 6) {
                    d84 d84Var = (d84) view;
                    int i7 = this.x.get(i3);
                    int i8 = p74Var.J * 3;
                    if (i7 >= 0 && i7 < arrayList.size()) {
                        b84Var = (b84) arrayList.get(i7);
                    }
                    if (b84Var != null) {
                        d84Var.a.setText("+" + ((b84Var.c.size() - i8) + 1));
                        return;
                    }
                    return;
                }
                return;
            }
            f84 f84Var = (f84) view;
            int length = sparseIntArray.get(i3) - strArr.length;
            b84 b84Var2 = (b84) arrayList.get(length);
            int i9 = length - 1;
            b84 b84Var3 = i9 >= 0 ? (b84) arrayList.get(i9) : null;
            if (b84Var2 == null || !b84Var2.g || (b84Var3 != null && !b84Var3.e && b84Var3.f && !yuc.h(i4).p())) {
                z = false;
            }
            if (b84Var2 != null && b84Var2.d != null) {
                i57.e0(i4).o0(b84Var2.d, false);
                b84Var2.d = null;
            }
            r09 r09Var = f84Var.r;
            if (b84Var2 != null) {
                f84Var.x = b84Var2;
                f84Var.y = z;
                f84Var.d.l(b84Var2.b.title, false);
                f84Var.e.setVisibility(b84Var2.i ? 0 : 8);
                if (!b84Var2.f || b84Var2.b.official) {
                    r09Var.b(uo6.M0(2131743325, null), new e84(f84Var, b), false);
                } else {
                    r09Var.b(uo6.M0(2131745643, null), new e84(f84Var, b2), false);
                }
                f84Var.a(false);
                return;
            }
            return;
        }
        w84 w84Var = (w84) view;
        w84Var.a = i3;
        w84Var.e = null;
        if (n94Var.h0) {
            i3--;
        }
        if (this.f >= 0) {
            i3--;
        }
        if (this.d >= 0) {
            i3 -= 2;
        }
        int size = n94Var.getRecentEmoji().size();
        if (i3 < size) {
            String str3 = n94Var.getRecentEmoji().get(i3);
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
                String[][] strArr2 = l44.e;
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
                    String str4 = (String) s24.j.get(str);
                    if (str4 != null) {
                        String c = n94.c(str, str4);
                        str2 = str;
                        str = c;
                    }
                }
            }
            str2 = str;
            if (str2 == null) {
                boolean p = yuc.h(i4).p();
                int i12 = p74Var.J * 3;
                int i13 = 0;
                while (true) {
                    ArrayList arrayList2 = this.y;
                    if (i13 >= arrayList2.size()) {
                        break;
                    }
                    b84 b84Var4 = (b84) arrayList.get(i13);
                    int intValue = ((Integer) arrayList2.get(i13)).intValue() + 1;
                    int size2 = ((b84Var4.f && !b84Var4.g && (b84Var4.e || p)) || b84Var4.h) ? b84Var4.c.size() : Math.min(i12, b84Var4.c.size());
                    int i14 = w84Var.a;
                    if (i14 < intValue || (i2 = i14 - intValue) >= size2) {
                        i13++;
                    } else {
                        w84Var.e = b84Var4;
                        TLRPC.Document document2 = (TLRPC.Document) b84Var4.c.get(i2);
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
            w84Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
            w84Var.a(null, z);
            if (w84Var.getSpan() == null || w84Var.getSpan().getDocumentId() != l.longValue()) {
                if (document != null) {
                    w84Var.b(new co(document, (Paint.FontMetricsInt) null), n94Var.c);
                } else {
                    w84Var.b(new co(l.longValue(), (Paint.FontMetricsInt) null), n94Var.c);
                }
            }
        } else {
            w84Var.setPadding(0, 0, 0, 0);
            w84Var.a(s24.f(str), z);
            w84Var.b(null, n94Var.c);
        }
        w84Var.setTag(str2);
        w84Var.setContentDescription(str);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        n94 n94Var = this.J;
        if (i != 0) {
            byte b = 1;
            if (i == 1) {
                lmb lmbVar = new lmb(n94Var.getContext(), true, false, n94Var.d2, n94Var.l2);
                lmbVar.setOnIconClickListener(new vk3(this, (byte) 9));
                view = lmbVar;
            } else if (i == 3) {
                view = new c84(n94Var, n94Var.getContext());
            } else if (i == 4) {
                Context context = n94Var.getContext();
                l94 l94Var = new l94(n94Var, true);
                n94Var.a0 = l94Var;
                ew ewVar = new ew(n94Var, context, l94Var);
                ewVar.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
                ewVar.setClipToPadding(false);
                ewVar.i(new wm3(b));
                ewVar.setOnItemClickListener(new t(this, (byte) 25));
                view = ewVar;
            } else if (i == 5) {
                view = new f84(n94Var, n94Var.getContext());
            } else if (i != 6) {
                View view2 = new View(n94Var.getContext());
                view2.setLayoutParams(new ho9(-1, n94Var.f1));
                view = view2;
            } else {
                Context context2 = n94Var.getContext();
                z6c z6cVar = n94Var.d2;
                d84 d84Var = new d84(context2);
                TextView textView = new TextView(context2);
                d84Var.a = textView;
                textView.setTextSize(1, 13.0f);
                f8c.X(textView, d7c.X5, z6cVar);
                int M = cn.M(11.0f);
                int i2 = d7c.Ff;
                ShapeDrawable Z = d7c.Z(M, mr2.p(d7c.u0(i2, z6cVar), 99));
                b8c g = f8c.g(i2, 99);
                textView.setBackground(Z);
                f8c.j(textView, Z, g, null, z6cVar);
                textView.setTypeface(cn.o());
                textView.setPadding(cn.M(6.0f), cn.M(1.66f), cn.M(6.0f), cn.M(2.0f));
                d84Var.addView(textView, eff.e(-2, -2, 17));
                view = d84Var;
            }
        } else {
            view = new w84(n94Var.getContext());
        }
        return new en9(view);
    }
}
