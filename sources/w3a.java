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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class w3a extends FrameLayout implements e8c, l6c {
    public t3a H;
    public boolean I;
    public boolean J;
    public sy9 K;
    public String L;
    public int M;
    public ss9 N;
    public Drawable O;
    public qk4 P;
    public final RectF Q;
    public boolean R;
    public int S;
    public um T;
    public int U;
    public int V;
    public boolean W;
    public final h8c a;
    public Drawable a0;
    public final LinearLayout b;
    public int b0;
    public final View c;
    public boolean c0;
    public final w8 d;
    public final Paint d0;
    public final x79 e;
    public final px9 f;
    public final px9 h;
    public boolean n;
    public final ArrayList r;
    public LinearLayout s;
    public TextView w;
    public ImageView x;
    public nn0 y;

    public w3a(Context context, h8c h8cVar) {
        super(context);
        this.r = new ArrayList();
        this.Q = new RectF();
        this.U = -1;
        this.V = -1;
        final byte b = 1;
        this.d0 = new Paint(1);
        this.a = h8cVar;
        setPadding(cn.M(16.0f), cn.M(5.0f), cn.M(16.0f), cn.M(4.66f));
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
        w8Var.setPaddingRelative(cn.M(6.0f), 0, 0, 0);
        w8Var.setSingleLine(true);
        w8Var.setIncludeFontPadding(false);
        w8Var.setTextSize(1, 16.0f);
        linearLayout.addView(w8Var, mgf.o(18, -2));
        x79 x79Var = new x79(context, h8cVar);
        this.e = x79Var;
        x79Var.setVisibility(8);
        x79Var.setOnClickListener(new o3a(this, b2));
        linearLayout.addView(x79Var, mgf.o(18, -2));
        px9 px9Var = new px9(context, h8cVar);
        this.f = px9Var;
        px9Var.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        px9Var.setListener(new r3a(this));
        px9Var.setDelegate(new r04(this) { // from class: p3a
            public final /* synthetic */ w3a b;

            {
                this.b = this;
            }

            @Override // r04
            public final void u() {
                byte b3 = b2;
                w3a w3aVar = this.b;
                switch (b3) {
                    case 0:
                        if (!w3aVar.W && w3aVar.y != null) {
                            w3aVar.K();
                            w3a.b(w3aVar.y.b, w3aVar.f.getText());
                            t3a t3aVar = w3aVar.H;
                            if (t3aVar != null) {
                                ((lz9) t3aVar).a.e4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (w3aVar.y != null) {
                            w3aVar.v();
                            t3a t3aVar2 = w3aVar.H;
                            if (t3aVar2 != null) {
                                ((lz9) t3aVar2).a.e4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        px9Var.setOnFocusChangeListener(new qv0(this, (byte) 17));
        linearLayout.addView(px9Var, mgf.l(1.0f, 0, -2));
        addView(linearLayout, mgf.e(-1, -2, 51));
        px9 px9Var2 = new px9(context, h8cVar);
        this.h = px9Var2;
        px9Var2.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(1.0f));
        px9Var2.setAllowNewlines(false);
        px9Var2.setInputType(147457);
        px9Var2.setListener(new s3a(this));
        px9Var2.setDelegate(new r04(this) { // from class: p3a
            public final /* synthetic */ w3a b;

            {
                this.b = this;
            }

            @Override // r04
            public final void u() {
                byte b3 = b;
                w3a w3aVar = this.b;
                switch (b3) {
                    case 0:
                        if (!w3aVar.W && w3aVar.y != null) {
                            w3aVar.K();
                            w3a.b(w3aVar.y.b, w3aVar.f.getText());
                            t3a t3aVar = w3aVar.H;
                            if (t3aVar != null) {
                                ((lz9) t3aVar).a.e4();
                                break;
                            }
                        }
                        break;
                    default:
                        if (w3aVar.y != null) {
                            w3aVar.v();
                            t3a t3aVar2 = w3aVar.H;
                            if (t3aVar2 != null) {
                                ((lz9) t3aVar2).a.e4();
                                break;
                            }
                        }
                        break;
                }
            }
        });
        px9Var2.setVisibility(8);
        addView(px9Var2, mgf.e(-1, -2, 51));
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

    public static void b(TL_iv.PageBlock pageBlock, CharSequence charSequence) {
        pageBlock.text = y3a.f(charSequence);
    }

    public static void c(TL_iv.PageBlock pageBlock, String str) {
        TL_iv.textPlain textplain = new TL_iv.textPlain();
        textplain.text = str;
        pageBlock.text = textplain;
    }

    private String getHint() {
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockHeading1) {
                return xo6.M0(nn0Var.p ? 2131753967 : 2131753983, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading2) {
                return xo6.M0(2131753982, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading3) {
                return xo6.M0(2131753981, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading4) {
                return xo6.M0(2131753980, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading5) {
                return xo6.M0(2131753979, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockHeading6) {
                return xo6.M0(2131753978, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                return xo6.M0(2131753972, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                return xo6.M0(2131753969, null);
            }
            if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                return xo6.M0(2131753969, null);
            }
            if (nn0Var.q) {
                return xo6.M0(2131753968, null);
            }
        }
        return null;
    }

    public static void h(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) pageBlock;
            if (pageblockblockquote.caption == null) {
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return;
            }
            return;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            TL_iv.pageBlockPullquote pageblockpullquote = (TL_iv.pageBlockPullquote) pageBlock;
            if (pageblockpullquote.caption == null) {
                pageblockpullquote.caption = new TL_iv.textEmpty();
            }
        }
    }

    public static TL_iv.RichText i(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            return ((TL_iv.pageBlockBlockquote) pageBlock).caption;
        }
        if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            return ((TL_iv.pageBlockPullquote) pageBlock).caption;
        }
        return null;
    }

    public static boolean k(px9 px9Var, int i, int i2, int i3, int i4) {
        return px9Var.length() == 0 && i3 >= i && i3 <= px9Var.getWidth() + i && i4 >= i2 && i4 <= px9Var.getHeight() + i2;
    }

    public static boolean n(TL_iv.PageBlock pageBlock) {
        return (pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockPullquote);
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

    public static v3a q(nn0 nn0Var, String str) {
        int i;
        int i2;
        char charAt;
        char charAt2;
        if (str == null || nn0Var == null) {
            return null;
        }
        String trim = str.trim();
        int i3 = 2;
        if (trim.length() == 3 && (((charAt2 = trim.charAt(0)) == '-' || charAt2 == '*' || charAt2 == '_') && trim.charAt(1) == charAt2 && trim.charAt(2) == charAt2)) {
            return new v3a(new TL_iv.pageBlockDivider(), 0, 0);
        }
        String lowerCase = trim.toLowerCase();
        if (lowerCase.length() == 3 && lowerCase.charAt(0) == '/' && lowerCase.charAt(1) == 'h' && (charAt = lowerCase.charAt(2)) >= '1' && charAt <= '6') {
            return new v3a(u(charAt - '0'), nn0Var.c, nn0Var.d);
        }
        if (lowerCase.equals("/code") || lowerCase.equals("/pre") || lowerCase.equals("/preformatted")) {
            return new v3a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        if (lowerCase.equals("/footer")) {
            return new v3a(new TL_iv.pageBlockFooter(), 0, 0);
        }
        if (lowerCase.equals("/quote") || lowerCase.equals("/blockquote")) {
            TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
            pageblockblockquote.caption = new TL_iv.textEmpty();
            return new v3a(pageblockblockquote, 0, 0);
        }
        if (lowerCase.equals("/pullquote")) {
            TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
            pageblockpullquote.caption = new TL_iv.textEmpty();
            return new v3a(pageblockpullquote, 0, 0);
        }
        if (!lowerCase.equals("/table") && !lowerCase.startsWith("/table ")) {
            return null;
        }
        if (lowerCase.length() > 7) {
            String trim2 = lowerCase.substring(7).trim();
            int indexOf = trim2.indexOf(j38.E1);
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
                return new v3a(t(i3, i), 0, 0);
            }
        }
        i = 2;
        return new v3a(t(i3, i), 0, 0);
    }

    public static v3a r(nn0 nn0Var, String str) {
        int length;
        char charAt;
        if (nn0Var == null || str == null || (length = str.length()) < 2) {
            return null;
        }
        int i = length - 1;
        if (str.charAt(i) != ' ') {
            return null;
        }
        TL_iv.PageBlock pageBlock = nn0Var.b;
        boolean z = pageBlock instanceof TL_iv.pageBlockParagraph;
        boolean z2 = (pageBlock instanceof TL_iv.pageBlockHeading1) || (pageBlock instanceof TL_iv.pageBlockHeading2) || (pageBlock instanceof TL_iv.pageBlockHeading3) || (pageBlock instanceof TL_iv.pageBlockHeading4) || (pageBlock instanceof TL_iv.pageBlockHeading5) || (pageBlock instanceof TL_iv.pageBlockHeading6);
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
            return new v3a(u(i2), nn0Var.c, nn0Var.d);
        }
        if (!z) {
            return null;
        }
        if (nn0Var.c == 0 && length == 2) {
            char charAt2 = str.charAt(0);
            if (charAt2 == '-' || charAt2 == '*' || charAt2 == '+') {
                TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                c(pageblockparagraph, "");
                return new v3a(pageblockparagraph, 1, 0);
            }
            if (charAt2 == '|') {
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                return new v3a(pageblockblockquote, 0, 0);
            }
        }
        if (nn0Var.c == 0 && length == 3 && str.charAt(0) == '[' && str.charAt(1) == ']') {
            return s(false);
        }
        if (nn0Var.c == 0 && length == 4 && str.charAt(0) == '[' && str.charAt(2) == ']') {
            char charAt3 = str.charAt(1);
            if (charAt3 == ' ') {
                return s(false);
            }
            if (charAt3 == 'x' || charAt3 == 'X') {
                return s(true);
            }
        }
        if (nn0Var.c == 0 && length == 3 && Character.isDigit(str.charAt(0)) && ((charAt = str.charAt(1)) == '.' || charAt == ')')) {
            TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
            c(pageblockparagraph2, "");
            return new v3a(pageblockparagraph2, 1, 1);
        }
        if (nn0Var.c != 0 || length != 4) {
            return null;
        }
        char charAt4 = str.charAt(0);
        if ((charAt4 == '-' || charAt4 == '*' || charAt4 == '_') && str.charAt(1) == charAt4 && str.charAt(2) == charAt4) {
            return new v3a(new TL_iv.pageBlockDivider(), 0, 0);
        }
        if (charAt4 == '`' && str.charAt(1) == '`' && str.charAt(2) == '`') {
            return new v3a(new TL_iv.pageBlockPreformatted(), 0, 0);
        }
        return null;
    }

    public static v3a s(boolean z) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        c(pageblockparagraph, "");
        return new v3a(pageblockparagraph, 1, 0, true, z);
    }

    public static TL_iv.pageBlockTable t(int i, int i2) {
        TL_iv.pageBlockTable pageblocktable = new TL_iv.pageBlockTable();
        pageblocktable.bordered = true;
        pageblocktable.striped = false;
        pageblocktable.title = new TL_iv.textEmpty();
        pageblocktable.rows = new ArrayList<>();
        for (int i3 = 0; i3 < i; i3++) {
            TL_iv.pageTableRow pagetablerow = new TL_iv.pageTableRow();
            pagetablerow.cells = new ArrayList<>();
            for (int i4 = 0; i4 < i2; i4++) {
                pagetablerow.cells.add(l3c.f());
            }
            pageblocktable.rows.add(pagetablerow);
        }
        return pageblocktable;
    }

    public static TL_iv.PageBlock u(int i) {
        switch (i) {
            case 1:
                return new TL_iv.pageBlockHeading1();
            case 2:
                return new TL_iv.pageBlockHeading2();
            case 3:
                return new TL_iv.pageBlockHeading3();
            case 4:
                return new TL_iv.pageBlockHeading4();
            case 5:
                return new TL_iv.pageBlockHeading5();
            case 6:
                return new TL_iv.pageBlockHeading6();
            default:
                return null;
        }
    }

    public static boolean x(px9 px9Var, int i, int i2, int i3, int i4) {
        int lineForVertical;
        Layout layout = px9Var.getLayout();
        if (layout != null && px9Var.length() != 0) {
            int paddingLeft = i3 - (px9Var.getPaddingLeft() + i);
            int paddingTop = i4 - (px9Var.getPaddingTop() + i2);
            if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
                int M = cn.M(24.0f);
                int max = Math.max(0, (px9Var.getWidth() - px9Var.getPaddingLeft()) - px9Var.getPaddingRight());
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

    public static String y(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return y3a.l(pageBlock.text);
    }

    public static SpannableStringBuilder z(TL_iv.PageBlock pageBlock) {
        if (pageBlock == null) {
            return null;
        }
        return y3a.r(pageBlock.text, pageBlock, true);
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
        nn0 nn0Var = this.y;
        byte b = 1;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if ((pageBlock instanceof TL_iv.pageBlockPreformatted) && !TextUtils.isEmpty(((TL_iv.pageBlockPreformatted) pageBlock).language)) {
                sy9 sy9Var = new sy9(this, b);
                this.K = sy9Var;
                postDelayed(sy9Var, 100L);
                return;
            }
        }
        this.M++;
        Editable text = this.f.getText();
        if (text != null) {
            for (vo2 vo2Var : (vo2[]) text.getSpans(0, text.length(), vo2.class)) {
                text.removeSpan(vo2Var);
            }
        }
        this.L = null;
    }

    public final void C(xw9 xw9Var) {
        if (this.H == null || this.y == null || xw9Var == null) {
            return;
        }
        List<String> list = xw9Var.c;
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            int p = p(str);
            if (p != 0) {
                ((lz9) this.H).c(this.y, p);
                return;
            }
            v3a q = q(this.y, str);
            if (q == null) {
                q = r(this.y, rl4.q(str, " "));
            }
            if (q != null) {
                ((lz9) this.H).d(this.y, q.a, q.b, q.c, q.d, q.e);
                return;
            }
        }
    }

    public final void D(Editable editable) {
        nn0 nn0Var = this.y;
        if (nn0Var != null && b0a.G3(nn0Var.b) && j19.B(editable)) {
            px9 px9Var = this.f;
            Paint.FontMetricsInt fontMetricsInt = px9Var.getPaint().getFontMetricsInt();
            int max = Math.max(1, Math.round((px9Var.getTextSize() * 0.85f) / 1.2f));
            for (r24 r24Var : (r24[]) editable.getSpans(0, editable.length(), r24.class)) {
                r24Var.b = 0.85f;
            }
            for (co coVar : (co[]) editable.getSpans(0, editable.length(), co.class)) {
                coVar.replaceFontMetrics(fontMetricsInt);
                coVar.setSize(max);
            }
        }
    }

    public final void F() {
        t3a t3aVar;
        nn0 nn0Var = this.y;
        if (nn0Var == null || nn0Var.c <= 0 || (t3aVar = this.H) == null) {
            return;
        }
        int b = ((lz9) t3aVar).b(nn0Var);
        int a = ((lz9) this.H).a(this.y);
        nn0 nn0Var2 = this.y;
        if (nn0Var2.n) {
            b = nn0Var2.l <= 0 ? 0 : cn.M(((r0 - 1) << 4) + 10);
        }
        nn0 nn0Var3 = this.y;
        if (nn0Var3.o) {
            a = nn0Var3.m <= 0 ? 0 : cn.M(((r1 - 1) << 4) + 10);
        }
        if (b == getPaddingTop() && a == getPaddingBottom()) {
            return;
        }
        setPadding(getPaddingLeft(), b, getPaddingRight(), a);
    }

    public final void G() {
        nn0 nn0Var = this.y;
        px9 px9Var = this.f;
        px9 px9Var2 = this.h;
        if (nn0Var != null && n(nn0Var.b) && (px9Var.length() > 0 || px9Var2.length() > 0)) {
            if (px9Var2.getVisibility() != 0) {
                px9Var2.setVisibility(0);
                requestLayout();
                return;
            }
            return;
        }
        if (px9Var2.getVisibility() != 8) {
            if (px9Var2.isFocused()) {
                px9Var.requestFocus();
            }
            px9Var2.setVisibility(8);
            requestLayout();
        }
    }

    public final void H() {
        int i;
        Layout layout;
        int lineStart;
        px9 px9Var = this.f;
        if (px9Var.getText() != null) {
            Editable text = px9Var.getText();
            int i2 = -1;
            if (!m() || !((TL_iv.pageBlockBlockquote) this.y.b).collapsed || (layout = px9Var.getLayout()) == null || layout.getLineCount() <= 3 || (lineStart = layout.getLineStart(3)) >= (i = text.length())) {
                i = -1;
            } else {
                i2 = lineStart;
            }
            if (i2 == this.U && i == this.V) {
                return;
            }
            this.W = true;
            try {
                um umVar = this.T;
                if (umVar != null) {
                    text.removeSpan(umVar);
                }
                if (i2 >= 0) {
                    um umVar2 = this.T;
                    if (umVar2 == null) {
                        umVar2 = new um(this, (byte) 2);
                        this.T = umVar2;
                    }
                    text.setSpan(umVar2, i2, i, 33);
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
        px9 px9Var = this.h;
        if (px9Var != null) {
            px9Var.updateColors();
        }
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.d.setTextColor(l8c.u0(i, h8cVar));
        if (this.O != null) {
            int u0 = l8c.u0(l8c.xi, h8cVar);
            Drawable drawable = this.O;
            if (drawable != this.a0 || u0 != this.b0) {
                this.a0 = drawable;
                this.b0 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        }
        ss9 ss9Var = this.N;
        if (ss9Var != null) {
            kmf.a(ss9Var, h8cVar);
        }
    }

    public final void J(TL_iv.PageBlock pageBlock, boolean z) {
        boolean z2 = pageBlock instanceof TL_iv.pageBlockPreformatted;
        LinearLayout linearLayout = this.s;
        if (!z2) {
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (linearLayout != null && z) {
            cn.F2(linearLayout);
            this.s = null;
        }
        if (this.s == null) {
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            this.s = linearLayout2;
            linearLayout2.setOrientation(0);
            LinearLayout linearLayout3 = this.s;
            int i = l8c.c6;
            n9c.R(linearLayout3, l8c.W(l8c.u0(i, this.a), cn.M(3.0f), cn.M(3.0f)), null, n9c.M(i), this.a);
            this.s.setPadding(cn.M(6.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
            addView(this.s, mgf.d(-2, -2.0f, 53, 0.0f, -15.0f, -5.0f, 0.0f));
            TextView textView = new TextView(getContext());
            this.w = textView;
            byte b = 1;
            textView.setTextSize(1, 12.0f);
            this.w.setGravity(17);
            this.s.addView(this.w, mgf.t(-2, -2, 16, 0, 0, 0, 0));
            ImageView imageView = new ImageView(getContext());
            this.x = imageView;
            imageView.setImageResource(R.drawable.arrows_select);
            this.s.addView(this.x, mgf.s(16, 16, 16, 0.0f, 0.66f, 0.0f, 0.0f));
            c49 c49Var = cp2.a;
            synchronized (c49Var.a) {
                if (!c49Var.f) {
                    c49Var.b.execute(new x39(c49Var, (byte) 1));
                }
            }
            this.s.setOnClickListener(new o3a(this, b));
            this.s.setOnLongClickListener(new q3a());
        }
        String str = ((TL_iv.pageBlockPreformatted) pageBlock).language;
        int i2 = l8c.A6;
        l8c.q1(TextUtils.isEmpty(str) ? 0.5f : 0.75f, l8c.u0(i2, this.a));
        j9c K = n9c.K(TextUtils.isEmpty(str) ? 0.5f : 0.75f, i2);
        ImageView imageView2 = this.x;
        h8c h8cVar = this.a;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i3 = K.a;
        float f = K.d;
        int P = n9c.P(i3, -1, 2, f, h8cVar);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(P, mode);
        imageView2.setColorFilter(porterDuffColorFilter);
        n9c.N(imageView2, 5, i3, -1, 2, f, h8cVar, P, porterDuffColorFilter).h = mode;
        n9c.Y(this.w, K, this.a);
        boolean isEmpty = TextUtils.isEmpty(str);
        TextView textView2 = this.w;
        if (isEmpty) {
            textView2.setText(xo6.M0(2131753970, null));
        } else {
            textView2.setText(ci7.b(str));
        }
        this.s.setVisibility(0);
    }

    public final void K() {
        nn0 nn0Var = this.y;
        boolean z = false;
        if (nn0Var != null && nn0Var.d > 0) {
            px9 px9Var = this.f;
            if (px9Var.length() > 0 && (px9Var.c(0, 1) & 1) != 0) {
                z = true;
            }
        }
        this.d.setTypeface(z ? cn.o() : null);
        nn0 nn0Var2 = this.y;
        if (nn0Var2 == null || nn0Var2.d <= 0) {
            return;
        }
        a(nn0Var2);
    }

    public final void a(nn0 nn0Var) {
        int c;
        int i;
        nn0 nn0Var2;
        int i2;
        int i3 = nn0Var.c;
        x79 x79Var = this.e;
        w8 w8Var = this.d;
        View view = this.c;
        if (i3 <= 0) {
            view.setVisibility(8);
            w8Var.setVisibility(8);
            x79Var.setVisibility(8);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        layoutParams.width = cn.M(24.0f) * (i3 - 1);
        view.setLayoutParams(layoutParams);
        view.setVisibility(i3 > 1 ? 0 : 8);
        if (nn0Var.e) {
            w8Var.setVisibility(8);
            x79Var.setVisibility(0);
            ((CheckBoxBase) x79Var.b).f(-1, nn0Var.f, false);
            return;
        }
        x79Var.setVisibility(8);
        w8Var.setVisibility(0);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) w8Var.getLayoutParams();
        if (nn0Var.d == 0) {
            c = cn.M(18.0f);
        } else {
            t3a t3aVar = this.H;
            if (t3aVar != null) {
                TextPaint paint = w8Var.getPaint();
                ArrayList arrayList = ((lz9) t3aVar).a.w3;
                int indexOf = arrayList.indexOf(nn0Var);
                if (indexOf < 0 || (i = nn0Var.c) <= 0 || nn0Var.d <= 0) {
                    c = yz6.c(10.0f, (int) Math.ceil(paint.measureText(xyb.i(new StringBuilder(), nn0Var.d, "."))), cn.M(28.0f));
                } else {
                    int i4 = indexOf;
                    while (i4 > 0) {
                        nn0 nn0Var3 = (nn0) arrayList.get(i4 - 1);
                        int i5 = nn0Var3.c;
                        if (i5 < i || (i5 == i && nn0Var3.d <= 0)) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    int i6 = indexOf + 1;
                    while (i6 < arrayList.size() && (i2 = (nn0Var2 = (nn0) arrayList.get(i6)).c) >= i && (i2 != i || nn0Var2.d > 0)) {
                        i6++;
                    }
                    Paint paint2 = new Paint(paint);
                    paint2.setTypeface(cn.o());
                    float f = 0.0f;
                    while (i4 < i6) {
                        nn0 nn0Var4 = (nn0) arrayList.get(i4);
                        if (nn0Var4.c == i && nn0Var4.d > 0) {
                            f = Math.max(f, paint2.measureText(nn0Var4.d + "."));
                        }
                        i4++;
                    }
                    c = yz6.c(10.0f, (int) Math.ceil(f), cn.M(28.0f));
                }
            } else {
                int M = cn.M(28.0f);
                TextPaint paint3 = w8Var.getPaint();
                c = yz6.c(10.0f, (int) Math.ceil(paint3.measureText(nn0Var.d + ".")), M);
            }
        }
        if (layoutParams2.width != c) {
            layoutParams2.width = c;
            w8Var.setLayoutParams(layoutParams2);
        }
        w8Var.setText(nn0Var.d == 0 ? "" : xyb.i(new StringBuilder(), nn0Var.d, "."));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.xi));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0292  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(nn0 nn0Var, t3a t3aVar, boolean z) {
        float f;
        float f2;
        nn0 nn0Var2;
        int c;
        boolean z2;
        boolean n;
        SpannableStringBuilder spannableStringBuilder;
        this.y = nn0Var;
        this.H = t3aVar;
        this.I = z;
        this.V = -1;
        this.U = -1;
        TL_iv.PageBlock pageBlock = nn0Var.b;
        px9 px9Var = this.f;
        px9Var.setBlock(pageBlock);
        TL_iv.PageBlock pageBlock2 = nn0Var.b;
        int i = yxa.S0;
        px9Var.setCenterEmptyHint(false);
        px9Var.setHint(getHint());
        px9Var.setTextColorKey(l8c.A6);
        px9Var.setLineSpacing(0.0f, 1.0f);
        if (pageBlock2 instanceof TL_iv.pageBlockPreformatted) {
            f = 8.0f;
            setPadding(cn.M(16.0f), cn.M(31.0f), cn.M(16.0f), cn.M(19.0f));
            px9Var.setInputType(655505);
            px9Var.setAllowNewlines(true);
            px9Var.setSoftEnterNewline(false);
            px9Var.setGravity(8388659);
            px9Var.setTextSize(1, i - 1);
            px9Var.setTypeface(Typeface.MONOSPACE);
            px9Var.setLineSpacing(px9Var.getPaint().getFontSpacing() * 0.3f, 1.0f);
            px9Var.setAccentHint(false);
        } else {
            f = 8.0f;
            if (pageBlock2 instanceof TL_iv.pageBlockBlockquote) {
                px9Var.setInputType(147457);
                px9Var.setAllowNewlines(false);
                px9Var.setSoftEnterNewline(false);
                px9Var.setGravity(8388659);
                setPadding(cn.M(28.0f), cn.M(16.0f), cn.M(24.0f), cn.M(16.0f));
                px9Var.setTextSize(1, Math.max(8, i - 2));
                px9Var.setTypeface(null);
                px9Var.setAccentHint(true);
            } else {
                if (!(pageBlock2 instanceof TL_iv.pageBlockPullquote)) {
                    px9Var.setInputType(147457);
                    px9Var.setAllowNewlines(false);
                    px9Var.setSoftEnterNewline(false);
                    px9Var.setGravity(8388659);
                    boolean z3 = pageBlock2 instanceof TL_iv.pageBlockHeading1;
                    boolean z4 = z3 || (pageBlock2 instanceof TL_iv.pageBlockHeading2) || (pageBlock2 instanceof TL_iv.pageBlockHeading3) || (pageBlock2 instanceof TL_iv.pageBlockHeading4) || (pageBlock2 instanceof TL_iv.pageBlockHeading5) || (pageBlock2 instanceof TL_iv.pageBlockHeading6);
                    f2 = 24.0f;
                    setPadding(cn.M(16.0f), cn.M(z4 ? 11.0f : 5.0f), cn.M(16.0f), cn.M(z4 ? 7.0f : 4.66f));
                    nn0 nn0Var3 = this.y;
                    if (nn0Var3 != null && nn0Var3.c > 0) {
                        int M = cn.M(16.0f);
                        t3a t3aVar2 = this.H;
                        int b = t3aVar2 != null ? ((lz9) t3aVar2).b(this.y) : cn.M(8.0f);
                        int M2 = cn.M(16.0f);
                        t3a t3aVar3 = this.H;
                        setPadding(M, b, M2, t3aVar3 != null ? ((lz9) t3aVar3).a(this.y) : cn.M(11.0f));
                    }
                    if (z3) {
                        px9Var.setTextSize(1, i + 3);
                        px9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading2) {
                        px9Var.setTextSize(1, i + 2);
                        px9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading3) {
                        px9Var.setTextSize(1, i + 1);
                        px9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading4) {
                        px9Var.setTextSize(1, i);
                        px9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading5) {
                        px9Var.setTextSize(1, i - 1);
                        px9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockHeading6) {
                        px9Var.setTextSize(1, i - 2);
                        px9Var.setTypeface(cn.r1("fonts/mw_bold.ttf"));
                    } else if (pageBlock2 instanceof TL_iv.pageBlockFooter) {
                        px9Var.setTextSize(1, i - 2);
                        px9Var.setTypeface(null);
                        px9Var.setTextColorKey(l8c.Jd);
                    } else {
                        px9Var.setTextSize(1, (!(pageBlock2 instanceof TL_iv.pageBlockParagraph) || (nn0Var2 = this.y) == null || nn0Var2.k.isEmpty()) ? i : Math.max(8, i - 2));
                        px9Var.setTypeface(null);
                    }
                    px9Var.setAccentHint(false);
                    c = kmf.c(nn0Var);
                    int d = kmf.d(nn0Var);
                    if (c <= 0 || d > 0) {
                        z2 = nn0Var.b instanceof TL_iv.pageBlockPreformatted;
                        int paddingTop = getPaddingTop();
                        int paddingBottom = getPaddingBottom();
                        if (nn0Var.n) {
                            paddingTop = (nn0Var.l <= 0 ? 0 : cn.M(((r7 - 1) << 4) + 10)) + (z2 ? cn.M(f2) : 0);
                        }
                        if (nn0Var.o) {
                            paddingBottom = nn0Var.m <= 0 ? 0 : cn.M(((r8 - 1) << 4) + 10);
                        }
                        if (z2) {
                            c += cn.M(f);
                            d += cn.M(f);
                        }
                        if (xo6.a0) {
                            setPadding(getPaddingLeft() + c, paddingTop, getPaddingRight() + d, paddingBottom);
                        } else {
                            setPadding(getPaddingLeft() + d, paddingTop, getPaddingRight() + c, paddingBottom);
                        }
                    }
                    a(nn0Var);
                    J(nn0Var.b, false);
                    if (!String.valueOf(px9Var.getText()).equals(y(nn0Var.b))) {
                        SpannableStringBuilder z5 = z(nn0Var.b);
                        if (b0a.G3(nn0Var.b)) {
                            SpannableString spannableString = new SpannableString(z5);
                            y3a.o(spannableString, 0, spannableString.length(), 1, false, null);
                            y3a.o(spannableString, 0, spannableString.length(), 2, false, null);
                            spannableStringBuilder = spannableString;
                        } else {
                            spannableStringBuilder = z5;
                        }
                        px9Var.setTextSilently(u24.n(spannableStringBuilder, px9Var.getPaint().getFontMetricsInt(), false, null, 0, b0a.G3(nn0Var.b) ? 0.85f : 1.0f, 0));
                        D(px9Var.getText());
                        px9Var.f();
                        this.L = null;
                    }
                    D(px9Var.getText());
                    K();
                    TL_iv.PageBlock pageBlock3 = nn0Var.b;
                    n = n(pageBlock3);
                    px9 px9Var2 = this.h;
                    if (n) {
                        px9Var2.setVisibility(8);
                    } else {
                        h(pageBlock3);
                        px9Var2.setTextSize(1, Math.max(8, yxa.S0 - 2));
                        px9Var2.setTypeface(cn.r1("fonts/rmedium.ttf"));
                        px9Var2.setTextColorKey(l8c.xi);
                        px9Var2.setAccentHint(true);
                        px9Var2.setHint(xo6.M0(2131753973, null));
                        if (pageBlock3 instanceof TL_iv.pageBlockPullquote) {
                            px9Var2.setGravity(49);
                        } else {
                            px9Var2.setGravity(8388659);
                        }
                        if (!String.valueOf(px9Var2.getText()).equals(y3a.l(i(pageBlock3)))) {
                            px9Var2.setTextSilently(u24.m(y3a.r(i(pageBlock3), null, true), px9Var2.getPaint().getFontMetricsInt(), false, null, 0));
                            px9Var2.f();
                        }
                        G();
                    }
                    B();
                }
                px9Var.setInputType(147457);
                px9Var.setAllowNewlines(false);
                px9Var.setSoftEnterNewline(true);
                px9Var.setGravity(49);
                px9Var.setCenterEmptyHint(true);
                setPadding(cn.M(40.0f), cn.M(16.0f), cn.M(40.0f), cn.M(16.0f));
                px9Var.setTextSize(1, Math.max(8, i - 2));
                px9Var.setTypeface(cn.r1("fonts/ritalic.ttf"));
                px9Var.setAccentHint(true);
            }
        }
        f2 = 24.0f;
        c = kmf.c(nn0Var);
        int d2 = kmf.d(nn0Var);
        if (c <= 0) {
        }
        z2 = nn0Var.b instanceof TL_iv.pageBlockPreformatted;
        int paddingTop2 = getPaddingTop();
        int paddingBottom2 = getPaddingBottom();
        if (nn0Var.n) {
        }
        if (nn0Var.o) {
        }
        if (z2) {
        }
        if (xo6.a0) {
        }
        a(nn0Var);
        J(nn0Var.b, false);
        if (!String.valueOf(px9Var.getText()).equals(y(nn0Var.b))) {
        }
        D(px9Var.getText());
        K();
        TL_iv.PageBlock pageBlock32 = nn0Var.b;
        n = n(pageBlock32);
        px9 px9Var22 = this.h;
        if (n) {
        }
        B();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0445 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x040b  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        px9 px9Var;
        float f;
        m6c textSelectionHelper;
        float f2;
        float f3;
        Canvas canvas3;
        float f4;
        int i;
        nn0 nn0Var = this.y;
        Paint paint = this.d0;
        LinearLayout linearLayout = this.b;
        h8c h8cVar = this.a;
        px9 px9Var2 = this.f;
        if (nn0Var != null) {
            TL_iv.PageBlock pageBlock = nn0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                paint.setColor(l8c.u0(l8c.gl, h8cVar));
                int c = kmf.c(this.y);
                int d = kmf.d(this.y);
                int width = getWidth();
                if (c > 0 || d > 0) {
                    int M = cn.M(16.0f) + c;
                    int M2 = cn.M(16.0f) + d;
                    i = xo6.a0 ? M2 : M;
                    int width2 = getWidth();
                    if (!xo6.a0) {
                        M = M2;
                    }
                    width = width2 - M;
                } else {
                    i = 0;
                }
                float M3 = (i > 0 || width < getWidth()) ? cn.M(8.0f) : 0;
                px9Var = px9Var2;
                canvas2 = canvas;
                canvas2.drawRoundRect(i, cn.M(7.0f), width, getHeight() - cn.M(7.0f), M3, M3, paint);
            } else {
                px9Var = px9Var2;
                if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                    if (this.N == null) {
                        ss9 ss9Var = new ss9(this);
                        this.N = ss9Var;
                        ss9Var.a(null, null, null, this.a, 1);
                        kmf.a(this.N, h8cVar);
                    }
                    RectF rectF = cn.P;
                    rectF.set(cn.M(16.0f), cn.M(8.0f), getWidth() - cn.M(16.0f), getHeight() - cn.M(8.0f));
                    float floor = (float) Math.floor(yxa.U0 / 3.0f);
                    canvas3 = canvas;
                    this.N.c(floor, floor, floor, 1.0f, canvas3, rectF);
                    this.N.f(canvas3, rectF, 1.0f);
                } else {
                    canvas3 = canvas;
                    if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                        if (this.N == null) {
                            ss9 ss9Var2 = new ss9(this);
                            this.N = ss9Var2;
                            ss9Var2.a(null, null, null, this.a, 1);
                            kmf.a(this.N, h8cVar);
                        }
                        if (this.O == null) {
                            Drawable mutate = getContext().getResources().getDrawable(R.drawable.mini_quote).mutate();
                            this.O = mutate;
                            mutate.setColorFilter(new PorterDuffColorFilter(l8c.u0(l8c.xi, h8cVar), PorterDuff.Mode.SRC_IN));
                        }
                        Layout layout = px9Var.getLayout();
                        float width3 = getWidth();
                        if (layout != null && !TextUtils.isEmpty(layout.getText())) {
                            f4 = 0.0f;
                            for (int i2 = 0; i2 < layout.getLineCount(); i2++) {
                                width3 = Math.min(width3, layout.getLineLeft(i2) + px9Var.getPaddingLeft() + px9Var.getLeft() + linearLayout.getLeft());
                                f4 = Math.max(f4, layout.getLineRight(i2) + px9Var.getPaddingLeft() + px9Var.getLeft() + linearLayout.getLeft());
                            }
                        } else if (px9Var.getHint() != null) {
                            float measureText = px9Var.getPaint().measureText(px9Var.getHint().toString());
                            width3 = Math.min(width3, ((getWidth() - measureText) / 2.0f) + cn.M(2.0f));
                            f4 = Math.max(0.0f, ((getWidth() + measureText) / 2.0f) + cn.M(2.0f));
                        } else {
                            f4 = 0.0f;
                        }
                        px9 px9Var3 = this.h;
                        if (px9Var3.getVisibility() == 0) {
                            Layout layout2 = px9Var3.getLayout();
                            if (layout2 != null && !TextUtils.isEmpty(layout2.getText())) {
                                for (int i3 = 0; i3 < layout2.getLineCount(); i3++) {
                                    width3 = Math.min(width3, layout2.getLineLeft(i3) + px9Var3.getPaddingLeft() + px9Var3.getLeft());
                                    f4 = Math.max(f4, layout2.getLineRight(i3) + px9Var3.getPaddingLeft() + px9Var3.getLeft());
                                }
                            } else if (px9Var3.getHint() != null) {
                                float measureText2 = px9Var3.getPaint().measureText(px9Var3.getHint().toString());
                                width3 = Math.min(width3, ((getWidth() - measureText2) / 2.0f) + cn.M(2.0f));
                                f4 = Math.max(f4, ((getWidth() + measureText2) / 2.0f) + cn.M(2.0f));
                            }
                        }
                        if (width3 < f4) {
                            float M4 = width3 - cn.M(30.0f);
                            float M5 = cn.M(30.0f) + f4;
                            float floor2 = (float) Math.floor(yxa.U0 / 2.0f);
                            int M6 = cn.M(8.0f);
                            int height = getHeight() - cn.M(8.0f);
                            RectF rectF2 = cn.P;
                            f = 2.0f;
                            rectF2.set(M4, M6, M5, height);
                            this.N.c(floor2, floor2, floor2, 1.0f, canvas3, rectF2);
                            canvas2 = canvas3;
                            canvas2.save();
                            int i4 = (int) M4;
                            this.O.setBounds(cn.M(8.0f) + i4, cn.M(7.0f) + M6, this.O.getIntrinsicWidth() + cn.M(8.0f) + i4, this.O.getIntrinsicHeight() + cn.M(7.0f) + M6);
                            canvas2.scale(-1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            canvas2.save();
                            int i5 = (int) M5;
                            this.O.setBounds((i5 - cn.M(8.0f)) - this.O.getIntrinsicWidth(), (height - cn.M(7.0f)) - this.O.getIntrinsicHeight(), i5 - cn.M(8.0f), height - cn.M(7.0f));
                            canvas2.scale(1.0f, -1.0f, this.O.getBounds().centerX(), this.O.getBounds().centerY());
                            this.O.draw(canvas2);
                            canvas2.restore();
                            if (this.c0) {
                                float width4 = getWidth();
                                float height2 = getHeight();
                                Layout layout3 = px9Var.getLayout();
                                if (layout3 != null) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    for (int i6 = 0; i6 < layout3.getLineCount(); i6++) {
                                        height2 = Math.min(height2, layout3.getLineTop(i6) + px9Var.getPaddingTop() + getPaddingTop());
                                        width4 = Math.min(width4, layout3.getLineLeft(i6) + px9Var.getPaddingLeft() + px9Var.getLeft() + linearLayout.getLeft());
                                        f2 = Math.max(f2, layout3.getLineRight(i6) + px9Var.getPaddingLeft() + px9Var.getLeft() + linearLayout.getLeft());
                                        f3 = Math.max(height2, layout3.getLineBottom(i6) + px9Var.getPaddingTop() + getPaddingTop());
                                    }
                                } else {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                }
                                if (width4 < f2 && height2 < f3) {
                                    float M7 = width4 - cn.M(4.0f);
                                    paint.setColor(l8c.q1(0.05f, l8c.u0(l8c.A6, h8cVar)));
                                    canvas2.drawRoundRect(M7, height2 - cn.M(f), f2 + cn.M(4.0f), f3 + cn.M(f), cn.M(4.0f), cn.M(4.0f), paint);
                                }
                            }
                            t3a t3aVar = this.H;
                            textSelectionHelper = t3aVar == null ? ((lz9) t3aVar).a.getTextSelectionHelper() : null;
                            if (textSelectionHelper != null) {
                                ArrayList arrayList = this.r;
                                arrayList.clear();
                                g(arrayList);
                                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                                    w6c w6cVar = (w6c) arrayList.get(i7);
                                    canvas2.save();
                                    canvas2.translate(w6cVar.getX(), w6cVar.getY());
                                    textSelectionHelper.Y(canvas2, this, i7);
                                    canvas2.restore();
                                }
                            }
                            super.dispatchDraw(canvas);
                            if (m()) {
                                return;
                            }
                            if (this.P == null) {
                                this.P = new qk4(this);
                            }
                            TL_iv.pageBlockBlockquote pageblockblockquote = (TL_iv.pageBlockBlockquote) this.y.b;
                            int u0 = l8c.u0(l8c.xi, h8cVar);
                            int M8 = cn.M(3.333f);
                            this.P.c(canvas2, this.Q, yz6.y(16.0f, getWidth(), M8), yz6.y(8.0f, getHeight(), M8), u0, pageblockblockquote.collapsed, j());
                            return;
                        }
                    }
                }
                canvas2 = canvas3;
            }
        } else {
            canvas2 = canvas;
            px9Var = px9Var2;
        }
        f = 2.0f;
        if (this.c0) {
        }
        t3a t3aVar2 = this.H;
        if (t3aVar2 == null) {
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
                        ((TL_iv.pageBlockBlockquote) this.y.b).collapsed = !r6.collapsed;
                        H();
                        invalidate();
                        t3a t3aVar = this.H;
                        if (t3aVar != null) {
                            b0a b0aVar = ((lz9) t3aVar).a;
                            py9 py9Var = b0aVar.U3;
                            if (py9Var != null) {
                                py9Var.g();
                            }
                            b0aVar.s3.onContentChanged();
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
            px9 px9Var = this.h;
            if (px9Var.getVisibility() == 0 && (layout = px9Var.getLayout()) != null && layout.getLineCount() > 0) {
                if (this.P == null) {
                    this.P = new qk4(this);
                }
                int lineCount = layout.getLineCount() - 1;
                int measuredHeight = this.b.getMeasuredHeight() + getPaddingTop();
                float lineRight = layout.getLineRight(lineCount) + px9Var.getPaddingLeft() + getPaddingLeft();
                float lineTop = layout.getLineTop(lineCount) + px9Var.getPaddingTop() + measuredHeight;
                float lineBottom = layout.getLineBottom(lineCount) + px9Var.getPaddingTop() + measuredHeight;
                int M = cn.M(3.333f);
                float y = yz6.y(16.0f, i, M);
                this.P.getClass();
                float M2 = y - ((cn.M(23.66f) + r6.a) + (cn.M(3.333f) << 1));
                this.P.getClass();
                int i3 = i2 - M;
                float M3 = i3 - cn.M(17.66f);
                float f = i3;
                boolean z = lineRight > M2;
                boolean z2 = lineBottom > M3 && lineTop < f;
                if (z && z2) {
                    return (int) Math.ceil(Math.max(0.0f, (((lineBottom + cn.M(4.0f)) + r9) + M) - i2));
                }
            }
        }
        return 0;
    }

    public final void f() {
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            h(nn0Var.b);
        }
        px9 px9Var = this.h;
        if (px9Var.getVisibility() != 0) {
            px9Var.setVisibility(0);
            requestLayout();
        }
        px9Var.P();
        px9Var.setSelection(px9Var.length());
    }

    @Override // l6c
    public final void g(ArrayList arrayList) {
        Layout layout;
        px9 px9Var = this.f;
        Layout layout2 = px9Var.getLayout();
        if (layout2 != null) {
            LinearLayout linearLayout = this.b;
            arrayList.add(new y2a(layout2, px9Var.getPaddingLeft() + px9Var.getLeft() + linearLayout.getLeft(), px9Var.getPaddingTop() + px9Var.getTop() + linearLayout.getTop(), (byte) 1));
        }
        px9 px9Var2 = this.h;
        if (px9Var2.getVisibility() != 0 || (layout = px9Var2.getLayout()) == null) {
            return;
        }
        arrayList.add(new y2a(layout, px9Var2.getPaddingLeft() + px9Var2.getLeft(), px9Var2.getPaddingTop() + px9Var2.getTop(), (byte) 2));
    }

    public px9 getAuthorEditText() {
        return this.h;
    }

    public px9 getEditText() {
        return this.f;
    }

    public nn0 getRow() {
        return this.y;
    }

    public gv4 getStyleDelegate() {
        return this.f;
    }

    public final boolean j() {
        Layout layout;
        return m() && (layout = this.f.getLayout()) != null && layout.getLineCount() > 3;
    }

    public final boolean l() {
        return this.h.getVisibility() == 0;
    }

    public final boolean m() {
        nn0 nn0Var = this.y;
        return nn0Var != null && (nn0Var.b instanceof TL_iv.pageBlockBlockquote);
    }

    public final void o(boolean z) {
        t3a t3aVar;
        this.f.setHint(getHint());
        if (z || (t3aVar = this.H) == null) {
            return;
        }
        ((lz9) t3aVar).a.s3.i(this, null);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        H();
        px9 px9Var = this.h;
        if (px9Var.getVisibility() == 8) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        LinearLayout linearLayout = this.b;
        linearLayout.layout(paddingLeft, paddingTop, linearLayout.getMeasuredWidth() + paddingLeft, linearLayout.getMeasuredHeight() + paddingTop);
        int measuredHeight = linearLayout.getMeasuredHeight() + paddingTop;
        px9Var.layout(paddingLeft, measuredHeight, px9Var.getMeasuredWidth() + paddingLeft, px9Var.getMeasuredHeight() + measuredHeight);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        F();
        int size = View.MeasureSpec.getSize(i);
        px9 px9Var = this.h;
        if (px9Var.getVisibility() == 8) {
            this.S = 0;
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), i2);
            return;
        }
        int max = Math.max(0, (size - getPaddingLeft()) - getPaddingRight());
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30);
        LinearLayout linearLayout = this.b;
        linearLayout.measure(makeMeasureSpec, 0);
        px9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_30), 0);
        int paddingBottom = getPaddingBottom() + px9Var.getMeasuredHeight() + linearLayout.getMeasuredHeight() + getPaddingTop();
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

    @Override // e8c
    public final void updateColors() {
        try {
            I();
            if (getBackground() instanceof iy9) {
                ((iy9) getBackground()).a(l8c.u0(l8c.X5, this.a));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void v() {
        nn0 nn0Var = this.y;
        if (nn0Var == null || !n(nn0Var.b)) {
            return;
        }
        TL_iv.PageBlock pageBlock = this.y.b;
        TL_iv.RichText f = y3a.f(this.h.getText());
        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
            ((TL_iv.pageBlockBlockquote) pageBlock).caption = f;
        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
            ((TL_iv.pageBlockPullquote) pageBlock).caption = f;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (super.verifyDrawable(drawable)) {
            return true;
        }
        qk4 qk4Var = this.P;
        if (qk4Var != null) {
            return drawable == ((jp) qk4Var.e) || drawable == ((ij9) qk4Var.f);
        }
        return false;
    }

    public final void w() {
        nn0 nn0Var = this.y;
        if (nn0Var != null) {
            b(nn0Var.b, this.f.getText());
        }
    }
}
