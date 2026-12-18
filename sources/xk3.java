// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xk3 {
    public final yk3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public xk3(yk3 yk3Var) {
        this.a = yk3Var;
    }

    public final void a(int i, ug7 ug7Var, TLRPC.Chat chat) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int f1 = (ug7Var == null || chat == null) ? 0 : ug7Var.f1();
        if (this.b != f1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = f1;
            TextPaint textPaint = j6c.C0[0];
            if (chat != null) {
                ArrayList l = ep7.s1(i).m4.l(chat.id);
                if (l == null || l.isEmpty()) {
                    if (ep7.s1(i).m4.e(chat.id)) {
                        this.g = on6.M0(dg2.p0(chat) ? 2131747800 : 2131747747, null);
                        return;
                    }
                    ep7.s1(i).m4.n(0, chat.id, true);
                    this.g = on6.M0(2131748461, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(l);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new in((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (ug7Var == null || dg2.p0(chat)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = ug7.e2(i, ug7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic f = ep7.s1(i).m4.f(chat.id, j);
                    if (f != null) {
                        CharSequence j2 = lw4.j(f, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = f.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (ug7Var.T3()) {
                            this.d = false;
                            z2 = false;
                        } else {
                            z2 = f.unread_count > 0;
                            this.d = z2;
                        }
                    } else {
                        this.d = false;
                        z2 = false;
                        i3 = 0;
                    }
                    if (z2) {
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(new wk3(cm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (dg2.p0(chat)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = gl3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        ae0 ae0Var = new ae0(i, this.a);
                        ae0Var.h = false;
                        ae0Var.c(n);
                        this.f.put(Long.valueOf(n), ae0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(gl3.k(ztc.w0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(ae0Var, 0, i2, 33);
                        spannableStringBuilder.append((CharSequence) valueOf);
                        i4++;
                        arrayList = arrayList3;
                        i2 = 1;
                    }
                } else {
                    ArrayList arrayList4 = arrayList;
                    boolean z3 = true;
                    for (int i5 = 0; i5 < Math.min(4, arrayList4.size()); i5++) {
                        TextPaint textPaint2 = textPaint;
                        if (((TLRPC.TL_forumTopic) arrayList4.get(i5)).id == j) {
                            textPaint = textPaint2;
                        } else {
                            if (spannableStringBuilder.length() != 0) {
                                if (z3 && z) {
                                    spannableStringBuilder.append((CharSequence) " ");
                                } else {
                                    spannableStringBuilder.append((CharSequence) ", ");
                                }
                            }
                            textPaint = textPaint2;
                            spannableStringBuilder.append(lw4.j((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = cm.o();
                    int i6 = j6c.R8;
                    wqc wqcVar = new wqc();
                    wqcVar.a = o;
                    wqcVar.c = i6;
                    wqcVar.b = j6c.v0(null, i6, false);
                    spannableStringBuilder.setSpan(wqcVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
