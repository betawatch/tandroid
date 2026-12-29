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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zc2 {
    public final pd2 a;
    private Path b = new Path();
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public String e;

    public zc2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    public final boolean a(MotionEvent motionEvent) {
        int i;
        int M;
        pd2 pd2Var = this.a;
        ArrayList arrayList = pd2Var.O5;
        if (!arrayList.isEmpty()) {
            int x = (int) motionEvent.getX();
            int V1 = (int) pd2Var.V1(motionEvent);
            if (motionEvent.getAction() == 0) {
                int widthForButtons = pd2Var.getWidthForButtons();
                if (pd2Var.W5.c4()) {
                    M = (pd2Var.getMeasuredWidth() - widthForButtons) - nm.M(10.0f);
                } else if (pd2Var.E2()) {
                    M = pd2Var.getCompactLeft();
                } else {
                    M = pd2Var.V6 + nm.M(pd2Var.I6 ? 1.0f : 7.0f);
                }
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    sq0 sq0Var = (sq0) arrayList.get(i2);
                    int M2 = (sq0Var.d + pd2Var.m7) - nm.M(2.0f);
                    float f = x;
                    float f2 = widthForButtons;
                    float f3 = (sq0Var.c * f2) + M;
                    if (f >= f3 && f <= (sq0Var.e * f2) + f3 && V1 >= M2 && V1 <= sq0Var.f + M2) {
                        pd2Var.T5 = i2;
                        pd2Var.B2();
                        if (sq0Var.s == null) {
                            qw9 W = yle.W(yle.u0(yle.Yc, pd2Var.Dc), 6, 6);
                            sq0Var.s = W;
                            W.setCallback(pd2Var);
                            qw9 qw9Var = sq0Var.s;
                            int i3 = ((int) (sq0Var.c * f2)) + M;
                            qw9Var.setBounds(i3, M2, ((int) (sq0Var.e * f2)) + i3, sq0Var.f + M2);
                        }
                        sq0Var.s.setHotspot(f, V1);
                        sq0Var.s.setState(pd2Var.Q2);
                        sq0Var.c(!sq0Var.m);
                        pd2Var.postDelayed(new xe(this, pd2Var.T5, (byte) 28), ViewConfiguration.getLongPressTimeout() - 1);
                        return true;
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (pd2Var.T5 != -1) {
                    pd2Var.playSoundEffect(0);
                    sq0 sq0Var2 = (sq0) arrayList.get(pd2Var.T5);
                    qw9 qw9Var2 = sq0Var2.s;
                    if (qw9Var2 != null) {
                        qw9Var2.setState(StateSet.NOTHING);
                    }
                    sq0Var2.c(false);
                    if (pd2Var.W5.r1) {
                        Toast.makeText(pd2Var.getContext(), fj6.M0(2131748136, null), 1).show();
                    } else {
                        id2 id2Var = pd2Var.Eb;
                        if (id2Var != null && !sq0Var2.m) {
                            es0 es0Var = sq0Var2.j;
                            if (es0Var != null) {
                                id2Var.G1(pd2Var, es0Var);
                            } else {
                                TL_keyboard.KeyboardInlineButton keyboardInlineButton = sq0Var2.i;
                                if (keyboardInlineButton != null) {
                                    id2Var.P0(pd2Var, keyboardInlineButton);
                                }
                            }
                        }
                    }
                    pd2Var.T5 = -1;
                    pd2Var.B2();
                    return false;
                }
            } else if (motionEvent.getAction() == 3 && (i = pd2Var.T5) != -1) {
                sq0 sq0Var3 = (sq0) arrayList.get(i);
                qw9 qw9Var3 = sq0Var3.s;
                if (qw9Var3 != null) {
                    qw9Var3.setState(StateSet.NOTHING);
                }
                sq0Var3.c(false);
                pd2Var.T5 = -1;
                pd2Var.B2();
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
        pd2 pd2Var = this.a;
        int i2 = pd2Var.g6;
        wd2 wd2Var = pd2Var.Vb;
        RectF rectF2 = pd2Var.i4;
        int widthForButtons = pd2Var.getWidthForButtons();
        dc7 dc7Var = pd2Var.W5;
        if (dc7Var != null && dc7Var.c4()) {
            M = (pd2Var.getMeasuredWidth() - widthForButtons) - nm.M(10.0f);
        } else if (pd2Var.E2()) {
            M = pd2Var.getCompactLeft();
        } else {
            M = pd2Var.V6 + nm.M((pd2Var.I6 || pd2Var.M) ? 1.0f : 7.0f);
        }
        if (wd2Var.x0) {
            M = (int) (M + wd2Var.h0);
        }
        int i3 = M;
        float M2 = (pd2Var.m7 - nm.M(2.0f)) + wd2Var.j0;
        float f = 0.0f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            sq0 sq0Var = (sq0) arrayList.get(i4);
            float f2 = sq0Var.d + sq0Var.f;
            if (f2 > f) {
                f = f2;
            }
        }
        rectF2.set(0.0f, M2, pd2Var.getMeasuredWidth(), f + M2);
        if (i != 255) {
            canvas2.saveLayerAlpha(rectF2, i, 31);
        } else {
            canvas2.save();
        }
        int i5 = 0;
        boolean z2 = false;
        while (i5 < arrayList.size()) {
            sq0 sq0Var2 = (sq0) arrayList.get(i5);
            float M3 = ((sq0Var2.d + pd2Var.m7) - nm.M(2.0f)) + wd2Var.j0;
            sq0Var2.b();
            if (sq0Var2.b) {
                float f3 = widthForButtons;
                float f4 = (sq0Var2.c * f3) + i3;
                float f5 = ((sq0Var2.e * f3) + f4) - f4;
                float M4 = nm.M(3.66f);
                float f6 = f5 - M4;
                int round = Math.round(f6 / nm.M(8.66f));
                float f7 = f6 / round;
                pd2Var.T3();
                float M5 = nm.M(1.0f);
                int i6 = 0;
                while (true) {
                    int i7 = round;
                    if (i6 >= i7 + 1) {
                        break;
                    }
                    float f8 = (i6 * f7) + f4;
                    rectF2.set(f8, M3, f8 + M4, sq0Var2.f + M3);
                    canvas2.drawRoundRect(rectF2, M5, M5, pd2Var.g2(1.0f, 1));
                    i6++;
                    round = i7;
                    M4 = M4;
                }
                rectF = rectF2;
            } else {
                float f9 = widthForButtons;
                float f10 = (sq0Var2.c * f9) + i3;
                rectF2.set(f10, M3, (sq0Var2.e * f9) + f10, sq0Var2.f + M3);
                pd2Var.T3();
                boolean Q0 = pd2Var.Q0(sq0Var2.i);
                es0 es0Var = sq0Var2.j;
                if (es0Var != null && pd2Var.W5 != null) {
                    byte b = es0Var.a;
                    if (b == 2) {
                        Q0 |= mk7.w1(i2).L2(pd2Var.W5.j1(), dc7.E0(pd2Var.W5.k), true);
                    } else if (b == 1) {
                        z = false;
                        Q0 |= mk7.w1(i2).L2(pd2Var.W5.j1(), dc7.E0(pd2Var.W5.k), false);
                        rectF = rectF2;
                        if (!sq0Var2.a(canvas2, rectF, Q0, (pd2Var.X1 || !pd2Var.Y1) ? z : true, pd2Var.E2(), pd2Var.Dc, pd2Var.getServiceFill())) {
                            z2 = true;
                        }
                    }
                }
                z = false;
                rectF = rectF2;
                if (!sq0Var2.a(canvas2, rectF, Q0, (pd2Var.X1 || !pd2Var.Y1) ? z : true, pd2Var.E2(), pd2Var.Dc, pd2Var.getServiceFill())) {
                }
            }
            i5++;
            canvas2 = canvas;
            rectF2 = rectF;
        }
        canvas.restore();
        if (z2) {
            pd2Var.B2();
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
    public final void c(dc7 dc7Var, ne neVar, int i, boolean z) {
        HashMap hashMap;
        cs0[][] cs0VarArr;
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
        sq0 sq0Var;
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
        mie mieVar;
        String str;
        int i9 = neVar.b;
        pd2 pd2Var = this.a;
        ArrayList arrayList2 = pd2Var.O5;
        int i10 = pd2Var.g6;
        cs0[][] cs0VarArr2 = (cs0[][]) neVar.c;
        int length = cs0VarArr2.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            if (((1 << i12) & i9) != 0) {
                i11++;
            }
        }
        int M = (i11 * i) + nm.M(1.0f) + (nm.M(48.0f) * length);
        pd2Var.A0 = M;
        pd2Var.R6 = M;
        if (pd2Var.E2()) {
            int M2 = nm.M(4.0f) + pd2Var.A0;
            pd2Var.A0 = M2;
            pd2Var.R6 = M2;
        }
        int M3 = pd2Var.j7 - nm.M(pd2Var.I6 ? 0.0f : 9.0f);
        pd2Var.Q5 = M3;
        if (dc7Var.x0 > M3) {
            int i13 = -nm.M((pd2Var.f7 ? 71 : z ? 52 : 0) + 10);
            pd2Var.Q5 = Math.max(pd2Var.j7, Math.min(dc7Var.x0, nm.S1() ? nm.S0() + i13 : oq1.h(5.0f, Math.min(pd2Var.getParentWidth(), nm.q.y), i13)));
        }
        if (pd2Var.E2()) {
            pd2Var.Q5 = nm.M(2.0f) + (pd2Var.I6 ? pd2Var.j7 - nm.M(8.0f) : pd2Var.getCompactContentWidth());
        }
        HashMap hashMap7 = this.c;
        HashMap hashMap8 = new HashMap(hashMap7);
        StringBuilder sb = dc7Var.F0;
        HashMap hashMap9 = this.d;
        if (sb == null || (str = this.e) == null || !str.equals(sb.toString())) {
            StringBuilder sb2 = dc7Var.F0;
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
            int length2 = cs0VarArr2[i14].length;
            if (length2 == 0) {
                cs0VarArr = cs0VarArr2;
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
                cs0VarArr = cs0VarArr2;
                int E = nu8.E(2.0f, pd2Var.Q5 - (nm.M(5.0f) * i17), length2);
                i2 = i9;
                int i18 = 0;
                while (i18 < length2) {
                    cs0 cs0Var = cs0VarArr[i14][i18];
                    int i19 = length;
                    int i20 = length2;
                    int i21 = i15;
                    sq0 sq0Var2 = new sq0(new xc2(pd2Var, (byte) 0));
                    sq0Var2.k = cs0Var;
                    if (cs0Var instanceof ds0) {
                        sq0Var2.i = ((ds0) cs0Var).a;
                    } else if (cs0Var instanceof es0) {
                        sq0Var2.j = (es0) cs0Var;
                        dc7 dc7Var2 = pd2Var.W5;
                        if (dc7Var2 != null) {
                            i6 = i17;
                            if (qe2.z(i10, 24, dc7.E0(dc7Var2.k)) && !qe2.z(i10, 5, dc7.E0(pd2Var.W5.k)) && ((b = sq0Var2.j.a) == 2 || b == 3)) {
                                sq0Var2.m = true;
                            }
                            b2 = cs0Var.b();
                            int c = cs0Var.c();
                            ArrayList arrayList3 = arrayList2;
                            if (b2 == 0) {
                                cn cnVar = new cn(0, i10, b2);
                                sq0Var2.u = cnVar;
                                cnVar.a(new yc2(pd2Var, (byte) 0));
                                sq0Var2.u.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            } else if (c != 0) {
                                Drawable drawable = pd2Var.getResources().getDrawable(c);
                                sq0Var2.t = drawable;
                                drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            }
                            TL_keyboard.KeyboardInlineButton keyboardInlineButton = sq0Var2.i;
                            String f = keyboardInlineButton == null ? Utilities.f(mob.b(keyboardInlineButton)) : "";
                            String o = sh4.o(i14, i18, "_");
                            sq0Var = hashMap == null ? (sq0) hashMap.get(o) : (sq0) hashMap8.get(f);
                            if (sq0Var == null) {
                                System.currentTimeMillis();
                            }
                            hashMap7.put(f, sq0Var2);
                            hashMap9.put(o, sq0Var2);
                            sq0Var2.c = (i18 * (nm.M(5.0f) + E)) / pd2Var.Q5;
                            int i22 = i16;
                            sq0Var2.d = y69.v(2.5f, nm.M(48.0f) * i14, i22);
                            sq0Var2.e = E / pd2Var.Q5;
                            sq0Var2.f = nm.M(44.0f);
                            if (i18 == 0) {
                                sq0Var2.g |= 1;
                            }
                            i7 = i6;
                            if (i18 == i7) {
                                sq0Var2.g |= 2;
                            }
                            if (i14 == 0) {
                                sq0Var2.g |= 4;
                            }
                            if (i14 == i19 - 1) {
                                sq0Var2.g |= 8;
                            }
                            TextPaint textPaint = (TextPaint) pd2Var.j2("paintChatBotButton");
                            HashMap hashMap10 = hashMap;
                            int i23 = i10;
                            if (hmd.c(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class) || (dc7.s1(dc7Var.k).flags & 4) == 0) {
                                i8 = E;
                                charSequence = cs0Var.d();
                            } else {
                                i8 = E;
                                charSequence = fj6.M0(2131746914, null);
                            }
                            if ((cs0Var instanceof es0) || ((es0) cs0Var).a != 4) {
                                hashMap5 = hashMap9;
                                hashMap6 = hashMap8;
                                charSequence2 = charSequence;
                            } else {
                                SpannableStringBuilder append = new SpannableStringBuilder(charSequence).append((CharSequence) ">");
                                hashMap5 = hashMap9;
                                to2 to2Var = new to2(R.drawable.msg_inputarrow, 0);
                                to2Var.L = 0.8f;
                                to2Var.M = 0.8f;
                                to2Var.x = 0.6f;
                                hashMap6 = hashMap8;
                                append.setSpan(to2Var, append.length() - 1, append.length(), 33);
                                charSequence2 = append;
                            }
                            CharSequence charSequence4 = charSequence2;
                            if (hmd.c(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                                charSequence4 = charSequence2;
                                if (dc7.s1(dc7Var.k) instanceof TLRPC.TL_messageMediaInvoice) {
                                    charSequence4 = l9b.b1(charSequence2);
                                }
                            }
                            if (hmd.c(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                                r9 = 0;
                                charSequence3 = charSequence4;
                            } else {
                                SpannableStringBuilder append2 = new SpannableStringBuilder("c ").append(charSequence4);
                                r9 = 0;
                                to2 to2Var2 = new to2(R.drawable.menu_copy_s, 0);
                                to2Var2.L = 0.9f;
                                to2Var2.M = 0.9f;
                                append2.setSpan(to2Var2, 0, 1, 33);
                                charSequence3 = append2;
                            }
                            m = oz3.m(charSequence3, textPaint.getFontMetricsInt(), r9, null, r9);
                            if (sq0Var == null && (mieVar = sq0Var.h) != null && TextUtils.equals(mieVar.i(), m)) {
                                sq0Var2.h = sq0Var.h;
                            } else {
                                sq0Var2.h = new mie(m, textPaint);
                            }
                            arrayList3.add(sq0Var2);
                            if (i18 != i7) {
                                float f2 = sq0Var2.c;
                                float f3 = pd2Var.Q5;
                                i15 = Math.max(i21, ((int) (f2 * f3)) + ((int) (sq0Var2.e * f3)));
                            } else {
                                i15 = i21;
                            }
                            tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                            if (dc7Var.D3() && tL_inlineButtonTypeUrl != null) {
                                try {
                                    Uri parse = Uri.parse(tL_inlineButtonTypeUrl.url);
                                    String lowerCase = parse.getHost().toLowerCase();
                                    sq0Var2.l = (parse.getQueryParameter("startgroup") == null && ((("http".equals(parse.getScheme()) || "https".equals(parse.getScheme())) && ("t.me".equals(lowerCase) || "telegram.me".equals(lowerCase) || "telegram.dog".equals(lowerCase))) || ("tg".equals(parse.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    b2 = cs0Var.b();
                    int c2 = cs0Var.c();
                    ArrayList arrayList32 = arrayList2;
                    if (b2 == 0) {
                    }
                    TL_keyboard.KeyboardInlineButton keyboardInlineButton2 = sq0Var2.i;
                    if (keyboardInlineButton2 == null) {
                    }
                    String o2 = sh4.o(i14, i18, "_");
                    if (hashMap == null) {
                    }
                    if (sq0Var == null) {
                    }
                    hashMap7.put(f, sq0Var2);
                    hashMap9.put(o2, sq0Var2);
                    sq0Var2.c = (i18 * (nm.M(5.0f) + E)) / pd2Var.Q5;
                    int i222 = i16;
                    sq0Var2.d = y69.v(2.5f, nm.M(48.0f) * i14, i222);
                    sq0Var2.e = E / pd2Var.Q5;
                    sq0Var2.f = nm.M(44.0f);
                    if (i18 == 0) {
                    }
                    i7 = i6;
                    if (i18 == i7) {
                    }
                    if (i14 == 0) {
                    }
                    if (i14 == i19 - 1) {
                    }
                    TextPaint textPaint2 = (TextPaint) pd2Var.j2("paintChatBotButton");
                    HashMap hashMap102 = hashMap;
                    int i232 = i10;
                    if (hmd.c(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    i8 = E;
                    charSequence = cs0Var.d();
                    if (cs0Var instanceof es0) {
                    }
                    hashMap5 = hashMap9;
                    hashMap6 = hashMap8;
                    charSequence2 = charSequence;
                    CharSequence charSequence42 = charSequence2;
                    if (hmd.c(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeBuy.class)) {
                    }
                    if (hmd.c(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeCopy.class)) {
                    }
                    m = oz3.m(charSequence3, textPaint2.getFontMetricsInt(), r9, null, r9);
                    if (sq0Var == null) {
                    }
                    sq0Var2.h = new mie(m, textPaint2);
                    arrayList32.add(sq0Var2);
                    if (i18 != i7) {
                    }
                    tL_inlineButtonTypeUrl = (TL_keyboard.TL_inlineButtonTypeUrl) hmd.a(sq0Var2.i, TL_keyboard.TL_inlineButtonTypeUrl.class);
                    if (dc7Var.D3()) {
                        Uri parse2 = Uri.parse(tL_inlineButtonTypeUrl.url);
                        String lowerCase2 = parse2.getHost().toLowerCase();
                        sq0Var2.l = (parse2.getQueryParameter("startgroup") == null && ((("http".equals(parse2.getScheme()) || "https".equals(parse2.getScheme())) && ("t.me".equals(lowerCase2) || "telegram.me".equals(lowerCase2) || "telegram.dog".equals(lowerCase2))) || ("tg".equals(parse2.getScheme()) && (tL_inlineButtonTypeUrl.url.startsWith("tg:resolve") || tL_inlineButtonTypeUrl.url.startsWith("tg://resolve"))))) ? true : r9;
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
                    sq0 sq0Var3 = new sq0(new xc2(pd2Var, b3));
                    sq0Var3.b = true;
                    sq0Var3.d = nm.M(49.0f) + y69.v(2.5f, nm.M(48.0f) * i14, i5);
                    sq0Var3.f = nm.M(2.0f);
                    sq0Var3.e = (pd2Var.Q5 - nm.M(2.0f)) / pd2Var.Q5;
                    arrayList.add(sq0Var3);
                    i5 += i;
                }
            }
            i14++;
            arrayList2 = arrayList;
            hashMap = hashMap4;
            cs0VarArr2 = cs0VarArr;
            i9 = i2;
            length = i4;
            hashMap9 = hashMap2;
            hashMap8 = hashMap3;
            i16 = i5;
            i10 = i3;
        }
        if (pd2Var.E2()) {
            return;
        }
        pd2Var.Q5 = i15;
    }
}
