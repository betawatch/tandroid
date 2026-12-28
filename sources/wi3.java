// default package

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wi3 {
    public final xi3 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public HashMap f;
    public CharSequence g;

    public wi3(xi3 xi3Var) {
        this.a = xi3Var;
    }

    public final void a(int i, xa7 xa7Var, tub tubVar) {
        int i2;
        ArrayList arrayList;
        long j;
        boolean z;
        int i3;
        boolean z2;
        int j1 = (xa7Var == null || tubVar == null) ? 0 : xa7Var.j1();
        if (this.b != j1 || this.e) {
            this.f = null;
            this.c = 0;
            this.d = false;
            this.e = false;
            this.b = j1;
            TextPaint textPaint = aje.C0[0];
            if (tubVar != null) {
                ArrayList m = gj7.w1(i).m4.m(tubVar.id);
                if (m == null || m.isEmpty()) {
                    if (gj7.w1(i).m4.f(tubVar.id)) {
                        this.g = ki6.M0(pe2.p0(tubVar) ? 2131747759 : 2131747706, null);
                        return;
                    }
                    gj7.w1(i).m4.o(0, tubVar.id, true);
                    this.g = ki6.M0(2131748418, null);
                    this.e = true;
                    return;
                }
                ArrayList arrayList2 = new ArrayList(m);
                Collections.sort(arrayList2, Comparator$-CC.comparingInt(new tn((byte) 4)));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (xa7Var == null || pe2.p0(tubVar)) {
                    i2 = 1;
                    arrayList = arrayList2;
                    j = 0;
                    z = false;
                    i3 = 0;
                } else {
                    j = xa7.j2(i, xa7Var.k, true, false);
                    i2 = 1;
                    arrayList = arrayList2;
                    TLRPC.TL_forumTopic g = gj7.w1(i).m4.g(tubVar.id, j);
                    if (g != null) {
                        CharSequence j2 = kt4.j(g, textPaint, null);
                        spannableStringBuilder.append(j2);
                        i3 = g.unread_count > 0 ? j2.length() : 0;
                        this.c = j2.length();
                        if (xa7Var.b4()) {
                            this.d = false;
                            z2 = false;
                        } else {
                            z2 = g.unread_count > 0;
                            this.d = z2;
                        }
                    } else {
                        this.d = false;
                        z2 = false;
                        i3 = 0;
                    }
                    if (z2) {
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(new vi3(nm.M(3.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 0);
                        z = true;
                    } else {
                        z = false;
                    }
                }
                if (pe2.p0(tubVar)) {
                    this.f = new HashMap();
                    int i4 = 0;
                    while (i4 < Math.min(4, arrayList.size())) {
                        if (spannableStringBuilder.length() != 0) {
                            spannableStringBuilder.append((CharSequence) "  ");
                        }
                        ArrayList arrayList3 = arrayList;
                        long n = fj3.n(((TLRPC.TL_forumTopic) arrayList3.get(i4)).from_id);
                        fe0 fe0Var = new fe0(i, this.a);
                        fe0Var.h = false;
                        fe0Var.c(n);
                        this.f.put(Long.valueOf(n), fe0Var);
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(fj3.k(b6f.w0, n));
                        valueOf.insert(0, (CharSequence) "  ");
                        valueOf.setSpan(fe0Var, 0, i2, 33);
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
                            spannableStringBuilder.append(kt4.j((TLRPC.ForumTopic) arrayList4.get(i5), textPaint, null));
                            z3 = false;
                        }
                    }
                }
                if (i3 > 0) {
                    Typeface o = nm.o();
                    int i6 = aje.R8;
                    a3f a3fVar = new a3f();
                    a3fVar.a = o;
                    a3fVar.c = i6;
                    a3fVar.b = aje.v0(null, i6, false);
                    spannableStringBuilder.setSpan(a3fVar, 0, Math.min(spannableStringBuilder.length(), i3 + 2), 0);
                }
                this.g = spannableStringBuilder;
            }
        }
    }
}
