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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xc2 {
    public final ld2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public xc2(ld2 ld2Var) {
        this.a = ld2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        ld2 ld2Var = this.a;
        ArrayList arrayList = ld2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) ld2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = ld2Var.getWidthForButtons();
                if (ld2Var.T5.O3()) {
                    M = (ld2Var.getMeasuredWidth() - widthForButtons) - ol.M(10.0f);
                } else if (ld2Var.v2()) {
                    M = ld2Var.getCompactLeft();
                } else {
                    M = ld2Var.Q6 + ol.M(ld2Var.F6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    tp0 tp0Var = (tp0) arrayList.get(i2);
                    int M2 = (tp0Var.d + ld2Var.h7) - ol.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (tp0Var.c * f2) + M;
                    if (f >= f3 && f <= (tp0Var.e * f2) + f3 && P1 >= M2 && P1 <= tp0Var.f + M2) {
                        ld2Var.Q5 = i2;
                        ld2Var.r2();
                        if (tp0Var.s == null) {
                            eg0 Y = wtb.Y(wtb.v0(wtb.ed, ld2Var.gc), 6, 6);
                            tp0Var.s = Y;
                            Y.setCallback(ld2Var);
                            eg0 eg0Var = tp0Var.s;
                            int i3 = ((int) (tp0Var.c * f2)) + M;
                            eg0Var.setBounds(i3, M2, ((int) (tp0Var.e * f2)) + i3, tp0Var.f + M2);
                        }
                        tp0Var.s.setHotspot(f, P1);
                        tp0Var.s.setState(ld2Var.N2);
                        tp0Var.c(!tp0Var.m);
                        ld2Var.postDelayed(new ge(this, ld2Var.Q5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (ld2Var.Q5 != -1) {
                    ld2Var.playSoundEffect(0);
                    tp0 tp0Var2 = (tp0) arrayList.get(ld2Var.Q5);
                    eg0 eg0Var2 = tp0Var2.s;
                    if (eg0Var2 != null) {
                        eg0Var2.setState(StateSet.NOTHING);
                    }
                    tp0Var2.c(false);
                    if (ld2Var.T5.r1) {
                        Toast.makeText(ld2Var.getContext(), of6.M0(2131748273, null), 1).show();
                    } else {
                        fd2 fd2Var = ld2Var.ib;
                        if (fd2Var != null && !tp0Var2.m) {
                            fr0 fr0Var = tp0Var2.j;
                            if (fr0Var != null) {
                                fd2Var.y1(ld2Var, fr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = tp0Var2.i;
                                if (keyboardInlineButton != null) {
                                    fd2Var.I0(ld2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    ld2Var.Q5 = -1;
                    ld2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = ld2Var.Q5) != -1) {
                tp0 tp0Var3 = (tp0) arrayList.get(i);
                eg0 eg0Var3 = tp0Var3.s;
                if (eg0Var3 != null) {
                    eg0Var3.setState(StateSet.NOTHING);
                }
                tp0Var3.c(false);
                ld2Var.Q5 = -1;
                ld2Var.r2();
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Canvas canvas, ArrayList arrayList, int i) {
        int M;
        boolean z;
        RectF rectF;
        Canvas canvas2 = canvas;
        ArrayList arrayList2 = arrayList;
        ld2 ld2Var = this.a;
        int i2 = ld2Var.d6;
        sd2 sd2Var = ld2Var.yb;
        RectF rectF2 = ld2Var.f4;
        if (osa.p0) {
            return;
        }
        int widthForButtons = ld2Var.getWidthForButtons();
        s87 s87Var = ld2Var.T5;
        if (s87Var != null && s87Var.O3()) {
            M = (ld2Var.getMeasuredWidth() - widthForButtons) - ol.M(10.0f);
        } else if (ld2Var.v2()) {
            M = ld2Var.getCompactLeft();
        } else {
            M = ld2Var.Q6 + ol.M((ld2Var.F6 || ld2Var.K) ? 1.0f : 7.0f);
        }
        if (sd2Var.x0) {
            M = (int) (M + sd2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (ld2Var.h7 - ol.M(2.0f)) + sd2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            tp0 tp0Var = (tp0) arrayList2.get(i4);
            float f3 = f;
            float f4 = tp0Var.d + tp0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, ld2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            tp0 tp0Var2 = (tp0) arrayList2.get(i5);
            float M3 = ((tp0Var2.d + ld2Var.h7) - ol.M(f5)) + sd2Var.j0;
            tp0Var2.b();
            if (tp0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (tp0Var2.c * f6) + i3;
                float f8 = ((tp0Var2.e * f6) + f7) - f7;
                float M4 = ol.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / ol.M(8.66f));
                float f10 = f9 / round;
                ld2Var.y();
                float M5 = ol.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, tp0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, ld2Var.c2("paintChatActionBackground"));
                    if (ld2Var.i2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, wtb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (tp0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (tp0Var2.e * f13) + f14, tp0Var2.f + M3);
                ld2Var.y();
                boolean P0 = ld2Var.P0(tp0Var2.i);
                fr0 fr0Var = tp0Var2.j;
                if (fr0Var != null && ld2Var.T5 != null) {
                    byte b = fr0Var.a;
                    if (b == 2) {
                        P0 |= yg7.s1(i2).G2(ld2Var.T5.e1(), s87.B0(ld2Var.T5.k), true);
                    } else if (b == 1) {
                        z = false;
                        P0 |= yg7.s1(i2).G2(ld2Var.T5.e1(), s87.B0(ld2Var.T5.k), false);
                        rectF = rectF2;
                        if (!tp0Var2.a(canvas2, rectF, P0, (ld2Var.U1 || !ld2Var.V1) ? z : true, ld2Var.v2(), ld2Var.gc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!tp0Var2.a(canvas2, rectF, P0, (ld2Var.U1 || !ld2Var.V1) ? z : true, ld2Var.v2(), ld2Var.gc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            ld2Var.r2();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02dc  */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(s87 s87Var, ld ldVar, int i, boolean z) {
        HashMap hashMap;
        dr0[][] dr0VarArr;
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
        tp0 tp0Var;
        int i7;
        int i8;
        CharSequence charSequence;
        HashMap hashMap5;
        HashMap hashMap6;
        CharSequence charSequence2;
        ?? r9;
        CharSequence charSequence3;
        CharSequence m;
        TL_keyboard.TL_inlineButtonTypeUrl tL_inlineButtonTypeUrl;
        mqb mqbVar;
        String str;
        int i9 = ldVar.b;
        ld2 ld2Var = this.a;
        ArrayList arrayList2 = ld2Var.L5;
        int i10 = ld2Var.d6;
        dr0[][] dr0VarArr2 = (dr0[][]) ldVar.c;
        int length = dr0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + ol.M(1.0f) + (ol.M(48.0f) * length);
        ld2Var.x0 = M;
        ld2Var.M6 = M;
        int M2 = ld2Var.e7 - ol.M(ld2Var.F6 ? 0.0f : 9.0f);
        ld2Var.N5 = M2;
        if (s87Var.x0 > M2) {
            int i13 = -ol.M((ld2Var.a7 ? 71 : z ? 52 : 0) + 10);
            ld2Var.N5 = Math.max(ld2Var.e7, Math.min(s87Var.x0, ol.P1() ? ol.Q0() + i13 : z00.A(5.0f, Math.min(ld2Var.getParentWidth(), ol.q.y), i13)));
        }
        if (ld2Var.v2()) {
            ld2Var.N5 = ol.M(2.0f) + (ld2Var.F6 ? ld2Var.e7 - ol.M(8.0f) : ld2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = s87Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = s87Var.F0;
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
            int length2 = dr0VarArr2[i14].length;
            if (length2 == 0) {
                dr0VarArr = dr0VarArr2;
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
                dr0VarArr = dr0VarArr2;
                int D = np8.D(2.0f, ld2Var.N5 - (ol.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    dr0 dr0Var = dr0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    tp0 tp0Var2 = new tp0(new vc2(ld2Var, (byte) 0));
                    tp0Var2.k = dr0Var;
                    if (dr0Var instanceof er0) {
                        tp0Var2.i = ((er0) dr0Var).a;
                    } else if (dr0Var instanceof fr0) {
                        tp0Var2.j = (fr0) dr0Var;
                        s87 s87Var2 = ld2Var.T5;
                        if (s87Var2 != null) {
                            i6 = i17;
                            if (ne2.z(i10, 24, s87.B0(s87Var2.k)) && !ne2.z(i10, 5, s87.B0(ld2Var.T5.k)) && ((b = tp0Var2.j.a) == 2 || b == 3)) {
                                tp0Var2.m = true;
                            }
                            b2 = dr0Var.b();
                            int c = dr0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                dm dmVar = new dm(0, i10, b2);
                                tp0Var2.u = dmVar;
                                dmVar.a(new wc2(ld2Var, (byte) 0));
                                tp0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = ld2Var.getResources().getDrawable(c);
                                tp0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = tp0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(cn9.a(keyboardInlineButton)) : "";
                            String m2 = ig4.m(i14, i18, "_");
                            tp0Var = hashMap == null ? (tp0) hashMap.get(m2) : (tp0) hashMap8.get(f);
                            if (tp0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, tp0Var2);
                            hashMap9.put(m2, tp0Var2);
                            tp0Var2.c = (i18 * (ol.M(5.0f) + D)) / ld2Var.N5;
                            int i22 = i16;
                            tp0Var2.d = cn9.w(2.5f, ol.M(48.0f) * i14, i22);
                            tp0Var2.e = D / ld2Var.N5;
                            tp0Var2.f = ol.M(44.0f);
                            if (i18 == 0) {
                                tp0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                tp0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                tp0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                tp0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) ld2Var.c2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (zmb.c(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (s87.n1(s87Var.k).flags & 4) == 0) {
                                i8 = D;
                                charSequence = dr0Var.d();
                            } else {
                                i8 = D;
                                charSequence = of6.M0(2131747096, null);
                            }
                            if ((dr0Var instanceof fr0) || ((fr0) dr0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                mo2 mo2Var = new mo2(R.drawable.msg_inputarrow, 0);
                                mo2Var.I = 0.8f;
                                mo2Var.J = 0.8f;
                                mo2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(mo2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (zmb.c(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (s87.n1(s87Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = e5b.T0(charSequence2);
                                }
                            }
                            if (zmb.c(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                mo2 mo2Var2 = new mo2(R.drawable.menu_copy_s, 0);
                                mo2Var2.I = 0.9f;
                                mo2Var2.J = 0.9f;
                                append2.setSpan(mo2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = sx3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (tp0Var == null && (mqbVar = tp0Var.h) != null && TextUtils.equals(mqbVar.i(), m)) {
                                tp0Var2.h = tp0Var.h;
                            } else {
                                tp0Var2.h = new mqb(m, textPaint);
                            }
                            arrayList3.add(tp0Var2);
                            if (i18 != i7) {
                                float f2 = tp0Var2.c;
                                float f3 = ld2Var.N5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (tp0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) zmb.a(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (s87Var.p3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    tp0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
                                } catch (Exception unused) {
                                }
                            }
                            i18++;
                            i17 = i7;
                            length = i19;
                            i10 = i23;
                            D = i8;
                            hashMap9 = hashMap5;
                            hashMap8 = hashMap6;
                            arrayList2 = arrayList3;
                            hashMap = hashMap10;
                            i16 = i22;
                            length2 = i20;
                        }
                    }
                    i6 = i17;
                    b2 = dr0Var.b();
                    int c2 = dr0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = tp0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = ig4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (tp0Var == null) {
                    }
                    hashMap7.put(f, tp0Var2);
                    hashMap9.put(m22, tp0Var2);
                    tp0Var2.c = (i18 * (ol.M(5.0f) + D)) / ld2Var.N5;
                    int i222 = i16;
                    tp0Var2.d = cn9.w(2.5f, ol.M(48.0f) * i14, i222);
                    tp0Var2.e = D / ld2Var.N5;
                    tp0Var2.f = ol.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) ld2Var.c2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (zmb.c(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = D;
                    charSequence = dr0Var.d();
                    if (dr0Var instanceof fr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (zmb.c(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (zmb.c(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = sx3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (tp0Var == null) {
                    }
                    tp0Var2.h = new mqb(m, textPaint2);
                    arrayList32.add(tp0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) zmb.a(tp0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (s87Var.p3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        tp0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
                    }
                    i18++;
                    i17 = i7;
                    length = i19;
                    i10 = i232;
                    D = i8;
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
                hashMap4 = hashMap;
                arrayList = arrayList2;
                if ((i2 & (1 << i14)) != 0) {
                    tp0 tp0Var3 = new tp0(new vc2(ld2Var, (byte) 1));
                    tp0Var3.b = true;
                    tp0Var3.d = ol.M(49.0f) + cn9.w(2.5f, ol.M(48.0f) * i14, i5);
                    tp0Var3.f = ol.M(2.0f);
                    tp0Var3.e = (ld2Var.N5 - ol.M(2.0f)) / ld2Var.N5;
                    arrayList.add(tp0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            dr0VarArr2 = dr0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (ld2Var.v2()) {
            return;
        }
        ld2Var.N5 = i15;
    }
}
