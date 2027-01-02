// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class wl9 extends FrameLayout implements xue, ete {
    public ai9 H;
    public boolean I;
    public boolean J;
    public ih9 K;
    public String L;
    public int M;
    public wb9 N;
    public Drawable O;
    public uc4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public hm T;
    public int U;
    public int V;
    public boolean W;
    public final ave a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final zf8 e;
    public final kg9 f;
    public final kg9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public em0 y;

    public wl9(Context context, ave aveVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        final byte b = 1;
        this.d0 = new Paint(1);
        this.a = aveVar;
        setPadding(pm.M(16.0f), pm.M(5.0f), pm.M(16.0f), pm.M(4.66f));
        final byte b2 = 0;
        setClipToPadding(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(0);
        View view = new View(context);
        this.c = view;
        linearLayout.addView(view, new LinearLayout.LayoutParams(0, -2));
        w8 w8Var = new w8(this, context);
        this.d = w8Var;
        w8Var.setGravity(8388627);
        w8Var.setPaddingRelative(pm.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, f2i.o(18, -2));
        zf8 zf8Var = new zf8(context, aveVar);
        this.e = zf8Var;
        zf8Var.setVisibility(8);
        zf8Var.setOnClickListener(new sl9(this, b2));
        linearLayout.addView(zf8Var, f2i.o(18, -2));
        kg9 kg9Var = new kg9(context, aveVar);
        this.f = kg9Var;
        kg9Var.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        byte b3 = 17;
        kg9Var.setListener(new vm7(this, b3));
        kg9Var.setDelegate(new mu3(this) { // from class: tl9
            public final /* synthetic */ wl9 b;

            {
                this.b = this;
            }

            @Override // mu3
            public final void i() {
                byte b4 = b2;
                wl9 wl9Var = this.b;
                switch (b4) {
                    case 0:
                        if (!wl9Var.W && wl9Var.y != null) {
                            wl9Var.K();
                            wl9.b(wl9Var.y.b, wl9Var.f.getText());
                            ai9 ai9Var = wl9Var.H;
                            if (ai9Var != null) {
                                ai9Var.a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (wl9Var.y != null) {
                            wl9Var.v();
                            ai9 ai9Var2 = wl9Var.H;
                            if (ai9Var2 != null) {
                                ai9Var2.a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        kg9Var.setOnFocusChangeListener(new xt0(this, b3));
        linearLayout.addView(kg9Var, f2i.l(1.0f, 0, -2));
        addView(linearLayout, f2i.e(-1, -2, 51));
        kg9 kg9Var2 = new kg9(context, aveVar);
        this.h = kg9Var2;
        kg9Var2.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(1.0f));
        kg9Var2.setAllowNewlines(false);
        kg9Var2.setInputType(147457);
        kg9Var2.setListener(new mq6((Object) this, (byte) 22));
        kg9Var2.setDelegate(new mu3(this) { // from class: tl9
            public final /* synthetic */ wl9 b;

            {
                this.b = this;
            }

            @Override // mu3
            public final void i() {
                byte b4 = b;
                wl9 wl9Var = this.b;
                switch (b4) {
                    case 0:
                        if (!wl9Var.W && wl9Var.y != null) {
                            wl9Var.K();
                            wl9.b(wl9Var.y.b, wl9Var.f.getText());
                            ai9 ai9Var = wl9Var.H;
                            if (ai9Var != null) {
                                ai9Var.a.f4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (wl9Var.y != null) {
                            wl9Var.v();
                            ai9 ai9Var2 = wl9Var.H;
                            if (ai9Var2 != null) {
                                ai9Var2.a.f4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        kg9Var2.setVisibility(8);
        addView(kg9Var2, f2i.e(-1, -2, 51));
        I();
    }

    public static String E(String str) {
        if (str != null && !str.isEmpty()) {
            if (str.charAt(0) == '/') {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (charAt == ' ' || charAt == '\n' || charAt == '\t') {
                        return null;
                    }
                }
                return str;
            }
        }
        return null;
    }

    public static void b(oic oicVar, CharSequence charSequence) {
        oicVar.text = gqg.f(charSequence);
    }

    public static void c(oic oicVar, String str) {
        psc pscVar = new psc();
        pscVar.text_plain = str;
        oicVar.text = pscVar;
    }

    public static void g(oic oicVar) {
        if (oicVar instanceof vic) {
            vic vicVar = (vic) oicVar;
            if (vicVar.caption_text == null) {
                vicVar.caption_text = new fsc();
                return;
            }
            return;
        }
        if (oicVar instanceof ekc) {
            ekc ekcVar = (ekc) oicVar;
            if (ekcVar.caption_text == null) {
                ekcVar.caption_text = new fsc();
            }
        }
    }

    private String getHint() {
        em0 em0Var = this.y;
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if (oicVar instanceof ojc) {
                return md6.M0(em0Var.p ? 2131753967 : 2131753983, null);
            }
            if (oicVar instanceof pjc) {
                return md6.M0(2131753982, null);
            }
            if (oicVar instanceof qjc) {
                return md6.M0(2131753981, null);
            }
            if (oicVar instanceof rjc) {
                return md6.M0(2131753980, null);
            }
            if (oicVar instanceof sjc) {
                return md6.M0(2131753979, null);
            }
            if (oicVar instanceof tjc) {
                return md6.M0(2131753978, null);
            }
            if (oicVar instanceof dkc) {
                return md6.M0(2131753972, null);
            }
            if (oicVar instanceof vic) {
                return md6.M0(2131753969, null);
            }
            if (oicVar instanceof ekc) {
                return md6.M0(2131753969, null);
            }
            if (em0Var.q) {
                return md6.M0(2131753968, null);
            }
        }
        return null;
    }

    public static qrc h(oic oicVar) {
        if (oicVar instanceof vic) {
            return ((vic) oicVar).caption_text;
        }
        if (oicVar instanceof ekc) {
            return ((ekc) oicVar).caption_text;
        }
        return null;
    }

    public static boolean k(kg9 kg9Var, int i, int i2, int i3, int i4) {
        return kg9Var.length() == 0 && i3 >= i && i3 <= kg9Var.getWidth() + i && i4 >= i2 && i4 <= kg9Var.getHeight() + i2;
    }

    public static boolean n(oic oicVar) {
        return (oicVar instanceof vic) || (oicVar instanceof ekc);
    }

    public static int p(String str) {
        if (str == null) {
            return 0;
        }
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.equals("/img") || lowerCase.equals("/pic") || lowerCase.equals("/image") || lowerCase.equals("/picture") || lowerCase.equals("/photo")) {
            return 4;
        }
        if (lowerCase.equals("/vid") || lowerCase.equals("/video")) {
            return 5;
        }
        if (lowerCase.equals("/audio") || lowerCase.equals("/music")) {
            return 1;
        }
        if (lowerCase.equals("/map") || lowerCase.equals("/location") || lowerCase.equals("/loc")) {
            return 2;
        }
        if (lowerCase.equals("/latex") || lowerCase.equals("/equation") || lowerCase.equals("/math")) {
            return 3;
        }
        if (lowerCase.equals("/toggle") || lowerCase.equals("/details")) {
            return 6;
        }
        return lowerCase.equals("/button") ? 7 : 0;
    }

    public static d66 q(em0 em0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || em0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new d66(new fjc(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new d66(u(charAt - '0'), em0Var.c, em0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new d66(new dkc(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new d66(new ljc(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            vic vicVar = new vic();
            vicVar.caption_text = new fsc();
            return new d66(vicVar, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            ekc ekcVar = new ekc();
            ekcVar.caption_text = new fsc();
            return new d66(ekcVar, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(jq7.E1);
            if (indexOf < 0) {
                indexOf = trim2.indexOf(88);
            }
            if (indexOf > 0) {
                try {
                    i2 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(0, indexOf).trim())));
                    try {
                        i3 = Math.max(1, Math.min(20, Integer.parseInt(trim2.substring(indexOf + 1).trim())));
                    } catch (NumberFormatException unused) {
                    }
                } catch (NumberFormatException unused2) {
                    i2 = 2;
                }
                i = i3;
                i3 = i2;
                return new d66(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new d66(t(i3, i), 0, 0);
    }

    public static d66 r(em0 em0Var, String str) {
        int length;
        char charAt;
        if (em0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        oic oicVar = em0Var.b;
        boolean z = oicVar instanceof akc;
        boolean z2 = (oicVar instanceof ojc) || (oicVar instanceof pjc) || (oicVar instanceof qjc) || (oicVar instanceof rjc) || (oicVar instanceof sjc) || (oicVar instanceof tjc);
        if (str.charAt(0) == '#' && (z || z2)) {
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                if (str.charAt(i3) != '#') {
                    return null;
                }
                i2++;
            }
            if (i2 < 1 || i2 > 6) {
                return null;
            }
            return new d66(u(i2), em0Var.c, em0Var.d);
        }
        if (!z) {
            return null;
        }
        if (em0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                akc akcVar = new akc();
                c(akcVar, "");
                return new d66(akcVar, 1, 0);
            }
            if (charAt2 == '|') {
                vic vicVar = new vic();
                vicVar.caption_text = new fsc();
                return new d66(vicVar, 0, 0);
            }
        }
        if (em0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (em0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (em0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            akc akcVar2 = new akc();
            c(akcVar2, "");
            return new d66(akcVar2, 1, 1);
        }
        if (em0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new d66(new fjc(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new d66(new dkc(), 0, 0);
        }
        return null;
    }

    public static d66 s(boolean z) {
        akc akcVar = new akc();
        c(akcVar, "");
        return new d66(akcVar, 1, 0, true, z);
    }

    public static kkc t(int i, int i2) {
        kkc kkcVar = new kkc();
        kkcVar.bordered = true;
        kkcVar.striped = false;
        kkcVar.title = new fsc();
        kkcVar.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            elc elcVar = new elc();
            elcVar.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                elcVar.cells.add(lqe.f());
            }
            kkcVar.rows.add(elcVar);
        }
        return kkcVar;
    }

    public static oic u(int i) {
        switch (i) {
            case 1:
                return new ojc();
            case 2:
                return new pjc();
            case 3:
                return new qjc();
            case 4:
                return new rjc();
            case 5:
                return new sjc();
            case 6:
                return new tjc();
            default:
                return null;
        }
    }

    public static boolean x(kg9 kg9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = kg9Var.getLayout();
        if (layout != null && kg9Var.length() != 0) {
            int paddingLeft = i3 - (kg9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (kg9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = pm.M(24.0f);
                int max = Math.max(0, (kg9Var.getWidth() - kg9Var.getPaddingLeft()) - kg9Var.getPaddingRight());
                float f = M;
                float max2 = Math.max(0.0f, layout.getLineLeft(lineForVertical) - f);
                float min = Math.min(max, layout.getLineRight(lineForVertical) + f);
                float f2 = paddingLeft;
                if (f2 >= max2 && f2 <= min) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String y(oic oicVar) {
        if (oicVar == null) {
            return null;
        }
        return gqg.l(oicVar.text);
    }

    public static SpannableStringBuilder z(oic oicVar) {
        if (oicVar == null) {
            return null;
        }
        return gqg.r(oicVar.text, oicVar, true);
    }

    public final void A() {
        this.f.P();
    }

    public final void B() {
        Runnable runnable = this.K;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.K = null;
        }
        em0 em0Var = this.y;
        byte b = 1;
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if ((oicVar instanceof dkc) && !TextUtils.isEmpty(((dkc) oicVar).language)) {
                ih9 ih9Var = new ih9(this, b);
                this.K = ih9Var;
                postDelayed(ih9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (qj2 qj2Var : (qj2[]) text.getSpans(0, text.length(), qj2.class)) {
                text.removeSpan(qj2Var);
            }
        }
        this.L = null;
    }

    public final void C(uf9 uf9Var) {
        if (this.H == null || this.y == null || uf9Var == null) {
            return;
        }
        List<String> list = uf9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                this.H.c(this.y, p);
                return;
            }
            d66 q = q(this.y, str);
            if (q == null) {
                q = r(this.y, vd4.r(str, " "));
            }
            if (q != null) {
                this.H.d(this.y, (oic) q.f, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        em0 em0Var = this.y;
        if (em0Var != null && ni9.H3(em0Var.b) && qm8.B(editable)) {
            kg9 kg9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = kg9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((kg9Var.getTextSize() * 0.85f) / 1.2f));
            for (iw3 iw3Var : (iw3[]) editable.getSpans(0, editable.length(), iw3.class)) {
                iw3Var.b = 0.85f;
            }
            for (pn pnVar : (pn[]) editable.getSpans(0, editable.length(), pn.class)) {
                pnVar.replaceFontMetrics(fontMetricsInt);
                pnVar.setSize(max);
            }
        }
    }

    public final void F() {
        ai9 ai9Var;
        em0 em0Var = this.y;
        if (em0Var == null || em0Var.c <= 0 || (ai9Var = this.H) == null) {
            return;
        }
        int b = ai9Var.b(em0Var);
        int a = this.H.a(this.y);
        em0 em0Var2 = this.y;
        if (em0Var2.n) {
            b = em0Var2.l <= 0 ? 0 : pm.M(((r0 - 1) << 4) + 10);
        }
        em0 em0Var3 = this.y;
        if (em0Var3.o) {
            a = em0Var3.m <= 0 ? 0 : pm.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        em0 em0Var = this.y;
        kg9 kg9Var = this.f;
        kg9 kg9Var2 = this.h;
        if (em0Var != null && n(em0Var.b) && (kg9Var.length() > 0 || kg9Var2.length() > 0)) {
            if (kg9Var2.getVisibility() != 0) {
                kg9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (kg9Var2.getVisibility() != 8) {
            if (kg9Var2.isFocused()) {
                kg9Var.requestFocus();
            }
            kg9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        kg9 kg9Var = this.f;
        if (kg9Var.getText() != null) {
            Editable text = kg9Var.getText();
            int i2 = -1;
            if (!m() || !((vic) this.y.b).collapsed || (layout = kg9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                hm hmVar = this.T;
                if (hmVar != null) {
                    text.removeSpan(hmVar);
                }
                if (i2 >= 0) {
                    hm hmVar2 = this.T;
                    if (hmVar2 == null) {
                        hmVar2 = new hm(this, (byte) 2);
                        this.T = hmVar2;
                    }
                    text.setSpan(hmVar2, i2, i, 33);
                }
                this.W = false;
                this.U = i2;
                this.V = i;
            } catch (Throwable th) {
                this.W = false;
                throw th;
            }
        }
    }

    public final void I() {
        this.f.updateColors();
        kg9 kg9Var = this.h;
        if (kg9Var != null) {
            kg9Var.updateColors();
        }
        int i = eve.A6;
        ave aveVar = this.a;
        this.d.setTextColor(eve.u0(i, aveVar));
        if (this.O != null) {
            int u0 = eve.u0(eve.xi, aveVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        wb9 wb9Var = this.N;
        if (wb9Var != null) {
            e8i.a(wb9Var, aveVar);
        }
    }

    public final void J(oic oicVar, boolean z) {
        boolean z2 = oicVar instanceof dkc;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            pm.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = eve.c6;
            fwe.R(linearLayout3, eve.W(eve.u0(i, this.a), pm.M(3.0f), pm.M(3.0f)), null, fwe.M(i), this.a);
            this.s.setPadding(pm.M(6.0f), pm.M(2.0f), pm.M(2.0f), pm.M(2.0f));
            addView(this.s, f2i.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, f2i.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, f2i.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            cp8 cp8Var = xj2.a;
            synchronized (cp8Var.a) {
                if (!cp8Var.f) {
                    cp8Var.b.execute(new wo8(cp8Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new sl9(this, b));
            this.s.setOnLongClickListener(new ul9());
        }
        String str = ((dkc) oicVar).language;
        int i2 = eve.A6;
        eve.q1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, eve.u0(i2, this.a));
        bwe K = fwe.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        ave aveVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = fwe.P(i3, -1, 2, f, aveVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        fwe.N(imageView2, 5, i3, -1, 2, f, aveVar, P, porterDuffColorFilter).h = mode;
        fwe.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(md6.M0(2131753970, null));
        } else {
            textView2.setText(k57.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        em0 em0Var = this.y;
        boolean z = false;
        if (em0Var != null && em0Var.d > 0) {
            kg9 kg9Var = this.f;
            if (kg9Var.length() > 0 && (kg9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? pm.o() : null);
        em0 em0Var2 = this.y;
        if (em0Var2 == null || em0Var2.d <= 0) {
            return;
        }
        a(em0Var2);
    }

    public final void a(em0 em0Var) {
        int g;
        int i;
        em0 em0Var2;
        int i2;
        int i3 = em0Var.c;
        zf8 zf8Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            zf8Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = pm.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (em0Var.e) {
            w8Var.setVisibility(8);
            zf8Var.setVisibility(0);
            ((CheckBoxBase) zf8Var.b).f(-1, em0Var.f, false);
            return;
        }
        zf8Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (em0Var.d == 0) {
            g = pm.M(18.0f);
        } else {
            ai9 ai9Var = this.H;
            if (ai9Var != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ai9Var.a.w3;
                int indexOf = arrayList.indexOf(em0Var);
                if (indexOf < 0 || (i = em0Var.c) <= 0 || em0Var.d <= 0) {
                    g = tm6.g(10.0f, (int) Math.ceil(paint.measureText(dja.k(new StringBuilder(), em0Var.d, "."))), pm.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        em0 em0Var3 = (em0) arrayList.get(i4 - 1);
                        int i5 = em0Var3.c;
                        if (i5 < i || (i5 == i && em0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (em0Var2 = (em0) arrayList.get(i6)).c) >= i && (i2 != i || em0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(pm.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        em0 em0Var4 = (em0) arrayList.get(i4);
                        if (em0Var4.c == i && em0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(em0Var4.d + "."));
                        }
                        i4++;
                    }
                    g = tm6.g(10.0f, (int) Math.ceil(f), pm.M(28.0f));
                }
            } else {
                int M = pm.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                g = tm6.g(10.0f, (int) Math.ceil(paint3.measureText(em0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != g) {
            layoutParams2.width = g;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(em0Var.d == 0 ? "" : dja.k(new StringBuilder(), em0Var.d, "."));
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.xi));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(em0 em0Var, ai9 ai9Var, boolean z) {
        float f;
        float f2;
        em0 em0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = em0Var;
        this.H = ai9Var;
        this.I = z;
        this.V = -1;
        this.U = -1;
        oic oicVar = em0Var.b;
        kg9 kg9Var = this.f;
        kg9Var.setBlock(oicVar);
        oic oicVar2 = em0Var.b;
        int i = yda.S0;
        kg9Var.setCenterEmptyHint(false);
        kg9Var.setHint(getHint());
        kg9Var.setTextColorKey(eve.A6);
        kg9Var.setLineSpacing(0.0f, 1.0f);
        if (oicVar2 instanceof dkc) {
            f = 8.0f;
            setPadding(pm.M(16.0f), pm.M(31.0f), pm.M(16.0f), pm.M(19.0f));
            kg9Var.setInputType(655505);
            kg9Var.setAllowNewlines(true);
            kg9Var.setSoftEnterNewline(false);
            kg9Var.setGravity(8388659);
            kg9Var.setTextSize(1, i - 1);
            kg9Var.setTypeface(Typeface.MONOSPACE);
            kg9Var.setLineSpacing(kg9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            kg9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (oicVar2 instanceof vic) {
                kg9Var.setInputType(147457);
                kg9Var.setAllowNewlines(false);
                kg9Var.setSoftEnterNewline(false);
                kg9Var.setGravity(8388659);
                setPadding(pm.M(28.0f), pm.M(16.0f), pm.M(24.0f), pm.M(16.0f));
                kg9Var.setTextSize(1, Math.max(8, i - 2));
                kg9Var.setTypeface(null);
                kg9Var.setAccentHint(true);
            } else {
                if (!(oicVar2 instanceof ekc)) {
                    kg9Var.setInputType(147457);
                    kg9Var.setAllowNewlines(false);
                    kg9Var.setSoftEnterNewline(false);
                    kg9Var.setGravity(8388659);
                    boolean z3 = oicVar2 instanceof ojc;
                    boolean z4 = z3 || (oicVar2 instanceof pjc) || (oicVar2 instanceof qjc) || (oicVar2 instanceof rjc) || (oicVar2 instanceof sjc) || (oicVar2 instanceof tjc);
                    f2 = 24.0f;
                    setPadding(pm.M(16.0f), pm.M(z4 ? 11.0f : 5.0f), pm.M(16.0f), pm.M(z4 ? 7.0f : 4.66f));
                    em0 em0Var3 = this.y;
                    if (em0Var3 != null && em0Var3.c > 0) {
                        int M = pm.M(16.0f);
                        ai9 ai9Var2 = this.H;
                        int b = ai9Var2 != null ? ai9Var2.b(this.y) : pm.M(8.0f);
                        int M2 = pm.M(16.0f);
                        ai9 ai9Var3 = this.H;
                        setPadding(M, b, M2, ai9Var3 != null ? ai9Var3.a(this.y) : pm.M(11.0f));
                    }
                    if (z3) {
                        kg9Var.setTextSize(1, i + 3);
                        kg9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (oicVar2 instanceof pjc) {
                        kg9Var.setTextSize(1, i + 2);
                        kg9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (oicVar2 instanceof qjc) {
                        kg9Var.setTextSize(1, i + 1);
                        kg9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (oicVar2 instanceof rjc) {
                        kg9Var.setTextSize(1, i);
                        kg9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (oicVar2 instanceof sjc) {
                        kg9Var.setTextSize(1, i - 1);
                        kg9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (oicVar2 instanceof tjc) {
                        kg9Var.setTextSize(1, i - 2);
                        kg9Var.setTypeface(pm.r1("fonts/mw_bold.ttf"));
                    } else if (oicVar2 instanceof ljc) {
                        kg9Var.setTextSize(1, i - 2);
                        kg9Var.setTypeface(null);
                        kg9Var.setTextColorKey(eve.Jd);
                    } else {
                        kg9Var.setTextSize(1, (!(oicVar2 instanceof akc) || (em0Var2 = this.y) == null || em0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        kg9Var.setTypeface(null);
                    }
                    kg9Var.setAccentHint(false);
                    c = e8i.c(em0Var);
                    int d = e8i.d(em0Var);
                    if (c <= 0 || d > 0) {
                        z2 = em0Var.b instanceof dkc;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (em0Var.n) {
                            paddingTop = (em0Var.l <= 0 ? 0 : pm.M(((r7 - 1) << 4) + 10)) + (z2 ? pm.M(f2) : 0);
                        }
                        if (em0Var.o) {
                            paddingBottom = em0Var.m <= 0 ? 0 : pm.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += pm.M(f);
                            d += pm.M(f);
                        }
                        if (md6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(em0Var);
                    J(em0Var.b, false);
                    if (!String.valueOf(kg9Var.getText()).equals(y(em0Var.b))) {
                        SpannableStringBuilder z5 = z(em0Var.b);
                        if (ni9.H3(em0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            gqg.o(spannableString, 0, spannableString.length(), 1, false, null);
                            gqg.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        kg9Var.setTextSilently(lw3.n(spannableStringBuilder, kg9Var.getPaint().getFontMetricsInt(), false, null, 0, ni9.H3(em0Var.b) ? 0.85f : 1.0f, 0));
                        D(kg9Var.getText());
                        kg9Var.f();
                        this.L = null;
                    }
                    D(kg9Var.getText());
                    K();
                    oic oicVar3 = em0Var.b;
                    n = n(oicVar3);
                    kg9 kg9Var2 = this.h;
                    if (n) {
                        kg9Var2.setVisibility(8);
                    } else {
                        g(oicVar3);
                        kg9Var2.setTextSize(1, Math.max(8, yda.S0 - 2));
                        kg9Var2.setTypeface(pm.r1("fonts/rmedium.ttf"));
                        kg9Var2.setTextColorKey(eve.xi);
                        kg9Var2.setAccentHint(true);
                        kg9Var2.setHint(md6.M0(2131753973, null));
                        if (oicVar3 instanceof ekc) {
                            kg9Var2.setGravity(49);
                        } else {
                            kg9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(kg9Var2.getText()).equals(gqg.l(h(oicVar3)))) {
                            kg9Var2.setTextSilently(lw3.m(gqg.r(h(oicVar3), null, true), kg9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            kg9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                kg9Var.setInputType(147457);
                kg9Var.setAllowNewlines(false);
                kg9Var.setSoftEnterNewline(true);
                kg9Var.setGravity(49);
                kg9Var.setCenterEmptyHint(true);
                setPadding(pm.M(40.0f), pm.M(16.0f), pm.M(40.0f), pm.M(16.0f));
                kg9Var.setTextSize(1, Math.max(8, i - 2));
                kg9Var.setTypeface(pm.r1("fonts/ritalic.ttf"));
                kg9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = e8i.c(em0Var);
        int d2 = e8i.d(em0Var);
        if (c <= 0) {
        }
        z2 = em0Var.b instanceof dkc;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (em0Var.n) {
        }
        if (em0Var.o) {
        }
        if (z2) {
        }
        if (md6.a0) {
        }
        a(em0Var);
        J(em0Var.b, false);
        if (!String.valueOf(kg9Var.getText()).equals(y(em0Var.b))) {
        }
        D(kg9Var.getText());
        K();
        oic oicVar32 = em0Var.b;
        n = n(oicVar32);
        kg9 kg9Var22 = this.h;
        if (n) {
        }
        B();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0443 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0409  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        kg9 kg9Var;
        float f;
        fte textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        em0 em0Var = this.y;
        Paint paint = this.d0;
        LinearLayout linearLayout = this.b;
        ave aveVar = this.a;
        kg9 kg9Var2 = this.f;
        if (em0Var != null) {
            oic oicVar = em0Var.b;
            if (oicVar instanceof dkc) {
                paint.setColor(eve.u0(eve.gl, aveVar));
                int c = e8i.c(this.y);
                int d = e8i.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = pm.M(16.0f) + c;
                    int M2 = pm.M(16.0f) + d;
                    i = md6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!md6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? pm.M(8.0f) : 0;
                kg9Var = kg9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, pm.M(7.0f), width, getHeight() - pm.M(7.0f), M3, M3, paint);
            } else {
                kg9Var = kg9Var2;
                if (oicVar instanceof vic) {
                    if (this.N == null) {
                        wb9 wb9Var = new wb9(this);
                        this.N = wb9Var;
                        wb9Var.a(null, null, null, this.a, 1);
                        e8i.a(this.N, aveVar);
                    }
                    RectF rectF = pm.P;
                    rectF.set(pm.M(16.0f), pm.M(8.0f), getWidth() - pm.M(16.0f), getHeight() - pm.M(8.0f));
                    float floor = (float) Math.floor(yda.U0 / 3.0f);
                    canvas3 = canvas;
                    this.N.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.N.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (oicVar instanceof ekc) {
                        if (this.N == null) {
                            wb9 wb9Var2 = new wb9(this);
                            this.N = wb9Var2;
                            wb9Var2.a(null, null, null, this.a, 1);
                            e8i.a(this.N, aveVar);
                        }
                        if (this.O == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.O = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.xi, aveVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = kg9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + kg9Var.getPaddingLeft() + kg9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + kg9Var.getPaddingLeft() + kg9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (kg9Var.getHint() != null) {
                            float measureText = kg9Var.getPaint().measureText(kg9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + pm.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + pm.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        kg9 kg9Var3 = this.h;
                        if (kg9Var3.getVisibility() == 0) {
                            Layout layout2 = kg9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + kg9Var3.getPaddingLeft() + kg9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + kg9Var3.getPaddingLeft() + kg9Var3.getLeft());
                                }
                            } else if (kg9Var3.getHint() != null) {
                                float measureText2 = kg9Var3.getPaint().measureText(kg9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + pm.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + pm.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - pm.M(30.0f);
                            float M5 = pm.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(yda.U0 / 2.0f);
                            int M6 = pm.M(8.0f);
                            int height = getHeight() - pm.M(8.0f);
                            RectF rectF2 = pm.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.N.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.O.setBounds(pm.M(8.0f) + i4, pm.M(7.0f) + M6, this.O.getIntrinsicWidth() + pm.M(8.0f) + i4, this.O.getIntrinsicHeight() + pm.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.O.setBounds((i5 - pm.M(8.0f)) - this.O.getIntrinsicWidth(), (height - pm.M(7.0f)) - this.O.getIntrinsicHeight(), i5 - pm.M(8.0f), height - pm.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            if (this.c0) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = kg9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + kg9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + kg9Var.getPaddingLeft() + kg9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + kg9Var.getPaddingLeft() + kg9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + kg9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - pm.M(4.0f);
                                    paint.setColor(eve.q1(0.05f, eve.u0(eve.A6, aveVar)));
                                    canvas2.drawRoundRect(M7, height2 - pm.M(f), f2 + pm.M(4.0f), f3 + pm.M(f), pm.M(4.0f), pm.M(4.0f), paint);
                                }
                            }
                            ai9 ai9Var = this.H;
                            textSelectionHelper = ai9Var == null ? ai9Var.a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                i(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    ote oteVar = (ote) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(oteVar.getX(), oteVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.P == null) {
                                this.P = new uc4(this);
                            }
                            vic vicVar = (vic) this.y.b;
                            int u0 = eve.u0(eve.xi, aveVar);
                            int M8 = pm.M(3.333f);
                            this.P.c(canvas2, this.Q, tm6.B(16.0f, getWidth(), M8), tm6.B(8.0f, getHeight(), M8), u0, vicVar.collapsed, j());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            kg9Var = kg9Var2;
        }
        f = 2.0f;
        if (this.c0) {
        }
        ai9 ai9Var2 = this.H;
        if (ai9Var2 == null) {
        }
        if (textSelectionHelper != null) {
        }
        super.dispatchDraw(canvas);
        if (m()) {
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (j() && this.P != null) {
            boolean contains = this.Q.contains(motionEvent.getX(), motionEvent.getY());
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3 && this.R) {
                            this.R = false;
                            this.P.d(false);
                            return true;
                        }
                    } else if (this.R) {
                        this.P.d(contains);
                        return true;
                    }
                } else if (this.R) {
                    this.R = false;
                    this.P.d(false);
                    if (contains && m()) {
                        ((vic) this.y.b).collapsed = !r6.collapsed;
                        H();
                        invalidate();
                        ai9 ai9Var = this.H;
                        if (ai9Var != null) {
                            ni9 ni9Var = ai9Var.a;
                            gh9 gh9Var = ni9Var.U3;
                            if (gh9Var != null) {
                                gh9Var.g();
                            }
                            ni9Var.s3.onContentChanged();
                        }
                    }
                    return true;
                }
            } else if (contains) {
                this.R = true;
                this.P.d(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final int e(int i, int i2) {
        Layout layout;
        if (j()) {
            kg9 kg9Var = this.h;
            if (kg9Var.getVisibility() == 0 && (layout = kg9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new uc4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + kg9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + kg9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + kg9Var.getPaddingTop() + measuredHeight;
                int M = pm.M(3.333f);
                float B = tm6.B(16.0f, i, M);
                this.P.getClass();
                float M2 = B - ((pm.M(23.66f) + r6.a) + (pm.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M;
                float M3 = i3 - pm.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + pm.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        em0 em0Var = this.y;
        if (em0Var != null) {
            g(em0Var.b);
        }
        kg9 kg9Var = this.h;
        if (kg9Var.getVisibility() != 0) {
            kg9Var.setVisibility(0);
            requestLayout();
        }
        kg9Var.P();
        kg9Var.setSelection(kg9Var.length());
    }

    public kg9 getAuthorEditText() {
        return this.h;
    }

    public kg9 getEditText() {
        return this.f;
    }

    public em0 getRow() {
        return this.y;
    }

    public xm4 getStyleDelegate() {
        return this.f;
    }

    @Override // ete
    public final void i(ArrayList arrayList) {
        Layout layout;
        kg9 kg9Var = this.f;
        Layout layout2 = kg9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new fl9(layout2, kg9Var.getPaddingLeft() + kg9Var.getLeft() + linearLayout.getLeft(), kg9Var.getPaddingTop() + kg9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        kg9 kg9Var2 = this.h;
        if (kg9Var2.getVisibility() != 0 || (layout = kg9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new fl9(layout, kg9Var2.getPaddingLeft() + kg9Var2.getLeft(), kg9Var2.getPaddingTop() + kg9Var2.getTop(), (byte) 2));
    }

    public final boolean j() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        em0 em0Var = this.y;
        return em0Var != null && (em0Var.b instanceof vic);
    }

    public final void o(boolean z) {
        ai9 ai9Var;
        this.f.setHint(getHint());
        if (z || (ai9Var = this.H) == null) {
            return;
        }
        ai9Var.a.s3.b(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        kg9 kg9Var = this.h;
        if (kg9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        kg9Var.layout(paddingLeft, measuredHeight, kg9Var.getMeasuredWidth() + paddingLeft, kg9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        kg9 kg9Var = this.h;
        if (kg9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        kg9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + kg9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
        int e = e(size, paddingBottom);
        this.S = e;
        setMeasuredDimension(size, paddingBottom + e);
    }

    public void setLocked(boolean z) {
        this.f.setLocked(z);
        this.h.setLocked(z);
    }

    public void setShowCommandBackground(boolean z) {
        if (this.c0 == z) {
            return;
        }
        this.c0 = z;
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof zg9) {
                ((zg9) getBackground()).a(eve.u0(eve.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void v() {
        em0 em0Var = this.y;
        if (em0Var == null || !n(em0Var.b)) {
            return;
        }
        oic oicVar = this.y.b;
        qrc f = gqg.f(this.h.getText());
        if (oicVar instanceof vic) {
            ((vic) oicVar).caption_text = f;
        } else if (oicVar instanceof ekc) {
            ((ekc) oicVar).caption_text = f;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        uc4 uc4Var = this.P;
        if (uc4Var != null) {
            return drawable == ((wo) uc4Var.e) || drawable == ((a39) uc4Var.f);
        }
        return false;
    }

    public final void w() {
        em0 em0Var = this.y;
        if (em0Var != null) {
            b(em0Var.b, this.f.getText());
        }
    }
}
