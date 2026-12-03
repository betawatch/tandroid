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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yc2 {
    public final md2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public yc2(md2 md2Var) {
        this.a = md2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        md2 md2Var = this.a;
        ArrayList arrayList = md2Var.L5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int P1 = (int) md2Var.P1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = md2Var.getWidthForButtons();
                if (md2Var.T5.P3()) {
                    M = (md2Var.getMeasuredWidth() - widthForButtons) - pl.M(10.0f);
                } else if (md2Var.v2()) {
                    M = md2Var.getCompactLeft();
                } else {
                    M = md2Var.Q6 + pl.M(md2Var.F6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    up0 up0Var = (up0) arrayList.get(i2);
                    int M2 = (up0Var.d + md2Var.h7) - pl.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (up0Var.c * f2) + M;
                    if (f >= f3 && f <= (up0Var.e * f2) + f3 && P1 >= M2 && P1 <= up0Var.f + M2) {
                        md2Var.Q5 = i2;
                        md2Var.r2();
                        if (up0Var.s == null) {
                            fg0 Y = wtb.Y(wtb.v0(wtb.ed, md2Var.gc), 6, 6);
                            up0Var.s = Y;
                            Y.setCallback(md2Var);
                            fg0 fg0Var = up0Var.s;
                            int i3 = ((int) (up0Var.c * f2)) + M;
                            fg0Var.setBounds(i3, M2, ((int) (up0Var.e * f2)) + i3, up0Var.f + M2);
                        }
                        up0Var.s.setHotspot(f, P1);
                        up0Var.s.setState(md2Var.N2);
                        up0Var.c(!up0Var.m);
                        md2Var.postDelayed(new he(this, md2Var.Q5, (byte) 27), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (md2Var.Q5 != -1) {
                    md2Var.playSoundEffect(0);
                    up0 up0Var2 = (up0) arrayList.get(md2Var.Q5);
                    fg0 fg0Var2 = up0Var2.s;
                    if (fg0Var2 != null) {
                        fg0Var2.setState(StateSet.NOTHING);
                    }
                    up0Var2.c(false);
                    if (md2Var.T5.r1) {
                        Toast.makeText(md2Var.getContext(), qf6.M0(2131748273, null), 1).show();
                    } else {
                        gd2 gd2Var = md2Var.ib;
                        if (gd2Var != null && !up0Var2.m) {
                            gr0 gr0Var = up0Var2.j;
                            if (gr0Var != null) {
                                gd2Var.y1(md2Var, gr0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = up0Var2.i;
                                if (keyboardInlineButton != null) {
                                    gd2Var.I0(md2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    md2Var.Q5 = -1;
                    md2Var.r2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = md2Var.Q5) != -1) {
                up0 up0Var3 = (up0) arrayList.get(i);
                fg0 fg0Var3 = up0Var3.s;
                if (fg0Var3 != null) {
                    fg0Var3.setState(StateSet.NOTHING);
                }
                up0Var3.c(false);
                md2Var.Q5 = -1;
                md2Var.r2();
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
        md2 md2Var = this.a;
        int i2 = md2Var.d6;
        td2 td2Var = md2Var.yb;
        RectF rectF2 = md2Var.f4;
        if (psa.p0) {
            return;
        }
        int widthForButtons = md2Var.getWidthForButtons();
        u87 u87Var = md2Var.T5;
        if (u87Var != null && u87Var.P3()) {
            M = (md2Var.getMeasuredWidth() - widthForButtons) - pl.M(10.0f);
        } else if (md2Var.v2()) {
            M = md2Var.getCompactLeft();
        } else {
            M = md2Var.Q6 + pl.M((md2Var.F6 || md2Var.K) ? 1.0f : 7.0f);
        }
        if (td2Var.x0) {
            M = (int) (M + td2Var.h0);
        }
        int i3 = M;
        float f = 2.0f;
        float M2 = (md2Var.h7 - pl.M(2.0f)) + td2Var.j0;
        float f2 = 0.0f;
        int i4 = 0;
        while (i4 < arrayList2.size()) {
            up0 up0Var = (up0) arrayList2.get(i4);
            float f3 = f;
            float f4 = up0Var.d + up0Var.f;
            if (f4 > f2) {
                f2 = f4;
            }
            i4++;
            f = f3;
        }
        float f5 = f;
        rectF2.set(0.0f, M2, md2Var.getMeasuredWidth(), f2 + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList2.size()) {
            up0 up0Var2 = (up0) arrayList2.get(i5);
            float M3 = ((up0Var2.d + md2Var.h7) - pl.M(f5)) + td2Var.j0;
            up0Var2.b();
            if (up0Var2.b) {
                float f6 = widthForButtons;
                float f7 = (up0Var2.c * f6) + i3;
                float f8 = ((up0Var2.e * f6) + f7) - f7;
                float M4 = pl.M(3.66f);
                float f9 = f8 - M4;
                int round = Math.round(f9 / pl.M(8.66f));
                float f10 = f9 / round;
                md2Var.y();
                float M5 = pl.M(1.0f);
                int i6 = 0;
                while (true) {
                    float f11 = f10;
                    if (i6 >= round + 1) {
                        break;
                    }
                    float f12 = (i6 * f11) + f7;
                    int i7 = i6;
                    rectF2.set(f12, M3, f12 + M4, up0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, md2Var.c2("paintChatActionBackground"));
                    if (md2Var.i2()) {
                        canvas2.drawRoundRect(rectF2, M5, M5, wtb.h2);
                    }
                    i6 = i7 + 1;
                    f10 = f11;
                }
                rectF = rectF2;
            } else {
                float f13 = widthForButtons;
                float f14 = (up0Var2.c * f13) + i3;
                rectF2.set(f14, M3, (up0Var2.e * f13) + f14, up0Var2.f + M3);
                md2Var.y();
                boolean P0 = md2Var.P0(up0Var2.i);
                gr0 gr0Var = up0Var2.j;
                if (gr0Var != null && md2Var.T5 != null) {
                    byte b = gr0Var.a;
                    if (b == 2) {
                        P0 |= ah7.s1(i2).H2(md2Var.T5.f1(), u87.B0(md2Var.T5.k), true);
                    } else if (b == 1) {
                        z = false;
                        P0 |= ah7.s1(i2).H2(md2Var.T5.f1(), u87.B0(md2Var.T5.k), false);
                        rectF = rectF2;
                        if (!up0Var2.a(canvas2, rectF, P0, (md2Var.U1 || !md2Var.V1) ? z : true, md2Var.v2(), md2Var.gc)) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!up0Var2.a(canvas2, rectF, P0, (md2Var.U1 || !md2Var.V1) ? z : true, md2Var.v2(), md2Var.gc)) {
                }
            }
            i5++;
            canvas2 = canvas;
            arrayList2 = arrayList;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            md2Var.r2();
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
    public final void c(u87 u87Var, md mdVar, int i, boolean z) {
        HashMap hashMap;
        er0[][] er0VarArr;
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
        up0 up0Var;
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
        nqb nqbVar;
        String str;
        int i9 = mdVar.b;
        md2 md2Var = this.a;
        ArrayList arrayList2 = md2Var.L5;
        int i10 = md2Var.d6;
        er0[][] er0VarArr2 = (er0[][]) mdVar.c;
        int length = er0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + pl.M(1.0f) + (pl.M(48.0f) * length);
        md2Var.x0 = M;
        md2Var.M6 = M;
        int M2 = md2Var.e7 - pl.M(md2Var.F6 ? 0.0f : 9.0f);
        md2Var.N5 = M2;
        if (u87Var.x0 > M2) {
            int i13 = -pl.M((md2Var.a7 ? 71 : z ? 52 : 0) + 10);
            md2Var.N5 = Math.max(md2Var.e7, Math.min(u87Var.x0, pl.Q1() ? pl.Q0() + i13 : a10.A(5.0f, Math.min(md2Var.getParentWidth(), pl.q.y), i13)));
        }
        if (md2Var.v2()) {
            md2Var.N5 = pl.M(2.0f) + (md2Var.F6 ? md2Var.e7 - pl.M(8.0f) : md2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = u87Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = u87Var.F0;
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
            int length2 = er0VarArr2[i14].length;
            if (length2 == 0) {
                er0VarArr = er0VarArr2;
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
                er0VarArr = er0VarArr2;
                int D = op8.D(2.0f, md2Var.N5 - (pl.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    er0 er0Var = er0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    up0 up0Var2 = new up0(new wc2(md2Var, (byte) 0));
                    up0Var2.k = er0Var;
                    if (er0Var instanceof fr0) {
                        up0Var2.i = ((fr0) er0Var).a;
                    } else if (er0Var instanceof gr0) {
                        up0Var2.j = (gr0) er0Var;
                        u87 u87Var2 = md2Var.T5;
                        if (u87Var2 != null) {
                            i6 = i17;
                            if (oe2.z(i10, 24, u87.B0(u87Var2.k)) && !oe2.z(i10, 5, u87.B0(md2Var.T5.k)) && ((b = up0Var2.j.a) == 2 || b == 3)) {
                                up0Var2.m = true;
                            }
                            b2 = er0Var.b();
                            int c = er0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                em emVar = new em(0, i10, b2);
                                up0Var2.u = emVar;
                                emVar.a(new xc2(md2Var, (byte) 0));
                                up0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = md2Var.getResources().getDrawable(c);
                                up0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = up0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(ep9.a(keyboardInlineButton)) : "";
                            String m2 = en4.m(i14, i18, "_");
                            up0Var = hashMap == null ? (up0) hashMap.get(m2) : (up0) hashMap8.get(f);
                            if (up0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, up0Var2);
                            hashMap9.put(m2, up0Var2);
                            up0Var2.c = (i18 * (pl.M(5.0f) + D)) / md2Var.N5;
                            int i22 = i16;
                            up0Var2.d = ep9.v(2.5f, pl.M(48.0f) * i14, i22);
                            up0Var2.e = D / md2Var.N5;
                            up0Var2.f = pl.M(44.0f);
                            if (i18 == 0) {
                                up0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                up0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                up0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                up0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) md2Var.c2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (anb.c(up0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (u87.o1(u87Var.k).flags & 4) == 0) {
                                i8 = D;
                                charSequence = er0Var.d();
                            } else {
                                i8 = D;
                                charSequence = qf6.M0(2131747096, null);
                            }
                            if ((er0Var instanceof gr0) || ((gr0) er0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                no2 no2Var = new no2(R.drawable.msg_inputarrow, 0);
                                no2Var.I = 0.8f;
                                no2Var.J = 0.8f;
                                no2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(no2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (anb.c(up0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (u87.o1(u87Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = f5b.T0(charSequence2);
                                }
                            }
                            if (anb.c(up0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                no2 no2Var2 = new no2(R.drawable.menu_copy_s, 0);
                                no2Var2.I = 0.9f;
                                no2Var2.J = 0.9f;
                                append2.setSpan(no2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = tx3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (up0Var == null && (nqbVar = up0Var.h) != null && TextUtils.equals(nqbVar.i(), m)) {
                                up0Var2.h = up0Var.h;
                            } else {
                                up0Var2.h = new nqb(m, textPaint);
                            }
                            arrayList3.add(up0Var2);
                            if (i18 != i7) {
                                float f2 = up0Var2.c;
                                float f3 = md2Var.N5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (up0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(up0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (u87Var.q3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    up0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = er0Var.b();
                    int c2 = er0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = up0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String m22 = en4.m(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (up0Var == null) {
                    }
                    hashMap7.put(f, up0Var2);
                    hashMap9.put(m22, up0Var2);
                    up0Var2.c = (i18 * (pl.M(5.0f) + D)) / md2Var.N5;
                    int i222 = i16;
                    up0Var2.d = ep9.v(2.5f, pl.M(48.0f) * i14, i222);
                    up0Var2.e = D / md2Var.N5;
                    up0Var2.f = pl.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) md2Var.c2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (anb.c(up0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = D;
                    charSequence = er0Var.d();
                    if (er0Var instanceof gr0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (anb.c(up0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (anb.c(up0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = tx3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (up0Var == null) {
                    }
                    up0Var2.h = new nqb(m, textPaint2);
                    arrayList32.add(up0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) anb.a(up0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (u87Var.q3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        up0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    up0 up0Var3 = new up0(new wc2(md2Var, (byte) 1));
                    up0Var3.b = true;
                    up0Var3.d = pl.M(49.0f) + ep9.v(2.5f, pl.M(48.0f) * i14, i5);
                    up0Var3.f = pl.M(2.0f);
                    up0Var3.e = (md2Var.N5 - pl.M(2.0f)) / md2Var.N5;
                    arrayList.add(up0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            er0VarArr2 = er0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (md2Var.v2()) {
            return;
        }
        md2Var.N5 = i15;
    }
}
