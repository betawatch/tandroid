// default package

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xa2 {
    public final nb2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public xa2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        nb2 nb2Var = this.a;
        ArrayList arrayList = nb2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) nb2Var.V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = nb2Var.getWidthForButtons();
                if (nb2Var.W5.c4()) {
                    M = (nb2Var.getMeasuredWidth() - widthForButtons) - pm.M(10.0f);
                } else if (nb2Var.E2()) {
                    M = nb2Var.getCompactLeft();
                } else {
                    M = nb2Var.V6 + pm.M(nb2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    hq0 hq0Var = (hq0) arrayList.get(i2);
                    int M2 = (hq0Var.d + nb2Var.m7) - pm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (hq0Var.c * f2) + M;
                    if (f >= f3 && f <= (hq0Var.e * f2) + f3 && V1 >= M2 && V1 <= hq0Var.f + M2) {
                        nb2Var.T5 = i2;
                        nb2Var.B2();
                        if (hq0Var.s == null) {
                            km9 W = eve.W(eve.u0(eve.Yc, nb2Var.Dc), 6, 6);
                            hq0Var.s = W;
                            W.setCallback(nb2Var);
                            km9 km9Var = hq0Var.s;
                            int i3 = ((int) (hq0Var.c * f2)) + M;
                            km9Var.setBounds(i3, M2, ((int) (hq0Var.e * f2)) + i3, hq0Var.f + M2);
                        }
                        hq0Var.s.setHotspot(f, V1);
                        hq0Var.s.setState(nb2Var.Q2);
                        hq0Var.c(!hq0Var.m);
                        nb2Var.postDelayed(new ze(this, nb2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (nb2Var.T5 != -1) {
                    nb2Var.playSoundEffect(0);
                    hq0 hq0Var2 = (hq0) arrayList.get(nb2Var.T5);
                    km9 km9Var2 = hq0Var2.s;
                    if (km9Var2 != null) {
                        km9Var2.setState(StateSet.NOTHING);
                    }
                    hq0Var2.c(false);
                    if (nb2Var.W5.r1) {
                        Toast.makeText(nb2Var.getContext(), md6.M0(2131748136, null), 1).show();
                    } else {
                        gb2 gb2Var = nb2Var.Eb;
                        if (gb2Var != null && !hq0Var2.m) {
                            tr0 tr0Var = hq0Var2.j;
                            if (tr0Var != null) {
                                gb2Var.j2(nb2Var, tr0Var);
                            } else {
                                v7c v7cVar = hq0Var2.i;
                                if (v7cVar != null) {
                                    gb2Var.p1(nb2Var, v7cVar);
                                }
                            }
                        }
                    }
                    nb2Var.T5 = -1;
                    nb2Var.B2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = nb2Var.T5) != -1) {
                hq0 hq0Var3 = (hq0) arrayList.get(i);
                km9 km9Var3 = hq0Var3.s;
                if (km9Var3 != null) {
                    km9Var3.setState(StateSet.NOTHING);
                }
                hq0Var3.c(false);
                nb2Var.T5 = -1;
                nb2Var.B2();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ArrayList arrayList, int i) {
        int M;
        boolean z;
        RectF rectF;
        Canvas canvas2 = canvas;
        nb2 nb2Var = this.a;
        int i2 = nb2Var.g6;
        tb2 tb2Var = nb2Var.Vb;
        RectF rectF2 = nb2Var.i4;
        int widthForButtons = nb2Var.getWidthForButtons();
        n57 n57Var = nb2Var.W5;
        if (n57Var != null && n57Var.c4()) {
            M = (nb2Var.getMeasuredWidth() - widthForButtons) - pm.M(10.0f);
        } else if (nb2Var.E2()) {
            M = nb2Var.getCompactLeft();
        } else {
            M = nb2Var.V6 + pm.M((nb2Var.I6 || nb2Var.M) ? 1.0f : 7.0f);
        }
        if (tb2Var.x0) {
            M = (int) (M + tb2Var.h0);
        }
        int i3 = M;
        float M2 = (nb2Var.m7 - pm.M(2.0f)) + tb2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            hq0 hq0Var = (hq0) arrayList.get(i4);
            float f2 = hq0Var.d + hq0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, nb2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            hq0 hq0Var2 = (hq0) arrayList.get(i5);
            float M3 = ((hq0Var2.d + nb2Var.m7) - pm.M(2.0f)) + tb2Var.j0;
            hq0Var2.b();
            if (hq0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (hq0Var2.c * f3) + i3;
                float f5 = ((hq0Var2.e * f3) + f4) - f4;
                float M4 = pm.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / pm.M(8.66f));
                float f7 = f6 / round;
                nb2Var.T3();
                float M5 = pm.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, hq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, nb2Var.g2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (hq0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (hq0Var2.e * f9) + f10, hq0Var2.f + M3);
                nb2Var.T3();
                boolean Q0 = nb2Var.Q0(hq0Var2.i);
                tr0 tr0Var = hq0Var2.j;
                if (tr0Var != null && nb2Var.W5 != null) {
                    byte b = tr0Var.a;
                    if (b == 2) {
                        Q0 |= rd7.w1(i2).L2(nb2Var.W5.j1(), n57.E0(nb2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= rd7.w1(i2).L2(nb2Var.W5.j1(), n57.E0(nb2Var.W5.k), false);
                        rectF = rectF2;
                        if (!hq0Var2.a(canvas2, rectF, Q0, (nb2Var.X1 || !nb2Var.Y1) ? z : true, nb2Var.E2(), nb2Var.Dc, nb2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!hq0Var2.a(canvas2, rectF, Q0, (nb2Var.X1 || !nb2Var.Y1) ? z : true, nb2Var.E2(), nb2Var.Dc, nb2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            nb2Var.B2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ef  */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(n57 n57Var, pe peVar, int i, boolean z) {
        HashMap hashMap;
        rr0[][] rr0VarArr;
        int i2;
        int i3;
        int i4;
        HashMap hashMap2;
        HashMap hashMap3;
        int i5;
        HashMap hashMap4;
        ArrayList arrayList;
        int i6;
        byte b;
        long b2;
        hq0 hq0Var;
        int i7;
        int i8;
        CharSequence charSequence;
        HashMap hashMap5;
        HashMap hashMap6;
        CharSequence charSequence2;
        ?? r9;
        CharSequence charSequence3;
        CharSequence m;
        ixb ixbVar;
        tre treVar;
        String str;
        int i9 = peVar.b;
        nb2 nb2Var = this.a;
        ArrayList arrayList2 = nb2Var.O5;
        int i10 = nb2Var.g6;
        rr0[][] rr0VarArr2 = (rr0[][]) peVar.c;
        int length = rr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + pm.M(1.0f) + (pm.M(48.0f) * length);
        nb2Var.A0 = M;
        nb2Var.R6 = M;
        if (nb2Var.E2()) {
            int M2 = pm.M(4.0f) + nb2Var.A0;
            nb2Var.A0 = M2;
            nb2Var.R6 = M2;
        }
        int M3 = nb2Var.j7 - pm.M(nb2Var.I6 ? 0.0f : 9.0f);
        nb2Var.Q5 = M3;
        if (n57Var.x0 > M3) {
            int i13 = -pm.M((nb2Var.f7 ? 71 : z ? 52 : 0) + 10);
            nb2Var.Q5 = Math.max(nb2Var.j7, Math.min(n57Var.x0, pm.S1() ? pm.S0() + i13 : op1.h(5.0f, Math.min(nb2Var.getParentWidth(), pm.q.y), i13)));
        }
        if (nb2Var.E2()) {
            nb2Var.Q5 = pm.M(2.0f) + (nb2Var.I6 ? nb2Var.j7 - pm.M(8.0f) : nb2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = n57Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = n57Var.F0;
            if (sb2 != null) {
                this.e = sb2.toString();
            }
            hashMap = null;
        } else {
            hashMap = new HashMap(hashMap9);
        }
        hashMap7.clear();
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < length) {
            int length2 = rr0VarArr2[i14].length;
            if (length2 == 0) {
                rr0VarArr = rr0VarArr2;
                i2 = i9;
                i3 = i10;
                i4 = length;
                hashMap2 = hashMap9;
                hashMap3 = hashMap8;
                i5 = i16;
                hashMap4 = hashMap;
                arrayList = arrayList2;
            } else {
                int i17 = length2 - 1;
                rr0VarArr = rr0VarArr2;
                int E = qm8.E(2.0f, nb2Var.Q5 - (pm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    rr0 rr0Var = rr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    hq0 hq0Var2 = new hq0(new va2(nb2Var, (byte) 0));
                    hq0Var2.k = rr0Var;
                    if (rr0Var instanceof sr0) {
                        hq0Var2.i = ((sr0) rr0Var).a;
                    } else if (rr0Var instanceof tr0) {
                        hq0Var2.j = (tr0) rr0Var;
                        n57 n57Var2 = nb2Var.W5;
                        if (n57Var2 != null) {
                            i6 = i17;
                            if (lc2.z(i10, 24, n57.E0(n57Var2.k)) && !lc2.z(i10, 5, n57.E0(nb2Var.W5.k)) && ((b = hq0Var2.j.a) == 2 || b == 3)) {
                                hq0Var2.m = true;
                            }
                            b2 = rr0Var.b();
                            int c = rr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                en enVar = new en(0, i10, b2);
                                hq0Var2.u = enVar;
                                enVar.a(new wa2(nb2Var, (byte) 0));
                                hq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = nb2Var.getResources().getDrawable(c);
                                hq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            v7c v7cVar = hq0Var2.i;
                            String f = v7cVar == null ? Utilities.f(ovd.a(v7cVar)) : "";
                            String p = vd4.p(i14, i18, "_");
                            hq0Var = hashMap == null ? (hq0) hashMap.get(p) : (hq0) hashMap8.get(f);
                            if (hq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, hq0Var2);
                            hashMap9.put(p, hq0Var2);
                            hq0Var2.c = (i18 * (pm.M(5.0f) + E)) / nb2Var.Q5;
                            int i22 = i16;
                            hq0Var2.d = s98.u(2.5f, pm.M(48.0f) * i14, i22);
                            hq0Var2.e = E / nb2Var.Q5;
                            hq0Var2.f = pm.M(44.0f);
                            if (i18 == 0) {
                                hq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                hq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                hq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                hq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) nb2Var.j2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (ovd.d(hq0Var2.i, cxb.class) || (n57.s1(n57Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = rr0Var.d();
                            } else {
                                i8 = E;
                                charSequence = md6.M0(2131746914, null);
                            }
                            if ((rr0Var instanceof tr0) || ((tr0) rr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                jm2 jm2Var = new jm2(R.drawable.msg_inputarrow, 0);
                                jm2Var.L = 0.8f;
                                jm2Var.M = 0.8f;
                                jm2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(jm2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (ovd.d(hq0Var2.i, cxb.class)) {
                                charSequence4 = charSequence2;
                                if (n57.s1(n57Var.k) instanceof wec) {
                                    charSequence4 = oxa.c1(charSequence2);
                                }
                            }
                            if (ovd.d(hq0Var2.i, exb.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                jm2 jm2Var2 = new jm2(R.drawable.menu_copy_s, 0);
                                jm2Var2.L = 0.9f;
                                jm2Var2.M = 0.9f;
                                append2.setSpan(jm2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = lw3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (hq0Var == null && (treVar = hq0Var.h) != null && TextUtils.equals(treVar.i(), m)) {
                                hq0Var2.h = hq0Var.h;
                            } else {
                                hq0Var2.h = new tre(m, textPaint);
                            }
                            arrayList3.add(hq0Var2);
                            if (i18 != i7) {
                                float f2 = hq0Var2.c;
                                float f3 = nb2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (hq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            ixbVar = (ixb) ovd.b(hq0Var2.i, ixb.class);
                            if (n57Var.D3() && ixbVar != null) {
                                try {
                                    Uri parse = Uri.parse(ixbVar.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    hq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (ixbVar.url.startsWith("tg:resolve") || ixbVar.url.startsWith("tg://resolve"))))) ? true : r9;
                                } catch (Exception unused) {
                                }
                            }
                            i18++;
                            i17 = i7;
                            length = i19;
                            i10 = i23;
                            E = i8;
                            hashMap9 = hashMap5;
                            hashMap8 = hashMap6;
                            arrayList2 = arrayList3;
                            hashMap = hashMap10;
                            i16 = i22;
                            length2 = i20;
                        }
                    }
                    i6 = i17;
                    b2 = rr0Var.b();
                    int c2 = rr0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    v7c v7cVar2 = hq0Var2.i;
                    if (v7cVar2 == null) {
                    }
                    String p2 = vd4.p(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (hq0Var == null) {
                    }
                    hashMap7.put(f, hq0Var2);
                    hashMap9.put(p2, hq0Var2);
                    hq0Var2.c = (i18 * (pm.M(5.0f) + E)) / nb2Var.Q5;
                    int i222 = i16;
                    hq0Var2.d = s98.u(2.5f, pm.M(48.0f) * i14, i222);
                    hq0Var2.e = E / nb2Var.Q5;
                    hq0Var2.f = pm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) nb2Var.j2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (ovd.d(hq0Var2.i, cxb.class)) {
                    }
                    i8 = E;
                    charSequence = rr0Var.d();
                    if (rr0Var instanceof tr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (ovd.d(hq0Var2.i, cxb.class)) {
                    }
                    if (ovd.d(hq0Var2.i, exb.class)) {
                    }
                    m = lw3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (hq0Var == null) {
                    }
                    hq0Var2.h = new tre(m, textPaint2);
                    arrayList32.add(hq0Var2);
                    if (i18 != i7) {
                    }
                    ixbVar = (ixb) ovd.b(hq0Var2.i, ixb.class);
                    if (n57Var.D3()) {
                        Uri parse2 = Uri.parse(ixbVar.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        hq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (ixbVar.url.startsWith("tg:resolve") || ixbVar.url.startsWith("tg://resolve"))))) ? true : r9;
                    }
                    i18++;
                    i17 = i7;
                    length = i19;
                    i10 = i232;
                    E = i8;
                    hashMap9 = hashMap5;
                    hashMap8 = hashMap6;
                    arrayList2 = arrayList32;
                    hashMap = hashMap102;
                    i16 = i222;
                    length2 = i20;
                }
                i3 = i10;
                i4 = length;
                hashMap2 = hashMap9;
                hashMap3 = hashMap8;
                i5 = i16;
                byte b3 = 1;
                hashMap4 = hashMap;
                arrayList = arrayList2;
                if ((i2 & (1 << i14)) != 0) {
                    hq0 hq0Var3 = new hq0(new va2(nb2Var, b3));
                    hq0Var3.b = true;
                    hq0Var3.d = pm.M(49.0f) + s98.u(2.5f, pm.M(48.0f) * i14, i5);
                    hq0Var3.f = pm.M(2.0f);
                    hq0Var3.e = (nb2Var.Q5 - pm.M(2.0f)) / nb2Var.Q5;
                    arrayList.add(hq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            rr0VarArr2 = rr0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (nb2Var.E2()) {
            return;
        }
        nb2Var.Q5 = i15;
    }
}
