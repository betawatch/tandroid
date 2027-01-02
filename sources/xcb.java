// default package

import android.graphics.Paint;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xcb {
    public final ave a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public final d8a i;

    public xcb(ave aveVar, d8a d8aVar) {
        this.a = aveVar;
        this.i = d8aVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(md6.M0(2131743696, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(md6.M0(i, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01a6, code lost:
    
        r3 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x01ad, code lost:
    
        if (r8.document != null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01af, code lost:
    
        r8 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01b4, code lost:
    
        if (r3 == r8) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01b2, code lost:
    
        r8 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x01a9, code lost:
    
        r3 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0193, code lost:
    
        r2 = r2 | 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0191, code lost:
    
        if (r11 != (r8.photo == null ? r18 : r17)) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x01c3, code lost:
    
        if (r3 == (r8 != null ? r18 : r17)) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0125, code lost:
    
        if (r14.b == r3.b) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0180, code lost:
    
        if (r11.id != r12.id) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0195, code lost:
    
        r3 = r3.document;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0197, code lost:
    
        if (r3 == null) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0199, code lost:
    
        r11 = r8.document;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x019b, code lost:
    
        if (r11 == null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01a3, code lost:
    
        if (r3.id == r11.id) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(n57 n57Var) {
        float f;
        int i;
        int i2;
        int i3;
        int i4;
        g1d g1dVar;
        g1d g1dVar2;
        int i5;
        fec fecVar;
        fec fecVar2;
        int i6;
        int i7;
        a9c a9cVar;
        g1d g1dVar3 = (n57Var == null || (a9cVar = n57Var.k) == null) ? null : a9cVar.suggested_post;
        if (g1dVar3 == null) {
            return;
        }
        wk wkVar = s77.b(g1dVar3).a;
        ave aveVar = this.a;
        Paint c = aveVar != null ? aveVar.c("paintChatActionText3") : null;
        if (c == null) {
            c = eve.W0("paintChatActionText3");
        }
        TextPaint textPaint = (TextPaint) c;
        this.g = pm.M(14.0f) << 1;
        ArrayList arrayList = this.c;
        arrayList.clear();
        if (wkVar != null && !wkVar.l()) {
            arrayList.add(new wcb(new tre(md6.M0(2131743699, null), textPaint), new tre(md6.g(wkVar.g()), textPaint)));
        }
        if (g1dVar3.schedule_date > 0) {
            arrayList.add(new wcb(new tre(md6.M0(2131743698, null), textPaint), new tre(md6.g(md6.x(g1dVar3.schedule_date, true)), textPaint)));
        }
        int size = arrayList.size();
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            wcb wcbVar = (wcb) obj;
            f2 = Math.max(f2, wcbVar.a.j());
            f3 = Math.max(f3, wcbVar.b.j());
            int h = ((int) wcbVar.a.h()) + this.g;
            this.g = h;
            this.g = pm.M(7.0f) + h;
        }
        int M = (int) (f3 + f2 + pm.M(11.0f));
        int max = Math.max(M, pm.M(160.0f));
        String k = pth.k(yhf.w0, n57Var.d1());
        n57 n57Var2 = n57Var.C;
        a9c a9cVar2 = n57Var2 != null ? n57Var2.k : null;
        a9c a9cVar3 = n57Var.k;
        if (a9cVar2 == null || (g1dVar = a9cVar2.suggested_post) == null || a9cVar3 == null || (g1dVar2 = a9cVar3.suggested_post) == null) {
            f = 11.0f;
            i = 1;
            i2 = 0;
            i3 = 0;
        } else {
            ayc aycVar = g1dVar.price;
            f = 11.0f;
            ayc aycVar2 = g1dVar2.price;
            wk m = wk.m(aycVar);
            wk m2 = wk.m(aycVar2);
            if (m == m2) {
                i = 1;
                i2 = 0;
            } else {
                if (m == null || m2 == null) {
                    i = 1;
                    i2 = 0;
                } else {
                    i2 = 0;
                    i = 1;
                    if (m.a == m2.a) {
                    }
                }
                i5 = i2;
                i3 = i5 ^ 1;
                if (g1dVar.schedule_date != g1dVar2.schedule_date) {
                    i3 |= 2;
                }
                if (!TextUtils.equals(n57Var.v, n57Var.C.v)) {
                    i3 |= 4;
                }
                if (!TextUtils.equals(n57Var.z, n57Var.C.z)) {
                    i3 |= 4;
                }
                fecVar = a9cVar2.media;
                fecVar2 = a9cVar3.media;
                if (fecVar instanceof nec) {
                    fecVar = null;
                }
                if (fecVar2 instanceof nec) {
                    fecVar2 = null;
                }
                if (fecVar != null) {
                    i6 = i;
                } else if (fecVar2 != null) {
                    if (fecVar.getClass() == fecVar2.getClass()) {
                        TLRPC.Photo photo = fecVar.photo;
                        if (photo != null) {
                            TLRPC.Photo photo2 = fecVar2.photo;
                            if (photo2 == null) {
                                i7 = i2;
                            }
                        } else {
                            i7 = i;
                        }
                    }
                    i3 |= 8;
                } else {
                    i6 = i2;
                }
            }
            i5 = i;
            i3 = i5 ^ 1;
            if (g1dVar.schedule_date != g1dVar2.schedule_date) {
            }
            if (!TextUtils.equals(n57Var.v, n57Var.C.v)) {
            }
            if (!TextUtils.equals(n57Var.z, n57Var.C.z)) {
            }
            fecVar = a9cVar2.media;
            fecVar2 = a9cVar3.media;
            if (fecVar instanceof nec) {
            }
            if (fecVar2 instanceof nec) {
            }
            if (fecVar != null) {
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (i3 != 0) {
            n57 n57Var3 = n57Var.C;
            if (n57Var3 != null) {
                pth.k(yhf.w0, n57Var3.d1());
            }
            StringBuilder sb = new StringBuilder();
            int i9 = i3 & 4;
            int i10 = i3 & 2;
            int i11 = i3 & 8;
            int i12 = i3 & 1;
            int i13 = (i9 != 0 ? 1 : i2) + (i10 != 0 ? 1 : i2) + (i11 != 0 ? 1 : i2) + (i12 != 0 ? 1 : i2);
            if (i12 != 0) {
                b(sb, 2131743692, i13 == 1 ? 1 : i2);
                i4 = 1;
            } else {
                i4 = i2;
            }
            if (i10 != 0) {
                i4++;
                b(sb, 2131743690, i13 == i4 ? 1 : i2);
            }
            if (i9 != 0) {
                i4++;
                b(sb, 2131743691, i13 == i4 ? 1 : i2);
            }
            if (i11 != 0) {
                b(sb, 2131743693, i13 == i4 + 1 ? 1 : i2);
            }
            if (n57Var.c4()) {
                Object[] objArr = new Object[1];
                objArr[i2] = sb;
                spannableStringBuilder.append((CharSequence) md6.a0(null, null, 2131743694, objArr));
            } else {
                Object[] objArr2 = new Object[2];
                objArr2[i2] = k;
                objArr2[1] = sb;
                spannableStringBuilder.append((CharSequence) md6.a0(null, null, 2131743695, objArr2));
            }
        } else if (n57Var.c4()) {
            spannableStringBuilder.append((CharSequence) md6.M0(2131743689, null));
        } else {
            Object[] objArr3 = new Object[i];
            objArr3[i2] = k;
            spannableStringBuilder.append((CharSequence) md6.a0(null, null, 2131743697, objArr3));
        }
        this.b = new StaticLayout(pm.V2(spannableStringBuilder), textPaint, max, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        int i14 = i2;
        int i15 = i14;
        while (i14 < this.b.getLineCount()) {
            i15 = (int) Math.max(i15, this.b.getLineWidth(i14));
            i14++;
        }
        int height = this.b.getHeight() + this.g;
        this.g = height;
        this.g = pm.M(5.0f) + height;
        int max2 = Math.max(M, i15) + (pm.M(24.0f) << 1);
        this.h = max2;
        this.d = (max2 - max) / 2;
        this.e = (max2 - M) / 2;
        this.f = (int) (pm.M(f) + r1 + f2);
    }
}
